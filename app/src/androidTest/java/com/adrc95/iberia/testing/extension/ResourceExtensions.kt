package com.adrc95.iberia.testing.extension

import androidx.test.platform.app.InstrumentationRegistry

fun Int.string(vararg formatArgs: Any): String = InstrumentationRegistry
    .getInstrumentation()
    .targetContext
    .getString(this, *formatArgs)

fun String.readJsonAsset(): String = InstrumentationRegistry
    .getInstrumentation()
    .context
    .assets
    .open(this)
    .bufferedReader()
    .use { it.readText() }
