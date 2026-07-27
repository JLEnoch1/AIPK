package com.netease.nimlib.search;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.l;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f16623a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16624a = new b();
    }

    public static b g() {
        return a.f16624a;
    }

    public boolean a() {
        return f();
    }

    public void b() {
        if (f()) {
            e().a();
        }
    }

    public void c() {
        if (f()) {
            e().c();
        }
    }

    public void d() {
        if (f()) {
            e().d();
        }
    }

    public l e() {
        return this.f16623a;
    }

    public boolean f() {
        return this.f16623a != null;
    }

    public void a(long j) {
        if (f()) {
            e().a(j);
        }
    }

    public void a(SessionTypeEnum sessionTypeEnum, String str) {
        if (f()) {
            e().a(sessionTypeEnum, str);
        }
    }

    public void a(SessionTypeEnum sessionTypeEnum, String str, long j, long j2) {
        if (f()) {
            e().a(sessionTypeEnum, str, j, j2);
        }
    }

    public synchronized void a(l lVar) {
        this.f16623a = lVar;
    }
}
