package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.CaseStatus
import com.example.data.model.LegalField

@Entity(tableName = "cases")
data class CaseEntity(
    @PrimaryKey
    val id: String,
    val caseNumber: String,
    val title: String,
    val court: String,
    val secretary: String,
    val judge: String,
    val clientName: String,
    val counterpartyName: String,
    val legalField: String, // LegalField.name
    val status: String,     // CaseStatus.name
    val isEncrypted: Boolean,
    val encryptionHash: String,
    val notes: String,
    val documentsCount: Int,
    val lastUpdated: Long
)
