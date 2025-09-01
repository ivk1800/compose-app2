package ru.ivk1800

import io.ktor.http.Url
import kotlinx.browser.window

actual val locationManager: LocationManager = object : LocationManager {
    override val href: Url
        get() = Url(window.location.href)

    override fun replaceHistoryState(value: String) {
        window.history.replaceState(data = null, title = "", url = value)
    }
}
