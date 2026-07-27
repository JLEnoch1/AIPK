package com.mob.commons.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.mob.tools.MobLog;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f13342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f13343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13344c = false;
    private String d = null;
    private int e = 0;

    private class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f13345a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BlockingQueue<IBinder> f13347c;

        private a() {
            this.f13345a = false;
            this.f13347c = new LinkedBlockingQueue();
        }

        public IBinder a(long j) throws InterruptedException {
            if (this.f13345a) {
                throw new IllegalStateException();
            }
            this.f13345a = true;
            BlockingQueue<IBinder> blockingQueue = this.f13347c;
            if (j <= 0) {
                j = 1500;
            }
            return blockingQueue.poll(j, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f13347c.put(iBinder);
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f13348a;
    }

    public h(Context context) {
        this.f13342a = context;
        this.f13343b = context.getPackageName();
    }

    private synchronized void e() {
        if (this.f13344c) {
            return;
        }
        if (a(a()) || this.e >= 4) {
            this.f13344c = true;
        }
    }

    protected Intent a() {
        return null;
    }

    protected b a(IBinder iBinder) {
        return null;
    }

    protected synchronized void a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.d = str;
            }
        }
    }

    protected b b() {
        return null;
    }

    protected long c() {
        return ((((long) (this.e - 1)) * 2) + 2) * 1000;
    }

    public synchronized String d() {
        e();
        return this.d;
    }

    private synchronized boolean a(Intent intent) {
        boolean z;
        b bVarB;
        z = true;
        this.e++;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            bVarB = b();
            if (bVarB == null) {
                bVarB = a(this.f13342a, intent);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (bVarB != null) {
            this.d = bVarB.f13348a;
        } else {
            z = false;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        MobLog.getInstance().d("oa use time: " + jElapsedRealtime2, new Object[0]);
        return z;
    }

    protected String a(String str, IBinder iBinder, String str2, int i, String... strArr) {
        Parcel parcelObtain;
        Parcel parcelObtain2;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
            } catch (Throwable th) {
                th = th;
                parcelObtain2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            parcelObtain = null;
            parcelObtain2 = null;
        }
        try {
            parcelObtain.writeInterfaceToken(str2);
            if (strArr != null && strArr.length > 0) {
                for (String str3 : strArr) {
                    parcelObtain.writeString(str3);
                }
            }
            iBinder.transact(i, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            try {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } catch (Throwable unused) {
            }
            return string;
        } catch (Throwable th3) {
            th = th3;
            try {
                MobLog.getInstance().d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
                if (parcelObtain2 != null) {
                    try {
                        parcelObtain2.recycle();
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
                return null;
            } finally {
                if (parcelObtain2 != null) {
                    try {
                        parcelObtain2.recycle();
                    } catch (Throwable unused3) {
                    }
                }
                if (parcelObtain != null) {
                    parcelObtain.recycle();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #5 {all -> 0x005e, blocks: (B:22:0x0056, B:24:0x005b), top: B:35:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int a(java.lang.String r4, android.os.IBinder r5, java.lang.String r6, int r7) throws java.lang.Throwable {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            android.os.Parcel r2 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L26
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r2.writeInterfaceToken(r6)     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r5.transact(r7, r2, r1, r0)     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r1.readException()     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r1.recycle()     // Catch: java.lang.Throwable -> L1d
            r2.recycle()     // Catch: java.lang.Throwable -> L1d
        L1d:
            return r4
        L1e:
            r4 = move-exception
            goto L54
        L20:
            r5 = r1
            r1 = r2
            goto L27
        L23:
            r4 = move-exception
            r2 = r1
            goto L54
        L26:
            r5 = r1
        L27:
            com.mob.tools.log.NLog r6 = com.mob.tools.MobLog.getInstance()     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = "getIntValue: "
            r7.append(r2)     // Catch: java.lang.Throwable -> L51
            r7.append(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = " failed! (remoteException)"
            r7.append(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L51
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L51
            r6.d(r4, r7)     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L4b
            r5.recycle()     // Catch: java.lang.Throwable -> L50
        L4b:
            if (r1 == 0) goto L50
            r1.recycle()     // Catch: java.lang.Throwable -> L50
        L50:
            return r0
        L51:
            r4 = move-exception
            r2 = r1
            r1 = r5
        L54:
            if (r1 == 0) goto L59
            r1.recycle()     // Catch: java.lang.Throwable -> L5e
        L59:
            if (r2 == 0) goto L5e
            r2.recycle()     // Catch: java.lang.Throwable -> L5e
        L5e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.b.h.a(java.lang.String, android.os.IBinder, java.lang.String, int):int");
    }

    private b a(Context context, Intent intent) throws Throwable {
        boolean zBindService;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a aVar = new a();
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    zBindService = context.bindService(intent, aVar, 513);
                } else {
                    zBindService = context.bindService(intent, aVar, 1);
                }
                if (intent != null && zBindService) {
                    long jC = c();
                    MobLog.getInstance().d("wte " + jC, new Object[0]);
                    IBinder iBinderA = aVar.a(c());
                    if (iBinderA != null) {
                        return a(iBinderA);
                    }
                    throw new Throwable("get binder " + intent.getComponent() + " failed!");
                }
                StringBuilder sb = new StringBuilder();
                sb.append("bind service ");
                sb.append(intent == null ? "null" : intent.getComponent());
                sb.append(" failed!");
                throw new Throwable(sb.toString());
            } finally {
                try {
                    context.unbindService(aVar);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
        }
        throw new Throwable("unable to invoke in main thread!");
    }
}
