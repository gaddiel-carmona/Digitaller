package org.digitaller.project

import androidx.compose.runtime.Composable
import org.digitaller.project.ui.TallerApp
import org.digitaller.project.viewmodel.TallerViewModel

@Composable
fun App() {
    val viewModel = TallerViewModel()
    TallerApp(viewModel)
}