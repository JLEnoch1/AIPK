package kotlin.random;

import defpackage.b0;
import defpackage.ce0;
import defpackage.pn1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
final class PlatformRandom extends b0 implements Serializable {
    private static final a Companion = new a(null);
    private static final long serialVersionUID = 0;
    private final java.util.Random impl;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public PlatformRandom(java.util.Random random) {
        pn1.f(random, "impl");
        this.impl = random;
    }

    @Override // defpackage.b0
    public java.util.Random getImpl() {
        return this.impl;
    }
}
