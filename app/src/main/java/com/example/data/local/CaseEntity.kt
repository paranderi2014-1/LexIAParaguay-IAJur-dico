package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cases")
data class CaseEntity(
    @PrimaryKey
    val id: String,
    val caseNumber: String,
    val title: String,
    val description: String = "",
    val court: String,
    val secretary: String,
    val judge: String,
    val clientId: String = "",
    val clientName: String,
    val counterpartyName: String,
    val legalField: String,
    val status: String,
    val isEncrypted: Boolean,
    val encryptionHash: String,
    val notes: String,
    val documentsCount: Int,
    val openedAt: Long = System.currentTimeMillis(),
    val closedAt: Long? = null,
    val lastUpdated: Long = System.currentTimeMillis()
)
