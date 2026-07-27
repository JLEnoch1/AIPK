package com.netease.nimlib.n.b;

import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public enum h {
    kUnknown(-1),
    kSucceed(0),
    kFailed(1),
    kAborted(2),
    kCanceled(3);

    private int f;

    /* JADX INFO: renamed from: com.netease.nimlib.n.b.h$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15526a;

        static {
            int[] iArr = new int[HAvailableFCSErrorCode.values().length];
            f15526a = iArr;
            try {
                iArr[HAvailableFCSErrorCode.kOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15526a[HAvailableFCSErrorCode.kCancel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15526a[HAvailableFCSErrorCode.kErrorMoveFile.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15526a[HAvailableFCSErrorCode.kError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    h(int i) {
        this.f = i;
    }

    public int a() {
        return this.f;
    }

    public static h a(HAvailableFCSErrorCode hAvailableFCSErrorCode) {
        if (hAvailableFCSErrorCode == null) {
            return kUnknown;
        }
        int i = AnonymousClass1.f15526a[hAvailableFCSErrorCode.ordinal()];
        return i != 1 ? i != 2 ? kFailed : kCanceled : kSucceed;
    }
}
