package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class IndoorMapInfo implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f5850c;
    private int[] d;
    private int e;
    private int f;
    private String g;

    public IndoorMapInfo(String str, String str2) {
        this.f5848a = str;
        this.f5849b = str2;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IndoorMapInfo)) {
            return false;
        }
        IndoorMapInfo indoorMapInfo = (IndoorMapInfo) obj;
        if (TextUtils.equals(this.f5848a, indoorMapInfo.f5848a) && TextUtils.equals(this.f5849b, indoorMapInfo.f5849b) && Arrays.equals(this.f5850c, indoorMapInfo.f5850c)) {
            return Arrays.equals(this.d, indoorMapInfo.d);
        }
        return false;
    }

    public String getBuildingId() {
        return this.f5848a;
    }

    public final int[] getFloorAttribute() {
        return this.d;
    }

    public String getFloorId() {
        return this.f5849b;
    }

    public final String[] getFloorList() {
        return this.f5850c;
    }

    public String getIdrSearch() {
        return this.g;
    }

    public int getIdrguide() {
        return this.f;
    }

    public int getIndoorType() {
        return this.e;
    }

    public String toString() {
        return "IndoorMapInfo:building_id:" + this.f5848a + ";floor_id:" + this.f5849b + ";indoor_type:" + this.e + ";floor_list:" + Arrays.toString(this.f5850c) + ";floor_attribute:" + Arrays.toString(this.d);
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i) {
        this(str, str2, strArr, iArr, i, 0, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i, int i2) {
        this(str, str2, strArr, iArr, i, i2, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i, int i2, String str3) {
        this.f5848a = str;
        this.f5849b = str2;
        this.e = i;
        this.f = i2;
        if (strArr != null) {
            String[] strArr2 = (String[]) Array.newInstance((Class<?>) String.class, strArr.length);
            this.f5850c = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        if (iArr != null) {
            int[] iArr2 = new int[iArr.length];
            this.d = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        }
        this.g = str3;
    }
}
