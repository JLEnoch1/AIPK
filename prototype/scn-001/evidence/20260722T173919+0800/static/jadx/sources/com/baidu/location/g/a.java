package com.baidu.location.g;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LLSInterface;
import com.baidu.location.b.aa;
import com.baidu.location.b.b;
import com.baidu.location.b.c;
import com.baidu.location.b.e;
import com.baidu.location.b.k;
import com.baidu.location.b.o;
import com.baidu.location.b.v;
import com.baidu.location.b.w;
import com.baidu.location.b.y;
import com.baidu.location.b.z;
import com.baidu.location.e.d;
import com.baidu.location.f;
import com.baidu.location.h.i;
import com.baidu.location.indoor.h;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class a extends Service implements LLSInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static HandlerC0074a f4338a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f4339c;
    private static long g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Messenger f4340b = null;
    private Looper d = null;
    private HandlerThread e = null;
    private boolean f = true;
    private int h = 0;
    private boolean i = true;

    /* JADX INFO: renamed from: com.baidu.location.g.a$a, reason: collision with other inner class name */
    public static class HandlerC0074a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<a> f4343a;

        public HandlerC0074a(Looper looper, a aVar) {
            super(looper);
            this.f4343a = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            a aVar = this.f4343a.get();
            if (aVar == null) {
                return;
            }
            if (f.isServing) {
                int i = message.what;
                if (i == 11) {
                    aVar.a(message);
                } else if (i == 12) {
                    aVar.b(message);
                } else if (i == 15) {
                    aVar.c(message);
                } else if (i == 22) {
                    o.c().b(message);
                } else if (i == 28) {
                    o.c().a(true, true);
                } else if (i == 41) {
                    o.c().j();
                } else if (i == 114) {
                    Object obj = message.obj;
                    if (obj != null) {
                        h.a().a((Bundle) obj);
                    }
                } else if (i == 401) {
                    try {
                        message.getData();
                    } catch (Exception unused) {
                    }
                } else if (i == 406) {
                    k.a().e();
                } else if (i != 705) {
                    switch (i) {
                        case 110:
                            h.a().c();
                            break;
                        case 111:
                            h.a().d();
                            break;
                        case 112:
                            h.a().b();
                            break;
                    }
                } else {
                    b.a().a(message.getData().getBoolean("foreground"));
                }
            }
            if (message.what == 1) {
                aVar.d();
            }
            if (message.what == 0) {
                aVar.c();
            }
            super.handleMessage(message);
        }
    }

    public static Handler a() {
        return f4338a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        b.a().a(message);
        d.a();
        com.baidu.location.c.d.a().d();
    }

    public static long b() {
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        b.a().b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.baidu.location.c.d.a().b();
        com.baidu.location.h.b.a();
        e.a().a(f.getServiceContext());
        c.a().b(false);
        c.a().c();
        try {
            z.a().e();
        } catch (Exception unused) {
        }
        k.a().b();
        com.baidu.location.f.d.a().b();
        com.baidu.location.f.f.a().b();
        com.baidu.location.f.f.a().a(f.getServiceContext());
        o.c().d();
        com.baidu.location.e.a.a().c();
        com.baidu.location.c.c.a().b();
        com.baidu.location.c.e.a().b();
        com.baidu.location.c.a.a().b();
        this.h = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        b.a().c(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.baidu.location.f.d.a().e();
        if (this.i) {
            d.a().n();
        }
        z.a().f();
        com.baidu.location.c.d.a().c();
        com.baidu.location.c.c.a().c();
        com.baidu.location.c.b.a().c();
        com.baidu.location.c.a.a().c();
        com.baidu.location.b.f.a().b();
        com.baidu.location.f.f.a().d();
        o.c().e();
        h.a().d();
        k.a().c();
        if (this.i) {
            y.d();
        }
        b.a().b();
        try {
            w.a().d();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.h = 4;
        if (this.f) {
            return;
        }
        Process.killProcess(Process.myPid());
    }

    @Override // com.baidu.location.LLSInterface
    public double getVersion() {
        return 9.520999908447266d;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public IBinder onBind(Intent intent) {
        boolean z;
        String string;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            com.baidu.location.h.b.h = extras.getString("key");
            com.baidu.location.h.b.g = extras.getString("sign");
            this.f = extras.getBoolean("kill_process");
            z = extras.getBoolean("cache_exception");
            string = extras.getString("auth_key");
            i.aY = extras.getString("proxyHost");
            i.aZ = extras.getInt("proxyPort");
            i.ba = extras.getString("username");
            i.bb = extras.getString("password");
        } else {
            z = false;
            string = null;
        }
        if (string != null) {
            com.baidu.location.a.a.a().a(f.getServiceContext(), string);
        }
        if (!TextUtils.isEmpty(i.aY) && i.aZ != -1) {
            LBSAuthManager.getInstance(f.getServiceContext()).setProxy(i.aY, i.aZ);
        }
        if (!TextUtils.isEmpty(i.ba) && !TextUtils.isEmpty(i.bb)) {
            LBSAuthManager.getInstance(f.getServiceContext()).setHttpProxyUsernameAndPassword(i.ba, i.bb);
        }
        com.baidu.location.a.a.a().a(f.getServiceContext());
        if (!z) {
            Thread.setDefaultUncaughtExceptionHandler(com.baidu.location.c.e.a());
        }
        return this.f4340b.getBinder();
    }

    @Override // com.baidu.location.LLSInterface
    public void onCreate(Context context) {
        aa.a().a(context);
        LBSAuthManager.getInstance(f.getServiceContext()).setPrivacyMode(true);
        try {
            i.aw = context.getPackageName();
        } catch (Exception unused) {
        }
        g = System.currentTimeMillis();
        HandlerThread handlerThreadA = v.a();
        this.e = handlerThreadA;
        if (handlerThreadA != null) {
            this.d = handlerThreadA.getLooper();
        }
        f4338a = this.d == null ? new HandlerC0074a(Looper.getMainLooper(), this) : new HandlerC0074a(this.d, this);
        f4339c = System.currentTimeMillis();
        this.f4340b = new Messenger(f4338a);
        f4338a.sendEmptyMessage(0);
        this.h = 1;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onDestroy() {
        try {
            f4338a.sendEmptyMessage(1);
        } catch (Exception unused) {
            Log.d("baidu_location_service", "baidu location service stop exception...");
            this.i = false;
            d();
            Process.killProcess(Process.myPid());
        }
        this.h = 3;
        Handler handler = new Handler(Looper.getMainLooper());
        final WeakReference weakReference = new WeakReference(this);
        handler.postDelayed(new Runnable() { // from class: com.baidu.location.g.a.1
            @Override // java.lang.Runnable
            public void run() {
                a aVar = (a) weakReference.get();
                if (aVar == null || aVar.h != 3) {
                    return;
                }
                Log.d("baidu_location_service", "baidu location service force stopped ...");
                aVar.i = false;
                aVar.d();
            }
        }, 1000L);
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service, com.baidu.location.LLSInterface
    public void onTaskRemoved(Intent intent) {
        Log.d("baidu_location_service", "baidu location service remove task...");
    }

    @Override // com.baidu.location.LLSInterface
    public boolean onUnBind(Intent intent) {
        return false;
    }
}
