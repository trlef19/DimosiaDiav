package com.letr.dimosiadiav.utilities

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.core.text.HtmlCompat
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import java.io.File
import kotlin.time.Clock

/**Συνάρτηση που χειρίζεται την html μορφοποίηση*/
fun htmlFormatting(input: String): String{
    return HtmlCompat.fromHtml(input, HtmlCompat.FROM_HTML_MODE_LEGACY).toString()
}

fun deleteOldDiavoulefsiCache(cacheDir: File) {
    if (!cacheDir.exists()) {
        cacheDir.mkdirs()
        return
    }

    val markerFile = File(cacheDir, ".last_cache_date")
    val today = Clock.System.now().toLocalDateTime(TimeZoneContext.System.currentTimeZone()).date.toString()
    val lastDate = if (markerFile.exists()) markerFile.readText().trim() else null

    if (lastDate != today) {
        cacheDir.listFiles()?.forEach { child ->
            if (child.name != markerFile.name) {
                child.deleteRecursively()
            }
        }
        markerFile.writeText(today)
    }
}

/**Συνάρτηση για μετατροπή ημερομηνίας σε πιο αναγνώσιμη μορφή
 * @param dateISO η αρχική ημερομηνία
 * @return η τροποποιημένη ημερομηνία σε **String** */
fun dateFormating(dateISO: LocalDateTime?): String{
    val customFormat = LocalDateTime.Format {
        day()
        char('/')
        monthNumber()
        char('/')
        yearTwoDigits(2000)
        char(' ')
        hour()
        char(':')
        minute()
    }
    return dateISO?.format(customFormat) ?: "Άγνωστη"
}

@Composable
fun StatusBarProtection(
    color: Color = colorScheme.surfaceContainer,
) {
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(
                with(LocalDensity.current) {
                    (WindowInsets.statusBars.getTop(this) * 1.2f).toDp()
                }
            )
            .background(
                brush = remember(color) {
                    Brush.verticalGradient(
                        colors = listOf(
                            color.copy(alpha = 1f),
                            color.copy(alpha = 0.8f),
                            Color.Transparent
                        )
                    )
                }
            )
    )
}