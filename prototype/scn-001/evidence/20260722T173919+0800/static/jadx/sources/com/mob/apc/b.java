package com.mob.apc;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.mob.apc.a.f;
import com.mob.tools.utils.e;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f13223a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f13224b;

    public interface a {
        HashMap<String, Object> a(int i, String str);

        boolean a(String str);
    }

    /* JADX INFO: renamed from: com.mob.apc.b$b, reason: collision with other inner class name */
    public interface InterfaceC0497b {
        com.mob.apc.a a(String str, com.mob.apc.a aVar, long j);
    }

    public interface c {
        void a(Bundle bundle);
    }

    static {
        f.a().b("APC : 2021.11.07", new Object[0]);
    }

    public static void a(Context context) {
        f13224b = context.getApplicationContext();
    }

    public static Context a() {
        return f13224b;
    }

    public static void a(String str, InterfaceC0497b interfaceC0497b) {
        f13223a = true;
        com.mob.apc.a.c.a().a(str, interfaceC0497b);
    }

    public static com.mob.apc.a a(int i, String str, String str2, com.mob.apc.a aVar, long j) throws Throwable {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            return com.mob.apc.a.c.a().a(i, str, str2, aVar, j);
        }
        f.a().b("[sendMessage] not allow main thread to invoke", new Object[0]);
        throw new APCException("not allow main thread to invoke");
    }

    public static void a(e<List<String>> eVar) {
        com.mob.apc.a.c.a().a(eVar);
    }

    public static void a(c cVar) {
        com.mob.apc.a.c.a().a(cVar);
    }

    public static void a(a aVar) {
        com.mob.apc.a.c.a().a(aVar);
    }
}
