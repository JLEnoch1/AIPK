package com.netease.nimlib.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.util.Log;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import com.netease.nimlib.c;
import com.netease.nimlib.d;
import com.netease.nimlib.ipc.e;
import com.netease.nimlib.k;
import com.netease.nimlib.o.aa;
import com.netease.nimlib.o.w;
import com.netease.nimlib.push.i;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.auth.LoginInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NimService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f16630a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f16631b = 3;

    private void a(boolean z) {
        com.netease.nimlib.log.c.b.a.O("start NimService onStartForeground " + z);
        if (z) {
            b.a((Service) this);
            com.netease.nimlib.c.b.a.a(this).postDelayed(new Runnable() { // from class: com.netease.nimlib.service.NimService.1
                @Override // java.lang.Runnable
                public void run() {
                    NimService.this.stopForeground(true);
                }
            }, 1000L);
        }
    }

    private static boolean b(Context context) {
        com.netease.nimlib.log.c.b.a.d("NimService", "startForegroundServiceCount:" + f16630a);
        if (!AppForegroundWatcherCompat.isBackground() || !aa.a(context)) {
            return f16630a < f16631b || AppForegroundWatcherCompat.a();
        }
        com.netease.nimlib.log.c.b.a.d("NimService", "android 12 can not startForegroundService in background");
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        e.a("NimService");
        return e.a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.netease.nimlib.log.c.b.a.d("NimService", String.format("onCreate %s", Boolean.valueOf(c.n())));
        if (!c.s()) {
            com.netease.nimlib.b bVarA = a();
            if (bVarA == null) {
                i.a(this);
                return;
            }
            LoginInfo loginInfoA = bVarA.a();
            SDKOptions sDKOptionsB = bVarA.b();
            if (sDKOptionsB == null) {
                i.a(this);
                return;
            } else {
                Log.i("core", "config in nim service");
                c.a(this, loginInfoA, sDKOptionsB, true, false);
            }
        }
        c.a("NimService");
        k.a(true);
        b.b(this);
        com.netease.nimlib.log.c.b.a.O("nim service startup");
    }

    @Override // android.app.Service
    public void onDestroy() {
        com.netease.nimlib.log.c.b.a.O("NimService onDestroy");
        k.a(false);
        super.onDestroy();
        com.netease.nimlib.log.c.b.a.b();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        e.a("NimService");
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int intExtra = -1;
        if (intent != null) {
            intExtra = intent.getIntExtra("EXTRA_FROM", -1);
            if (aa.a()) {
                a(intent.getBooleanExtra("EXTRA_FOREGROUND", false));
            }
        }
        com.netease.nimlib.log.c.b.a.O("NimService onStartCommand from#" + intExtra + " flags#" + i + " startId#" + i2);
        if (intExtra != 2) {
            NimReceiver.a(this);
        }
        if (intExtra == 1) {
            e.a("NimService");
        }
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return true;
    }

    public static boolean a(Context context, int i) {
        com.netease.nimlib.log.c.b.a.O("start NimService from " + i);
        Log.i("NimService", "start NimService context = " + context);
        if (context == null) {
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) b());
        intent.putExtra("EXTRA_FROM", i);
        try {
            context.startService(intent);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("service", "start NimService error: " + th);
            if (!aa.a() || !c.f().enableForegroundService) {
                return false;
            }
            try {
                if (!b(context)) {
                    return false;
                }
                com.netease.nimlib.log.c.b.a.O("startForegroundService NimService from " + i);
                intent.putExtra("EXTRA_FOREGROUND", true);
                context.startForegroundService(intent);
                f16630a = f16630a + 1;
            } catch (Throwable th2) {
                com.netease.nimlib.log.c.b.a.d("service", "startForegroundService NimService error: " + th2);
                return false;
            }
        }
        return true;
    }

    public static Class b() {
        com.netease.nimlib.log.c.b.a.d("NimService", String.format("getNimServiceClass %s %s", Boolean.valueOf(c.n()), Boolean.valueOf(c.t())));
        if (c.n() && !c.t()) {
            d.a(com.netease.nimlib.e.a());
        }
        return c.n() ? NimServiceV2.class : NimService.class;
    }

    public com.netease.nimlib.b a() {
        try {
            Cursor cursorQuery = getContentResolver().query(Uri.parse(String.format("content://%s/string/%s/%s", getPackageName() + ".ipc.provider.preference", "PARAMS", "KEY_GET_LOGIN_INFO_AND_SDK_OPTIONS")), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(0);
                cursorQuery.close();
                if (w.a((CharSequence) string)) {
                    return null;
                }
                return com.netease.nimlib.b.a(new JSONObject(string));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) b());
        intent.putExtra("EXTRA_FROM", 0);
        return intent;
    }
}
