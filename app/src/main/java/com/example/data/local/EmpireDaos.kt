package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<ProductEntity>>

    @Query("SELECT COUNT(*) FROM products")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM products")
    suspend fun clearAll()
}

@Dao
interface ProductIdeaDao {
    @Query("SELECT * FROM product_ideas ORDER BY demandScore DESC, createdAt DESC")
    fun observeAll(): Flow<List<ProductIdeaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(idea: ProductIdeaEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(ideas: List<ProductIdeaEntity>)

    @Query("UPDATE product_ideas SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: Long, status: String)

    @Query("DELETE FROM product_ideas")
    suspend fun clearAll()
}

@Dao
interface ListingDao {
    @Query("SELECT * FROM listings ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<ListingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(listing: ListingEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(listings: List<ListingEntity>)

    @Query("UPDATE listings SET state = :state, updatedAt = :updatedAt WHERE id = :id")
    suspend fun updateState(id: Long, state: String, updatedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM listings")
    suspend fun clearAll()
}

@Dao
interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY orderedAt DESC")
    fun observeAll(): Flow<List<OrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(orders: List<OrderEntity>)

    @Query("UPDATE orders SET fulfillmentStatus = :status WHERE id = :id")
    suspend fun updateFulfillmentStatus(id: Long, status: String)

    @Query("DELETE FROM orders")
    suspend fun clearAll()
}

@Dao
interface SaleDao {
    @Query("SELECT * FROM sales ORDER BY dayIndex ASC")
    fun observeAll(): Flow<List<SaleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sales: List<SaleEntity>)

    @Query("DELETE FROM sales")
    suspend fun clearAll()
}

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY recordedAt DESC")
    fun observeAll(): Flow<List<ExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: ExpenseEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(expenses: List<ExpenseEntity>)

    @Query("DELETE FROM expenses")
    suspend fun clearAll()
}

@Dao
interface KeywordDao {
    @Query("SELECT * FROM keywords ORDER BY opportunityScore DESC")
    fun observeAll(): Flow<List<KeywordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(keyword: KeywordEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(keywords: List<KeywordEntity>)

    @Query("DELETE FROM keywords")
    suspend fun clearAll()
}

@Dao
interface CompetitorDao {
    @Query("SELECT * FROM competitors ORDER BY estimatedMonthlySales DESC")
    fun observeAll(): Flow<List<CompetitorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(competitor: CompetitorEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(competitors: List<CompetitorEntity>)

    @Query("DELETE FROM competitors")
    suspend fun clearAll()
}

@Dao
interface AgentDao {
    @Query("SELECT * FROM agents ORDER BY agentId ASC")
    fun observeAll(): Flow<List<AgentEntity>>

    @Query("SELECT COUNT(*) FROM agents")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(agents: List<AgentEntity>)

    @Update
    suspend fun update(agent: AgentEntity)

    @Query("UPDATE agents SET taskStatus = :status, lastActivitySummary = :summary, lastRunAt = :runAt WHERE agentId = :agentId")
    suspend fun updateExecutionState(agentId: String, status: String, summary: String, runAt: Long)

    @Query("DELETE FROM agents")
    suspend fun clearAll()
}

@Dao
interface AgentTaskDao {
    @Query("SELECT * FROM agent_tasks ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<AgentTaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: AgentTaskEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tasks: List<AgentTaskEntity>)

    @Query("DELETE FROM agent_tasks")
    suspend fun clearAll()
}

@Dao
interface ApprovalDao {
    @Query("SELECT * FROM approvals ORDER BY CASE WHEN status = 'PENDING' THEN 0 ELSE 1 END, createdAt DESC")
    fun observeAll(): Flow<List<ApprovalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(approval: ApprovalEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(approvals: List<ApprovalEntity>)

    @Query("UPDATE approvals SET status = :status, reviewerNote = :note, resolvedAt = :resolvedAt WHERE id = :id")
    suspend fun resolve(id: Long, status: String, note: String?, resolvedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM approvals")
    suspend fun clearAll()
}

@Dao
interface ReportDao {
    @Query("SELECT * FROM reports ORDER BY generatedAt DESC")
    fun observeAll(): Flow<List<ReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(report: ReportEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(reports: List<ReportEntity>)

    @Query("DELETE FROM reports")
    suspend fun clearAll()
}

@Dao
interface SettingDao {
    @Query("SELECT * FROM settings ORDER BY category ASC, settingKey ASC")
    fun observeAll(): Flow<List<SettingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(setting: SettingEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(settings: List<SettingEntity>)

    @Query("DELETE FROM settings")
    suspend fun clearAll()
}

@Dao
interface CustomerMessageDao {
    @Query("SELECT * FROM customer_messages ORDER BY receivedAt DESC")
    fun observeAll(): Flow<List<CustomerMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(messages: List<CustomerMessageEntity>)

    @Query("UPDATE customer_messages SET draftReply = :draft, status = :status WHERE id = :id")
    suspend fun saveDraft(id: Long, draft: String, status: String)

    @Query("DELETE FROM customer_messages")
    suspend fun clearAll()
}
