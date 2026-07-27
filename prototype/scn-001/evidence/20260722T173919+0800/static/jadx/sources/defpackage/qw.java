package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qw implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25726a = sv1.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f25727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25728c;
    public final v0 d;
    public final int e;

    @Nullable
    public final Object f;
    public final long g;
    public final long h;
    protected final mp3 i;

    public qw(x70 x70Var, a aVar, int i, v0 v0Var, int i2, @Nullable Object obj, long j, long j2) {
        this.i = new mp3(x70Var);
        this.f25727b = (a) mf.e(aVar);
        this.f25728c = i;
        this.d = v0Var;
        this.e = i2;
        this.f = obj;
        this.g = j;
        this.h = j2;
    }

    public final long b() {
        return this.i.h();
    }

    public final long d() {
        return this.h - this.g;
    }

    public final Map<String, List<String>> e() {
        return this.i.q();
    }

    public final Uri f() {
        return this.i.p();
    }
}
