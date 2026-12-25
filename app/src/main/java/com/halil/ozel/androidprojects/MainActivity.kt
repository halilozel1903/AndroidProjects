package com.halil.ozel.androidprojects

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.LayoutRes
import androidx.annotation.StringRes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidView

/** The layouts of this project. Each one is an XML file in res/layout. */
private enum class Example(@param:StringRes val title: Int, @param:LayoutRes val layout: Int) {
    Linear(R.string.linear_layout, R.layout.linear_layout),
    Relative(R.string.relative_layout, R.layout.relative_layout),
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                LayoutsScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LayoutsScreen() {
    var selected by rememberSaveable { mutableStateOf(Example.Linear) }

    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { padding ->
        Column(Modifier.padding(padding).fillMaxSize().imePadding()) {
            PrimaryTabRow(selectedTabIndex = selected.ordinal) {
                Example.entries.forEach { example ->
                    Tab(
                        selected = example == selected,
                        onClick = { selected = example },
                        text = { Text(stringResource(example.title)) },
                    )
                }
            }
            // A new key makes a new view, so each tab shows its own layout.
            key(selected) {
                AndroidView(
                    factory = { LayoutInflater.from(it).inflate(selected.layout, null) },
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}
