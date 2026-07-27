package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class e25 implements we5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch5 f20364a;

    public e25(ch5 ch5Var) {
        this.f20364a = ch5Var;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return new yw4(this.f20364a.c());
    }
}
