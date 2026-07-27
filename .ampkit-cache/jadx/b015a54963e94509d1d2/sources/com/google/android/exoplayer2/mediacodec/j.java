package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.v0;
import defpackage.t50;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface j {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f9551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f9552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v0 f9553c;

        @Nullable
        public final Surface d;

        @Nullable
        public final MediaCrypto e;
        public final int f;

        private a(k kVar, MediaFormat mediaFormat, v0 v0Var, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i) {
            this.f9551a = kVar;
            this.f9552b = mediaFormat;
            this.f9553c = v0Var;
            this.d = surface;
            this.e = mediaCrypto;
            this.f = i;
        }

        public static a a(k kVar, MediaFormat mediaFormat, v0 v0Var, @Nullable MediaCrypto mediaCrypto) {
            return new a(kVar, mediaFormat, v0Var, null, mediaCrypto, 0);
        }

        public static a b(k kVar, MediaFormat mediaFormat, v0 v0Var, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
            return new a(kVar, mediaFormat, v0Var, surface, mediaCrypto, 0);
        }
    }

    public interface b {
        j a(a aVar) throws IOException;
    }

    public interface c {
        void a(j jVar, long j, long j2);
    }

    void a(int i, int i2, t50 t50Var, long j, int i3);

    @RequiresApi(23)
    void b(c cVar, Handler handler);

    void c(int i);

    @Nullable
    ByteBuffer d(int i);

    @RequiresApi(23)
    void e(Surface surface);

    MediaFormat f();

    void flush();

    void g(int i, int i2, int i3, long j, int i4);

    boolean h();

    @RequiresApi(19)
    void i(Bundle bundle);

    @RequiresApi(21)
    void j(int i, long j);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(int i, boolean z);

    @Nullable
    ByteBuffer n(int i);

    void release();
}
