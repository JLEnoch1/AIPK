package com.mob.apc.a;

import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f13222a = new f();

    private f() {
    }

    public static f a() {
        return f13222a;
    }

    public void b(String str, Object... objArr) {
        MobLog.getInstance().i("[MC][APC]" + String.format(str, objArr));
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "%s", "[MC][APC]");
    }

    public void a(String str, Object... objArr) {
        MobLog.getInstance().d("[MC][APC]" + String.format(str, objArr), new Object[0]);
    }
}
