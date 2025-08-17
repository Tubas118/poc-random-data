package com.lrock.java.maps;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CaseInsensitiveKeyMapTests {

    @Test
    @DisplayName("should treat keys as case-insensitive while using the default map")
    void testDefaultCaseInsensitiveKeyMap() throws MapException {
        // given
        CaseInsensitiveKeyMap<String> caseInsensitiveKeyMap = new CaseInsensitiveKeyMap<>();

        // when/then #1
        assertThat(caseInsensitiveKeyMap.getInnerMapClass()).isEqualTo(HashMap.class);
        assertThat(caseInsensitiveKeyMap).isEmpty();

        testData1().forEach(testData -> {
            // when #2
            caseInsensitiveKeyMap.put(testData.rawKey, testData.value);

            // then #2
            assertCaseInsensitiveMapHasExpectedContents(caseInsensitiveKeyMap, testData);
        });
    }

    @Test
    @DisplayName("should treat keys as case-insensitive while using the provided map class")
    void testLinkedHashCaseInsensitiveKeyMap() throws MapException {
        // given
        CaseInsensitiveKeyMap<String> caseInsensitiveKeyMap = new CaseInsensitiveKeyMap<>(LinkedHashMap.class);

        // when/then #1
        assertThat(caseInsensitiveKeyMap.getInnerMapClass()).isEqualTo(LinkedHashMap.class);
        assertThat(caseInsensitiveKeyMap).isEmpty();

        testData1().forEach(testData -> {
            // when #2
            caseInsensitiveKeyMap.put(testData.rawKey, testData.value);

            // then #2
            assertCaseInsensitiveMapHasExpectedContents(caseInsensitiveKeyMap, testData);
        });
    }

    @Test
    @DisplayName("should successfully remove element from map")
    void testRemoveValueFromMap() throws MapException {
        // given
        CaseInsensitiveKeyMap<String> caseInsensitiveKeyMap = new CaseInsensitiveKeyMap<>();
        final List<TestData> testData = testData1();
        final TestData secondEntry = testData.get(1);
        final TestData lastEntry = testData.get(testData.size() - 1);
        testData1().forEach(entry -> caseInsensitiveKeyMap.put(entry.rawKey, entry.value));

        // -- sanity check
        assertCaseInsensitiveMapHasExpectedContents(caseInsensitiveKeyMap, lastEntry);

        // when #1
        caseInsensitiveKeyMap.remove(lastEntry.rawKey);

        // then #1
        assertThat(caseInsensitiveKeyMap.size()).isEqualTo(lastEntry.expectedMapSize - 1);
        assertThat(caseInsensitiveKeyMap.containsKey(lastEntry.rawKey)).isFalse();

        // when #2
        boolean removeSucceeded = caseInsensitiveKeyMap.remove(secondEntry.rawKey, lastEntry.value);

        // then #2
        assertThat(removeSucceeded).isFalse();
        assertThat(caseInsensitiveKeyMap.size()).isEqualTo(lastEntry.expectedMapSize - 1);
        assertThat(caseInsensitiveKeyMap.containsKey(secondEntry.rawKey)).isTrue();

        // when #3
        removeSucceeded = caseInsensitiveKeyMap.remove(lastEntry.rawKey, lastEntry.value);

        // then #3
        assertThat(removeSucceeded).isFalse();
        assertThat(caseInsensitiveKeyMap.size()).isEqualTo(lastEntry.expectedMapSize - 1);
        assertThat(caseInsensitiveKeyMap.containsKey(secondEntry.rawKey)).isTrue();

        // when #4
        removeSucceeded = caseInsensitiveKeyMap.remove(secondEntry.rawKey, secondEntry.value);

        // then #4
        assertThat(removeSucceeded).isTrue();
        assertThat(caseInsensitiveKeyMap.size()).isEqualTo(lastEntry.expectedMapSize - 2);
        assertThat(caseInsensitiveKeyMap.containsKey(secondEntry.rawKey)).isFalse();
    }

    private <T> void assertCaseInsensitiveMapHasExpectedContents(CaseInsensitiveKeyMap<T> caseInsensitiveKeyMap, TestData testData) {
        assertThat(caseInsensitiveKeyMap).containsKey(testData.expectedKey);
        assertThat(caseInsensitiveKeyMap).containsKey(testData.rawKey);
        assertThat(caseInsensitiveKeyMap).containsValue((T) testData.value);
        assertThat(caseInsensitiveKeyMap.get(testData.expectedKey)).isEqualTo(caseInsensitiveKeyMap.get(testData.rawKey));
        assertThat(caseInsensitiveKeyMap.size()).isEqualTo(testData.expectedMapSize);
    }

    private static class TestData {
        public final String rawKey;
        public final String expectedKey;
        public final String value;
        public final int expectedMapSize;

        public TestData(String rawKey, String value, int expectedMapSize) {
            this.rawKey = rawKey;
            this.expectedKey = rawKey.toLowerCase();
            this.value = value;
            this.expectedMapSize = expectedMapSize;
        }
    }

    private List<TestData> testData1() {
        return List.of(
                new TestData("AbC", "1234", 1),
                new TestData("PrInteR", "Picard", 2),
                new TestData("ABC", "12345", 2),
                new TestData("CruSHeR", "CMO", 3),
                new TestData("CRUSHER", "1701", 3)
        );
    }

}
