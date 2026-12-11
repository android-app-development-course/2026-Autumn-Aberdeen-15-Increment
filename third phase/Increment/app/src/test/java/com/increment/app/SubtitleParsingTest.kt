package com.increment.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 字幕解析、时间轴裁剪与文本工具都是纯 JVM 逻辑，不需要模拟器，
 * 覆盖 SRT / WebVTT / 时间戳 TXT 三种输入和常见错误输入。
 */
class SubtitleParsingTest {

    @Test
    fun `srt 两条字幕按时间轴解析`() {
        val srt = """
            1
            00:00:01,000 --> 00:00:03,500
            Hello there

            2
            00:00:04,000 --> 00:00:06,000
            World
        """.trimIndent()

        val cues = parseSubtitles(srt, mediaDuration = 10_000)

        assertEquals(2, cues.size)
        assertEquals(1_000, cues[0].start)
        assertEquals(3_500, cues[0].end)
        assertEquals("Hello there", cues[0].text)
        assertEquals(4_000, cues[1].start)
        assertEquals("World", cues[1].text)
    }

    @Test
    fun `srt 多行正文保留换行并去除内联标签`() {
        val srt = """
            1
            00:00:01,000 --> 00:00:03,000
            <i>First line</i>
            second line
        """.trimIndent()

        val cues = parseSubtitles(srt, mediaDuration = 10_000)

        assertEquals(1, cues.size)
        assertEquals("First line\nsecond line", cues[0].text)
    }

    @Test
    fun `webvtt 跳过 WEBVTT 头与 NOTE 块`() {
        val vtt = """
            WEBVTT

            NOTE this is a comment

            00:00:01.000 --> 00:00:02.500
            Hi

            00:00:03.000 --> 00:00:04.000
            Bye
        """.trimIndent()

        val cues = parseSubtitles(vtt, mediaDuration = 10_000)

        assertEquals(2, cues.size)
        assertEquals("Hi", cues[0].text)
        assertEquals(2_500, cues[0].end)
        assertEquals("Bye", cues[1].text)
    }

    @Test
    fun `带序号的 webvtt 提示也能解析`() {
        val vtt = """
            WEBVTT

            1
            00:00:01.000 --> 00:00:02.000
            Numbered
        """.trimIndent()

        val cues = parseSubtitles(vtt, mediaDuration = 10_000)

        assertEquals(1, cues.size)
        assertEquals("Numbered", cues[0].text)
    }

    @Test
    fun `时间戳 txt 的最后一条以媒体时长收尾`() {
        val txt = """
            [00:12.500] Hello there
            [00:20.000] Second line
        """.trimIndent()

        val cues = parseSubtitles(txt, mediaDuration = 60_000)

        assertEquals(2, cues.size)
        assertEquals(12_500, cues[0].start)
        assertEquals(20_000, cues[0].end)
        assertEquals(20_000, cues[1].start)
        assertEquals(60_000, cues[1].end)
    }

    @Test
    fun `CRLF 换行与 BOM 不影响解析`() {
        val srt = "\uFEFF1\r\n00:00:01,000 --> 00:00:02,000\r\nHi\r\n"

        val cues = parseSubtitles(srt, mediaDuration = 10_000)

        assertEquals(1, cues.size)
        assertEquals("Hi", cues[0].text)
    }

    @Test
    fun `空字幕文件报错`() {
        assertThrows(IllegalArgumentException::class.java) {
            parseSubtitles("   \n\n  ", mediaDuration = 10_000)
        }
    }

    @Test
    fun `缺少时间轴箭头报错`() {
        assertThrows(IllegalArgumentException::class.java) {
            parseSubtitles("1\n00:00:01,000\nHello", mediaDuration = 10_000)
        }
    }

    @Test
    fun `结束时间不晚于开始时间报错`() {
        assertThrows(IllegalArgumentException::class.java) {
            parseSubtitles("1\n00:00:03,000 --> 00:00:02,000\nHello", mediaDuration = 10_000)
        }
    }

    @Test
    fun `开始时间乱序报错`() {
        val srt = """
            1
            00:00:05,000 --> 00:00:06,000
            Later

            2
            00:00:01,000 --> 00:00:02,000
            Earlier
        """.trimIndent()

        assertThrows(IllegalArgumentException::class.java) {
            parseSubtitles(srt, mediaDuration = 10_000)
        }
    }

    @Test
    fun `非法时间戳报错`() {
        assertThrows(IllegalStateException::class.java) {
            parseSubtitles("[00:99.000] Bad", mediaDuration = 10_000)
        }
    }

    @Test
    fun `clipCues 按练习区间裁剪并丢弃区间外的字幕`() {
        val cues = listOf(
            Cue(1_000, 3_000, "a"),
            Cue(4_000, 6_000, "b"),
            Cue(9_000, 11_000, "c"),
        )

        val clipped = clipCues(cues, start = 2_000, end = 5_000, offset = 0)

        assertEquals(2, clipped.size)
        assertEquals(2_000, clipped[0].start)
        assertEquals(3_000, clipped[0].end)
        assertEquals(4_000, clipped[1].start)
        assertEquals(5_000, clipped[1].end)
    }

    @Test
    fun `clipCues 应用字幕偏移`() {
        val cues = listOf(Cue(1_000, 2_000, "a"))

        val shifted = clipCues(cues, start = 0, end = 5_000, offset = -500)

        assertEquals(1, shifted.size)
        assertEquals(500, shifted[0].start)
        assertEquals(1_500, shifted[0].end)
    }

    @Test
    fun `timeText 输出分秒`() {
        assertEquals("0:00", timeText(0))
        assertEquals("0:07", timeText(7_000))
        assertEquals("1:05", timeText(65_000))
        assertEquals("0:00", timeText(-100))
    }

    @Test
    fun `wordCount 只统计英文单词`() {
        assertEquals(4, wordCount("Hello, world! It's 3 o'clock."))
        assertEquals(1, wordCount("well-known"))
        assertEquals(0, wordCount("123 456"))
    }

    @Test
    fun `normalizeCaption 合并空白`() {
        assertEquals("a b c", normalizeCaption("  a   b\t c "))
    }

    @Test
    fun `跨字幕的句子能被识别并标注首尾字幕`() {
        val cues = listOf(
            Cue(0, 1_000, "We can start"),
            Cue(1_000, 2_000, "if everyone is ready."),
        )

        val sentences = sentencesTouchingCue(cues, index = 0)

        assertTrue(sentences.isNotEmpty())
        assertEquals("We can start if everyone is ready.", sentences.first().text)
        assertEquals(0, sentences.first().firstCue)
        assertEquals(1, sentences.first().lastCue)
    }
}
