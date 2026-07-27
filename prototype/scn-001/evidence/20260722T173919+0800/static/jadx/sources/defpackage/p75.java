package defpackage;

import android.content.Context;
import android.hardware.Camera;
import com.hisign.live.vl.sdk.THIDLiveDetectLibrary;
import defpackage.ix4;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import sign.g;
import sign.snake;

/* JADX INFO: loaded from: classes5.dex */
public class p75 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p55 f25146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ix4 f25147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l1.a f25148c;
    public boolean d;
    public qt4 e;
    public ExecutorService f;
    public int g;

    public class a implements xt4 {
        public a() {
        }

        public void a(byte[] bArr, int i, int i2, int i3) {
            qt4 qt4Var;
            ix4.a aVar = p75.this.f25147b.f22889b;
            if (aVar != null && aVar.f22893c) {
                snake snakeVar = aVar.f22891a;
                synchronized (snakeVar) {
                    try {
                        if (i == 0) {
                            snakeVar.f26233a = new byte[((i2 * i3) * 3) / 2];
                        } else if (i == 1) {
                            snakeVar.f26233a = new byte[i2 * i3 * 3];
                        } else if (i == 2) {
                            snakeVar.f26233a = new byte[i2 * i3 * 2];
                        }
                        byte[] bArr2 = snakeVar.f26233a;
                        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
                        snakeVar.f26234b = i;
                        snakeVar.f26235c = i2;
                        snakeVar.d = i3;
                        snakeVar.e = 0;
                        snakeVar.f = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar.f22892b = true;
            }
            p75 p75Var = p75.this;
            if (!p75Var.d || (qt4Var = p75Var.e) == null) {
                return;
            }
            m55 m55Var = qt4Var.f25706b;
            m55Var.getClass();
            m55Var.b(bArr, bArr.length);
        }
    }

    public class b implements b45 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m65 f25150a;

        public b(m65 m65Var) {
            this.f25150a = m65Var;
        }
    }

    public p75(Context context, String str, String str2, g75 g75Var) throws g {
        this.f25147b = new ix4(context, str, str2);
        this.f25146a = new c45(context, g75Var);
        boolean zE = e(g75Var.e);
        this.d = zE;
        if (zE) {
            this.f = Executors.newSingleThreadExecutor();
            c(g75Var);
        }
    }

    public void a() {
        ix4 ix4Var = this.f25147b;
        ix4Var.f22888a = null;
        THIDLiveDetectLibrary.INSTANCE.liveReset();
        ix4.a aVar = ix4Var.f22889b;
        if (aVar != null) {
            aVar.f22893c = false;
        }
        c45 c45Var = (c45) this.f25146a;
        c45Var.e = null;
        Camera camera = c45Var.d;
        if (camera != null) {
            camera.setPreviewCallback(null);
            c45Var.d.stopPreview();
            c45Var.d.release();
            c45Var.d = null;
            c45Var.i = false;
        }
        qt4 qt4Var = this.e;
        if (qt4Var == null || !qt4Var.l) {
            return;
        }
        synchronized (qt4Var) {
            qt4Var.l = false;
            m55 m55Var = qt4Var.f25706b;
            m55Var.f.set(false);
            m55Var.f24101b.add(new byte[0]);
            if (qt4Var.m) {
                qt4Var.d.d.set(false);
                m55 m55Var2 = qt4Var.f25707c;
                m55Var2.f.set(false);
                m55Var2.f24101b.add(new byte[0]);
            }
            qt4Var.notifyAll();
        }
    }

    public void b(float f) {
        c45 c45Var = (c45) this.f25146a;
        Camera.Parameters parameters = c45Var.d.getParameters();
        if (parameters.isZoomSupported()) {
            int maxZoom = parameters.getMaxZoom();
            if (f < 0.0f || f > maxZoom) {
                return;
            }
            parameters.setZoom((int) f);
            c45Var.d.setParameters(parameters);
        }
    }

    public final void c(g75 g75Var) throws g {
        z35 z35Var = new z35();
        z35Var.e = false;
        z35Var.f = 16000;
        z35Var.g = 44100;
        z35Var.h = 16;
        z35Var.i = 1;
        int i = g75Var.f21478c;
        z35Var.f28610a = i;
        int i2 = g75Var.f21477b;
        z35Var.f28611b = i2;
        int i3 = g75Var.d;
        if (i3 > 0) {
            z35Var.f28612c = i3;
        } else {
            z35Var.f28612c = i * i2 * 2;
        }
        z35Var.d = 30;
        try {
            this.e = new qt4(g75Var.e, z35Var);
        } catch (Exception e) {
            throw new g(e.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (r8 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        r8 = defpackage.ko4.a("you should set action ");
        r8.append(sign.ivl.Still);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        throw new sign.g(r8.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(java.util.ArrayList<defpackage.o55> r7, defpackage.m65 r8) throws sign.g {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p75.d(java.util.ArrayList, m65):void");
    }

    public final boolean e(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return str.endsWith(".mp4");
    }
}
