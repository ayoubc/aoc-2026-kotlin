package visualizers

import javafx.application.Application
import javafx.scene.Scene
import javafx.scene.layout.BorderPane
import javafx.scene.web.WebView
import javafx.stage.Stage
import java.nio.file.Path
import kotlin.io.path.exists

class HtmlVisualizerApp : Application() {

    override fun start(stage: Stage) {
        val htmlPath = resolveHtmlPath(Path.of("src", "visualizers", "day_6.html"))
        val webView = WebView().apply {
            engine.isJavaScriptEnabled = true
            engine.load(htmlPath.toUri().toString())
        }

        val root = BorderPane().apply {
            center = webView
        }

        stage.title = "AoC 2026 Day 6 — Desktop HTML Visualizer"
        stage.scene = Scene(root, 1280.0, 840.0)
        stage.show()
    }

    private fun resolveHtmlPath(path: Path): Path {
        require(path.exists()) {
            "HTML file not found at ${path.toAbsolutePath()} (working dir: ${Path.of("").toAbsolutePath()})"
        }
        return path
    }
}

fun main(args: Array<String>) {
    Application.launch(HtmlVisualizerApp::class.java, *args)
}