/*
 * Copyright 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.samples.apps.nowinandroid.core.model.data

import kotlin.math.ceil

/**
 * Average adult silent reading speed for non-fiction prose, in words per minute.
 */
private const val WORDS_PER_MINUTE = 238

/**
 * Estimated time, in whole minutes, needed to read [content]. Always at least one minute for any
 * non-blank text so that short resources are not labelled as taking zero minutes.
 */
fun readingTimeMinutes(content: String): Int {
    val words = content.split(' ', '\n', '\t', '\r').count { it.isNotBlank() }
    if (words == 0) return 0
    return maxOf(1, ceil(words.toDouble() / WORDS_PER_MINUTE).toInt())
}

/**
 * Estimated reading time of this news resource, in whole minutes.
 */
val NewsResource.readingTimeMinutes: Int
    get() = readingTimeMinutes(content)

/**
 * Estimated reading time of this news resource, in whole minutes.
 */
val UserNewsResource.readingTimeMinutes: Int
    get() = readingTimeMinutes(content)
