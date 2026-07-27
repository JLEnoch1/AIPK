package com.mob.commons.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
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
    */
    protected int a(String str, IBinder iBinder, String str2, int i) throws Throwable {
        Parcel parcelObtain;
        Parcel parcel;
        Parcel parcelObtain2 = null;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
                parcelObtain.writeInterfaceToken(str2);
                iBinder.transact(i, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                int i2 = parcelObtain2.readInt();
                try {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable unused) {
                }
                return i2;
            } catch (RemoteException unused2) {
                parcel = parcelObtain2;
                parcelObtain2 = parcelObtain;
                try {
                    MobLog.getInstance().d("getIntValue: " + str + " failed! (remoteException)", new Object[0]);
                    if (parcel != null) {
                        try {
                            parcel.recycle();
                        } catch (Throwable unused3) {
                            return 0;
                        }
                    }
                    if (parcelObtain2 != null) {
                        parcelObtain2.recycle();
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    parcelObtain = parcelObtain2;
                    parcelObtain2 = parcel;
                    if (parcelObtain2 != null) {
                        try {
                            parcelObtain2.recycle();
                        } catch (Throwable unused4) {
                            throw th;
                        }
                    }
                    if (parcelObtain != null) {
                        parcelObtain.recycle();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (parcelObtain2 != null) {
                }
                if (parcelObtain != null) {
                }
                throw th;
            }
        } catch (RemoteException unused5) {
            parcel = null;
        } catch (Throwable th3) {
            th = th3;
            parcelObtain = null;
        }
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
