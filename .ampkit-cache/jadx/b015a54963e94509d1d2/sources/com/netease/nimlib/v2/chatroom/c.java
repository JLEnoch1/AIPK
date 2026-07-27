package com.netease.nimlib.v2.chatroom;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<com.netease.nimlib.v2.chatroom.a> f16978a = new SparseArray<>();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f16979a = new c();
    }

    public static c a() {
        return a.f16979a;
    }

    public synchronized void a(int i, com.netease.nimlib.v2.chatroom.a aVar) {
        f16978a.put(i, aVar);
    }

    public synchronized com.netease.nimlib.v2.chatroom.a a(int i) {
        return f16978a.get(i);
    }
}
