package com.example.moldriskapp.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EvaluationDao {
    @Insert
    suspend fun insert(evaluation: EvaluationEntity): Long

    @Query("SELECT * FROM evaluations ORDER BY fecha DESC")
    fun getAllEvaluations(): Flow<List<EvaluationEntity>>

    @Query("SELECT * FROM evaluations WHERE id = :id")
    suspend fun getEvaluationById(id: Long): EvaluationEntity?

    @Delete
    suspend fun delete(evaluation: EvaluationEntity)

    @Query("DELETE FROM evaluations")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM evaluations")
    fun getEvaluationCount(): Flow<Int>

    @Query("SELECT AVG(totalScore) FROM evaluations")
    fun getAverageScore(): Flow<Double?>
}