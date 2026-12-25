package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

class MutableKeyExperimentTest {

    @Test
    void changingKeyAfterPuttingItIntoMapCanBreakLookup() {
        MutableKey key = new MutableKey(1);
        Map<MutableKey, String> values = new HashMap<>();

        values.put(key, "stored value");

        key.setCode(2);

        assertNull(values.get(key));
    }

    private static class MutableKey {
        private int code;

        private MutableKey(int code) {
            this.code = code;
        }

        private void setCode(int code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }

            if (!(other instanceof MutableKey)) {
                return false;
            }

            MutableKey mutableKey = (MutableKey) other;
            return code == mutableKey.code;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(code);
        }
    }
}