package com.example.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestoreException

enum class OperationType {
    CREATE, READ, UPDATE, DELETE, LIST
}

fun handleFirestoreError(exception: Exception, operation: OperationType, path: String) {
    val firestoreException = exception as? FirebaseFirestoreException
    val code = firestoreException?.code ?: "UNKNOWN"
    Log.e(
        "FirestoreError",
        "Error during $operation on path [$path]. Code: $code, Message: ${exception.message}",
        exception
    )
}
