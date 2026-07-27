package com.simform.audio_waveforms;

/* JADX INFO: loaded from: classes4.dex */
public enum FinishMode {
    Loop(0),
    Pause(1),
    Stop(2);

    private final int value;

    FinishMode(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
