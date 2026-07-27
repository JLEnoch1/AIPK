package defpackage;

import freemarker.core.z7;

/* JADX INFO: loaded from: classes5.dex */
public class cj4 extends aj4 {
    public cj4(z7 z7Var) {
        super(z7Var);
    }

    @Override // defpackage.aj4
    protected String a(Object obj) {
        try {
            return ((z7) obj).n();
        } catch (Exception unused) {
            return "{Error getting canonical form}";
        }
    }
}
