package com.beizi.ad.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.beizi.ad.internal.h.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6669a;

    public i(String str) {
        super(false, false);
        this.f6669a = str;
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
        new i(strG).execute(new Void[0]);
    }

    @Override // com.beizi.ad.internal.h.d
    protected String a() {
        return this.f6669a;
    }
}
