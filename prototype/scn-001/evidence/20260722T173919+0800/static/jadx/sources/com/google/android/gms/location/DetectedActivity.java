package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import defpackage.jb3;
import defpackage.o86;
import defpackage.rl2;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class DetectedActivity extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<DetectedActivity> f10960c = new j();
    private static final int[] d = {9, 10};
    private static final int[] e = {0, 1, 2, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14, 16, 17, 18, 19};
    private static final int[] f = {0, 1, 2, 3, 7, 8, 16, 17};
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new o86();

    public DetectedActivity(int i, int i2) {
        this.f10961a = i;
        this.f10962b = i2;
    }

    public static void r(int i) {
        boolean z = false;
        for (int i2 : f) {
            if (i2 == i) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        StringBuilder sb = new StringBuilder(81);
        sb.append(i);
        sb.append(" is not a valid DetectedActivity supported by Activity Transition API.");
        Log.w("DetectedActivity", sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f10961a == detectedActivity.f10961a && this.f10962b == detectedActivity.f10962b) {
                return true;
            }
        }
        return false;
    }

    public int getType() {
        int i = this.f10961a;
        if (i > 19 || i < 0) {
            return 4;
        }
        return i;
    }

    public int hashCode() {
        return rl2.b(Integer.valueOf(this.f10961a), Integer.valueOf(this.f10962b));
    }

    public int q() {
        return this.f10962b;
    }

    public String toString() {
        String string;
        int type = getType();
        if (type == 0) {
            string = "IN_VEHICLE";
        } else if (type == 1) {
            string = "ON_BICYCLE";
        } else if (type == 2) {
            string = "ON_FOOT";
        } else if (type == 3) {
            string = "STILL";
        } else if (type == 4) {
            string = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        } else if (type == 5) {
            string = "TILTING";
        } else if (type == 7) {
            string = "WALKING";
        } else if (type != 8) {
            switch (type) {
                case 16:
                    string = "IN_ROAD_VEHICLE";
                    break;
                case 17:
                    string = "IN_RAIL_VEHICLE";
                    break;
                case 18:
                    string = "IN_TWO_WHEELER_VEHICLE";
                    break;
                case 19:
                    string = "IN_FOUR_WHEELER_VEHICLE";
                    break;
                default:
                    string = Integer.toString(type);
                    break;
            }
        } else {
            string = "RUNNING";
        }
        int i = this.f10962b;
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 48);
        sb.append("DetectedActivity [type=");
        sb.append(string);
        sb.append(", confidence=");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10961a);
        jb3.j(parcel, 2, this.f10962b);
        jb3.b(parcel, iA);
    }
}
