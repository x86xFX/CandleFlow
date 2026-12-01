package com.candleflow.app.feature.activity.presentation.components

import java.text.DateFormat
import java.util.Date

internal fun Long.toReadableTradeDate(): String =
    DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT)
        .format(Date(this))
