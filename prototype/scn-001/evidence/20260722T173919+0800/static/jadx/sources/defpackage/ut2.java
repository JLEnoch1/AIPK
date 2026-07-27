package defpackage;

import ms.bz.bd.c.Pgl.pblu;

/* JADX INFO: loaded from: classes5.dex */
public final class ut2 extends pblu {
    private final pblu q;

    public static class a extends pblu.pgla<a> {
        public a(String str, String str2, String str3, int i) {
            super(str, str2, str3, i);
        }

        public a h(String str, String str2) {
            c(str, str2);
            return this;
        }

        public ut2 i() {
            return new ut2(b(), 0);
        }

        public a j(int i) {
            e(i);
            return this;
        }

        public a k(String str) {
            f(str);
            return this;
        }

        public a l(String str) {
            g(str);
            return this;
        }
    }

    private ut2(pblu.pgla pglaVar) {
        this.q = pglaVar;
    }

    /* synthetic */ ut2(pblu.pgla pglaVar, int i) {
        this(pglaVar);
    }

    final pblu b() {
        return this.q;
    }
}
