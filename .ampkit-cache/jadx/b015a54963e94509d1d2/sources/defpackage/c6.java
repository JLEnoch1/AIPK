package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class c6 extends pu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pu3[] f2412a;

    @Override // defpackage.pu3
    public boolean a(String str, Object obj) throws IOException {
        for (pu3 pu3Var : this.f2412a) {
            if (!pu3Var.a(str, obj)) {
                return false;
            }
        }
        return true;
    }
}
