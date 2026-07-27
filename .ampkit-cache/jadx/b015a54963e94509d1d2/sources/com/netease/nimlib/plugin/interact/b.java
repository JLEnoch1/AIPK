package com.netease.nimlib.plugin.interact;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Class<? extends com.netease.nimlib.plugin.interact.a>, com.netease.nimlib.plugin.interact.a> f15902a = new HashMap(2);

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f15903a = new b();
    }

    public synchronized void a(Class<? extends com.netease.nimlib.plugin.interact.a> cls, Class<? extends com.netease.nimlib.plugin.interact.a> cls2) {
        try {
            this.f15902a.put(cls, cls2.newInstance());
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.b.z("can't new instance ChatRoomInteract, e=" + th.getMessage());
        }
    }

    public synchronized <T> T a(Class<? extends com.netease.nimlib.plugin.interact.a> cls) {
        T t;
        t = (T) this.f15902a.get(cls);
        if (t == null) {
            t = null;
        }
        return t;
    }

    public static b a() {
        return a.f15903a;
    }
}
