package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.video.PlaceholderSurface;

/* JADX INFO: loaded from: classes3.dex */
public final class g74 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final tx0 f21467a = new tx0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final b f21468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final e f21469c;
    private boolean d;

    @Nullable
    private Surface e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;

    @RequiresApi(30)
    private static final class a {
        @DoNotInline
        public static void a(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                yy1.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {

        public interface a {
            void a(@Nullable Display display);
        }

        void a(a aVar);

        void unregister();
    }

    private static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WindowManager f21470a;

        private c(WindowManager windowManager) {
            this.f21470a = windowManager;
        }

        @Nullable
        public static b b(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        @Override // g74.b
        public void a(b.a aVar) {
            aVar.a(this.f21470a.getDefaultDisplay());
        }

        @Override // g74.b
        public void unregister() {
        }
    }

    @RequiresApi(17)
    private static final class d implements b, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f21471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private b.a f21472b;

        private d(DisplayManager displayManager) {
            this.f21471a = displayManager;
        }

        private Display b() {
            return this.f21471a.getDisplay(0);
        }

        @Nullable
        public static b c(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        @Override // g74.b
        public void a(b.a aVar) {
            this.f21472b = aVar;
            this.f21471a.registerDisplayListener(this, p54.w());
            aVar.a(b());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            b.a aVar = this.f21472b;
            if (aVar == null || i != 0) {
                return;
            }
            aVar.a(b());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        @Override // g74.b
        public void unregister() {
            this.f21471a.unregisterDisplayListener(this);
            this.f21472b = null;
        }
    }

    private static final class e implements Choreographer.FrameCallback, Handler.Callback {
        private static final e f = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f21473a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f21474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f21475c;
        private Choreographer d;
        private int e;

        private e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f21475c = handlerThread;
            handlerThread.start();
            Handler handlerV = p54.v(handlerThread.getLooper(), this);
            this.f21474b = handlerV;
            handlerV.sendEmptyMessage(0);
        }

        private void b() {
            Choreographer choreographer = this.d;
            if (choreographer != null) {
                int i = this.e + 1;
                this.e = i;
                if (i == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.d = Choreographer.getInstance();
            } catch (RuntimeException e) {
                yy1.j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }

        public static e d() {
            return f;
        }

        private void f() {
            Choreographer choreographer = this.d;
            if (choreographer != null) {
                int i = this.e - 1;
                this.e = i;
                if (i == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f21473a = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f21474b.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f21473a = j;
            ((Choreographer) mf.e(this.d)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f21474b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                c();
                return true;
            }
            if (i == 1) {
                b();
                return true;
            }
            if (i != 2) {
                return false;
            }
            f();
            return true;
        }
    }

    public g74(@Nullable Context context) {
        b bVarF = f(context);
        this.f21468b = bVarF;
        this.f21469c = bVarF != null ? e.d() : null;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    private static boolean c(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (p54.f25124a < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE || this.h == 0.0f) {
            return;
        }
        this.h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            j5 = j3 + j5;
            j4 = j5;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }

    @Nullable
    private static b f(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        b bVarC = p54.f25124a >= 17 ? d.c(applicationContext) : null;
        return bVarC == null ? c.b(applicationContext) : bVarC;
    }

    private void n() {
        this.m = 0L;
        this.p = -1L;
        this.n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(@Nullable Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.k = refreshRate;
            this.l = (refreshRate * 80) / 100;
        } else {
            yy1.i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.k = -9223372036854775807L;
            this.l = -9223372036854775807L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q() {
        /*
            r8 = this;
            int r0 = defpackage.p54.f25124a
            r1 = 30
            if (r0 < r1) goto L73
            android.view.Surface r0 = r8.e
            if (r0 != 0) goto Lc
            goto L73
        Lc:
            tx0 r0 = r8.f21467a
            boolean r0 = r0.e()
            if (r0 == 0) goto L1b
            tx0 r0 = r8.f21467a
            float r0 = r0.b()
            goto L1d
        L1b:
            float r0 = r8.f
        L1d:
            float r2 = r8.g
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L24
            return
        L24:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = 0
            r5 = 1
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 == 0) goto L61
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L61
            tx0 r1 = r8.f21467a
            boolean r1 = r1.e()
            if (r1 == 0) goto L49
            tx0 r1 = r8.f21467a
            long r1 = r1.d()
            r6 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 < 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = 0
        L4a:
            if (r1 == 0) goto L50
            r1 = 1017370378(0x3ca3d70a, float:0.02)
            goto L52
        L50:
            r1 = 1065353216(0x3f800000, float:1.0)
        L52:
            float r2 = r8.g
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 < 0) goto L5f
            goto L6c
        L5f:
            r5 = 0
            goto L6c
        L61:
            if (r6 == 0) goto L64
            goto L6c
        L64:
            tx0 r2 = r8.f21467a
            int r2 = r2.c()
            if (r2 < r1) goto L5f
        L6c:
            if (r5 == 0) goto L73
            r8.g = r0
            r8.r(r4)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g74.q():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r(boolean r4) {
        /*
            r3 = this;
            int r0 = defpackage.p54.f25124a
            r1 = 30
            if (r0 < r1) goto L31
            android.view.Surface r0 = r3.e
            if (r0 == 0) goto L31
            int r1 = r3.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L31
        L11:
            boolean r1 = r3.d
            if (r1 == 0) goto L22
            float r1 = r3.g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L22
            float r2 = r3.i
            float r1 = r1 * r2
            goto L23
        L22:
            r1 = 0
        L23:
            if (r4 != 0) goto L2c
            float r4 = r3.h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2c
            return
        L2c:
            r3.h = r1
            g74.a.a(r0, r1)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g74.r(boolean):void");
    }

    public long b(long j) {
        long j2;
        if (this.p == -1 || !this.f21467a.e()) {
            j2 = j;
        } else {
            long jA = this.q + ((long) ((this.f21467a.a() * (this.m - this.p)) / this.i));
            if (c(j, jA)) {
                j2 = jA;
            } else {
                n();
                j2 = j;
            }
        }
        this.n = this.m;
        this.o = j2;
        e eVar = this.f21469c;
        if (eVar == null || this.k == -9223372036854775807L) {
            return j2;
        }
        long j3 = eVar.f21473a;
        return j3 == -9223372036854775807L ? j2 : e(j2, j3, this.k) - this.l;
    }

    public void g(float f) {
        this.f = f;
        this.f21467a.g();
        q();
    }

    public void h(long j) {
        long j2 = this.n;
        if (j2 != -1) {
            this.p = j2;
            this.q = this.o;
        }
        this.m++;
        this.f21467a.f(j * 1000);
        q();
    }

    public void i(float f) {
        this.i = f;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.d = true;
        n();
        if (this.f21468b != null) {
            ((e) mf.e(this.f21469c)).a();
            this.f21468b.a(new b.a() { // from class: e74
                @Override // g74.b.a
                public final void a(Display display) {
                    this.f20404a.p(display);
                }
            });
        }
        r(false);
    }

    public void l() {
        this.d = false;
        b bVar = this.f21468b;
        if (bVar != null) {
            bVar.unregister();
            ((e) mf.e(this.f21469c)).e();
        }
        d();
    }

    public void m(@Nullable Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.e == surface) {
            return;
        }
        d();
        this.e = surface;
        r(true);
    }

    public void o(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        r(true);
    }
}
