package defpackage;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;

/* JADX INFO: loaded from: classes4.dex */
public class bt {
    private static final String n = "bt";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private tt f2243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private st f2244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.journeyapps.barcodescanner.camera.b f2245c;
    private Handler d;
    private oj0 e;
    private Handler h;
    private boolean f = false;
    private boolean g = true;
    private CameraSettings i = new CameraSettings();
    private Runnable j = new a();
    private Runnable k = new b();
    private Runnable l = new c();
    private Runnable m = new d();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(bt.n, "Opening camera");
                bt.this.f2245c.l();
            } catch (Exception e) {
                bt.this.t(e);
                Log.e(bt.n, "Failed to open camera", e);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(bt.n, "Configuring camera");
                bt.this.f2245c.e();
                if (bt.this.d != null) {
                    bt.this.d.obtainMessage(R.id.zxing_prewiew_size_ready, bt.this.o()).sendToTarget();
                }
            } catch (Exception e) {
                bt.this.t(e);
                Log.e(bt.n, "Failed to configure camera", e);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(bt.n, "Starting preview");
                bt.this.f2245c.s(bt.this.f2244b);
                bt.this.f2245c.u();
            } catch (Exception e) {
                bt.this.t(e);
                Log.e(bt.n, "Failed to start preview", e);
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(bt.n, "Closing camera");
                bt.this.f2245c.v();
                bt.this.f2245c.d();
            } catch (Exception e) {
                Log.e(bt.n, "Failed to close camera", e);
            }
            bt.this.g = true;
            bt.this.d.sendEmptyMessage(R.id.zxing_camera_closed);
            bt.this.f2243a.b();
        }
    }

    public bt(Context context) {
        q54.a();
        this.f2243a = tt.d();
        com.journeyapps.barcodescanner.camera.b bVar = new com.journeyapps.barcodescanner.camera.b(context);
        this.f2245c = bVar;
        bVar.o(this.i);
        this.h = new Handler();
    }

    private void C() {
        if (!this.f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public jm3 o() {
        return this.f2245c.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(f03 f03Var) {
        this.f2245c.m(f03Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(final f03 f03Var) {
        if (this.f) {
            this.f2243a.c(new Runnable() { // from class: at
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1903a.q(f03Var);
                }
            });
        } else {
            Log.d(n, "Camera is closed, not requesting preview");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(boolean z) {
        this.f2245c.t(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(Exception exc) {
        Handler handler = this.d;
        if (handler != null) {
            handler.obtainMessage(R.id.zxing_camera_error, exc).sendToTarget();
        }
    }

    public void A(final boolean z) {
        q54.a();
        if (this.f) {
            this.f2243a.c(new Runnable() { // from class: ys
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28493a.s(z);
                }
            });
        }
    }

    public void B() {
        q54.a();
        C();
        this.f2243a.c(this.l);
    }

    public void l() {
        q54.a();
        if (this.f) {
            this.f2243a.c(this.m);
        } else {
            this.g = true;
        }
        this.f = false;
    }

    public void m() {
        q54.a();
        C();
        this.f2243a.c(this.k);
    }

    public oj0 n() {
        return this.e;
    }

    public boolean p() {
        return this.g;
    }

    public void u() {
        q54.a();
        this.f = true;
        this.g = false;
        this.f2243a.e(this.j);
    }

    public void v(final f03 f03Var) {
        this.h.post(new Runnable() { // from class: zs
            @Override // java.lang.Runnable
            public final void run() {
                this.f28763a.r(f03Var);
            }
        });
    }

    public void w(CameraSettings cameraSettings) {
        if (this.f) {
            return;
        }
        this.i = cameraSettings;
        this.f2245c.o(cameraSettings);
    }

    public void x(oj0 oj0Var) {
        this.e = oj0Var;
        this.f2245c.q(oj0Var);
    }

    public void y(Handler handler) {
        this.d = handler;
    }

    public void z(st stVar) {
        this.f2244b = stVar;
    }
}
