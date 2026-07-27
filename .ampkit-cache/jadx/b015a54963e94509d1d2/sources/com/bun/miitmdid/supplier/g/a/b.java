package com.bun.miitmdid.supplier.g.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f7976a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f7977b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f7978c;
    private static a d;
    private static c e;
    private static c f;
    private static c g;
    private static Object h = new Object();
    private static HandlerThread i;
    private static Handler j;
    private static String k;
    private static String l;
    private static String m;
    private static String n;

    /* JADX INFO: renamed from: com.bun.miitmdid.supplier.g.a.b$1, reason: invalid class name */
    static class AnonymousClass1 extends Handler {
        AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public native void handleMessage(Message message);
    }

    private b() {
    }

    public static native b a(Context context);

    public static native String a(String str, String str2);

    private static native void a(Context context, int i2, String str);

    private native void b(int i2, String str);

    static native /* synthetic */ String c(String str);

    public static native void c();

    static native /* synthetic */ a d();

    static native /* synthetic */ Object e();

    private static native void f();

    public native String a(String str);

    public native void a(int i2, String str);

    public native boolean a();

    public native String b();

    public native String b(String str);
}
