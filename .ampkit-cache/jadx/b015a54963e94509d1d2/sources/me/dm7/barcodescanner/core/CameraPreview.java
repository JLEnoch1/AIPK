package me.dm7.barcodescanner.core;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import defpackage.vt;
import defpackage.xj0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vt f24181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f24182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24183c;
    private boolean d;
    private boolean e;
    private boolean f;
    private Camera.PreviewCallback g;
    private float h;
    private Runnable i;
    Camera.AutoFocusCallback j;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CameraPreview.this.f24181a != null && CameraPreview.this.f24183c && CameraPreview.this.d && CameraPreview.this.e) {
                CameraPreview.this.i();
            }
        }
    }

    class b implements Camera.AutoFocusCallback {
        b() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            CameraPreview.this.j();
        }
    }

    public CameraPreview(Context context, vt vtVar, Camera.PreviewCallback previewCallback) {
        super(context);
        this.f24183c = true;
        this.d = true;
        this.e = false;
        this.f = true;
        this.h = 0.1f;
        this.i = new a();
        this.j = new b();
        h(vtVar, previewCallback);
    }

    private void f(Camera.Size size) {
        Point pointG = g(new Point(getWidth(), getHeight()));
        float f = size.width / size.height;
        int i = pointG.x;
        int i2 = pointG.y;
        if (i / i2 > f) {
            l((int) (i2 * f), i2);
        } else {
            l(i, (int) (i / f));
        }
    }

    private Point g(Point point) {
        return getDisplayOrientation() % 180 == 0 ? point : new Point(point.y, point.x);
    }

    private Camera.Size getOptimalPreviewSize() {
        vt vtVar = this.f24181a;
        Camera.Size size = null;
        if (vtVar == null) {
            return null;
        }
        List<Camera.Size> supportedPreviewSizes = vtVar.f27202a.getParameters().getSupportedPreviewSizes();
        int width = getWidth();
        int height = getHeight();
        if (xj0.a(getContext()) == 1) {
            height = width;
            width = height;
        }
        double d = ((double) width) / ((double) height);
        if (supportedPreviewSizes == null) {
            return null;
        }
        double dAbs = Double.MAX_VALUE;
        double dAbs2 = Double.MAX_VALUE;
        for (Camera.Size size2 : supportedPreviewSizes) {
            if (Math.abs((((double) size2.width) / ((double) size2.height)) - d) <= this.h && Math.abs(size2.height - height) < dAbs2) {
                dAbs2 = Math.abs(size2.height - height);
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : supportedPreviewSizes) {
                if (Math.abs(size3.height - height) < dAbs) {
                    size = size3;
                    dAbs = Math.abs(size3.height - height);
                }
            }
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f24182b.postDelayed(this.i, 1000L);
    }

    private void l(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (getDisplayOrientation() % 180 != 0) {
            i2 = i;
            i = i2;
        }
        if (this.f) {
            float f = i;
            float width = ((View) getParent()).getWidth() / f;
            float f2 = i2;
            float height = ((View) getParent()).getHeight() / f2;
            if (width <= height) {
                width = height;
            }
            i = Math.round(f * width);
            i2 = Math.round(f2 * width);
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        setLayoutParams(layoutParams);
    }

    public int getDisplayOrientation() {
        int i = 0;
        if (this.f24181a == null) {
            return 0;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i2 = this.f24181a.f27203b;
        if (i2 == -1) {
            Camera.getCameraInfo(0, cameraInfo);
        } else {
            Camera.getCameraInfo(i2, cameraInfo);
        }
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                i = 90;
            } else if (rotation == 2) {
                i = 180;
            } else if (rotation == 3) {
                i = 270;
            }
        }
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
    }

    public void h(vt vtVar, Camera.PreviewCallback previewCallback) {
        k(vtVar, previewCallback);
        this.f24182b = new Handler();
        getHolder().addCallback(this);
        getHolder().setType(3);
    }

    public void i() {
        try {
            this.f24181a.f27202a.autoFocus(this.j);
        } catch (RuntimeException unused) {
            j();
        }
    }

    public void k(vt vtVar, Camera.PreviewCallback previewCallback) {
        this.f24181a = vtVar;
        this.g = previewCallback;
    }

    public void m() {
        Camera.Size optimalPreviewSize = getOptimalPreviewSize();
        Camera.Parameters parameters = this.f24181a.f27202a.getParameters();
        parameters.setPreviewSize(optimalPreviewSize.width, optimalPreviewSize.height);
        this.f24181a.f27202a.setParameters(parameters);
        f(optimalPreviewSize);
    }

    public void n() {
        if (this.f24181a != null) {
            try {
                getHolder().addCallback(this);
                this.f24183c = true;
                m();
                this.f24181a.f27202a.setPreviewDisplay(getHolder());
                this.f24181a.f27202a.setDisplayOrientation(getDisplayOrientation());
                this.f24181a.f27202a.setOneShotPreviewCallback(this.g);
                this.f24181a.f27202a.startPreview();
                if (this.d) {
                    if (this.e) {
                        i();
                    } else {
                        j();
                    }
                }
            } catch (Exception e) {
                Log.e("CameraPreview", e.toString(), e);
            }
        }
    }

    public void o() {
        if (this.f24181a != null) {
            try {
                this.f24183c = false;
                getHolder().removeCallback(this);
                this.f24181a.f27202a.cancelAutoFocus();
                this.f24181a.f27202a.setOneShotPreviewCallback(null);
                this.f24181a.f27202a.stopPreview();
            } catch (Exception e) {
                Log.e("CameraPreview", e.toString(), e);
            }
        }
    }

    public void setAspectTolerance(float f) {
        this.h = f;
    }

    public void setAutoFocus(boolean z) {
        if (this.f24181a == null || !this.f24183c || z == this.d) {
            return;
        }
        this.d = z;
        if (!z) {
            Log.v("CameraPreview", "Cancelling autofocus");
            this.f24181a.f27202a.cancelAutoFocus();
        } else if (!this.e) {
            j();
        } else {
            Log.v("CameraPreview", "Starting autofocus");
            i();
        }
    }

    public void setShouldScaleToFill(boolean z) {
        this.f = z;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() == null) {
            return;
        }
        o();
        n();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.e = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.e = false;
        o();
    }
}
