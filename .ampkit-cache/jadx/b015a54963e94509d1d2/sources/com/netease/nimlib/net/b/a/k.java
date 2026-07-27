package com.netease.nimlib.net.b.a;

import android.util.SparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;

/* JADX INFO: loaded from: classes4.dex */
public class k implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile SelectionKey f15790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f15791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.net.b.d.a f15792c = new com.netease.nimlib.net.b.d.a(this);
    private c d = new c(this);

    public k(com.netease.nimlib.net.b.c.f fVar) {
        this.f15791b = new g(this, fVar);
    }

    private void h() throws IOException {
        boolean z = false;
        while (true) {
            try {
                this.f15790a = b().a(c().a(), this);
                return;
            } catch (CancelledKeyException e) {
                if (z) {
                    throw e;
                }
                c().d();
                z = true;
            }
        }
    }

    @Override // com.netease.nimlib.net.b.a.a
    public com.netease.nimlib.net.b.d.a b() {
        return this.f15792c;
    }

    @Override // com.netease.nimlib.net.b.a.a
    public com.netease.nimlib.net.b.c.f c() {
        return this.f15791b.d();
    }

    @Override // com.netease.nimlib.net.b.a.a
    public boolean d() {
        return this.f15792c.a();
    }

    @Override // com.netease.nimlib.net.b.a.a
    public void e() {
        this.f15791b.c();
    }

    @Override // com.netease.nimlib.net.b.a.a
    public SelectionKey f() {
        return this.f15790a;
    }

    public void g() {
        boolean z = false;
        int i = 0;
        while (true) {
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
                int iA = this.f15792c.a(byteBufferAllocate);
                if (iA > 0) {
                    com.netease.nimlib.push.net.a.c.b().a(iA, byteBufferAllocate);
                    this.f15791b.a(byteBufferAllocate);
                    if (iA < 1024 || (i = i + 1) >= 16) {
                        break;
                    }
                } else {
                    com.netease.nimlib.log.c.b.a.d("NioSocketChannel", "socket read amount: " + iA);
                    if (iA < 0) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                a(th, z);
                return;
            }
        }
        this.f15791b.e();
        if (z && d()) {
            e();
        }
    }

    @Override // com.netease.nimlib.net.b.a.a
    public g a() {
        return this.f15791b;
    }

    @Override // com.netease.nimlib.net.b.a.a
    public void a(SparseArray<Object> sparseArray) throws Exception {
        b().a(sparseArray);
        h();
    }

    @Override // com.netease.nimlib.net.b.a.a
    public c a(Object obj) {
        return this.f15791b.a(obj);
    }

    private void a(Throwable th, boolean z) {
        this.f15791b.e();
        this.f15791b.a(th);
        if (d()) {
            if (z || (th instanceof IOException)) {
                e();
            }
        }
    }

    public void a(SelectionKey selectionKey) {
        this.f15790a = selectionKey;
    }

    @Override // com.netease.nimlib.net.b.a.a
    public void a(c cVar) {
        com.netease.nimlib.net.b.c.f fVarC;
        Runnable runnable;
        if (b().e()) {
            c().execute(new Runnable() { // from class: com.netease.nimlib.net.b.a.k.1
                @Override // java.lang.Runnable
                public void run() {
                    k.this.e();
                }
            });
            return;
        }
        if (this.d.c()) {
            return;
        }
        boolean zB = this.f15792c.b();
        try {
            b().c();
            this.d.a((Object) null);
        } catch (Throwable th) {
            try {
                this.d.a((Throwable) new b("Throwable in NioSocketChannel doClose", th));
                if (zB && !b().b()) {
                    fVarC = c();
                    runnable = new Runnable() { // from class: com.netease.nimlib.net.b.a.k.2
                        @Override // java.lang.Runnable
                        public void run() {
                            k.this.f15791b.f();
                        }
                    };
                }
            } catch (Throwable th2) {
                if (zB && !b().b()) {
                    com.netease.nimlib.net.b.e.a.a(c(), new Runnable() { // from class: com.netease.nimlib.net.b.a.k.2
                        @Override // java.lang.Runnable
                        public void run() {
                            k.this.f15791b.f();
                        }
                    });
                }
                this.f15790a.cancel();
                throw th2;
            }
        }
        if (zB && !b().b()) {
            fVarC = c();
            runnable = new Runnable() { // from class: com.netease.nimlib.net.b.a.k.2
                @Override // java.lang.Runnable
                public void run() {
                    k.this.f15791b.f();
                }
            };
            com.netease.nimlib.net.b.e.a.a(fVarC, runnable);
        }
        this.f15790a.cancel();
    }
}
