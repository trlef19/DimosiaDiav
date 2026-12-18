package com.letr.dimosiadiav.data.remote

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.sp
import com.letr.dimosiadiav.ui.theme.AppFonts
import com.letr.dimosiadiav.ui.theme.MyTypography

/**
 * Καταγράφει τους πιθανούς τύπους δικτυακών σφαλμάτων που μπορούν να συμβούν κατά τις κλήσεις στο API.
 */
enum class NetworkError(val code: Int) : Error {
    REQUEST_TIMEOUT(408),
    NOT_FOUND(404),
    NO_INTERNET(101),
    INTERNAL_SERVER_ERROR(500),
    //BAD_GATEWAY(502),
    SERVICE_UNAVAILABLE(503),
    GATEWAY_TIMEOUT(504),
    SERIALIZATION(123),
    UNKNOWN(7);
}

/**
 * Μετατρέπει το δικτυακό σφάλμα [NetworkError] σε φιλικό προς το χρήστη μήνυμα στα Ελληνικά για το UI.
 */
fun NetworkError.toMessage(): String {
    return when (this) {
        NetworkError.REQUEST_TIMEOUT -> "Η αίτηση έληξε λόγω καθυστέρησης. Δοκιμάστε ξανά."
        NetworkError.NOT_FOUND -> "Η ζητούμενη πληροφορία δεν βρέθηκε."
        NetworkError.NO_INTERNET -> "Δεν υπάρχει σύνδεση στο διαδίκτυο. Ελέγξτε τη σύνδεσή σας."
        NetworkError.INTERNAL_SERVER_ERROR -> "Ο διακομιστής αντιμετωπίζει πρόβλημα. Δοκιμάστε αργότερα."
        NetworkError.SERIALIZATION -> "Σφάλμα κατά την επεξεργασία των δεδομένων."
        NetworkError.UNKNOWN -> "Παρουσιάστηκε άγνωστο σφάλμα. Δοκιμάστε ξανά."
        //NetworkError.BAD_GATEWAY ->
        NetworkError.SERVICE_UNAVAILABLE -> "Ο διακομιστής είναι προσωρινά μη διαθέσιμος. Πιθανώς λόγω υπερφόρτωσης ή συντήρησης"
        NetworkError.GATEWAY_TIMEOUT -> "Ο διακομιστής δεν απάντησε εγκαίρως στον διακομιστή-μεσολαβητή"
    }
}

@Preview(wallpaper = Wallpapers.GREEN_DOMINATED_EXAMPLE)
@Composable//εμφάνιση με μεγάλα νούμερα & google sans flex
fun NetworkIssues(outerPadding: PaddingValues = PaddingValues.Zero, error: NetworkError = NetworkError.NO_INTERNET){
    Column(
        Modifier.padding(outerPadding).fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(error.code.toString().padStart(3,'0'),
            autoSize = TextAutoSize.StepBased(30.sp,300.sp,2.sp),
            fontFamily = AppFonts.BigNumbersGoogleSansFlex,
            style = TextStyle(
                colorScheme.primary,
            )
        )
        Text(error.toMessage(), fontSize = 25.sp, style = MyTypography.bodyMediumEmphasized)
    }
}