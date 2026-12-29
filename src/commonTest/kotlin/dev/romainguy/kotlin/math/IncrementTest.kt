package dev.romainguy.kotlin.math

import kotlin.test.Test
import kotlin.test.assertEquals

class IncrementTest {
    @Test
    fun vectorPostfixReturnsPreviousValue() {
        var vector = Float3(2f, -1f, 0f)
        val previous = vector++

        assertEquals(Float3(2f, -1f, 0f), previous)
        assertEquals(Float3(3f, 0f, 1f), vector)
        assertEquals(previous, --vector)
    }

    @Test
    fun halfVectorDecrementPreservesOriginal() {
        val original = Half2(2f.toHalf(), 1f.toHalf())
        var vector = original
        --vector

        assertEquals(Half2(2f.toHalf(), 1f.toHalf()), original)
        assertEquals(Half2(1f.toHalf(), 0f.toHalf()), vector)
        assertEquals(original, ++vector)
    }

    @Test
    fun matrixIncrementPreservesOriginalColumns() {
        val original = Mat4()
        val firstColumn = original.x
        var matrix = original
        ++matrix

        assertEquals(Mat4(), original)
        assertEquals(Mat4().x, firstColumn)
        assertEquals(Mat4() + 1f, matrix)
        assertEquals(original, --matrix)
    }
}
