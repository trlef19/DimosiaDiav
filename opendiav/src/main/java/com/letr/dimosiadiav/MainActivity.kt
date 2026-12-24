package com.letr.dimosiadiav

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicatorDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CollectionInfo
import androidx.compose.ui.semantics.CollectionItemInfo
import androidx.compose.ui.semantics.collectionInfo
import androidx.compose.ui.semantics.collectionItemInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import com.letr.dimosiadiav.data.remote.NetworkError
import com.letr.dimosiadiav.data.remote.NetworkIssues
import com.letr.dimosiadiav.data.remote.OpenGovService
import com.letr.dimosiadiav.data.remote.OpenGovServicePreview
import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import com.letr.dimosiadiav.data.remote.onError
import com.letr.dimosiadiav.data.remote.onSuccess
import com.letr.dimosiadiav.ui.icons.bookmark
import com.letr.dimosiadiav.ui.icons.home
import com.letr.dimosiadiav.ui.icons.info
import com.letr.dimosiadiav.ui.theme.DimosiaDiavTheme
import com.letr.dimosiadiav.ui.theme.MyTypography
import com.letr.dimosiadiav.utilities.StatusBarProtection
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {
    private val govApi by inject<OpenGovService>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DimosiaDiavTheme {
                DimosiaDiavApp(govApi)
                StatusBarProtection(colorScheme.primaryContainer)
            }
        }
    }
}


@Composable
fun DimosiaDiavApp(diavoulefsiApi: OpenGovService) {
var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }
var diavoulefsis by remember {mutableStateOf<List<DiavoulefsiPost>>(emptyList())}
var isLoading by remember {mutableStateOf(true) }
var errorMessage by remember { mutableStateOf<NetworkError?>(null) }
val context = LocalContext.current
//val viewModel  = koinViewModel<MainViewModel>()
LaunchedEffect(Dispatchers.IO) {
    isLoading = true
    diavoulefsiApi.getDiavouleuseis()
        .onSuccess {
        diavoulefsis = it
    }
        .onError { errorMessage = it }
    isLoading = false
}
NavigationSuiteScaffold(
    navigationSuiteItems = {
        AppDestinations.entries.forEach {
            item(
                icon = {
                    Icon(
                        it.icon,
                        contentDescription = it.label
                    )
                },
                label = { Text(it.label) },
                selected = it == currentDestination,
                onClick = { currentDestination = it }
            )
        }
    }
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(modifier = Modifier
        .fillMaxSize()
        .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Ανοιχτή Διαβούλευση")},
                colors = TopAppBarDefaults.topAppBarColors(scrolledContainerColor = colorScheme.primaryContainer),
                scrollBehavior = scrollBehavior,
                actions = {
                    IconButton(onClick = {val intent = Intent(context, AboutActivity::class.java)
                    context.startActivity(intent)}){
                        Icon(info,"πληροφορίες εφαρμογής")
                    }
                }
            )
        }
    ) { innerPadding ->
        when (currentDestination){
            AppDestinations.HOME -> {
                if (errorMessage == null)
                    DiavoulefsiList(innerPadding, diavoulefsis, isLoading)
                else
                    NetworkIssues(innerPadding, errorMessage!!)//not null assertions
            }
            AppDestinations.FAVORITES -> {
                Bookmarks(innerPadding)
            }
        }
    }
    }
}


@Preview(wallpaper = Wallpapers.RED_DOMINATED_EXAMPLE)
//@PreviewScreenSizes
@Composable
fun DimosiaDiavAppPreview() {
    val fakeApi = OpenGovServicePreview
    DimosiaDiavTheme {
        DimosiaDiavApp(fakeApi)
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Αρχική", home),
    FAVORITES("Σελιδοδείκτες", bookmark),
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun DiavoulefsiList(innerPadding: PaddingValues, posts: List<DiavoulefsiPost>, isLoading: Boolean){
    val context = LocalContext.current
    if(!isLoading){
        LazyColumn(Modifier
            .padding(innerPadding)
            .padding(horizontal = 10.dp)
            .padding(top = 2.dp)
            .semantics {
                collectionInfo = CollectionInfo(rowCount = 1, columnCount = posts.count())
            },
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            itemsIndexed(posts, key = { _, post -> post.id }) { index, post ->
                Post(post,
                    {
                        val intent = Intent(context, DiavoulefsiActivity::class.java).apply {
                            putIntegerArrayListExtra("postInfo", arrayListOf(post.id, post.site_id))
                        }
                        context.startActivity(intent)
                    },
                    Modifier.semantics{collectionItemInfo = CollectionItemInfo (0,0,index,0)}
                )
            }
        }
    }
    else {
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
            Text(stringResource(R.string.diavoulefsi_loading), style = MyTypography.bodyMediumEmphasized)
        }
    }
}