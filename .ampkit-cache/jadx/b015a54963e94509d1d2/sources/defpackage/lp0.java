package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class lp0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map.Entry f23973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jp0 f23974b;

    private lp0(Map.Entry entry, jp0 jp0Var) {
        this.f23973a = entry;
        this.f23974b = jp0Var;
    }

    public static Runnable a(Map.Entry entry, jp0 jp0Var) {
        return new lp0(entry, jp0Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((op0) this.f23973a.getKey()).a(this.f23974b);
    }
}
