package com.facebook.imagepipeline.memory;

import defpackage.ay2;
import defpackage.c72;
import defpackage.df2;
import defpackage.kz2;
import defpackage.p73;
import defpackage.zx2;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p73<byte[]> f9088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f9089b;

    class a implements p73<byte[]> {
        a() {
        }

        @Override // defpackage.p73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(byte[] bArr) {
            e.this.a(bArr);
        }
    }

    static class b extends f {
        public b(c72 c72Var, zx2 zx2Var, ay2 ay2Var) {
            super(c72Var, zx2Var, ay2Var);
        }

        @Override // com.facebook.imagepipeline.memory.BasePool
        com.facebook.imagepipeline.memory.a<byte[]> r(int i) {
            return new j(j(i), this.f9073c.g, 0);
        }
    }

    public e(c72 c72Var, zx2 zx2Var) {
        kz2.b(zx2Var.g > 0);
        this.f9089b = new b(c72Var, zx2Var, df2.h());
        this.f9088a = new a();
    }

    public void a(byte[] bArr) {
        this.f9089b.release(bArr);
    }
}
