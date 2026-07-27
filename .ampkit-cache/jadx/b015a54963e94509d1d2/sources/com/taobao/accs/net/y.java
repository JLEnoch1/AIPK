package com.taobao.accs.net;

/* JADX INFO: loaded from: classes5.dex */
class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f18027a;

    y(w wVar) {
        this.f18027a = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18027a.q();
        if (this.f18027a.H != null) {
            this.f18027a.H.setCloseReason("shut down");
        }
        synchronized (this.f18027a.t) {
            try {
                this.f18027a.t.notifyAll();
            } catch (Exception unused) {
            }
        }
    }
}
