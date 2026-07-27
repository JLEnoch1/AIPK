package com.netease.nimlib.sdk.avsignalling.constant;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public enum SignallingEventType implements Serializable {
    UN_KNOW(-1),
    CLOSE(1),
    JOIN(2),
    INVITE(3),
    CANCEL_INVITE(4),
    REJECT(5),
    ACCEPT(6),
    LEAVE(7),
    CONTROL(8);

    private int value;

    SignallingEventType(int i) {
        this.value = i;
    }

    public static SignallingEventType retrieval(int i) {
        for (SignallingEventType signallingEventType : values()) {
            if (signallingEventType.value == i) {
                return signallingEventType;
            }
        }
        return UN_KNOW;
    }

    public int getValue() {
        return this.value;
    }
}
