package com.baseflow.geolocator.permission;

/* JADX INFO: loaded from: classes2.dex */
public enum LocationPermission {
    denied,
    deniedForever,
    whileInUse,
    always;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6218a;

        static {
            int[] iArr = new int[LocationPermission.values().length];
            f6218a = iArr;
            try {
                iArr[LocationPermission.denied.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6218a[LocationPermission.deniedForever.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6218a[LocationPermission.whileInUse.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6218a[LocationPermission.always.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public int toInt() {
        int i = a.f6218a[ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        throw new IndexOutOfBoundsException();
    }
}
