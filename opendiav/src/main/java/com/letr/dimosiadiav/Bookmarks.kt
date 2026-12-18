package com.letr.dimosiadiav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.letr.dimosiadiav.ui.theme.AppFonts

@Composable
@Preview
fun Bookmarks(padding: PaddingValues = PaddingValues(5.dp)){
    Column(Modifier.padding(padding).fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
    Text("Έρχεται σύντομα",
        fontFamily = AppFonts.standardGoogleFlex,
        fontSize = 20.sp )
    }
}