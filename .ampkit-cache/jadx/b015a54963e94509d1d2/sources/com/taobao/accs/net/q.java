package com.taobao.accs.net;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f18015a;

    q(j jVar) {
        this.f18015a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            j jVar = this.f18015a;
            if (jVar.d == null || TextUtils.isEmpty(jVar.i())) {
                return;
            }
            this.f18015a.t.i("mTryStartServiceRunnable bindApp");
            j jVar2 = this.f18015a;
            jVar2.b(jVar2.d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
