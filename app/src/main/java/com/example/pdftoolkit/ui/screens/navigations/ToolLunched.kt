package com.example.pdftoolkit.ui.screens.navigations

import android.content.Context
import android.net.Uri
import android.util.Base64
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.content.FileProvider
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.pdftoolkit.ui.screens.preview.PreviewTool
import java.io.File

/**
 * Preview screen se kisi tool ko khol kar file seedha us tool mein bhejne ke helpers.
 *
 * Route format: "<tool_route>?uri=<base64url(uri)>"
 * Base64 (URL-safe) isliye taaki content:// URIs ke special characters (% : / ?) nav route ko kharab na karein.
 */

private const val ARG_URI = "uri"
private const val B64_FLAGS = Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING

/** Har tool route par optional "uri" argument. Bina uri ke tool pehle ki tarah picker se file leta hai. */
val toolUriArgs = listOf(
    navArgument(ARG_URI) {
        type = NavType.StringType
        nullable = true
        defaultValue = null
    }
)

/** File path ya uri-string ko tool ke liye Uri bana deta hai. */
fun toolUriFromPath(context: Context, pathOrUri: String): Uri {
    if (pathOrUri.contains("://")) return Uri.parse(pathOrUri)
    val file = File(pathOrUri)
    return try {
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    } catch (_: Exception) {
        Uri.fromFile(file)
    }
}

fun NavController.navigateToTool(tool: PreviewTool, uri: Uri) {
    val encoded = Base64.encodeToString(uri.toString().toByteArray(Charsets.UTF_8), B64_FLAGS)
    navigate("${tool.route}?$ARG_URI=$encoded") { launchSingleTop = true }
}

/** Route ke argument se file Uri nikalta hai (null agar tool normally khola gaya ho). */
fun NavBackStackEntry.toolUri(): Uri? {
    val raw = arguments?.getString(ARG_URI) ?: return null
    return runCatching { Uri.parse(String(Base64.decode(raw, B64_FLAGS), Charsets.UTF_8)) }.getOrNull()
}

/** Tool screen khulte hi (sirf ek baar) file load karwata hai. Rotation par dobara load nahi hota. */
@Composable
fun PreloadToolFile(entry: NavBackStackEntry, load: (Uri) -> Unit) {
    var done by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (!done) {
            done = true
            entry.toolUri()?.let(load)
        }
    }
}
