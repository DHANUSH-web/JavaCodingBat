import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CoreTest {
    @Test
    void shouldAnswerTrue() {
        assertTrue(true);
    }

    @Test
    void shouldAnswerFalse() {
        assertFalse(false);
    }

    @Test
    void testFront11() {
        assertArrayEquals(new int[]{1, 7}, Core.front11(new int[]{1, 2, 3}, new int[]{7, 8, 9}));
        assertArrayEquals(new int[]{1, 2}, Core.front11(new int[]{1}, new int[]{2}));
        assertArrayEquals(new int[]{1}, Core.front11(new int[]{1, 7}, new int[]{}));
    }

    @Test
    void testHasBad() {
        assertTrue(Core.hasBad("badxx"));
        assertTrue(Core.hasBad("xbadxx"));
        assertFalse(Core.hasBad("xxbadxx"));
    }

    @Test
    void testWithoutX() {
        assertEquals("Hi", Core.withoutX("xHix"));
        assertEquals("Hi", Core.withoutX("xHi"));
        assertEquals("Hxi", Core.withoutX("Hxix"));
    }

    @Test
    void testWithoutX2() {
        assertEquals("Hi", Core.withoutX2("xHi"));
        assertEquals("Hi", Core.withoutX2("Hxi"));
        assertEquals("Hi", Core.withoutX2("Hi"));
    }

    @Test
    void testStartWord() {
        assertEquals("hi", Core.startWord("hippo", "hi"));
        assertEquals("hip", Core.startWord("hippo", "xip"));
        assertEquals("h", Core.startWord("hippo", "i"));
    }

    @Test
    void testDeFront() {
        assertEquals("llo", Core.deFront("Hello"));
        assertEquals("va", Core.deFront("java"));
        assertEquals("aay", Core.deFront("away"));
    }

    @Test
    void testWithout2() {
        assertEquals("lloHe", Core.without2("HelloHe"));
        assertEquals("HelloHi", Core.without2("HelloHi"));
        assertEquals("", Core.without2("Hi"));
    }

    @Test
    void testMinCat() {
        assertEquals("loHi", Core.minCat("Hello", "Hi"));
        assertEquals("ellojava", Core.minCat("Hello", "java"));
        assertEquals("javaello", Core.minCat("java", "Hello"));
    }

    @Test
    void testNear10() {
        assertTrue(Core.near10(12));
        assertFalse(Core.near10(17));
        assertTrue(Core.near10(19));
    }

    @Test
    void testTeaParty() {
        assertEquals(1, Core.teaParty(6, 8));
        assertEquals(0, Core.teaParty(3, 8));
        assertEquals(2, Core.teaParty(20, 6));
    }

    @Test
    void testFizzString() {
        assertEquals("Fizz", Core.fizzString("fig"));
        assertEquals("Buzz", Core.fizzString("dib"));
        assertEquals("FizzBuzz", Core.fizzString("fib"));
        assertEquals("none", Core.fizzString("none"));
    }

    @Test
    void testFizzString2() {
        assertEquals("1!", Core.fizzString2(1));
        assertEquals("2!", Core.fizzString2(2));
        assertEquals("Fizz!", Core.fizzString2(3));
    }

    @Test
    void testTwoAsOne() {
        assertTrue(Core.twoAsOne(1, 2, 3));
        assertTrue(Core.twoAsOne(3, 1, 2));
        assertFalse(Core.twoAsOne(3, 2, 2));
    }

    @Test
    void testInOrder() {
        assertTrue(Core.inOrder(1, 2, 4, false));
        assertFalse(Core.inOrder(1, 2, 1, false));
        assertTrue(Core.inOrder(1, 1, 2, true));
    }

    @Test
    void testInOrderEqual() {
        assertTrue(Core.inOrderEqual(2, 5, 11, false));
        assertFalse(Core.inOrderEqual(5, 7, 6, false));
        assertTrue(Core.inOrderEqual(5, 5, 7, true));
    }

    @Test
    void testLastDigit() {
        assertTrue(Core.lastDigit(23, 19, 13));
        assertFalse(Core.lastDigit(23, 19, 12));
        assertTrue(Core.lastDigit(23, 19, 3));
    }

    @Test
    void testLessBy10() {
        assertTrue(Core.lessBy10(1, 2, 11));
        assertFalse(Core.lessBy10(11, 2, 10));
        assertTrue(Core.lessBy10(1, 10, 0));
    }

    @Test
    void testWithoutDoubles() {
        assertEquals(5, Core.withoutDoubles(2, 3, true));
        assertEquals(7, Core.withoutDoubles(3, 3, true));
        assertEquals(6, Core.withoutDoubles(3, 3, false));
    }

    @Test
    void testMaxMod5() {
        assertEquals(3, Core.maxMod5(2, 3));
        assertEquals(6, Core.maxMod5(6, 2));
        assertEquals(3, Core.maxMod5(3, 2));
    }

    @Test
    void testRedTicket() {
        assertEquals(10, Core.redTicket(2, 2, 2));
        assertEquals(0, Core.redTicket(2, 2, 1));
        assertEquals(5, Core.redTicket(0, 0, 0));
    }

    @Test
    void testGreenTicket() {
        assertEquals(0, Core.greenTicket(1, 2, 3));
        assertEquals(20, Core.greenTicket(2, 2, 2));
        assertEquals(10, Core.greenTicket(1, 1, 2));
    }

    @Test
    void testBlueTicket() {
        assertEquals(10, Core.blueTicket(9, 1, 0));
        assertEquals(0, Core.blueTicket(9, 2, 0));
        assertEquals(10, Core.blueTicket(6, 1, 4));
    }

    @Test
    void testShareDigit() {
        assertTrue(Core.shareDigit(12, 23));
        assertFalse(Core.shareDigit(12, 43));
        assertFalse(Core.shareDigit(12, 44));
    }

    @Test
    void testSum13() {
        assertEquals(Core.sum13(new int[]{1, 2, 3, 13, 5}), 6);
        assertEquals(Core.sum13(new int[]{1, 1}), 2);
        assertEquals(Core.sum13(new int[]{1, 2, 13, 3, 3}), 6);
    }

    @Test
    void testCenteredAverage() {
        assertEquals(Core.centeredAverage(new int[]{1, 2, 3, 4, 100}), 3);
        assertEquals(Core.centeredAverage(new int[]{1, 1, 5, 5, 10, 8, 7}), 5);
        assertEquals(Core.centeredAverage(new int[]{-10, -4, -2, -4, -2, 0}), -3);
    }

    @Test
    void testSum67() {
        assertEquals(Core.sum67(new int[]{1, 2, 2}), 5);
        assertEquals(Core.sum67(new int[]{1, 2, 2, 6, 99, 99, 7}), 5);
        assertEquals(Core.sum67(new int[]{1, 1, 6, 7, 2}), 4);
        assertEquals(Core.sum67(new int[]{6, 7, 2}), 2);
        assertEquals(Core.sum67(new int[]{1, 6, 7, 6, 7}), 1);
        assertEquals(Core.sum67(new int[]{1, 6, 7, 2, 6, 99, 7}), 3);
        assertEquals(Core.sum67(new int[]{1, 6, 99, 7, 7}), 8);
        assertEquals(Core.sum67(new int[]{6, 7, 7}), 7);
    }

    @Test
    void testHas22() {
        assertTrue(Core.has22(new int[]{1, 2, 2}));
        assertFalse(Core.has22(new int[]{1, 2, 1, 2}));
        assertFalse(Core.has22(new int[]{1, 1, 2}));
    }

    @Test
    void testLucky13() {
        assertTrue(Core.lucky13(new int[]{0, 2, 4}));
        assertFalse(Core.lucky13(new int[]{1, 2, 3}));
        assertFalse(Core.lucky13(new int[]{1, 1, 4}));
    }

    @Test
    void testSum28() {
        assertTrue(Core.sum28(new int[]{2, 3, 2, 2, 4, 2}));
        assertFalse(Core.sum28(new int[]{2, 3, 2, 2, 4, 2, 2}));
        assertFalse(Core.sum28(new int[]{1, 2, 3, 4}));
    }

    @Test
    void testMore14() {
        assertTrue(Core.more14(new int[]{1, 4, 1}));
        assertFalse(Core.more14(new int[]{1, 4, 1, 4}));
        assertTrue(Core.more14(new int[]{1, 1}));
    }

    @Test
    void testFizzArray() {
        assertArrayEquals(Core.fizzArray(4), new int[]{0, 1, 2, 3});
        assertArrayEquals(Core.fizzArray(1), new int[]{0});
        assertArrayEquals(Core.fizzArray(10), new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9});
    }

    @Test
    void testOnly14() {
        assertTrue(Core.only14(new int[]{1, 4, 1, 4}));
        assertFalse(Core.only14(new int[]{1, 4, 2, 4}));
        assertTrue(Core.only14(new int[]{1, 1}));
    }

    @Test
    void testFizzArray2() {
        assertArrayEquals(Core.fizzArray2(4), new String[]{"0", "1", "2", "3"});
        assertArrayEquals(Core.fizzArray2(1), new String[]{"0"});
        assertArrayEquals(Core.fizzArray2(10), new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"});
    }

    @Test
    void testNo14() {
        assertTrue(Core.no14(new int[]{1, 2, 3}));
        assertFalse(Core.no14(new int[]{1, 2, 3, 4}));
        assertTrue(Core.no14(new int[]{2, 3, 4}));
    }

    @Test
    void testIsEverywhere() {
        assertTrue(Core.isEverywhere(new int[]{1, 2, 1, 3}, 1));
        assertFalse(Core.isEverywhere(new int[]{1, 2, 1, 3}, 2));
        assertFalse(Core.isEverywhere(new int[]{1, 2, 1, 3, 4}, 1));
    }

    @Test
    void testEither24() {
      assertTrue(Core.either24(new int[]{1, 2, 2}));
      assertTrue(Core.either24(new int[]{4, 4, 1}));
      assertFalse(Core.either24(new int[]{4, 4, 1, 2, 2}));
    }

    @Test
    void testMatchUp() {
        assertEquals(Core.matchUp(new int[]{1, 2, 3}, new int[]{2, 3, 10}), 2);
        assertEquals(Core.matchUp(new int[]{1, 2, 3}, new int[]{2, 3, 5}), 3);
        assertEquals(Core.matchUp(new int[]{1, 2, 3}, new int[]{2, 3, 3}), 2);
    }

    @Test
    void testHas77() {
      assertTrue(Core.has77(new int[]{1, 7, 7}));
      assertTrue(Core.has77(new int[]{1, 7, 1, 7}));
      assertFalse(Core.has77(new int[]{1, 7, 1, 1, 7}));
    }

    @Test
    void testHas12() {
      assertTrue(Core.has12(new int[]{1, 3, 2}));
      assertTrue(Core.has12(new int[]{1, 3, 1, 2}));
      assertTrue(Core.has12(new int[]{1, 3, 1, 2, 5}));
      assertFalse(Core.has12(new int[]{1}));
    }

    @Test
    void testModThree() {
        assertTrue(Core.modThree(new int[]{2, 1, 3, 5}));
        assertFalse(Core.modThree(new int[]{2, 1, 2, 5}));
        assertTrue(Core.modThree(new int[]{2, 4, 2, 5}));
    }

    @Test
    void testHaveThree() {
        assertTrue(Core.haveThree(new int[]{3, 1, 3, 1, 3}));
        assertFalse(Core.haveThree(new int[]{3, 1, 3, 3}));
        assertFalse(Core.haveThree(new int[]{3, 4, 3, 3, 4}));
    }

    @Test
    void testTwoTwo() {
        assertTrue(Core.twoTwo(new int[]{4, 2, 2, 3}));
        assertTrue(Core.twoTwo(new int[]{2, 2, 4}));
        assertFalse(Core.twoTwo(new int[]{2, 2, 4, 2}));
    }

    @Test
    void testSameEnds() {
        assertFalse(Core.sameEnds(new int[]{5, 6, 45, 99, 13, 5, 6}, 1));
        assertTrue(Core.sameEnds(new int[]{5, 6, 45, 99, 13, 5, 6}, 2));
        assertFalse(Core.sameEnds(new int[]{5, 6, 45, 99, 13, 5, 6}, 3));
    }

    @Test
    void testTripleUp() {
        assertTrue(Core.tripleUp(new int[]{2, 1, 4, 5, 6, 2, 1}));
        assertTrue(Core.tripleUp(new int[]{1, 2, 3}));
        assertFalse(Core.tripleUp(new int[]{1, 2, 4}));
    }

    @Test
    void testFizzArray3() {
        // expected arrays
        int[] TEST_ARR1 = {5, 6, 7, 8, 9};
        int[] TEST_ARR2 = {11, 12, 13, 14, 15, 16, 17};
        int[] TEST_ARR3 = {1, 2};

        // actual arrays
        int[] TEST1 = Core.fizzArray3(5, 10);
        int[] TEST2 = Core.fizzArray3(11, 18);
        int[] TEST3 = Core.fizzArray3(1, 3);

        // Test sizes
        assertEquals(TEST_ARR1.length, TEST1.length);
        assertEquals(TEST_ARR2.length, TEST2.length);
        assertEquals(TEST_ARR3.length, TEST3.length);

        // Test cases
        assertArrayEquals(TEST_ARR1, TEST1);
        assertArrayEquals(TEST_ARR2, TEST2);
        assertArrayEquals(TEST_ARR3, TEST3);
    }

    @Test
    void testShiftLeft() {
        assertArrayEquals(Core.shiftLeft(new int[]{5, 1, 2, 3, 4}), new int[]{1, 2, 3, 4, 5});
        assertArrayEquals(Core.shiftLeft(new int[]{1, 2}), new int[]{2, 1});
        assertArrayEquals(Core.shiftLeft(new int[]{1}), new int[]{1});
    }

    @Test
    void testPre4() {
        assertArrayEquals(Core.pre4(new int[]{1, 2, 4, 1}), new int[]{1, 2});
        assertArrayEquals(Core.pre4(new int[]{3, 1, 4}), new int[]{3, 1});
        assertArrayEquals(Core.pre4(new int[]{1, 4, 4}), new int[]{1});
    }

    @Test
    void testPost4() {
        assertArrayEquals(Core.post4(new int[]{2, 4, 1, 2}), new int[]{1, 2});
        assertArrayEquals(Core.post4(new int[]{4, 1, 4, 2}), new int[]{2});
        assertArrayEquals(Core.post4(new int[]{4, 4, 1, 2, 3}), new int[]{1, 2, 3});
    }

    @Test
    void testNotAlone() {
        assertArrayEquals(Core.notAlone(new int[]{1, 2, 3}, 2), new int[]{1, 3, 3});
        assertArrayEquals(Core.notAlone(new int[]{1, 2, 3, 2, 5, 2}, 2), new int[]{1, 3, 3, 5, 5, 2});
        assertArrayEquals(Core.notAlone(new int[]{3, 4}, 3), new int[]{3, 4});
    }

    @Test
    void testZeroFront() {
        assertArrayEquals(Core.zeroFront(new int[]{1, 0, 0, 1}), new int[]{0, 0, 1, 1});
        assertArrayEquals(Core.zeroFront(new int[]{0, 1, 1, 0, 1}), new int[]{0, 0, 1, 1, 1});
        assertArrayEquals(Core.zeroFront(new int[]{1, 0}), new int[]{0, 1});
    }

    @Test
    void testWithoutTen() {
        assertArrayEquals(Core.withoutTen(new int[]{1, 10, 10, 2}), new int[]{1, 2, 0, 0});
        assertArrayEquals(Core.withoutTen(new int[]{10, 2, 10}), new int[]{2, 0, 0});
        assertArrayEquals(Core.withoutTen(new int[]{1, 99, 10}), new int[]{1, 99, 0});
    }
}
