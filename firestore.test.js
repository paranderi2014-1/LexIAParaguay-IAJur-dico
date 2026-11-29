const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_lawyer_123";
const BOB_UID = "bob_lawyer_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("cases").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("cases").doc("case-1").set({
      userId: ALICE_UID,
      caseNumber: "1/2026",
      title: "Test",
      court: "Juzgado Civil",
      clientName: "Juan",
      legalField: "CIVIL_COMERCIAL",
      status: "EN_TRAMITE",
      encrypted: true,
      encryptionHash: "e3b0c44298fc1c149afbf4c8996fb924",
      documentsCount: 0,
      createdAt: now,
      updatedAt: now,
    })
  );
});

test("User profile RBAC: prevents self-assigning Administrador and allows valid profile creation/update", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 5000);

  // Self-escalation to Administrador must fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      nombre: "Alicia Perez",
      email: "alicia@lexiapy.com",
      rol: "Administrador",
      estado: "ACTIVO",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Valid Abogado profile succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      nombre: "Alicia Perez",
      email: "alicia@lexiapy.com",
      rol: "Abogado",
      estado: "ACTIVO",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Updating own nombre succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      nombre: "Dra. Alicia Perez",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Attempting to escalate rol on update must fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      rol: "Administrador",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("Cases, Clients, Documents, Conversations, Events, ContractAnalyses & AuditLogs: owner CRUD succeeds, cross-user & ghost fields fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 5000);

  // 1. Client CRUD
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("clients").doc("cli-1").set({
      userId: ALICE_UID,
      nombre: "Maria",
      apellido: "Gomez",
      documento: "4512390",
      telefono: "0981123456",
      email: "maria@mail.com",
      tipoCliente: "PERSONA_FISICA",
      honorariosGs: 3500000,
      estadoCrm: "ACTIVO",
      createdAt: now,
      updatedAt: now,
    })
  );

  // 2. Case CRUD + terminal state locking + no @DocumentId 'id'
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("cases").doc("case-ghost").set({
      id: "case-ghost",
      userId: ALICE_UID,
      caseNumber: "10/2026",
      title: "Ghost",
      court: "Juzgado",
      clientName: "Maria",
      legalField: "CIVIL_COMERCIAL",
      status: "EN_TRAMITE",
      encrypted: true,
      encryptionHash: "e3b0c44298fc1c149afbf4c8996fb924",
      documentsCount: 0,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("cases").doc("case-1").set({
      userId: ALICE_UID,
      caseNumber: "142/2026",
      title: "Maria Gomez c/ Inmobiliaria s/ Contrato",
      court: "Juzgado Civil 3er Turno",
      clientId: "cli-1",
      clientName: "Maria Gomez",
      legalField: "CIVIL_COMERCIAL",
      status: "EN_TRAMITE",
      encrypted: true,
      encryptionHash: "e3b0c44298fc1c149afbf4c8996fb924",
      documentsCount: 1,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Cross-user read/write must fail
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("cases").doc("case-1").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("cases").get());

  // 3. Document CRUD
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("documents").doc("doc-1").set({
      userId: ALICE_UID,
      caseId: "case-1",
      name: "Demanda_Ordinaria_v1.pdf",
      docType: "Demanda",
      version: 1,
      reviewStatus: "BORRADOR_IA",
      sha256Hash: "e3b0c44298fc1c149afbf4c8996fb924",
      content: "SEÑOR JUEZ...",
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("documents").doc("doc-1").update({
      reviewStatus: "REVISADO_APROBADO",
      version: 2,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // 4. Conversation + Messages
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("conversations").doc("conv-1").set({
      userId: ALICE_UID,
      caseId: "case-1",
      title: "Consulta Art. 396 CPC",
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("conversations").doc("conv-1")
      .collection("messages").doc("msg-1").set({
        userId: ALICE_UID,
        role: "assistant",
        content: "Conforme al Art. 396 del Código Procesal Civil...",
        citations: ["Art. 396 C.P.C. - Ley 1337/88"],
        draft: false,
        createdAt: now,
      })
  );

  // 5. Event + Alert
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("events").doc("ev-1").set({
      userId: ALICE_UID,
      caseId: "case-1",
      caseTitle: "Maria Gomez c/ Inmobiliaria",
      title: "Audiencia Preliminar",
      eventType: "AUDIENCIA",
      dueDateMillis: Date.now() + 86400000,
      businessDaysRemaining: 3,
      fatal: true,
      completed: false,
      reminderDaysBefore: 2,
      alertSent: false,
      createdAt: now,
      updatedAt: now,
    })
  );

  // 6. Contract Analysis + Findings
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("contract_analyses").doc("an-1").set({
      userId: ALICE_UID,
      documentId: "doc-1",
      documentName: "Contrato_Locacion.docx",
      overallRisk: "MEDIO",
      summary: "Contrato presenta cláusula penal desproporcionada.",
      recommendations: "Revisar cláusula séptima conforme Art. 454 C.C.",
      reviewedByLawyer: false,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("contract_analyses").doc("an-1")
      .collection("findings").doc("f-1").set({
        userId: ALICE_UID,
        findingType: "Cláusula Abusiva",
        riskLevel: "ALTO",
        clauseExcerpt: "Renuncia anticipada a toda defensa...",
        description: "Contraría garantía constitucional Art. 16 CN.",
        createdAt: now,
      })
  );

  // 7. Audit log append-only
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("audit_logs").doc("log-1").set({
      userId: ALICE_UID,
      action: "CREATE_CASE",
      module: "Expedientes",
      detail: "Creado expediente 142/2026",
      createdAt: now,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("audit_logs").doc("log-1").delete()
  );

  // 8. List queries on user-scoped subcollections succeed for owner even when empty
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("cases").get());
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("clients").get());
});
