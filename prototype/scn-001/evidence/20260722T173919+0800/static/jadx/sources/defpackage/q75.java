package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class q75 implements fj5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xl5 f25473a;

    public q75(xl5 xl5Var) {
        this.f25473a = xl5Var;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return new b75(this.f25473a.c());
    }
}
