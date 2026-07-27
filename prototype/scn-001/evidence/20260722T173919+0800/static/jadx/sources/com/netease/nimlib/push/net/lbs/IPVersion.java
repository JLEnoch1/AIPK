package com.netease.nimlib.push.net.lbs;

import com.netease.nim.highavailable.HighAvailableLBSService;

/* JADX INFO: loaded from: classes4.dex */
public enum IPVersion {
    IPV4(0),
    IPV6(1),
    ANY(2),
    IPV6_FIRST(3);

    private int mValue;

    /* JADX INFO: renamed from: com.netease.nimlib.push.net.lbs.IPVersion$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16017a;

        static {
            int[] iArr = new int[IPVersion.values().length];
            f16017a = iArr;
            try {
                iArr[IPVersion.IPV6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16017a[IPVersion.IPV6_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16017a[IPVersion.ANY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16017a[IPVersion.IPV4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    IPVersion(int i) {
        this.mValue = i;
    }

    public static IPVersion value(int i) {
        for (IPVersion iPVersion : values()) {
            if (iPVersion.mValue == i) {
                return iPVersion;
            }
        }
        return IPV4;
    }

    public int getValue() {
        return this.mValue;
    }

    public HighAvailableLBSService.AddressFamily toAddressFamily() {
        int i = AnonymousClass1.f16017a[ordinal()];
        return (i == 1 || i == 2) ? HighAvailableLBSService.AddressFamily.kIPV6 : i != 3 ? HighAvailableLBSService.AddressFamily.kIPV4 : HighAvailableLBSService.AddressFamily.kUnknown;
    }
}
