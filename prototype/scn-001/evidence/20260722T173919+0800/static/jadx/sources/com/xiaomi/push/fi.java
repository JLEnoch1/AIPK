package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
class fi extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fh f19478a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fi(fh fhVar, String str) {
        super(str);
        this.f19478a = fhVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.f19478a.f19477a.m444a();
        } catch (Exception e) {
            this.f19478a.c(9, e);
        }
    }
}
