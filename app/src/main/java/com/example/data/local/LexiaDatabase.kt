package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        ClientEntity::class,
        CaseEntity::class,
        DocumentEntity::class,
        TemplateEntity::class,
        ConversationEntity::class,
        MessageEntity::class,
        NormativaEntity::class,
        JurisprudenciaEntity::class,
        DeadlineEntity::class,
        AlertEntity::class,
        ContractAnalysisEntity::class,
        ContractFindingEntity::class,
        AuditLogEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class LexiaDatabase : RoomDatabase() {
    abstract fun lexiaDao(): LexiaDao

    companion object {
        @Volatile
        private var INSTANCE: LexiaDatabase? = null

        fun getDatabase(context: Context): LexiaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LexiaDatabase::class.java,
                    "lexia_py_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
