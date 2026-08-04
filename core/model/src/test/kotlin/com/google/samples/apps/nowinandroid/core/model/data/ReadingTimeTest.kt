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

import kotlinx.datetime.Instant
import kotlin.test.Test
import kotlin.test.assertEquals

class ReadingTimeTest {

    @Test
    fun blankContentTakesNoTimeToRead() {
        assertEquals(0, readingTimeMinutes(""))
        assertEquals(0, readingTimeMinutes("   \n\t "))
    }

    @Test
    fun shortContentIsRoundedUpToASingleMinute() {
        assertEquals(1, readingTimeMinutes("A very short update."))
    }

    @Test
    fun partialMinutesAreRoundedUp() {
        assertEquals(2, readingTimeMinutes(words(239)))
        assertEquals(3, readingTimeMinutes(words(477)))
    }

    @Test
    fun wholeMinutesAreNotRoundedUp() {
        assertEquals(1, readingTimeMinutes(words(238)))
        assertEquals(2, readingTimeMinutes(words(476)))
    }

    @Test
    fun repeatedWhitespaceIsNotCountedAsWords() {
        assertEquals(
            readingTimeMinutes(words(500)),
            readingTimeMinutes(words(500).replace(" ", "  \n ")),
        )
    }

    @Test
    fun newsResourceReadingTimeIsDerivedFromContent() {
        assertEquals(2, newsResource(content = words(300)).readingTimeMinutes)
    }

    @Test
    fun userNewsResourceReadingTimeMatchesUnderlyingNewsResource() {
        val newsResource = newsResource(content = words(300))
        val userNewsResource = UserNewsResource(
            newsResource = newsResource,
            userData = UserData(
                bookmarkedNewsResources = emptySet(),
                viewedNewsResources = emptySet(),
                followedTopics = emptySet(),
                themeBrand = ThemeBrand.DEFAULT,
                darkThemeConfig = DarkThemeConfig.FOLLOW_SYSTEM,
                useDynamicColor = false,
                shouldHideOnboarding = false,
            ),
        )

        assertEquals(newsResource.readingTimeMinutes, userNewsResource.readingTimeMinutes)
    }

    private fun words(count: Int) = List(count) { "word" }.joinToString(" ")

    private fun newsResource(content: String) = NewsResource(
        id = "1",
        title = "Title",
        content = content,
        url = "https://example.com",
        headerImageUrl = null,
        publishDate = Instant.fromEpochMilliseconds(0),
        type = "Article 📚",
        topics = emptyList(),
    )
}
