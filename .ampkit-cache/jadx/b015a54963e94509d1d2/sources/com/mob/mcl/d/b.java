package com.mob.mcl.d;

import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f13632a = new b();

    private b() {
    }

    public static b a() {
        return f13632a;
    }

    public void b(String str) {
        MobLog.getInstance().d("[MC][MCL]" + str, new Object[0]);
    }

    public void a(String str) {
        MobLog.getInstance().d("[MC][MCL]" + str, new Object[0]);
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][MCL]");
    }

    public void a(String str, Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][MCL] " + str);
    }
}
