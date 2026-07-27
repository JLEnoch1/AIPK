package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import defpackage.mf;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9679a;

    class a implements Parcelable.Creator<Requirements> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Requirements[] newArray(int i) {
            return new Requirements[i];
        }
    }

    public Requirements(int i) {
        this.f9679a = (i & 2) != 0 ? i | 1 : i;
    }

    private int a(Context context) {
        if (!h()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) mf.e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && g(connectivityManager)) ? (l() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f9679a & 3;
    }

    private boolean d(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean e(Context context) {
        PowerManager powerManager = (PowerManager) mf.e(context.getSystemService("power"));
        int i = p54.f25124a;
        return i >= 23 ? powerManager.isDeviceIdleMode() : i < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    private static boolean g(ConnectivityManager connectivityManager) {
        if (p54.f25124a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return true;
        }
    }

    private boolean i(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    public int b(Context context) {
        int iA = a(context);
        if (c() && !d(context)) {
            iA |= 8;
        }
        if (f() && !e(context)) {
            iA |= 4;
        }
        return (!k() || i(context)) ? iA : iA | 16;
    }

    public boolean c() {
        return (this.f9679a & 8) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f9679a == ((Requirements) obj).f9679a;
    }

    public boolean f() {
        return (this.f9679a & 4) != 0;
    }

    public boolean h() {
        return (this.f9679a & 1) != 0;
    }

    public int hashCode() {
        return this.f9679a;
    }

    public boolean k() {
        return (this.f9679a & 16) != 0;
    }

    public boolean l() {
        return (this.f9679a & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9679a);
    }
}
