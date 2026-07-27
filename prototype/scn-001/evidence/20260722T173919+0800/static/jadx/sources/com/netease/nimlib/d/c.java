package com.netease.nimlib.d;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends b {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f15030a = new c();
    }

    private static void c(boolean z) {
        a("ipc_ack", z);
    }

    public static c f() {
        return a.f15030a;
    }

    private void g() {
        this.f15027a = i();
        this.f15028b = j();
        this.f15029c = k();
        this.d = l();
        com.netease.nimlib.log.c.b.a.d(e(), "read sdk config from SP, " + toString());
    }

    private void h() {
        a(this.f15027a);
        b(this.f15028b);
        c(this.f15029c);
        d(this.d);
        com.netease.nimlib.log.c.b.a.d(e(), "write sdk config to SP, " + toString());
    }

    private static boolean i() {
        return a("loc");
    }

    private static boolean j() {
        return a("wifi");
    }

    private static boolean k() {
        return a("ipc_ack");
    }

    private static boolean l() {
        return a("self_kill");
    }

    private static SharedPreferences m() {
        return com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_CONFIG_STRATEGY_" + com.netease.nimlib.c.d(), 0);
    }

    @Override // com.netease.nimlib.d.b
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // com.netease.nimlib.d.b
    public /* bridge */ /* synthetic */ boolean b() {
        return super.b();
    }

    @Override // com.netease.nimlib.d.b
    String c() {
        return "push";
    }

    @Override // com.netease.nimlib.d.b
    public /* bridge */ /* synthetic */ String d() {
        return super.d();
    }

    @Override // com.netease.nimlib.d.b
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private c() {
        g();
    }

    private static void b(boolean z) {
        a("wifi", z);
    }

    private static void d(boolean z) {
        a("self_kill", z);
    }

    public void a(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z6 = true;
            if (!jSONObject.has("loc") || (z5 = jSONObject.getBoolean("loc")) == this.f15027a) {
                z = false;
            } else {
                this.f15027a = z5;
                z = true;
            }
            if (jSONObject.has("wifi") && (z4 = jSONObject.getBoolean("wifi")) != this.f15028b) {
                this.f15028b = z4;
                z = true;
            }
            if (jSONObject.has("ipc_ack") && (z3 = jSONObject.getBoolean("ipc_ack")) != this.f15029c) {
                this.f15029c = z3;
                z = true;
            }
            if (!jSONObject.has("self_kill") || (z2 = jSONObject.getBoolean("self_kill")) == this.d) {
                z6 = z;
            } else {
                this.d = z2;
            }
            com.netease.nimlib.log.c.b.a.d(e(), "read sdk config from lbs, " + toString() + ", changed=" + z6);
            if (z6) {
                h();
                com.netease.nimlib.ipc.e.d();
                com.netease.nimlib.log.c.b.a.d(e(), "notify sdk config to UI...");
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(e(), "read sdk config from lbs error, e=" + th.getMessage());
        }
    }

    private static void a(boolean z) {
        a("loc", z);
    }

    private static void a(String str, boolean z) {
        SharedPreferences.Editor editorEdit = m().edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    private static boolean a(String str) {
        return m().getBoolean(str, true);
    }
}
