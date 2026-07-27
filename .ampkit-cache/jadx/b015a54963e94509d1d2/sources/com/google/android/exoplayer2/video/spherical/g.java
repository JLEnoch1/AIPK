package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.v0;
import defpackage.d74;
import defpackage.et;
import defpackage.mf;
import defpackage.sx3;
import defpackage.yy1;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class g implements d74, et {
    private int i;
    private SurfaceTexture j;

    @Nullable
    private byte[] m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f10241a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f10242b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f10243c = new e();
    private final a d = new a();
    private final sx3<Long> e = new sx3<>();
    private final sx3<c> f = new sx3<>();
    private final float[] g = new float[16];
    private final float[] h = new float[16];
    private volatile int k = 0;
    private int l = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(SurfaceTexture surfaceTexture) {
        this.f10241a.set(true);
    }

    private void i(@Nullable byte[] bArr, int i, long j) {
        byte[] bArr2 = this.m;
        int i2 = this.l;
        this.m = bArr;
        if (i == -1) {
            i = this.k;
        }
        this.l = i;
        if (i2 == i && Arrays.equals(bArr2, this.m)) {
            return;
        }
        byte[] bArr3 = this.m;
        c cVarA = bArr3 != null ? d.a(bArr3, this.l) : null;
        if (cVarA == null || !e.c(cVarA)) {
            cVarA = c.b(this.l);
        }
        this.f.a(j, cVarA);
    }

    @Override // defpackage.d74
    public void a(long j, long j2, v0 v0Var, @Nullable MediaFormat mediaFormat) {
        this.e.a(j2, Long.valueOf(j));
        i(v0Var.v, v0Var.w, j2);
    }

    @Override // defpackage.et
    public void b(long j, float[] fArr) {
        this.d.e(j, fArr);
    }

    @Override // defpackage.et
    public void d() {
        this.e.c();
        this.d.d();
        this.f10242b.set(true);
    }

    public void e(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e) {
            yy1.d("SceneRenderer", "Failed to draw a frame", e);
        }
        if (this.f10241a.compareAndSet(true, false)) {
            ((SurfaceTexture) mf.e(this.j)).updateTexImage();
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e2) {
                yy1.d("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (this.f10242b.compareAndSet(true, false)) {
                GlUtil.j(this.g);
            }
            long timestamp = this.j.getTimestamp();
            Long lG = this.e.g(timestamp);
            if (lG != null) {
                this.d.c(this.g, lG.longValue());
            }
            c cVarJ = this.f.j(timestamp);
            if (cVarJ != null) {
                this.f10243c.d(cVarJ);
            }
        }
        Matrix.multiplyMM(this.h, 0, fArr, 0, this.g, 0);
        this.f10243c.a(this.i, this.h, z);
    }

    public SurfaceTexture f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.b();
            this.f10243c.b();
            GlUtil.b();
            this.i = GlUtil.f();
        } catch (GlUtil.GlException e) {
            yy1.d("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.video.spherical.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f10240a.g(surfaceTexture2);
            }
        });
        return this.j;
    }

    public void h(int i) {
        this.k = i;
    }
}
