package s2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowManager f13487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f13490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f13492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f13493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f13494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f13496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f13497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f13498l;

    private final class a implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f13499a;

        public a(DisplayManager displayManager) {
            this.f13499a = displayManager;
        }

        public void a() {
            this.f13499a.registerDisplayListener(this, null);
        }

        public void b() {
            this.f13499a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i6) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i6) {
            if (i6 == 0) {
                k.this.h();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i6) {
        }
    }

    private static final class b implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final b f13501f = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f13502a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f13503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f13504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Choreographer f13505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13506e;

        private b() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f13504c = handlerThread;
            handlerThread.start();
            Handler handlerW = s0.w(handlerThread.getLooper(), this);
            this.f13503b = handlerW;
            handlerW.sendEmptyMessage(0);
        }

        private void b() {
            int i6 = this.f13506e + 1;
            this.f13506e = i6;
            if (i6 == 1) {
                this.f13505d.postFrameCallback(this);
            }
        }

        private void c() {
            this.f13505d = Choreographer.getInstance();
        }

        public static b d() {
            return f13501f;
        }

        private void f() {
            int i6 = this.f13506e - 1;
            this.f13506e = i6;
            if (i6 == 0) {
                this.f13505d.removeFrameCallback(this);
                this.f13502a = -9223372036854775807L;
            }
        }

        public void a() {
            this.f13503b.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j6) {
            this.f13502a = j6;
            this.f13505d.postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f13503b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 0) {
                c();
                return true;
            }
            if (i6 == 1) {
                b();
                return true;
            }
            if (i6 != 2) {
                return false;
            }
            f();
            return true;
        }
    }

    public k(Context context) {
        if (context != null) {
            context = context.getApplicationContext();
            this.f13487a = (WindowManager) context.getSystemService("window");
        } else {
            this.f13487a = null;
        }
        if (this.f13487a != null) {
            this.f13489c = s0.f4801a >= 17 ? g(context) : null;
            this.f13488b = b.d();
        } else {
            this.f13489c = null;
            this.f13488b = null;
        }
        this.f13490d = -9223372036854775807L;
        this.f13491e = -9223372036854775807L;
    }

    private static long c(long j6, long j7, long j8) {
        long j9;
        long j10 = j7 + (((j6 - j7) / j8) * j8);
        if (j6 <= j10) {
            j9 = j10 - j8;
        } else {
            j10 = j8 + j10;
            j9 = j10;
        }
        return j10 - j6 < j6 - j9 ? j10 : j9;
    }

    private boolean f(long j6, long j7) {
        return Math.abs((j7 - this.f13496j) - (j6 - this.f13497k)) > 20000000;
    }

    private a g(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new a(displayManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        Display defaultDisplay = this.f13487a.getDefaultDisplay();
        if (defaultDisplay != null) {
            long refreshRate = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
            this.f13490d = refreshRate;
            this.f13491e = (refreshRate * 80) / 100;
        }
    }

    public long b(long j6, long j7) {
        long j8;
        long j9;
        long j10 = 1000 * j6;
        if (this.f13495i) {
            if (j6 != this.f13492f) {
                this.f13498l++;
                this.f13493g = this.f13494h;
            }
            long j11 = this.f13498l;
            if (j11 >= 6) {
                j9 = this.f13493g + ((j10 - this.f13497k) / j11);
                if (!f(j9, j7)) {
                    j8 = (this.f13496j + j9) - this.f13497k;
                }
            } else {
                if (f(j10, j7)) {
                }
                j8 = j7;
                j9 = j10;
            }
            this.f13495i = false;
            j8 = j7;
            j9 = j10;
        } else {
            j8 = j7;
            j9 = j10;
        }
        if (!this.f13495i) {
            this.f13497k = j10;
            this.f13496j = j7;
            this.f13498l = 0L;
            this.f13495i = true;
        }
        this.f13492f = j6;
        this.f13494h = j9;
        b bVar = this.f13488b;
        if (bVar == null || this.f13490d == -9223372036854775807L) {
            return j8;
        }
        long j12 = bVar.f13502a;
        return j12 == -9223372036854775807L ? j8 : c(j8, j12, this.f13490d) - this.f13491e;
    }

    public void d() {
        if (this.f13487a != null) {
            a aVar = this.f13489c;
            if (aVar != null) {
                aVar.b();
            }
            this.f13488b.e();
        }
    }

    public void e() {
        this.f13495i = false;
        if (this.f13487a != null) {
            this.f13488b.a();
            a aVar = this.f13489c;
            if (aVar != null) {
                aVar.a();
            }
            h();
        }
    }
}
