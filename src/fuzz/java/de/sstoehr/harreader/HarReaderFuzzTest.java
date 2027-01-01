package de.sstoehr.harreader;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;

/**
 * A regular build only replays the seeds in {@code HarReaderFuzzTestInputs}. To actually fuzz, run
 * {@code JAZZER_FUZZ=1 mvn test -Dtest=HarReaderFuzzTest}.
 */
class HarReaderFuzzTest {

    @FuzzTest(maxDuration = "60s")
    void readFromString(FuzzedDataProvider data) {
        HarReaderMode mode = data.pickValue(HarReaderMode.values());
        try {
            new HarReader().readFromString(data.consumeRemainingAsString(), mode);
        } catch (HarReaderException expected) {
            // malformed input must only ever surface as HarReaderException
        }
    }
}
