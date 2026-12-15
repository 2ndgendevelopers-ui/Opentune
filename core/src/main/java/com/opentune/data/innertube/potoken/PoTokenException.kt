package com.opentune.data.innertube.potoken

open class PoTokenException(message: String) : Exception(message)

class RenderProcessGoneException(val didCrash: Boolean?, message: String) : PoTokenException(message)

// to be thrown if the WebView provided by the system is broken
class BadWebViewException(message: String) : Exception(message)

fun buildExceptionForJsError(error: String): Exception {
    return if (error.contains("SyntaxError"))
        BadWebViewException(error)
    else
        PoTokenException(error)
}
