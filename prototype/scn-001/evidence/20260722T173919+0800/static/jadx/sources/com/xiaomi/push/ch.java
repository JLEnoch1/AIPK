package com.xiaomi.push;

import com.xiaomi.push.ai;
import com.xiaomi.push.cg;

/* JADX INFO: loaded from: classes5.dex */
class ch extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cg f19342a;

    ch(cg cgVar) {
        this.f19342a = cgVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "100957";
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f19342a.f318a) {
            if (this.f19342a.f318a.size() > 0) {
                if (this.f19342a.f318a.size() > 1) {
                    cg cgVar = this.f19342a;
                    cgVar.a(cgVar.f318a);
                } else {
                    cg cgVar2 = this.f19342a;
                    cgVar2.b((cg.a) cgVar2.f318a.get(0));
                }
                this.f19342a.f318a.clear();
                System.gc();
            }
        }
    }
}
