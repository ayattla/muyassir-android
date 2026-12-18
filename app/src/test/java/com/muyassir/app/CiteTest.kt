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
