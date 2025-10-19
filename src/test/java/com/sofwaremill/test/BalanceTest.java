package com.sofwaremill.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.pastalab.fray.junit.junit5.FrayTestExtension;
import org.pastalab.fray.junit.junit5.annotations.ConcurrencyTest;

@ExtendWith(FrayTestExtension.class)
public class BalanceTest {
    @ConcurrencyTest
    public void concurrencyTest() {
        // ok
    }

    @Test
    public void regularTest() {
        // ok
    }
}
