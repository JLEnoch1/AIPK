package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.netease.nimlib.sdk.SDKOptions;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes5.dex */
class as implements ar, InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[][] f19279a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f269a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Class f271a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f19280b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Method f273a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Method f274b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Method f19281c = null;
    private Method d = null;
    private Method e = null;
    private Method f = null;
    private Method g = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f272a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f267a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile long f268a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile a f270a = null;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Boolean f275a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f19283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f19284c;
        String d;

        private a() {
            this.f275a = null;
            this.f276a = null;
            this.f19283b = null;
            this.f19284c = null;
            this.d = null;
        }

        boolean a() {
            if (!TextUtils.isEmpty(this.f276a) || !TextUtils.isEmpty(this.f19283b) || !TextUtils.isEmpty(this.f19284c) || !TextUtils.isEmpty(this.d)) {
                this.f275a = Boolean.TRUE;
            }
            return this.f275a != null;
        }
    }

    public as(Context context) {
        this.f269a = context.getApplicationContext();
        a(context);
        b(context);
    }

    private static Class<?> a(Context context, String str) {
        try {
            return t.a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static <T> T a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            T t = (T) method.invoke(obj, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a() {
        synchronized (this.f272a) {
            try {
                this.f272a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    private void a(Context context) {
        Class<?> clsA = a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i = 0;
        while (true) {
            String[][] strArr = f19279a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            Class<?> clsA2 = a(context, strArr2[0]);
            Class<?> clsA3 = a(context, strArr2[1]);
            if (clsA2 != null && clsA3 != null) {
                b("found class in index " + i);
                cls2 = clsA3;
                cls = clsA2;
                break;
            }
            i++;
            cls2 = clsA3;
            cls = clsA2;
        }
        this.f271a = clsA;
        this.f273a = a(clsA, "InitSdk", (Class<?>[]) new Class[]{Context.class, cls});
        this.f19280b = cls;
        this.f274b = a(cls2, "getUDID", (Class<?>[]) new Class[0]);
        this.f19281c = a(cls2, "getOAID", (Class<?>[]) new Class[0]);
        this.d = a(cls2, "getVAID", (Class<?>[]) new Class[0]);
        this.e = a(cls2, "getAAID", (Class<?>[]) new Class[0]);
        this.f = a(cls2, "isSupported", (Class<?>[]) new Class[0]);
        this.g = a(cls2, "shutDown", (Class<?>[]) new Class[0]);
    }

    private void a(String str) {
        if (this.f270a != null) {
            return;
        }
        long j = this.f268a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
        int i = this.f267a;
        if (jElapsedRealtime > SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL && i < 3) {
            synchronized (this.f272a) {
                if (this.f268a == j && this.f267a == i) {
                    b("retry, current count is " + i);
                    this.f267a = this.f267a + 1;
                    b(this.f269a);
                    j = this.f268a;
                    jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
                }
            }
        }
        if (this.f270a != null || j < 0 || jElapsedRealtime > SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f272a) {
            if (this.f270a == null) {
                try {
                    b(str + " wait...");
                    this.f272a.wait(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
                } catch (Exception unused) {
                }
            }
        }
    }

    private static boolean a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }

    private void b(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = -jElapsedRealtime;
        Class cls = this.f19280b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                a(this.f273a, this.f271a.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.f19280b}, this));
            } catch (Throwable th) {
                b("call init sdk error:" + th);
                jElapsedRealtime = j;
            }
        } else {
            jElapsedRealtime = j;
        }
        this.f268a = jElapsedRealtime;
    }

    private static void b(String str) {
        com.xiaomi.channel.commonutils.logger.b.m148a("mdid:" + str);
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public String mo227a() {
        a("getUDID");
        if (this.f270a == null) {
            return null;
        }
        return this.f270a.f276a;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public boolean mo228a() {
        a("isSupported");
        return this.f270a != null && Boolean.TRUE.equals(this.f270a.f275a);
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: b */
    public String mo229b() {
        a("getOAID");
        if (this.f270a == null) {
            return null;
        }
        return this.f270a.f19283b;
    }

    @Override // com.xiaomi.push.ar
    public String c() {
        a("getVAID");
        if (this.f270a == null) {
            return null;
        }
        return this.f270a.f19284c;
    }

    @Override // com.xiaomi.push.ar
    public String d() {
        a("getAAID");
        if (this.f270a == null) {
            return null;
        }
        return this.f270a.d;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f268a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            a aVar = new a();
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (obj2 != null && !a(obj2)) {
                    aVar.f276a = (String) a(this.f274b, obj2, new Object[0]);
                    aVar.f19283b = (String) a(this.f19281c, obj2, new Object[0]);
                    aVar.f19284c = (String) a(this.d, obj2, new Object[0]);
                    aVar.d = (String) a(this.e, obj2, new Object[0]);
                    aVar.f275a = (Boolean) a(this.f, obj2, new Object[0]);
                    a(this.g, obj2, new Object[0]);
                    if (aVar.a()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("has get succ, check duplicate:");
                        sb.append(this.f270a != null);
                        b(sb.toString());
                        synchronized (as.class) {
                            if (this.f270a == null) {
                                this.f270a = aVar;
                            }
                        }
                    }
                }
                i++;
            }
        }
        a();
        return null;
    }
}
