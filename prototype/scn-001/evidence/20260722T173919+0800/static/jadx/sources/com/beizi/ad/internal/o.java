package com.beizi.ad.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class o extends com.beizi.ad.internal.h.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6729a;

    public o(String str) {
        super(false, false);
        this.f6729a = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beizi.ad.internal.h.d, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(com.beizi.ad.internal.h.e eVar) {
        if (eVar == null || !eVar.a()) {
            return;
        }
        int iF = eVar.f();
        String strG = eVar.g();
        if (iF != 302 || TextUtils.isEmpty(strG)) {
            return;
        }
        new o(strG).b();
    }

    public void b() {
        com.beizi.ad.internal.f.d dVarA = com.beizi.ad.internal.f.d.a(h.a().e());
        if (dVarA.b(h.a().e())) {
            executeOnExecutor(com.beizi.ad.lance.a.c.b().f(), new Void[0]);
        } else {
            dVarA.a(this.f6729a, h.a().e());
        }
    }

    @Override // com.beizi.ad.internal.h.d
    protected String a() {
        return this.f6729a;
    }
}
