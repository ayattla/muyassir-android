package com.muyassir.app

import com.muyassir.app.tools.Cite
import org.junit.Assert.assertEquals
import org.junit.Test

class CiteTest {
    @Test fun apaBookArabic() = assertEquals("العتيبي، محمد. (2020). مهارات البحث. دار المعرفة.", Cite.make(0, 0, "العتيبي، محمد", "2020", "مهارات البحث", "دار المعرفة", ""))
    @Test fun apaWebsite() = assertEquals("Smith, J. (2024). Study tips. Edu Site. https://a.b", Cite.make(0, 1, "Smith, J.", "2024", "Study tips", "Edu Site", "https://a.b"))
    @Test fun mlaBook() = assertEquals("Doe, Jane. Writing. Penguin, 2019.", Cite.make(1, 0, "Doe, Jane", "2019", "Writing", "Penguin", ""))
    @Test fun mlaArticleArabic() = assertEquals("أحمد، فواز. \"التعلم الذاتي.\" مجلة التعليم، 2023.", Cite.make(1, 2, "أحمد، فواز", "2023", "التعلم الذاتي", "مجلة التعليم", ""))
    @Test fun missingYear() = assertEquals("مؤلف غير معروف. (د.ت). عنوان.", Cite.make(0, 0, "", "", "عنوان", "", ""))
}

class GroupsTest {
    private val n = com.muyassir.app.engine.TextTools.names("أحمد\n سارة \n\nأحمد\nخالد\nمنى\nفهد\nريم\nعلي")
    @Test fun cleansNames() = assertEquals(7, n.size)
    @Test fun dealsEvenly() {
        val g = com.muyassir.app.engine.TextTools.groups(n, 3, kotlin.random.Random(1))
        assertEquals(listOf(3, 2, 2), g.map { it.size }); assertEquals(n.toSet(), g.flatten().toSet())
    }
    @Test fun neverMoreGroupsThanNames() = assertEquals(7, com.muyassir.app.engine.TextTools.groups(n, 20).size)
}
