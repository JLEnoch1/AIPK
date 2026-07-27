package com.netease.nimlib.session;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Long> f16673a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final aa f16674a = new aa();
    }

    public boolean a(Long l) {
        return this.f16673a.add(l);
    }

    private aa() {
        this.f16673a = new HashSet();
    }

    public static aa a() {
        return a.f16674a;
    }
}
