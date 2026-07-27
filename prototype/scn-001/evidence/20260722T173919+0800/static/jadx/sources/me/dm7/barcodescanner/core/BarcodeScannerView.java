package me.dm7.barcodescanner.core;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import defpackage.rg1;
import defpackage.ut;
import defpackage.vt;
import defpackage.xs;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BarcodeScannerView extends FrameLayout implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vt f24178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CameraPreview f24179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private rg1 f24180c;
    private Rect d;
    private xs e;
    private Boolean f;
    private boolean g;
    private boolean h;
    private boolean i;

    @ColorInt
    private int j;

    @ColorInt
    private int k;
    private int l;
    private int m;
    private int n;
    private boolean o;
    private int p;
    private boolean q;
    private float r;
    private int s;
    private float t;

    public BarcodeScannerView(Context context) {
        super(context);
        this.g = true;
        this.h = true;
        this.i = true;
        this.j = getResources().getColor(R.color.viewfinder_laser);
        this.k = getResources().getColor(R.color.viewfinder_border);
        this.l = getResources().getColor(R.color.viewfinder_mask);
        this.m = getResources().getInteger(R.integer.viewfinder_border_width);
        this.n = getResources().getInteger(R.integer.viewfinder_border_length);
        this.o = false;
        this.p = 0;
        this.q = false;
        this.r = 1.0f;
        this.s = 0;
        this.t = 0.1f;
        d();
    }

    private void d() {
        this.f24180c = a(getContext());
    }

    protected rg1 a(Context context) {
        ViewFinderView viewFinderView = new ViewFinderView(context);
        viewFinderView.setBorderColor(this.k);
        viewFinderView.setLaserColor(this.j);
        viewFinderView.setLaserEnabled(this.i);
        viewFinderView.setBorderStrokeWidth(this.m);
        viewFinderView.setBorderLineLength(this.n);
        viewFinderView.setMaskColor(this.l);
        viewFinderView.setBorderCornerRounded(this.o);
        viewFinderView.setBorderCornerRadius(this.p);
        viewFinderView.setSquareViewFinder(this.q);
        viewFinderView.setViewFinderOffset(this.s);
        return viewFinderView;
    }

    public synchronized Rect b(int i, int i2) {
        if (this.d == null) {
            Rect framingRect = this.f24180c.getFramingRect();
            int width = this.f24180c.getWidth();
            int height = this.f24180c.getHeight();
            if (framingRect != null && width != 0 && height != 0) {
                Rect rect = new Rect(framingRect);
                if (i < width) {
                    rect.left = (rect.left * i) / width;
                    rect.right = (rect.right * i) / width;
                }
                if (i2 < height) {
                    rect.top = (rect.top * i2) / height;
                    rect.bottom = (rect.bottom * i2) / height;
                }
                this.d = rect;
            }
            return null;
        }
        return this.d;
    }

    public byte[] c(byte[] bArr, Camera camera) {
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        int i = previewSize.width;
        int i2 = previewSize.height;
        int rotationCount = getRotationCount();
        if (rotationCount == 1 || rotationCount == 3) {
            int i3 = 0;
            while (i3 < rotationCount) {
                byte[] bArr2 = new byte[bArr.length];
                for (int i4 = 0; i4 < i2; i4++) {
                    for (int i5 = 0; i5 < i; i5++) {
                        bArr2[(((i5 * i2) + i2) - i4) - 1] = bArr[(i4 * i) + i5];
                    }
                }
                i3++;
                bArr = bArr2;
                int i6 = i;
                i = i2;
                i2 = i6;
            }
        }
        return bArr;
    }

    public void e() {
        f(ut.b());
    }

    public void f(int i) {
        if (this.e == null) {
            this.e = new xs(this);
        }
        this.e.b(i);
    }

    public void g() {
        if (this.f24178a != null) {
            this.f24179b.o();
            this.f24179b.k(null, null);
            this.f24178a.f27202a.release();
            this.f24178a = null;
        }
        xs xsVar = this.e;
        if (xsVar != null) {
            xsVar.quit();
            this.e = null;
        }
    }

    public boolean getFlash() {
        vt vtVar = this.f24178a;
        return vtVar != null && ut.c(vtVar.f27202a) && this.f24178a.f27202a.getParameters().getFlashMode().equals("torch");
    }

    public int getRotationCount() {
        return this.f24179b.getDisplayOrientation() / 90;
    }

    public void h() {
        CameraPreview cameraPreview = this.f24179b;
        if (cameraPreview != null) {
            cameraPreview.o();
        }
    }

    public void i() {
        vt vtVar = this.f24178a;
        if (vtVar == null || !ut.c(vtVar.f27202a)) {
            return;
        }
        Camera.Parameters parameters = this.f24178a.f27202a.getParameters();
        if (parameters.getFlashMode().equals("torch")) {
            parameters.setFlashMode("off");
        } else {
            parameters.setFlashMode("torch");
        }
        this.f24178a.f27202a.setParameters(parameters);
    }

    public void setAspectTolerance(float f) {
        this.t = f;
    }

    public void setAutoFocus(boolean z) {
        this.g = z;
        CameraPreview cameraPreview = this.f24179b;
        if (cameraPreview != null) {
            cameraPreview.setAutoFocus(z);
        }
    }

    public void setBorderAlpha(float f) {
        this.r = f;
        this.f24180c.setBorderAlpha(f);
        this.f24180c.a();
    }

    public void setBorderColor(int i) {
        this.k = i;
        this.f24180c.setBorderColor(i);
        this.f24180c.a();
    }

    public void setBorderCornerRadius(int i) {
        this.p = i;
        this.f24180c.setBorderCornerRadius(i);
        this.f24180c.a();
    }

    public void setBorderLineLength(int i) {
        this.n = i;
        this.f24180c.setBorderLineLength(i);
        this.f24180c.a();
    }

    public void setBorderStrokeWidth(int i) {
        this.m = i;
        this.f24180c.setBorderStrokeWidth(i);
        this.f24180c.a();
    }

    public void setFlash(boolean z) {
        this.f = Boolean.valueOf(z);
        vt vtVar = this.f24178a;
        if (vtVar == null || !ut.c(vtVar.f27202a)) {
            return;
        }
        Camera.Parameters parameters = this.f24178a.f27202a.getParameters();
        if (z) {
            if (parameters.getFlashMode().equals("torch")) {
                return;
            } else {
                parameters.setFlashMode("torch");
            }
        } else if (parameters.getFlashMode().equals("off")) {
            return;
        } else {
            parameters.setFlashMode("off");
        }
        this.f24178a.f27202a.setParameters(parameters);
    }

    public void setIsBorderCornerRounded(boolean z) {
        this.o = z;
        this.f24180c.setBorderCornerRounded(z);
        this.f24180c.a();
    }

    public void setLaserColor(int i) {
        this.j = i;
        this.f24180c.setLaserColor(i);
        this.f24180c.a();
    }

    public void setLaserEnabled(boolean z) {
        this.i = z;
        this.f24180c.setLaserEnabled(z);
        this.f24180c.a();
    }

    public void setMaskColor(int i) {
        this.l = i;
        this.f24180c.setMaskColor(i);
        this.f24180c.a();
    }

    public void setShouldScaleToFill(boolean z) {
        this.h = z;
    }

    public void setSquareViewFinder(boolean z) {
        this.q = z;
        this.f24180c.setSquareViewFinder(z);
        this.f24180c.a();
    }

    public void setupCameraPreview(vt vtVar) {
        this.f24178a = vtVar;
        if (vtVar != null) {
            setupLayout(vtVar);
            this.f24180c.a();
            Boolean bool = this.f;
            if (bool != null) {
                setFlash(bool.booleanValue());
            }
            setAutoFocus(this.g);
        }
    }

    public final void setupLayout(vt vtVar) {
        removeAllViews();
        CameraPreview cameraPreview = new CameraPreview(getContext(), vtVar, this);
        this.f24179b = cameraPreview;
        cameraPreview.setAspectTolerance(this.t);
        this.f24179b.setShouldScaleToFill(this.h);
        if (this.h) {
            addView(this.f24179b);
        } else {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setGravity(17);
            relativeLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            relativeLayout.addView(this.f24179b);
            addView(relativeLayout);
        }
        Object obj = this.f24180c;
        if (!(obj instanceof View)) {
            throw new IllegalArgumentException("IViewFinder object returned by 'createViewFinderView()' should be instance of android.view.View");
        }
        addView((View) obj);
    }
}
