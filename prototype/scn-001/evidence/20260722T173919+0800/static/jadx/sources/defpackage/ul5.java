package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ul5 implements we5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch5 f26840a;

    public ul5(ch5 ch5Var) {
        this.f26840a = ch5Var;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return new ak5(this.f26840a.c());
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return new ak5(this.f26840a.c());
    }
}
