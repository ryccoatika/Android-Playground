package com.ryccoatika.playground.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp

@Composable
fun MainRoute() {
    MainScreen()
}

@Composable
private fun MainScreen(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
    ) { paddingValues ->
        Column(
            modifier =
                Modifier
                    .padding(paddingValues = paddingValues)
                    .padding(16.dp),
        ) {
            Text(text = "Main Screen")
        }
    }
}

@PreviewScreenSizes
@Composable
private fun MainScreenPreview() {
    MainScreen()
}
