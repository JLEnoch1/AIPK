package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.util.HttpConstant;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final PendingIntent f10327c;

    @Nullable
    private final String d;

    @NonNull
    public static final ConnectionResult e = new ConnectionResult(0);

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new g();

    public ConnectionResult(int i) {
        this(i, null, null);
    }

    ConnectionResult(int i, int i2, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        this.f10325a = i;
        this.f10326b = i2;
        this.f10327c = pendingIntent;
        this.d = str;
    }

    @NonNull
    static String F(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
            case 0:
                return HttpConstant.SUCCESS;
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i + ")";
                }
        }
    }

    @Nullable
    public PendingIntent A() {
        return this.f10327c;
    }

    public boolean D() {
        return (this.f10326b == 0 || this.f10327c == null) ? false : true;
    }

    public boolean E() {
        return this.f10326b == 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f10326b == connectionResult.f10326b && rl2.a(this.f10327c, connectionResult.f10327c) && rl2.a(this.d, connectionResult.d);
    }

    public int hashCode() {
        return rl2.b(Integer.valueOf(this.f10326b), this.f10327c, this.d);
    }

    public int q() {
        return this.f10326b;
    }

    @NonNull
    public String toString() {
        rl2.a aVarC = rl2.c(this);
        aVarC.a(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, F(this.f10326b));
        aVarC.a("resolution", this.f10327c);
        aVarC.a("message", this.d);
        return aVarC.toString();
    }

    @Nullable
    public String w() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10325a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.j(parcel, 2, q());
        jb3.o(parcel, 3, A(), i, false);
        jb3.q(parcel, 4, w(), false);
        jb3.b(parcel, iA);
    }

    public ConnectionResult(int i, @Nullable PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public ConnectionResult(int i, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        this(1, i, pendingIntent, str);
    }
}
