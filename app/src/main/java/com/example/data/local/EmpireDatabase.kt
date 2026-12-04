package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ProductEntity::class,
        ProductIdeaEntity::class,
        ListingEntity::class,
        OrderEntity::class,
        SaleEntity::class,
        ExpenseEntity::class,
        KeywordEntity::class,
        CompetitorEntity::class,
        AgentEntity::class,
        AgentTaskEntity::class,
        ApprovalEntity::class,
        ReportEntity::class,
        SettingEntity::class,
        CustomerMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EmpireDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun productIdeaDao(): ProductIdeaDao
    abstract fun listingDao(): ListingDao
    abstract fun orderDao(): OrderDao
    abstract fun saleDao(): SaleDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun keywordDao(): KeywordDao
    abstract fun competitorDao(): CompetitorDao
    abstract fun agentDao(): AgentDao
    abstract fun agentTaskDao(): AgentTaskDao
    abstract fun approvalDao(): ApprovalDao
    abstract fun reportDao(): ReportDao
    abstract fun settingDao(): SettingDao
    abstract fun customerMessageDao(): CustomerMessageDao

    companion object {
        @Volatile
        private var INSTANCE: EmpireDatabase? = null

        fun getInstance(context: Context): EmpireDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EmpireDatabase::class.java,
                    "etsy_empire_ai.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
