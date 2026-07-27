package com.mob.mgs.impl;

import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f13696a = new e();

    private e() {
    }

    public static e a() {
        return f13696a;
    }

    public void b(String str) {
        MobLog.getInstance().d("[MC][MGS]" + str, new Object[0]);
    }

    public void a(String str) {
        MobLog.getInstance().d("[MC][MGS]" + str, new Object[0]);
    }

    public void b(Throwable th) {
        MobLog.getInstance().e(th, "[MC][MGS]", new Object[0]);
    }

    public void a(Throwable th) {
        MobLog.getInstance().d(th, "[MC][MGS]", new Object[0]);
    }

    public void a(String str, Throwable th) {
        MobLog.getInstance().d(th, "[MC][MGS] " + str, new Object[0]);
    }
}
