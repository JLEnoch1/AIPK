package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.netease.nimlib.sdk.SDKOptions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
class ay implements ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f19291a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f283a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ServiceConnection f284a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f282a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile a f285a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f286a = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f19293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f19294c;
        String d;

        private a() {
            this.f287a = null;
            this.f19293b = null;
            this.f19294c = null;
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b implements ServiceConnection {
        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (ay.this.f285a != null) {
                return;
            }
            new Thread(new ba(this, iBinder)).start();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {
        static String a(IBinder iBinder, String str, String str2, String str3) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str3);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public ay(Context context) {
        this.f283a = context;
        a();
    }

    private void a() {
        boolean zBindService;
        this.f284a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            zBindService = this.f283a.bindService(intent, this.f284a, 1);
        } catch (Exception unused) {
            zBindService = false;
        }
        this.f282a = zBindService ? 1 : 2;
    }

    private void a(String str) {
        if (this.f282a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f286a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m148a("oppo's " + str + " wait...");
                this.f286a.wait(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                f19291a = longVersionCode >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ServiceConnection serviceConnection = this.f284a;
        if (serviceConnection != null) {
            try {
                this.f283a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e() {
        try {
            Signature[] signatureArr = this.f283a.getPackageManager().getPackageInfo(this.f283a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public String mo227a() {
        a("getUDID");
        if (this.f285a == null) {
            return null;
        }
        return this.f285a.f287a;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public boolean mo228a() {
        return f19291a;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: b */
    public String mo229b() {
        a("getOAID");
        if (this.f285a == null) {
            return null;
        }
        return this.f285a.f19293b;
    }

    @Override // com.xiaomi.push.ar
    public String c() {
        a("getVAID");
        if (this.f285a == null) {
            return null;
        }
        return this.f285a.f19294c;
    }

    @Override // com.xiaomi.push.ar
    public String d() {
        a("getAAID");
        if (this.f285a == null) {
            return null;
        }
        return this.f285a.d;
    }
}
