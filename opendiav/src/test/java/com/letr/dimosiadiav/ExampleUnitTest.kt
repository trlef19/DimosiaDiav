package com.letr.dimosiadiav

import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import kotlinx.serialization.json.Json
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun testDiavoulefsiPostDeserializationWithPartsAsFalse() {
        val jsonInput = """
        {
            "id": 1646,
            "title": "Test Title",
            "permalink": "https://example.com",
            "date_gmt": "2026-10-18 14:00:06",
            "site_id": 33,
            "site_name": "Test Site",
            "status": ["open"],
            "completion_date": false,
            "acf_fields": {
                "publish_date": "2026-10-18 17:00:00",
                "expiry_date": "2026-12-01 22:00:00",
                "parts": false,
                "invitational_participation_text": false
            },
            "comments": false
        }
        """.trimIndent()

        val post = json.decodeFromString<DiavoulefsiPost>(jsonInput)
        assertEquals(1646, post.id)
        assertNull(post.acf_fields.parts)
        assertNull(post.acf_fields.invitational_participation_text)
        assertNull(post.comments)
        assertNull(post.completion_date)
    }

    @Test
    fun testDiavoulefsiPostDeserializationWithPartsAsArray() {
        val jsonInput = """
        {
            "id": 1646,
            "title": "Test Title",
            "permalink": "https://example.com",
            "date_gmt": "2026-10-18 14:00:06",
            "site_id": 33,
            "site_name": "Test Site",
            "status": ["open"],
            "completion_date": "2026-11-01 12:00:00",
            "acf_fields": {
                "publish_date": "2026-10-18 17:00:00",
                "expiry_date": "2026-12-01 22:00:00",
                "parts": [
                    {"part_title": "Part 1"},
                    {"part_title": "Part 2"}
                ],
                "invitational_participation_text": {
                    "title": "Inv Title",
                    "content": "Inv Content"
                }
            },
            "comments": {
                "total": 5
            }
        }
        """.trimIndent()

        val post = json.decodeFromString<DiavoulefsiPost>(jsonInput)
        assertEquals(1646, post.id)
        assertNotNull(post.acf_fields.parts)
        assertEquals(2, post.acf_fields.parts?.size)
        assertEquals("Part 1", post.acf_fields.parts?.get(0)?.part_title)
        assertNotNull(post.acf_fields.invitational_participation_text)
        assertEquals("Inv Title", post.acf_fields.invitational_participation_text?.title)
        assertNotNull(post.comments)
        assertEquals(5, post.comments?.total)
        assertNotNull(post.completion_date)
    }

    @Test
    fun testDiavoulefsiPostListDeserializationWithFalseFields() {
        val jsonInput = """
        [
            {
                "id": 1646,
                "title": "Test Title 1",
                "permalink": "https://example.com/1",
                "date_gmt": "2026-10-18 14:00:06",
                "site_id": 33,
                "site_name": "Test Site",
                "status": ["open"],
                "completion_date": false,
                "acf_fields": {
                    "publish_date": "2026-10-18 17:00:00",
                    "expiry_date": "2026-12-01 22:00:00",
                    "parts": false,
                    "invitational_participation_text": false
                },
                "comments": false
            },
            {
                "id": 1647,
                "title": "Test Title 2",
                "permalink": "https://example.com/2",
                "date_gmt": "2026-10-18 14:00:06",
                "site_id": 33,
                "site_name": "Test Site",
                "status": ["open"],
                "completion_date": false,
                "acf_fields": {
                    "publish_date": "2026-10-18 17:00:00",
                    "expiry_date": "2026-12-01 22:00:00",
                    "parts": [
                        {
                            "part_title": "Part A",
                            "chapters": false
                        }
                    ]
                }
            }
        ]
        """.trimIndent()

        val posts = json.decodeFromString<List<DiavoulefsiPost>>(jsonInput)
        assertEquals(2, posts.size)
        assertNull(posts[0].acf_fields.parts)
        assertNotNull(posts[1].acf_fields.parts)
        assertEquals(1, posts[1].acf_fields.parts?.size)
        assertEquals("Part A", posts[1].acf_fields.parts?.get(0)?.part_title)
        assertNull(posts[1].acf_fields.parts?.get(0)?.chapters)
    }
}