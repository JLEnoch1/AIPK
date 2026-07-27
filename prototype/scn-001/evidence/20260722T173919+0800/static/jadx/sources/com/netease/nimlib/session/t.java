package com.netease.nimlib.session;

import com.netease.nimlib.user.UserInfoDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16733a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f16734a = new t();
    }

    public static t c() {
        return a.f16734a;
    }

    public void a() {
        if (com.netease.nimlib.e.h()) {
            this.f16733a = UserInfoDBHelper.getUpdateTimeTag(com.netease.nimlib.e.b());
            com.netease.nimlib.log.c.b.a.N("SelfUserInfoCache init userInfoTimeTag = " + this.f16733a);
        }
    }

    public long b() {
        return this.f16733a;
    }

    public void a(long j) {
        this.f16733a = j;
    }
}
