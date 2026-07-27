package defpackage;

import android.content.Context;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.a;
import com.google.android.exoplayer2.upstream.cache.h;
import defpackage.ef0;
import defpackage.he0;
import defpackage.td0;
import defpackage.x70;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class wr implements x70.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f27533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private he0.a f27534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27535c;
    private final long d;
    private ef0.b e;

    wr(Context context, long j, long j2) {
        this.f27533a = context;
        this.d = j;
        this.f27535c = j2;
        ef0.b bVar = new ef0.b();
        this.e = bVar;
        bVar.e("ExoPlayer");
        this.e.c(true);
    }

    @Override // x70.a
    public x70 a() {
        td0 td0VarA = new td0.b(this.f27533a).a();
        he0.a aVar = new he0.a(this.f27533a, this.e);
        this.f27534b = aVar;
        aVar.c(td0VarA);
        h hVar = ol3.a(this.f27533a, this.d).f24869b;
        return new a(hVar, this.f27534b.a(), new FileDataSource(), new CacheDataSink(hVar, this.f27535c), 3, null);
    }

    void b(Map<String, String> map) {
        this.e.d(map);
    }
}
