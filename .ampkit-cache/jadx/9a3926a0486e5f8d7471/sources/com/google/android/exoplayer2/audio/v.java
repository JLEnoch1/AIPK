package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h.a f3668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h.a f3669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h.a f3670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f3671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f3672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f3673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3674h;

    public v() {
        ByteBuffer byteBuffer = h.f3527a;
        this.f3672f = byteBuffer;
        this.f3673g = byteBuffer;
        h.a aVar = h.a.f3528e;
        this.f3670d = aVar;
        this.f3671e = aVar;
        this.f3668b = aVar;
        this.f3669c = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.f3673g;
        this.f3673g = h.f3527a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public final void b() {
        this.f3674h = true;
        k();
    }

    @Override // com.google.android.exoplayer2.audio.h
    public final void c() {
        flush();
        this.f3672f = h.f3527a;
        h.a aVar = h.a.f3528e;
        this.f3670d = aVar;
        this.f3671e = aVar;
        this.f3668b = aVar;
        this.f3669c = aVar;
        l();
    }

    @Override // com.google.android.exoplayer2.audio.h
    public boolean d() {
        return this.f3674h && this.f3673g == h.f3527a;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public boolean e() {
        return this.f3671e != h.a.f3528e;
    }

    @Override // com.google.android.exoplayer2.audio.h
    public final void flush() {
        this.f3673g = h.f3527a;
        this.f3674h = false;
        this.f3668b = this.f3670d;
        this.f3669c = this.f3671e;
        j();
    }

    @Override // com.google.android.exoplayer2.audio.h
    public final h.a g(h.a aVar) {
        this.f3670d = aVar;
        this.f3671e = i(aVar);
        return e() ? this.f3671e : h.a.f3528e;
    }

    protected final boolean h() {
        return this.f3673g.hasRemaining();
    }

    protected abstract h.a i(h.a aVar);

    protected void j() {
    }

    protected void k() {
    }

    protected void l() {
    }

    protected final ByteBuffer m(int i6) {
        if (this.f3672f.capacity() < i6) {
            this.f3672f = ByteBuffer.allocateDirect(i6).order(ByteOrder.nativeOrder());
        } else {
            this.f3672f.clear();
        }
        ByteBuffer byteBuffer = this.f3672f;
        this.f3673g = byteBuffer;
        return byteBuffer;
    }
}
