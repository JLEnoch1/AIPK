package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class uo2 extends pu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pu3[] f26853a;

    @Override // defpackage.pu3
    public boolean a(String str, Object obj) throws IOException {
        for (pu3 pu3Var : this.f26853a) {
            if (pu3Var.a(str, obj)) {
                return true;
            }
        }
        return false;
    }
}
