package com.example;

import java.time.Instant;

public class TimeHelperImpl implements TimeHelper {

    @Override
    public Instant now() {
        return Instant.now();
    }
}
