package com.vivo.push.e;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f19088a = {"com.vivo.pushservice", "com.vivo.pushdemo.test", "com.vivo.sdk.test", "com.vivo.hybrid"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f19089b;

    /* JADX INFO: renamed from: com.vivo.push.e.a$a, reason: collision with other inner class name */
    private static class C0662a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f19090a = new a(0);
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    public static a a() {
        return C0662a.f19090a;
    }

    public final ArrayList<String> b() {
        return new ArrayList<>(this.f19089b);
    }

    public final boolean c() {
        ArrayList<String> arrayList = this.f19089b;
        return (arrayList == null || arrayList.size() == 0) ? false : true;
    }

    private a() {
        this.f19089b = null;
        this.f19089b = new ArrayList<>();
    }
}
