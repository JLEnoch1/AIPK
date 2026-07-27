package com.huawei.hms.api;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ProtocolNegotiate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ProtocolNegotiate f12143b = new ProtocolNegotiate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12144a = 1;

    public static ProtocolNegotiate getInstance() {
        return f12143b;
    }

    public int getVersion() {
        return this.f12144a;
    }

    public int negotiate(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            this.f12144a = 1;
            return 1;
        }
        if (list.contains(2)) {
            this.f12144a = 2;
        } else {
            this.f12144a = list.get(list.size() - 1).intValue();
        }
        return this.f12144a;
    }
}
