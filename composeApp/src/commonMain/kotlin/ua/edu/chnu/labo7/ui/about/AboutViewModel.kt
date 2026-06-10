package ua.edu.chnu.labo7.ui.about

import androidx.lifecycle.ViewModel
import ua.edu.chnu.labo7.Platform
import kotlin.math.max
import kotlin.math.min

/** A single title/value row shown on the About screen. */
data class AboutItem(
    val title: String,
    val value: String,
)

/**
 * ViewModel for the About (system info) screen.
 *
 * It owns the platform data source and is responsible for supplying the
 * rows that the UI renders, so the UI layer no longer builds this data itself.
 */
class AboutViewModel : ViewModel() {

    // Collect platform info once and log it via the logging library.
    private val platform = Platform().also { it.logSystemInfo() }

    /** Ready-to-render rows for the About screen. */
    val items: List<AboutItem> = buildItems()

    private fun buildItems(): List<AboutItem> {
        val result = mutableListOf(
            AboutItem("Operating System", "${platform.osName} ${platform.osVersion}"),
            AboutItem("Device", platform.deviceModel),
            AboutItem("CPU", platform.cpuType),
        )

        val max = max(platform.screen.width, platform.screen.height)
        val min = min(platform.screen.width, platform.screen.height)

        var displayInfo = "${max}×${min}"
        platform.screen.density?.let {
            displayInfo += " @${it}x"
        }
        result.add(AboutItem("Display", displayInfo))

        return result
    }
}
