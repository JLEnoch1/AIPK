package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;

/* JADX INFO: loaded from: classes.dex */
public class CoordinateConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f5145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CoordType f5146b;

    public enum CoordType {
        GPS,
        COMMON,
        BD09LL,
        BD09MC
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5147a;

        static {
            int[] iArr = new int[CoordType.values().length];
            f5147a = iArr;
            try {
                iArr[CoordType.COMMON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5147a[CoordType.GPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5147a[CoordType.BD09LL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5147a[CoordType.BD09MC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static LatLng a(LatLng latLng, String str) {
        if (latLng == null) {
            return null;
        }
        return CoordUtil.Coordinate_encryptEx((float) latLng.longitude, (float) latLng.latitude, str);
    }

    private static LatLng b(LatLng latLng) {
        return a(latLng, "bd09mc");
    }

    private static LatLng c(LatLng latLng) {
        return a(latLng, "gcj02");
    }

    private static LatLng d(LatLng latLng) {
        return a(latLng, "wgs84");
    }

    public LatLng convert() {
        if (this.f5145a == null) {
            return null;
        }
        if (this.f5146b == null) {
            this.f5146b = CoordType.GPS;
        }
        int i = a.f5147a[this.f5146b.ordinal()];
        if (i == 1) {
            return c(this.f5145a);
        }
        if (i == 2) {
            return d(this.f5145a);
        }
        if (i == 3) {
            return a(this.f5145a);
        }
        if (i != 4) {
            return null;
        }
        return b(this.f5145a);
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.f5145a = latLng;
        return this;
    }

    public CoordinateConverter from(CoordType coordType) {
        this.f5146b = coordType;
        return this;
    }

    private static LatLng a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return CoordTrans.baiduToGcj(latLng);
    }
}
