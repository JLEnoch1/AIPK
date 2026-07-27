package com.vivo.push.b;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.vivo.push.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18999c;
    private int d;
    private int e;
    private String f;

    public c(int i, String str) {
        super(i);
        this.f18999c = -1L;
        this.d = -1;
        this.f18997a = null;
        this.f18998b = str;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void b(String str) {
        this.f18997a = str;
    }

    @Override // com.vivo.push.o
    protected void c(com.vivo.push.a aVar) {
        aVar.a("req_id", this.f18997a);
        aVar.a("package_name", this.f18998b);
        aVar.a("sdk_version", 323L);
        aVar.a("PUSH_APP_STATUS", this.d);
        if (TextUtils.isEmpty(this.f)) {
            return;
        }
        aVar.a("BaseAppCommand.EXTRA__HYBRIDVERSION", this.f);
    }

    @Override // com.vivo.push.o
    protected void d(com.vivo.push.a aVar) {
        this.f18997a = aVar.a("req_id");
        this.f18998b = aVar.a("package_name");
        this.f18999c = aVar.b("sdk_version", 0L);
        this.d = aVar.b("PUSH_APP_STATUS", 0);
        this.f = aVar.a("BaseAppCommand.EXTRA__HYBRIDVERSION");
    }

    public final int f() {
        return this.e;
    }

    public final void g() {
        this.f = null;
    }

    public final String h() {
        return this.f18997a;
    }

    @Override // com.vivo.push.o
    public String toString() {
        return "BaseAppCommand";
    }

    public final int a(Context context) {
        if (this.d == -1) {
            String strA = this.f18998b;
            if (TextUtils.isEmpty(strA)) {
                com.vivo.push.util.p.a("BaseAppCommand", "pkg name is null");
                strA = a();
                if (TextUtils.isEmpty(strA)) {
                    com.vivo.push.util.p.a("BaseAppCommand", "src is null");
                    return -1;
                }
            }
            this.d = com.vivo.push.util.t.b(context, strA);
            if (!TextUtils.isEmpty(this.f)) {
                this.d = 2;
            }
        }
        return this.d;
    }
}
