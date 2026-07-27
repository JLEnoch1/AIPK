package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.hls.playlist.e;
import com.google.android.exoplayer2.upstream.d;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zw0 implements td1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final td1 f28799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<StreamKey> f28800b;

    public zw0(td1 td1Var, List<StreamKey> list) {
        this.f28799a = td1Var;
        this.f28800b = list;
    }

    @Override // defpackage.td1
    public d.a<sd1> a() {
        return new ax0(this.f28799a.a(), this.f28800b);
    }

    @Override // defpackage.td1
    public d.a<sd1> b(e eVar, @Nullable com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        return new ax0(this.f28799a.b(eVar, dVar), this.f28800b);
    }
}
