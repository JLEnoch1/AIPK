package com.baidu.location.h.a;

import com.baidu.location.h.a.a;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4359a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4360b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f4361c = -1;
    private static int d = -1;
    private static int e = -1;
    private static int f = -1;

    /* JADX INFO: renamed from: com.baidu.location.h.a.b$1, reason: invalid class name */
    class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.baidu.location.h.a.b$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4362a;

        static {
            int[] iArr = new int[EnumC0076b.values().length];
            f4362a = iArr;
            try {
                iArr[EnumC0076b.SUBWAY_STATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4362a[EnumC0076b.TRAFFIC_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4362a[EnumC0076b.VDR_INDOOR_SPEED_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4362a[EnumC0076b.INDOOR_POI_DATA_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4362a[EnumC0076b.OUTDOOR_POI_DATA_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4362a[EnumC0076b.GPS_CHECKER_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f4363a = new b(null);
    }

    /* JADX INFO: renamed from: com.baidu.location.h.a.b$b, reason: collision with other inner class name */
    public enum EnumC0076b {
        SUBWAY_STATIC,
        TRAFFIC_STATUS,
        VDR_INDOOR_SPEED_STATUS,
        INDOOR_POI_DATA_STATUS,
        OUTDOOR_POI_DATA_STATUS,
        GPS_CHECKER_STATUS
    }

    private b() {
    }

    /* synthetic */ b(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static b a() {
        return a.f4363a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String a(EnumC0076b enumC0076b) {
        switch (AnonymousClass2.f4362a[enumC0076b.ordinal()]) {
            case 1:
                if (f4359a == 0) {
                    return a.e.f4356b;
                }
                return null;
            case 2:
                if (f4360b == 0) {
                    return a.f.f4358b;
                }
                return null;
            case 3:
                if (f4361c == 0) {
                    return a.c.f4352b;
                }
                return null;
            case 4:
                if (d == 0) {
                    return a.b.f4349a;
                }
                return null;
            case 5:
                if (e == 0) {
                    return a.d.f4353a;
                }
                return null;
            case 6:
                if (f == 0) {
                    return a.C0075a.f4347a;
                }
                return null;
            default:
                return null;
        }
    }
}
