package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.netease.nimlib.sdk.SDKOptions;

/* JADX INFO: loaded from: classes5.dex */
class ap implements ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f19276a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f262a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ServiceConnection f263a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f261a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile String f265a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private volatile boolean f266b = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f19277b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f264a = new Object();

    private class a implements ServiceConnection {
        private a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                ap.this.f265a = b.a(iBinder);
                ap.this.f266b = b.m230a(iBinder);
                ap.this.b();
                ap.this.f261a = 2;
                synchronized (ap.this.f264a) {
                    try {
                        ap.this.f264a.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                ap.this.b();
                ap.this.f261a = 2;
                synchronized (ap.this.f264a) {
                    try {
                        ap.this.f264a.notifyAll();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                ap.this.b();
                ap.this.f261a = 2;
                synchronized (ap.this.f264a) {
                    try {
                        ap.this.f264a.notifyAll();
                    } catch (Exception unused4) {
                    }
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private static class b {
        static String a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        static boolean m230a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public ap(Context context) {
        this.f262a = context;
        a();
    }

    private static String a(Context context) {
        String string;
        String string2;
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                string2 = context.createDeviceProtectedStorageContext().getSharedPreferences("aaid", 0).getString("aaid", null);
                if (string2 != null) {
                    return string2;
                }
            } else {
                string2 = null;
            }
        } catch (Exception unused) {
        }
        try {
            string = context.getSharedPreferences("aaid", 0).getString("aaid", null);
        } catch (Exception unused2) {
            str = string2;
            string = str;
        }
        return string == null ? "" : string;
    }

    private void a() {
        boolean zBindService;
        this.f263a = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            zBindService = this.f262a.bindService(intent, this.f263a, 1);
        } catch (Exception unused) {
            zBindService = false;
        }
        this.f261a = zBindService ? 1 : 2;
    }

    private void a(String str) {
        if (this.f261a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f264a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m148a("huawei's " + str + " wait...");
                this.f264a.wait(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m226a(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z = (packageInfo.applicationInfo.flags & 1) != 0;
            f19276a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ServiceConnection serviceConnection = this.f263a;
        if (serviceConnection != null) {
            try {
                this.f262a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo227a() {
        return null;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo228a() {
        return f19276a;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String mo229b() {
        a("getOAID");
        return this.f265a;
    }

    @Override // com.xiaomi.push.ar
    public String c() {
        return null;
    }

    @Override // com.xiaomi.push.ar
    public String d() {
        if (this.f19277b == null) {
            synchronized (this) {
                if (this.f19277b == null) {
                    this.f19277b = a(this.f262a);
                }
            }
        }
        return this.f19277b;
    }
}
