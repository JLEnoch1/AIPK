package com.efs.sdk.base.core.d;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ControllerCenter f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f8274c;
    public g d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f8275a = new f(0);
    }

    /* synthetic */ f(byte b2) {
        this();
    }

    public final void a(String str, String str2, String str3) {
        this.d.a(str, str2, str3);
    }

    private f() {
        this.f8272a = new c();
        this.f8274c = new d();
        this.d = new g();
    }

    public final void a(int i) {
        ControllerCenter controllerCenter = this.f8273b;
        if (controllerCenter != null) {
            controllerCenter.send(a("flow_limit", i));
        }
    }

    public final void a(int i, String str) {
        if (this.f8273b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            b bVarA = a("flow_limit_type", i);
            bVarA.put("code", str);
            this.f8273b.send(bVarA);
        }
    }

    public final b a(String str, int i) {
        b bVar = new b("efs_core", str, this.f8272a.f8269c);
        bVar.put("cver", Integer.valueOf(i));
        return bVar;
    }
}
