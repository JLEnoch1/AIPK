package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.GlUtil;
import defpackage.mf;
import defpackage.yy1;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(17)
public final class PlaceholderSurface extends Surface {
    private static int d;
    private static boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f10206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10207c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.exoplayer2.util.a f10208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f10209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Error f10210c;

        @Nullable
        private RuntimeException d;

        @Nullable
        private PlaceholderSurface e;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i) throws GlUtil.GlException {
            mf.e(this.f10208a);
            this.f10208a.h(i);
            this.e = new PlaceholderSurface(this, this.f10208a.g(), i != 0);
        }

        private void d() {
            mf.e(this.f10208a);
            this.f10208a.i();
        }

        public PlaceholderSurface a(int i) {
            boolean z;
            start();
            this.f10209b = new Handler(getLooper(), this);
            this.f10208a = new com.google.android.exoplayer2.util.a(this.f10209b);
            synchronized (this) {
                z = false;
                this.f10209b.obtainMessage(1, i, 0).sendToTarget();
                while (this.e == null && this.d == null && this.f10210c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f10210c;
            if (error == null) {
                return (PlaceholderSurface) mf.e(this.e);
            }
            throw error;
        }

        public void c() {
            mf.e(this.f10209b);
            this.f10209b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e) {
                    yy1.d("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                    this.d = new IllegalStateException(e);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e2) {
                    yy1.d("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.f10210c = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    yy1.d("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.d = e3;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    private static int a(Context context) {
        if (GlUtil.h(context)) {
            return GlUtil.i() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        if (!e) {
            d = a(context);
            e = true;
        }
        return d != 0;
    }

    public static PlaceholderSurface c(Context context, boolean z) {
        mf.g(!z || b(context));
        return new b().a(z ? d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f10206b) {
            if (!this.f10207c) {
                this.f10206b.c();
                this.f10207c = true;
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f10206b = bVar;
        this.f10205a = z;
    }
}
