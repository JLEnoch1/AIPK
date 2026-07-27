package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import defpackage.mf;
import defpackage.mp3;
import defpackage.p54;
import defpackage.sv1;
import defpackage.x70;
import defpackage.z70;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class d<T> implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.a f10178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10179c;
    private final mp3 d;
    private final a<? extends T> e;

    @Nullable
    private volatile T f;

    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public d(x70 x70Var, Uri uri, int i, a<? extends T> aVar) {
        this(x70Var, new a.b().i(uri).b(1).a(), i, aVar);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException {
        this.d.r();
        z70 z70Var = new z70(this.d, this.f10178b);
        try {
            z70Var.q();
            this.f = this.e.a((Uri) mf.e(this.d.getUri()), z70Var);
        } finally {
            p54.n(z70Var);
        }
    }

    public long b() {
        return this.d.h();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void c() {
    }

    public Map<String, List<String>> d() {
        return this.d.q();
    }

    @Nullable
    public final T e() {
        return this.f;
    }

    public Uri f() {
        return this.d.p();
    }

    public d(x70 x70Var, com.google.android.exoplayer2.upstream.a aVar, int i, a<? extends T> aVar2) {
        this.d = new mp3(x70Var);
        this.f10178b = aVar;
        this.f10179c = i;
        this.e = aVar2;
        this.f10177a = sv1.a();
    }
}
