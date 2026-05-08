package com.example.cali.data


import com.google.firebase.firestore.FirebaseFirestore

object FirestoreRepository {

    private val db = FirebaseFirestore.getInstance()

    fun saveEnrollment(courseId: String) {

        val data = hashMapOf(
            "courseId" to courseId
        )

        db.collection("enrollments")
            .document(courseId)
            .set(data)
    }
}