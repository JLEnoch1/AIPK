package com.beizi.ad.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.beizi.ad.internal.i.f;
import com.beizi.ad.lance.a.r;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static boolean F = false;
    private static boolean G = false;
    public static String g = null;
    public static String h = "";
    public static String i = "";
    private static String m = "USED_AD_UNIT_IDS_KEY";
    private static h n = null;
    private static String o = "BeiZiImpl";
    private DisplayMetrics B;
    private com.beizi.ad.internal.i.f E;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<String> f6572c;
    public Context j;
    public float k;
    public float l;
    private boolean w;
    private boolean x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6570a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6571b = null;
    public boolean d = false;
    public String e = "";
    public HashMap<String, String> f = new HashMap<>();
    private HashSet<String> p = new HashSet<>();
    private HashSet<String> q = new HashSet<>();
    private HashSet<String> r = new HashSet<>();
    private HashSet<String> s = new HashSet<>();
    private HashSet<String> t = new HashSet<>();
    private HashSet<String> u = new HashSet<>();
    private int v = -1;
    private Handler y = new Handler(Looper.getMainLooper()) { // from class: com.beizi.ad.internal.h.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
        }
    };
    private Handler z = null;
    private HandlerThread A = null;
    private boolean C = false;
    private boolean D = false;
    private int H = 0;
    private List<b> I = new ArrayList();

    /* JADX INFO: renamed from: com.beizi.ad.internal.h$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6575a;

        static {
            int[] iArr = new int[k.values().length];
            f6575a = iArr;
            try {
                iArr[k.SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6575a[k.BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6575a[k.INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6575a[k.NATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6575a[k.REWARDEDVIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static /* synthetic */ int a(h hVar) {
        int i2 = hVar.H;
        hVar.H = i2 + 1;
        return i2;
    }

    static /* synthetic */ int c(h hVar) {
        int i2 = hVar.H;
        hVar.H = i2 - 1;
        return i2;
    }

    private com.beizi.ad.internal.i.f q() {
        Context context = this.j;
        if (context == null) {
            return null;
        }
        return new f.a(context).a(52428800L).a();
    }

    private void r() {
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(objInvoke, true);
        } catch (Throwable unused) {
        }
    }

    public Context e() {
        return this.j;
    }

    public String f() {
        String strB = com.beizi.ad.lance.a.b.b("aHR0cDovL2FwaS5odHAuYWQtc2NvcGUuY29tLmNuOjQ1NjAw");
        return TextUtils.isEmpty(strB) ? "" : this.f6570a ? strB.replace("http:", "https:") : strB;
    }

    public float g() {
        return this.k;
    }

    public float h() {
        return this.l;
    }

    public float i() {
        return Math.max(this.k, this.l);
    }

    public DisplayMetrics j() {
        return this.B;
    }

    public HashSet<String> k() {
        return this.u;
    }

    public String l() {
        if (!TextUtils.isEmpty(this.f6571b)) {
            return this.f6571b;
        }
        return f() + "/mb/sdk0/json";
    }

    public void m() {
        try {
            ((Application) this.j.getApplicationContext()).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.beizi.ad.internal.h.2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    Log.e("openDeeplink", "count:" + h.this.H + ";onActivityDestroyed" + activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    try {
                        if (h.this.I == null || h.this.I.size() <= 0) {
                            return;
                        }
                        Iterator it = h.this.I.iterator();
                        while (it.hasNext()) {
                            b bVar = (b) it.next();
                            if (bVar != null) {
                                bVar.b();
                            }
                            it.remove();
                        }
                        h.this.I.clear();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    h.a(h.this);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    try {
                        h.c(h.this);
                        if (h.this.H < 0) {
                            h.this.H = 0;
                        }
                        if (h.this.H != 0 || h.this.I == null || h.this.I.size() <= 0) {
                            return;
                        }
                        Iterator it = h.this.I.iterator();
                        while (it.hasNext()) {
                            b bVar = (b) it.next();
                            if (bVar != null) {
                                bVar.a();
                            }
                            it.remove();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> n() {
        return this.f6572c;
    }

    public int o() {
        return this.v;
    }

    public boolean p() {
        if (this.x) {
            return this.w;
        }
        this.x = true;
        boolean zA = r.a();
        this.w = zA;
        return zA;
    }

    public com.beizi.ad.internal.i.f b() {
        if (this.j == null) {
            return null;
        }
        com.beizi.ad.internal.i.f fVar = this.E;
        if (fVar != null) {
            return fVar;
        }
        com.beizi.ad.internal.i.f fVarQ = q();
        this.E = fVarQ;
        return fVarQ;
    }

    public Handler c() {
        if (this.z == null) {
            if (this.A == null) {
                HandlerThread handlerThread = new HandlerThread("BackgroundHandler");
                this.A = handlerThread;
                handlerThread.start();
            }
            this.z = new Handler(this.A.getLooper());
        }
        return this.z;
    }

    public String d() {
        return g;
    }

    public static h a() {
        h hVar;
        synchronized (h.class) {
            if (n == null) {
                n = new h();
            }
            hVar = n;
        }
        return hVar;
    }

    public String b(String str) {
        com.beizi.ad.model.b bVar = new com.beizi.ad.model.b();
        bVar.a(str);
        bVar.b(com.beizi.ad.internal.h.o.a());
        bVar.a(false);
        return new com.beizi.ad.v2.e.b().a(bVar);
    }

    public void a(Context context, String str) {
        synchronized (h.class) {
            try {
                if (context != null) {
                    Log.i("lance", "SDK_VERSION:5.2.1.20");
                    this.j = context.getApplicationContext();
                    try {
                        g = str;
                        com.beizi.ad.internal.a.a.a().b();
                        m();
                    } catch (Throwable unused) {
                    }
                    this.B = context.getResources().getDisplayMetrics();
                    this.D = true;
                    if (Build.VERSION.SDK_INT >= 28) {
                        r();
                    }
                } else {
                    throw new IllegalArgumentException("Context cannot be null.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(k kVar, String str) {
        if (com.beizi.ad.internal.h.o.a(str)) {
            return;
        }
        int i2 = AnonymousClass3.f6575a[kVar.ordinal()];
        if (i2 == 1) {
            this.p.add(str);
            return;
        }
        if (i2 == 2) {
            this.q.add(str);
            return;
        }
        if (i2 == 3) {
            this.r.add(str);
        } else if (i2 == 4) {
            this.s.add(str);
        } else {
            if (i2 != 5) {
                return;
            }
            this.t.add(str);
        }
    }

    public void a(String str) {
        this.f6571b = str;
    }

    public void a(b bVar) {
        this.I.add(bVar);
    }

    public void a(List<String> list) {
        this.f6572c = list;
    }

    public void a(Context context) {
        this.j = context;
    }
}
