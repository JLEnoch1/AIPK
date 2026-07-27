package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import com.google.android.exoplayer2.source.rtsp.b;
import com.google.android.exoplayer2.upstream.Loader;
import defpackage.a80;
import defpackage.mf;
import defpackage.my2;
import defpackage.p54;
import defpackage.ps0;
import defpackage.t70;
import defpackage.te0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class d implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f9886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f9887c;
    private final ps0 d;
    private final b.a f;
    private e g;
    private volatile boolean h;
    private volatile long j;
    private final Handler e = p54.w();
    private volatile long i = -9223372036854775807L;

    public interface a {
        void a(String str, b bVar);
    }

    public d(int i, s sVar, a aVar, ps0 ps0Var, b.a aVar2) {
        this.f9885a = i;
        this.f9886b = sVar;
        this.f9887c = aVar;
        this.d = ps0Var;
        this.f = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str, b bVar) {
        this.f9887c.a(str, bVar);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException {
        final b bVarA = null;
        try {
            bVarA = this.f.a(this.f9885a);
            final String strB = bVarA.b();
            this.e.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9879a.d(strB, bVarA);
                }
            });
            te0 te0Var = new te0((t70) mf.e(bVarA), 0L, -1L);
            e eVar = new e(this.f9886b.f9948a, this.f9885a);
            this.g = eVar;
            eVar.c(this.d);
            while (!this.h) {
                if (this.i != -9223372036854775807L) {
                    this.g.a(this.j, this.i);
                    this.i = -9223372036854775807L;
                }
                if (this.g.d(te0Var, new my2()) == -1) {
                    break;
                }
            }
        } finally {
            a80.a(bVarA);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void c() {
        this.h = true;
    }

    public void e() {
        ((e) mf.e(this.g)).g();
    }

    public void f(long j, long j2) {
        this.i = j;
        this.j = j2;
    }

    public void g(int i) {
        if (((e) mf.e(this.g)).f()) {
            return;
        }
        this.g.h(i);
    }

    public void h(long j) {
        if (j == -9223372036854775807L || ((e) mf.e(this.g)).f()) {
            return;
        }
        this.g.i(j);
    }
}
