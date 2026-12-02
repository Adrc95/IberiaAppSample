package com.adrc95.iberia.presentation.common

import app.cash.turbine.ReceiveTurbine

suspend fun <T> ReceiveTurbine<T>.awaitUntil(predicate: (T) -> Boolean): T {
    var item = awaitItem()

    while (!predicate(item)) {
        item = awaitItem()
    }

    return item
}
