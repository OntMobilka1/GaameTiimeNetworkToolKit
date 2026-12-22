package com.example.network.data.common

import android.util.Log

/**
 * Объект для записи лога по шаблонам, инфо, дебаг, ошибка
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

fun NetKitLogE(msg: String) {
    Log.e("NetworkKit", msg)
}

fun NetKitLogI(msg: String) {
    Log.i("NetworkKit", msg)
}

fun NetKitLogD(msg: String) {
    Log.d("NetworkKit", msg)
}