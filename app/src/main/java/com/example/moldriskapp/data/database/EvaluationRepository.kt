package com.example.moldriskapp.data.database

import kotlinx.coroutines.flow.Flow

class EvaluationRepository(private val dao: EvaluationDao) {

    val allEvaluations: Flow<List<EvaluationEntity>> = dao.getAllEvaluations()

    val evaluationCount: Flow<Int> = dao.getEvaluationCount()

    val averageScore: Flow<Double?> = dao.getAverageScore()

    suspend fun insert(evaluation: EvaluationEntity): Long {
        return dao.insert(evaluation)
    }

    suspend fun getEvaluationById(id: Long): EvaluationEntity? {
        return dao.getEvaluationById(id)
    }

    suspend fun delete(evaluation: EvaluationEntity) {
        dao.delete(evaluation)
    }

    suspend fun deleteAll() {
        dao.deleteAll()
    }
}