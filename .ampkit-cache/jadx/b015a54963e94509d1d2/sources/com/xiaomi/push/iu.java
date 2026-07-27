package com.xiaomi.push;

import com.xiaomi.push.ix;

/* JADX INFO: loaded from: classes5.dex */
public class iu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jb f19663a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final jk f943a;

    public iu() {
        this(new ix.a());
    }

    public iu(jd jdVar) {
        jk jkVar = new jk();
        this.f943a = jkVar;
        this.f19663a = jdVar.a(jkVar);
    }

    public void a(iq iqVar, byte[] bArr) {
        try {
            this.f943a.a(bArr);
            iqVar.a(this.f19663a);
        } finally {
            this.f19663a.k();
        }
    }
}
