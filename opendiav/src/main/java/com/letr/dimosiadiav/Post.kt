package com.letr.dimosiadiav

import android.content.Context
import android.content.Intent
import android.content.Intent.ACTION_SEND
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.letr.dimosiadiav.data.remote.OpenGovServicePreview
import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import com.letr.dimosiadiav.ui.icons.share
import com.letr.dimosiadiav.ui.theme.MyTypography
import com.letr.dimosiadiav.utilities.htmlFormatting
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toInstant
import kotlinx.datetime.todayIn
import kotlin.time.Clock

private val statusMap = mapOf("open" to "Ανοιχτή", "pending" to "Κλειστή", "closed" to "Ολοκληρωμένη")
private val statusColorMap = mapOf(
    "open" to Color(7, 107, 60),
    "pending" to Color(201,201,73),
    "closed" to Color(190,144,92)
)
@OptIn(ExperimentalStdlibApi::class)
@Composable
fun Post(post: DiavoulefsiPost, onClick: () -> Unit, modifier: Modifier = Modifier){
    val context = LocalContext.current
    ElevatedCard(modifier.clickable(onClick = {onClick()}),
        colors = CardDefaults.elevatedCardColors()){
        Column(Modifier.padding(5.dp)) {
            //Λόγω χαρακτήρων όπως &#8211
            Text(htmlFormatting(post.title), fontSize = 17.sp, style= MyTypography.titleMediumEmphasized, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = statusMap.getOrElseIfNull(post.status[0]){"Άγνωστο"},
                    color = statusColorMap.getOrElseIfNull(post.status[0]){Color.Unspecified},
                    style = MyTypography.titleMediumEmphasized
                )
                if(post.status[0]=="open") Text(timeRemaining(post.acf_fields.expiry_date), style= MyTypography.labelMediumEmphasized)
            }
            Spacer(Modifier.height(15.dp))
            Text(post.site_name, fontSize = 12.sp)
            Spacer(Modifier.height(1.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Spacer(Modifier.height(1.dp))
                FilledTonalIconButton(onClick = {
                    context.shareDiavoulefsi(post.title, post.permalink)
                }) {
                    Icon(share, contentDescription = "Κοινοποίηση")
                }
            }
        }
    }
}

@Preview
@Composable
fun PostPrev(){
    val previewPost = OpenGovServicePreview.getPreviewDiavouleuseis()[0]
    Post(previewPost, {})
}

private fun Context.shareDiavoulefsi(title: String, url: String) {
    val cleanTitle = htmlFormatting(title)
    val sendIntent = Intent().apply {
        action = ACTION_SEND
        putExtra(Intent.EXTRA_SUBJECT, cleanTitle)
        putExtra(Intent.EXTRA_TEXT, "$cleanTitle\n$url")
        type = "text/plain"
    }
    val shareIntent = Intent.createChooser(sendIntent, cleanTitle)
    startActivity(shareIntent)
}

/**Συνάρτηση για μετατροπή ημερομηνίας σε πιο αναγνώσιμη μορφή
 * @param dateISO η αρχική ημερομηνία
 * @return η τροποποιημένη ημερομηνία σε **String** */
private fun dateFormating(dateISO: LocalDateTime): String{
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
    return dateISO.format(customFormat)
}

private fun timeRemaining(expiryDate: LocalDateTime): String {
    val timeZone = TimeZone.currentSystemDefault()
    val today = Clock.System.todayIn(timeZone)
    val now = Clock.System.now()
    val daysRemaining = today.daysUntil(expiryDate.date)
    val timeLeft = expiryDate.toInstant(timeZone) - now
    val hoursRemaining = timeLeft.inWholeHours.toInt()
    val minutesRemaining = timeLeft.inWholeMinutes.toInt()

    return if(daysRemaining > 0) "$daysRemaining ημέρες ακόμη"
    else if(hoursRemaining >0) "$hoursRemaining ώρες ακόμη"
    else if(minutesRemaining>0) "$minutesRemaining λεπτά ακόμη"
    else "Από στιγμή σε στιγμή"
}