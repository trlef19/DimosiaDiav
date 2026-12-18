package com.letr.dimosiadiav.data.remote

/**
 * Sealed interface που αναπαριστά το αποτέλεσμα μιας λειτουργίας.
 *
 * @param D Ο τύπος των δεδομένων σε περίπτωση επιτυχίας ([Success]).
 * @param E Ο τύπος του σφάλματος σε περίπτωση αποτυχίας ([Error]).
 */
sealed interface Result<out D, out E: Error> {
    /** Επιτυχής εκτέλεση που περιέχει τα δεδομένα [data] */
    data class Success<out D>(val data: D): Result<D, Nothing>

    /** Αποτυχημένη εκτέλεση που περιέχει το σφάλμα [error] */
    data class Error<out E: com.letr.dimosiadiav.data.remote.Error>(val error: E): Result<Nothing, E>
}

/**
 * Μετασχηματίζει τα δεδομένα τύπου [T] σε τύπο [R] εάν το αποτέλεσμα είναι [Result.Success].
 * Εάν το αποτέλεσμα είναι [Result.Error], επιστρέφει το ίδιο σφάλμα.
 */
inline fun <T, E: Error, R> Result<T, E>.map(map: (T) -> R): Result<R, E> {
    return when(this) {
        is Result.Error -> Result.Error(error)
        is Result.Success -> Result.Success(map(data))
    }
}

/**
 * Μετατρέπει ένα [Result] με δεδομένα σε [EmptyResult] (με τύπο δεδομένων [Unit]),
 * διατηρώντας το πιθανό σφάλμα.
 */
fun <T, E: Error> Result<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map {  }
}

/**
 * Εκτελεί την ενέργεια [action] εάν το αποτέλεσμα είναι επιτυχές ([Result.Success]).
 * Επιστρέφει το αρχικό [Result] για chaining.
 */
inline fun <T, E: Error> Result<T, E>.onSuccess(action: (T) -> Unit): Result<T, E> {
    return when(this) {
        is Result.Error -> this
        is Result.Success -> {
            action(data)
            this
        }
    }
}

/**
 * Εκτελεί την ενέργεια [action] εάν το αποτέλεσμα είναι σφάλμα ([Result.Error]).
 * Επιστρέφει το αρχικό [Result] για chaining.
 */
inline fun <T, E: Error> Result<T, E>.onError(action: (E) -> Unit): Result<T, E> {
    return when(this) {
        is Result.Error -> {
            action(error)
            this
        }
        is Result.Success -> this
    }
}

/**
 * Τύπος αποτελέσματος όταν δεν επιστρέφονται δεδομένα (Unit), παρά μόνο η πληροφορία επιτυχίας/σφάλματος.
 */
typealias EmptyResult<E> = Result<Unit, E>