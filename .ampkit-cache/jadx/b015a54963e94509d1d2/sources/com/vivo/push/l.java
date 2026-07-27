package com.vivo.push;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f19104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f19106c;

    public l(o oVar) {
        this.f19105b = -1;
        this.f19106c = oVar;
        int iB = oVar.b();
        this.f19105b = iB;
        if (iB < 0) {
            throw new IllegalArgumentException("PushTask need a > 0 task id.");
        }
        this.f19104a = e.a().h();
    }

    public final int a() {
        return this.f19105b;
    }

    protected abstract void a(o oVar);

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f19104a;
        if (context != null && !(this.f19106c instanceof com.vivo.push.b.n)) {
            com.vivo.push.util.p.a(context, "[执行指令]" + this.f19106c);
        }
        a(this.f19106c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        o oVar = this.f19106c;
        sb.append(oVar == null ? "[null]" : oVar.toString());
        sb.append("}");
        return sb.toString();
    }
}
