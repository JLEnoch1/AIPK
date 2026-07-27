package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19116b;

    public o(int i) {
        this.f19115a = -1;
        if (i < 0) {
            throw new IllegalArgumentException("PushCommand: the value of command must > 0.");
        }
        this.f19115a = i;
    }

    private void e(a aVar) {
        aVar.a("command", this.f19115a);
        aVar.a("client_pkgname", this.f19116b);
        c(aVar);
    }

    public final String a() {
        return this.f19116b;
    }

    public final int b() {
        return this.f19115a;
    }

    protected abstract void c(a aVar);

    public boolean c() {
        return false;
    }

    protected abstract void d(a aVar);

    public String toString() {
        return getClass().getSimpleName();
    }

    public final void a(String str) {
        this.f19116b = str;
    }

    public final void b(Intent intent) {
        a aVarA = a.a(intent);
        if (aVarA == null) {
            com.vivo.push.util.p.b("PushCommand", "bundleWapper is null");
            return;
        }
        aVarA.a("method", this.f19115a);
        e(aVarA);
        Bundle bundleB = aVarA.b();
        if (bundleB != null) {
            intent.putExtras(bundleB);
        }
    }

    public final void a(Intent intent) {
        a aVarA = a.a(intent);
        if (aVarA == null) {
            com.vivo.push.util.p.b("PushCommand", "bundleWapper is null");
            return;
        }
        a(aVarA);
        Bundle bundleB = aVarA.b();
        if (bundleB != null) {
            intent.putExtras(bundleB);
        }
    }

    public final void a(a aVar) {
        String strA = p.a(this.f19115a);
        if (strA == null) {
            strA = "";
        }
        aVar.a("method", strA);
        e(aVar);
    }

    public final void b(a aVar) {
        String strA = aVar.a();
        if (!TextUtils.isEmpty(strA)) {
            this.f19116b = strA;
        } else {
            this.f19116b = aVar.a("client_pkgname");
        }
        d(aVar);
    }
}
