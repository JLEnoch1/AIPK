package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.google.zxing.client.android.R;

/* JADX INFO: loaded from: classes4.dex */
public class fa0 {
    private static final String k = "fa0";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bt f20740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f20741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f20742c;
    private w90 d;
    private Handler e;
    private Rect f;
    private boolean g = false;
    private final Object h = new Object();
    private final Handler.Callback i = new a();
    private final f03 j = new b();

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == R.id.zxing_decode) {
                fa0.this.g((jn3) message.obj);
                return true;
            }
            if (i != R.id.zxing_preview_failed) {
                return true;
            }
            fa0.this.h();
            return true;
        }
    }

    class b implements f03 {
        b() {
        }

        @Override // defpackage.f03
        public void a(jn3 jn3Var) {
            synchronized (fa0.this.h) {
                if (fa0.this.g) {
                    fa0.this.f20742c.obtainMessage(R.id.zxing_decode, jn3Var).sendToTarget();
                }
            }
        }

        @Override // defpackage.f03
        public void b(Exception exc) {
            synchronized (fa0.this.h) {
                if (fa0.this.g) {
                    fa0.this.f20742c.obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                }
            }
        }
    }

    public fa0(bt btVar, w90 w90Var, Handler handler) {
        q54.a();
        this.f20740a = btVar;
        this.d = w90Var;
        this.e = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(jn3 jn3Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        jn3Var.d(this.f);
        m02 m02VarF = f(jn3Var);
        g83 g83VarC = m02VarF != null ? this.d.c(m02VarF) : null;
        if (g83VarC != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(k, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.e != null) {
                Message messageObtain = Message.obtain(this.e, R.id.zxing_decode_succeeded, new dk(g83VarC, jn3Var));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.e;
            if (handler != null) {
                Message.obtain(handler, R.id.zxing_decode_failed).sendToTarget();
            }
        }
        if (this.e != null) {
            Message.obtain(this.e, R.id.zxing_possible_result_points, dk.e(this.d.d(), jn3Var)).sendToTarget();
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f20740a.v(this.j);
    }

    protected m02 f(jn3 jn3Var) {
        if (this.f == null) {
            return null;
        }
        return jn3Var.a();
    }

    public void i(Rect rect) {
        this.f = rect;
    }

    public void j(w90 w90Var) {
        this.d = w90Var;
    }

    public void k() {
        q54.a();
        HandlerThread handlerThread = new HandlerThread(k);
        this.f20741b = handlerThread;
        handlerThread.start();
        this.f20742c = new Handler(this.f20741b.getLooper(), this.i);
        this.g = true;
        h();
    }

    public void l() {
        q54.a();
        synchronized (this.h) {
            this.g = false;
            this.f20742c.removeCallbacksAndMessages(null);
            this.f20741b.quit();
        }
    }
}
