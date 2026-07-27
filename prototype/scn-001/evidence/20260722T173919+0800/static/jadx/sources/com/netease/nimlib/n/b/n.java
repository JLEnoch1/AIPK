package com.netease.nimlib.n.b;

import com.netease.nim.highavailable.enums.HAvailableFCSUploadPluginTag;

/* JADX INFO: loaded from: classes4.dex */
public enum n {
    kResourceUploadWayUnknown(-1),
    kResourceUploadWayNOS(0),
    kResourceUploadWayAWSPlugin(1),
    kResourceUploadWayNOSPlugin(2);

    private int e;

    /* JADX INFO: renamed from: com.netease.nimlib.n.b.n$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15545a;

        static {
            int[] iArr = new int[HAvailableFCSUploadPluginTag.values().length];
            f15545a = iArr;
            try {
                iArr[HAvailableFCSUploadPluginTag.kUploadPluginTagAWSS3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15545a[HAvailableFCSUploadPluginTag.kUploadPluginTagNOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15545a[HAvailableFCSUploadPluginTag.kUploadPluginTagUnknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    n(int i) {
        this.e = i;
    }

    public int a() {
        return this.e;
    }

    public static n a(HAvailableFCSUploadPluginTag hAvailableFCSUploadPluginTag) {
        if (hAvailableFCSUploadPluginTag == null) {
            return kResourceUploadWayUnknown;
        }
        int i = AnonymousClass1.f15545a[hAvailableFCSUploadPluginTag.ordinal()];
        return i != 1 ? i != 2 ? kResourceUploadWayUnknown : kResourceUploadWayNOSPlugin : kResourceUploadWayAWSPlugin;
    }
}
