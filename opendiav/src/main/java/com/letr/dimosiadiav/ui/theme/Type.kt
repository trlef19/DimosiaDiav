package com.letr.dimosiadiav.ui.theme


import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.letr.dimosiadiav.R
import com.letr.dimosiadiav.ui.theme.AppFonts.ReadableUIGoogleSansFlex
import com.letr.dimosiadiav.ui.theme.AppFonts.standardGoogleFlex

val TYPOGRAPHY = Typography()
val MyTypography = Typography(
    displayLarge = TYPOGRAPHY.displayLarge.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    displayMedium = TYPOGRAPHY.displayMedium.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    displaySmall = TYPOGRAPHY.displaySmall.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    headlineLarge = TYPOGRAPHY.headlineLarge.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    headlineMedium = TYPOGRAPHY.headlineMedium.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    headlineSmall = TYPOGRAPHY.headlineSmall.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    titleLarge = TYPOGRAPHY.titleLarge.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    titleMedium = TYPOGRAPHY.titleMedium.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    titleMediumEmphasized = TYPOGRAPHY.titleMediumEmphasized.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    titleSmall = TYPOGRAPHY.titleSmall.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    bodyLarge = TYPOGRAPHY.bodyLarge.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    bodyLargeEmphasized = TYPOGRAPHY.bodyLargeEmphasized.copy(
        fontFamily = ReadableUIGoogleSansFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    bodyMedium = TYPOGRAPHY.bodyMedium.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    bodyMediumEmphasized = TYPOGRAPHY.bodyMediumEmphasized.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    bodySmall = TYPOGRAPHY.bodySmall.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    labelLarge = TYPOGRAPHY.labelLarge.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    labelMedium = TYPOGRAPHY.labelMedium.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    labelMediumEmphasized = TYPOGRAPHY.labelMediumEmphasized.copy(
        fontFamily = standardGoogleFlex,
        fontSize = 15.sp,
        fontFeatureSettings = "ss02, dlig"
    ),
    labelSmall = TYPOGRAPHY.labelSmall.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    labelSmallEmphasized = TYPOGRAPHY.labelSmallEmphasized.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02, dlig"
    ),
    displayLargeEmphasized = TYPOGRAPHY.displayLarge.copy(
        fontFamily = standardGoogleFlex,
        fontFeatureSettings = "ss02,dlig"
    )
)

object AppFonts {
    private fun googleSansFlex(weight: FontWeight, style: FontStyle = FontStyle.Normal) = Font(
        resId = R.font.google_sans_flex,
        weight = weight,
        style = style,
        variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
    )
    val standardGoogleFlex = FontFamily(
        googleSansFlex(FontWeight.Thin),
        googleSansFlex(FontWeight.ExtraLight),
        googleSansFlex(FontWeight.Light),
        googleSansFlex(FontWeight.Normal),
        googleSansFlex(FontWeight.Medium),
        googleSansFlex(FontWeight.SemiBold),
        googleSansFlex(FontWeight.Bold),
        googleSansFlex(FontWeight.ExtraBold),
        googleSansFlex(FontWeight.Black),
    )

    val robotoFlexTopBar = FontFamily(Font(R.font.roboto_flex))

    val QuirkyGoogleSansFlex = FontFamily(
        Font(
            resId = R.font.google_sans_flex,
            variationSettings = FontVariation.Settings(
                // Βασικοί άξονες που υποστηρίζονται εγγενώς από το Compose
                FontVariation.weight(900),     // Ακραίο πάχος (Super Black)
                FontVariation.width(30f),      // Πολύ συμπιεσμένο πλάτος (Condensed)
                FontVariation.slant(-12f),     // Αρνητική κλίση (Backslant) για περίεργο εφέ

                // Προσαρμοσμένοι άξονες (Custom Axes) μέσω του 4 γραμμάτων tag τους
                FontVariation.Setting("opsz", 10f), // Optical Size (Μικρό νούμερο συνήθως αλλάζει τις λεπτομέρειες των γραμμάτων)
                FontVariation.Setting("GRAD", 150f) // Grade (Αλλάζει το οπτικό βάρος χωρίς να αλλάζει το πλάτος)
            ),
            weight = FontWeight.Normal
        )
    )
    //Τεχνολογικό και Πλατύ
    val TechWideGoogleSansFlex = FontFamily(
        Font(
            resId = R.font.google_sans_flex,
            variationSettings = FontVariation.Settings(
                FontVariation.weight(700),     // Έντονο πάχος (Bold)
                FontVariation.width(130f),     // Αρκετά πλατύ (Extended/Wide)
                FontVariation.slant(0f),       // Ίσιο

                FontVariation.Setting("opsz", 24f),
                FontVariation.Setting("GRAD", 0f)
            ),
            weight = FontWeight.Bold
        )
    )
    //Γρήγορο και Δυναμικό
    val DynamicGoogleSansFlex = FontFamily(
        Font(
            resId = R.font.google_sans_flex,
            variationSettings = FontVariation.Settings(
                FontVariation.weight(800),     // Πολύ έντονο (Extra Bold)
                FontVariation.width(85f),      // Ελαφρώς συμπιεσμένο (Semi-Condensed)
                FontVariation.slant(10f),      // Θετική κλίση (προς τα εμπρός) για αίσθηση ταχύτητας

                FontVariation.Setting("opsz", 18f),
                FontVariation.Setting("GRAD", 50f)  // Ελαφρώς αυξημένο grade για επιπλέον έμφαση
            ),
            weight = FontWeight.ExtraBold,
            style = FontStyle.Italic // Δηλώνουμε και στο Compose το στυλ
        )
    )
    //Καθαρό για UI & Μικρά Κείμενα
    val ReadableUIGoogleSansFlex = FontFamily(
        Font(
            resId = R.font.google_sans_flex,
            variationSettings = FontVariation.Settings(
                FontVariation.weight(400),     // Κανονικό πάχος (Regular)
                FontVariation.width(100f),     // Κανονικό πλάτος
                FontVariation.slant(0f),       // Καθόλου κλίση

                FontVariation.Setting("opsz", 14f), // Μικρό optical size, βελτιστοποιεί τα γράμματα για μικρό μέγεθος
                // Το GRAD συχνά ρυθμίζεται στο 0 για Light Mode και στο -25 για Dark Mode
                // ώστε το κείμενο να μη "φωσφορίζει" υπερβολικά στο μαύρο φόντο.
                FontVariation.Setting("GRAD", 0f)
            ),
            weight = FontWeight.Normal
        )
    )

    //Ψηφιακά Νούμερα (Digital / LCD / 7-Segment style)
    val BigNumbersGoogleSansFlex = FontFamily(
        Font(
            resId = R.font.google_sans_flex,
            variationSettings = FontVariation.Settings(
                FontVariation.weight(800),     // Ultra Black πάχος για έντονες ψηφιακές γραμμές
                FontVariation.width(25f),      // Συμπιεσμένο πλάτος (Condensed) όπως στα ψηφιακά ρολόγια
                FontVariation.slant(0f), // Καθόλου κλίση
                FontVariation.opticalSizing(36.sp),// Πολύ μικρό για γεωμετρικές, τετραγωνισμένες γωνίες ψηφίων
                FontVariation.grade(150), // Μέγιστο grade για ομοιόμορφο βάρος
                FontVariation.Setting("ROND",90f)
            ),
            weight = FontWeight.Black
        )
    )
}