package v1;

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
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14085a;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i6) {
            return new c[i6];
        }
    }

    public c(int i6) {
        this.f14085a = (i6 & 2) != 0 ? i6 | 1 : i6;
    }

    private int e(Context context) {
        if (!l()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) com.google.android.exoplayer2.util.a.e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && k(connectivityManager)) ? (o() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f14085a & 3;
    }

    private boolean h(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean i(Context context) {
        PowerManager powerManager = (PowerManager) com.google.android.exoplayer2.util.a.e(context.getSystemService("power"));
        int i6 = s0.f4801a;
        return i6 >= 23 ? powerManager.isDeviceIdleMode() : i6 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    private static boolean k(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        if (s0.f4801a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
    }

    private boolean m(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && c.class == obj.getClass() && this.f14085a == ((c) obj).f14085a;
    }

    public int f(Context context) {
        int iE = e(context);
        if (g() && !h(context)) {
            iE |= 8;
        }
        if (j() && !i(context)) {
            iE |= 4;
        }
        return (!n() || m(context)) ? iE : iE | 16;
    }

    public boolean g() {
        return (this.f14085a & 8) != 0;
    }

    public int hashCode() {
        return this.f14085a;
    }

    public boolean j() {
        return (this.f14085a & 4) != 0;
    }

    public boolean l() {
        return (this.f14085a & 1) != 0;
    }

    public boolean n() {
        return (this.f14085a & 16) != 0;
    }

    public boolean o() {
        return (this.f14085a & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f14085a);
    }
}
