package com.google.android.exoplayer2.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.v0;
import defpackage.hm0;
import defpackage.qx2;

/* JADX INFO: loaded from: classes3.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f9401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final i f9402b;

    class a implements i {
        a() {
        }

        @Override // com.google.android.exoplayer2.drm.i
        public int a(v0 v0Var) {
            return v0Var.o != null ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.drm.i
        public void b(Looper looper, qx2 qx2Var) {
        }

        @Override // com.google.android.exoplayer2.drm.i
        @Nullable
        public DrmSession c(@Nullable h.a aVar, v0 v0Var) {
            if (v0Var.o == null) {
                return null;
            }
            return new l(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // com.google.android.exoplayer2.drm.i
        public /* synthetic */ b d(h.a aVar, v0 v0Var) {
            return hm0.a(this, aVar, v0Var);
        }

        @Override // com.google.android.exoplayer2.drm.i
        public /* synthetic */ void prepare() {
            hm0.b(this);
        }

        @Override // com.google.android.exoplayer2.drm.i
        public /* synthetic */ void release() {
            hm0.c(this);
        }
    }

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9403a = new b() { // from class: im0
            @Override // com.google.android.exoplayer2.drm.i.b
            public final void release() {
                jm0.a();
            }
        };

        void release();
    }

    static {
        a aVar = new a();
        f9401a = aVar;
        f9402b = aVar;
    }

    int a(v0 v0Var);

    void b(Looper looper, qx2 qx2Var);

    @Nullable
    DrmSession c(@Nullable h.a aVar, v0 v0Var);

    b d(@Nullable h.a aVar, v0 v0Var);

    void prepare();

    void release();
}
