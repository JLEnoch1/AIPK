package defpackage;

import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import me.dm7.barcodescanner.core.BarcodeScannerView;

/* JADX INFO: loaded from: classes5.dex */
public class xs extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BarcodeScannerView f27851a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27852a;

        /* JADX INFO: renamed from: xs$a$a, reason: collision with other inner class name */
        class RunnableC0728a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Camera f27854a;

            RunnableC0728a(Camera camera) {
                this.f27854a = camera;
            }

            @Override // java.lang.Runnable
            public void run() {
                xs.this.f27851a.setupCameraPreview(vt.a(this.f27854a, a.this.f27852a));
            }
        }

        a(int i) {
            this.f27852a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            new Handler(Looper.getMainLooper()).post(new RunnableC0728a(ut.a(this.f27852a)));
        }
    }

    public xs(BarcodeScannerView barcodeScannerView) {
        super("CameraHandlerThread");
        this.f27851a = barcodeScannerView;
        start();
    }

    public void b(int i) {
        new Handler(getLooper()).post(new a(i));
    }
}
