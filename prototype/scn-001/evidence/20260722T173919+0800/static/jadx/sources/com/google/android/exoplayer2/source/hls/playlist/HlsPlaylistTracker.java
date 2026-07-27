package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.c;
import defpackage.pd1;
import defpackage.td1;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface HlsPlaylistTracker {

    public static final class PlaylistResetException extends IOException {
        public final Uri url;

        public PlaylistResetException(Uri uri) {
            this.url = uri;
        }
    }

    public static final class PlaylistStuckException extends IOException {
        public final Uri url;

        public PlaylistStuckException(Uri uri) {
            this.url = uri;
        }
    }

    public interface a {
        HlsPlaylistTracker a(pd1 pd1Var, com.google.android.exoplayer2.upstream.c cVar, td1 td1Var);
    }

    public interface b {
        void a();

        boolean f(Uri uri, c.C0438c c0438c, boolean z);
    }

    public interface c {
        void b(d dVar);
    }

    void a(b bVar);

    void b(Uri uri) throws IOException;

    long c();

    @Nullable
    e d();

    void e(Uri uri);

    void f(b bVar);

    boolean g(Uri uri);

    boolean h();

    boolean j(Uri uri, long j);

    void l(Uri uri, p.a aVar, c cVar);

    void m() throws IOException;

    @Nullable
    d n(Uri uri, boolean z);

    void stop();
}
