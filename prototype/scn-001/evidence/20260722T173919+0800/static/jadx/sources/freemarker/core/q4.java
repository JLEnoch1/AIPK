package freemarker.core;

import defpackage.iq3;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class q4 extends w7 {
    private final String j;

    q4(String str) {
        this.j = str;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) {
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return "comment " + iq3.G(this.j.trim());
        }
        return "<#--" + this.j + "-->";
    }

    @Override // freemarker.core.z7
    String q() {
        return "#--...--";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.E;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        throw new IndexOutOfBoundsException();
    }
}
