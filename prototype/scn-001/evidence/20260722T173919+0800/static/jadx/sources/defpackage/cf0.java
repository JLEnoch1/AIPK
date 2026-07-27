package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.e;
import com.google.android.exoplayer2.upstream.d;

/* JADX INFO: loaded from: classes3.dex */
public final class cf0 implements td1 {
    @Override // defpackage.td1
    public d.a<sd1> a() {
        return new HlsPlaylistParser();
    }

    @Override // defpackage.td1
    public d.a<sd1> b(e eVar, @Nullable com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        return new HlsPlaylistParser(eVar, dVar);
    }
}
