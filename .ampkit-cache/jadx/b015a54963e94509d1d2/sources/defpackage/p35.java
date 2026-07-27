package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class p35 implements fj5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xl5 f25115a;

    public p35(xl5 xl5Var) {
        this.f25115a = xl5Var;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return new h25(this.f25115a.c());
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return new h25(this.f25115a.c());
    }
}
