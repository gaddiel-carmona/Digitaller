import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ui.TallerApp
import viewModel.TallerViewModel

fun main() = application {
    val viewModel = TallerViewModel()
    Window(
        onCloseRequest = ::exitApplication,
        title = "DigiTaller"
    ) {
        TallerApp(viewModel)
    }
}