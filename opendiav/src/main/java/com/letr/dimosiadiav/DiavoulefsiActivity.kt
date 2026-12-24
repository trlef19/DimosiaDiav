package com.letr.dimosiadiav

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.LoadingIndicatorDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.letr.dimosiadiav.data.remote.OpenGovService
import com.letr.dimosiadiav.data.remote.OpenGovServicePreview
import com.letr.dimosiadiav.data.remote.dto.Article
import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import com.letr.dimosiadiav.data.remote.dto.Parts
import com.letr.dimosiadiav.ui.icons.expand_circle_down
import com.letr.dimosiadiav.ui.icons.expand_circle_up
import com.letr.dimosiadiav.ui.icons.open_in_browser
import com.letr.dimosiadiav.ui.theme.DimosiaDiavTheme
import com.letr.dimosiadiav.ui.theme.MyTypography
import com.letr.dimosiadiav.utilities.dateFormating
import com.letr.dimosiadiav.utilities.htmlFormatting
import org.koin.android.ext.android.inject

private data class FlatArticle(
    val partTitle: String,
    val chapterTitle: String,
    val article: Article
)
class DiavoulefsiActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val govApi by inject<OpenGovService>()
        setContent{ DimosiaDiavTheme {
            DiavoulefsiDetails(govApi)
            //StatusBarProtection()
        } }
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DiavoulefsiDetails(api: OpenGovService) {
    var post by remember { mutableStateOf<DiavoulefsiPost?>(null) }
    val context = LocalContext.current
    var isLoading by remember { mutableStateOf(true) }
    val uriHandler = LocalUriHandler.current
    val postUri = post?.permalink
    val postInfo = (context as? Activity)?.intent?.getIntegerArrayListExtra("postInfo")
    LaunchedEffect(Unit) {
        if (postInfo != null) post = api.getDiavoulefsiDetails(postInfo[0], postInfo[1])
        else if(api is OpenGovServicePreview) post = api.getDiavoulefsiDetails(1646,33)
        isLoading = false
    }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Scaffold(
        Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Λεπτομέρειες", maxLines = 1) },
                colors = TopAppBarDefaults.topAppBarColors(scrolledContainerColor = colorScheme.secondaryContainer),
                scrollBehavior = scrollBehavior,
                actions = {
                    IconButton(onClick = {
                        if (postUri != null) {
                            uriHandler.openUri(postUri)
                        }
                    }){Icon(open_in_browser,"άνοιγμα σε περιηγητή")}
                }
            )
        }
    ) { innerPadding ->
        if(!isLoading){
            val allArticles = remember(post) { flatArticles(post?.acf_fields?.parts)}
            val postTitle = remember(post?.title) { htmlFormatting(post?.title ?: "Κανένας τίτλος") }
            val postContent = remember(post?.acf_fields?.invitational_participation_text?.content) { htmlFormatting(
                post?.acf_fields?.invitational_participation_text?.content ?: "Κανένα περιεχόμενο") }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                    contentPadding = PaddingValues(16.dp)
            ) {
                item(key = "header") {
                    Text(
                        text = postTitle,
                        style = MyTypography.titleMediumEmphasized,
                        fontSize = 20.sp,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    post?.site_name?.let {
                        Text(
                            modifier = Modifier
                                .width(200.dp)
                                .basicMarquee(Int.MAX_VALUE),
                            text = it,
                            fontSize = 12.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(32.dp))
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween){
                        Text("Έναρξη:\n${dateFormating(post?.acf_fields?.publish_date)}")
                        Text("Λήξη:\n${dateFormating(post?.acf_fields?.expiry_date)}")
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Card(
                        modifier = Modifier
                            .heightIn(max = 450.dp)
                            .verticalScroll(rememberScrollState()),
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(colorScheme.primaryContainer)
                    ) {
                        Text(
                            modifier = Modifier.padding(10.dp),
                            text = postContent,
                            style = MyTypography.bodyLargeEmphasized
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("Πλοήγηση στη Διαβούλευση", fontSize = 15.sp)
                    Spacer(Modifier.height(12.dp))
                }
                itemsIndexed(allArticles, key ={_, item -> item.article.unique_id}){ index, item ->
                    Article(item,index, allArticles.size,post?.permalink)
                }

            }
        }
        else{
            Column(Modifier
                .padding(innerPadding)
                .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                ContainedLoadingIndicator(
                    Modifier.size(92.dp),
                    LoadingIndicatorDefaults.containedContainerColor,
                    LoadingIndicatorDefaults.containedIndicatorColor,
                    LoadingIndicatorDefaults.containerShape,
                    LoadingIndicatorDefaults.IndeterminateIndicatorPolygons
                )
                Spacer(Modifier.height(2.dp))
                Text("Φόρτωση διαβούλευσης...", style = MyTypography.bodyMediumEmphasized)
            }
        }
    }
}

private fun flatArticles(parts: List<Parts>?): List<FlatArticle>{
    if(parts==null)
        return emptyList()
    return parts.flatMap { part ->
        part.chapters.orEmpty().flatMap { chapter ->
            val partTitle = htmlFormatting(part.part_title)
            chapter.articles.orEmpty().map { article ->
                val chapterTitle = htmlFormatting(chapter.chapter_title)
                FlatArticle(partTitle, chapterTitle,article)
            }
        }
    }
}
//https://opengov.gr/wp-json/opengov/v1/post/1646?site_id=33

/**
 * Συνάρτηση που σχεδιάζει ένα άρθρο
 * @param article το συγκεκριμένο άρθρο
 * @param index ο δείκτης του άρθρου
 * @param count το πλήθος των άρθρων
 * @param permalink ο σύνδεσμος της ανάρτησης*/
@Composable
@Preview
private fun Article(
    article: FlatArticle = FlatArticle("Ένα μέρος","ένα κεφάλαιο", article1),
    index: Int = 0, count: Int =1, permalink: String? = "example.com"){
    val haptic = LocalHapticFeedback.current
    var isExpanded by rememberSaveable { mutableStateOf(false) }
    SegmentedListItem(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 4.dp)
            .animateContentSize()
            .clickable {
                isExpanded = !isExpanded
                haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
            },
        trailingContent = {
            Icon(
                if (!isExpanded) expand_circle_down else expand_circle_up,
                contentDescription = if (!isExpanded) "Ανάπτυξη άρθρου" else "Σύμπτυξη άρθρου"
            )
        },
        shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
        colors = ListItemDefaults.colors(containerColor = colorScheme.primaryContainer),
        overlineContent = { Text("${article.partTitle}\n\n${article.chapterTitle}\n") }
    ) {
        if (!isExpanded) Text(
            article.article.title,
            Modifier.fillMaxWidth(),
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        else {
            Column {
                val parsedContent = remember(article.article.unique_id) { htmlFormatting(article.article.content) }
                Text(parsedContent, Modifier.fillMaxWidth(), fontSize = 15.sp)
                Spacer(Modifier.height(15.dp))
                val uriHandler = LocalUriHandler.current
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    FilledTonalButton(
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.ContextClick)
                            uriHandler.openUri("${permalink}/?article_page=${index + 1}")
                        },
                        modifier = Modifier.heightIn(ButtonDefaults.MediumContainerHeight),
                        colors = ButtonDefaults.buttonColors(containerColor = colorScheme.primary),
                        contentPadding = ButtonDefaults.MediumContentPadding,
                        shapes = ButtonDefaults.shapes()
                    ) {
                        Text("Σχόλια",
                            style = ButtonDefaults.textStyleFor(ButtonDefaults.MediumContainerHeight)
                        )
                    }
                }
            }
        }
    }
}

/*
@Composable
@Preview
private fun Comments(){}
*/

@Preview(wallpaper = Wallpapers.GREEN_DOMINATED_EXAMPLE)
@Composable
fun DiavoulefsiDetailsPrev(){
    DimosiaDiavTheme { DiavoulefsiDetails(OpenGovServicePreview) }
}
