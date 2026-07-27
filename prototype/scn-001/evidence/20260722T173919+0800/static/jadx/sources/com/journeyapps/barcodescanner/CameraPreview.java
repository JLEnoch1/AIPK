package com.journeyapps.barcodescanner;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import defpackage.bt;
import defpackage.g03;
import defpackage.jm3;
import defpackage.l93;
import defpackage.m93;
import defpackage.oj0;
import defpackage.q54;
import defpackage.rx0;
import defpackage.st;
import defpackage.sx0;
import defpackage.tv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CameraPreview extends ViewGroup {
    private static final String A = "CameraPreview";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bt f13000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WindowManager f13001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f13002c;
    private boolean d;
    private SurfaceView e;
    private TextureView f;
    private boolean g;
    private m93 h;
    private int i;
    private List<f> j;
    private oj0 k;
    private CameraSettings l;
    private jm3 m;
    private jm3 n;
    private Rect o;
    private jm3 p;
    private Rect q;
    private Rect r;
    private jm3 s;
    private double t;
    private g03 u;
    private boolean v;
    private final SurfaceHolder.Callback w;
    private final Handler.Callback x;
    private l93 y;
    private final f z;

    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            CameraPreview.this.p = new jm3(i, i2);
            CameraPreview.this.C();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (surfaceHolder == null) {
                Log.e(CameraPreview.A, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            CameraPreview.this.p = new jm3(i2, i3);
            CameraPreview.this.C();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            CameraPreview.this.p = null;
        }
    }

    class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == R.id.zxing_prewiew_size_ready) {
                CameraPreview.this.w((jm3) message.obj);
                return true;
            }
            if (i != R.id.zxing_camera_error) {
                if (i != R.id.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.z.b();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!CameraPreview.this.r()) {
                return false;
            }
            CameraPreview.this.u();
            CameraPreview.this.z.c(exc);
            return false;
        }
    }

    class d implements l93 {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            CameraPreview.this.z();
        }

        @Override // defpackage.l93
        public void a(int i) {
            CameraPreview.this.f13002c.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13019a.c();
                }
            }, 250L);
        }
    }

    class e implements f {
        e() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void a() {
            Iterator it = CameraPreview.this.j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void b() {
            Iterator it = CameraPreview.this.j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
            Iterator it = CameraPreview.this.j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(exc);
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void d() {
            Iterator it = CameraPreview.this.j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void e() {
            Iterator it = CameraPreview.this.j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).e();
            }
        }
    }

    public interface f {
        void a();

        void b();

        void c(Exception exc);

        void d();

        void e();
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.g = false;
        this.i = -1;
        this.j = new ArrayList();
        this.l = new CameraSettings();
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = 0.1d;
        this.u = null;
        this.v = false;
        this.w = new b();
        this.x = new c();
        this.y = new d();
        this.z = new e();
        p(context, attributeSet, 0, 0);
    }

    private void A() {
        if (this.d) {
            TextureView textureView = new TextureView(getContext());
            this.f = textureView;
            textureView.setSurfaceTextureListener(D());
            addView(this.f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.e = surfaceView;
        surfaceView.getHolder().addCallback(this.w);
        addView(this.e);
    }

    private void B(st stVar) {
        if (this.g || this.f13000a == null) {
            return;
        }
        Log.i(A, "Starting preview");
        this.f13000a.z(stVar);
        this.f13000a.B();
        this.g = true;
        x();
        this.z.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        Rect rect;
        jm3 jm3Var = this.p;
        if (jm3Var == null || this.n == null || (rect = this.o) == null) {
            return;
        }
        if (this.e != null && jm3Var.equals(new jm3(rect.width(), this.o.height()))) {
            B(new st(this.e.getHolder()));
            return;
        }
        TextureView textureView = this.f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.n != null) {
            this.f.setTransform(l(new jm3(this.f.getWidth(), this.f.getHeight()), this.n));
        }
        B(new st(this.f.getSurfaceTexture()));
    }

    @TargetApi(14)
    private TextureView.SurfaceTextureListener D() {
        return new a();
    }

    private int getDisplayRotation() {
        return this.f13001b.getDefaultDisplay().getRotation();
    }

    private void j() {
        jm3 jm3Var;
        oj0 oj0Var;
        jm3 jm3Var2 = this.m;
        if (jm3Var2 == null || (jm3Var = this.n) == null || (oj0Var = this.k) == null) {
            this.r = null;
            this.q = null;
            this.o = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i = jm3Var.f23116a;
        int i2 = jm3Var.f23117b;
        int i3 = jm3Var2.f23116a;
        int i4 = jm3Var2.f23117b;
        Rect rectD = oj0Var.d(jm3Var);
        if (rectD.width() <= 0 || rectD.height() <= 0) {
            return;
        }
        this.o = rectD;
        this.q = k(new Rect(0, 0, i3, i4), this.o);
        Rect rect = new Rect(this.q);
        Rect rect2 = this.o;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i) / this.o.width(), (rect.top * i2) / this.o.height(), (rect.right * i) / this.o.width(), (rect.bottom * i2) / this.o.height());
        this.r = rect3;
        if (rect3.width() > 0 && this.r.height() > 0) {
            this.z.a();
            return;
        }
        this.r = null;
        this.q = null;
        Log.w(A, "Preview frame is too small");
    }

    private void m(jm3 jm3Var) {
        this.m = jm3Var;
        bt btVar = this.f13000a;
        if (btVar == null || btVar.n() != null) {
            return;
        }
        oj0 oj0Var = new oj0(getDisplayRotation(), jm3Var);
        this.k = oj0Var;
        oj0Var.e(getPreviewScalingStrategy());
        this.f13000a.x(this.k);
        this.f13000a.m();
        boolean z = this.v;
        if (z) {
            this.f13000a.A(z);
        }
    }

    private void o() {
        if (this.f13000a != null) {
            Log.w(A, "initCamera called twice");
            return;
        }
        bt btVarN = n();
        this.f13000a = btVarN;
        btVarN.y(this.f13002c);
        this.f13000a.u();
        this.i = getDisplayRotation();
    }

    private void p(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        q(attributeSet);
        this.f13001b = (WindowManager) context.getSystemService("window");
        this.f13002c = new Handler(this.x);
        this.h = new m93();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(jm3 jm3Var) {
        this.n = jm3Var;
        if (this.m != null) {
            j();
            requestLayout();
            C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (!r() || getDisplayRotation() == this.i) {
            return;
        }
        u();
        y();
    }

    public bt getCameraInstance() {
        return this.f13000a;
    }

    public CameraSettings getCameraSettings() {
        return this.l;
    }

    public Rect getFramingRect() {
        return this.q;
    }

    public jm3 getFramingRectSize() {
        return this.s;
    }

    public double getMarginFraction() {
        return this.t;
    }

    public Rect getPreviewFramingRect() {
        return this.r;
    }

    public g03 getPreviewScalingStrategy() {
        g03 g03Var = this.u;
        return g03Var != null ? g03Var : this.f != null ? new tv() : new rx0();
    }

    public jm3 getPreviewSize() {
        return this.n;
    }

    public void i(f fVar) {
        this.j.add(fVar);
    }

    protected Rect k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.s != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.s.f23116a) / 2), Math.max(0, (rect3.height() - this.s.f23117b) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.t, ((double) rect3.height()) * this.t);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    protected Matrix l(jm3 jm3Var, jm3 jm3Var2) {
        float f2;
        float f3 = jm3Var.f23116a / jm3Var.f23117b;
        float f4 = jm3Var2.f23116a / jm3Var2.f23117b;
        float f5 = 1.0f;
        if (f3 < f4) {
            f5 = f4 / f3;
            f2 = 1.0f;
        } else {
            f2 = f3 / f4;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f5, f2);
        int i = jm3Var.f23116a;
        int i2 = jm3Var.f23117b;
        matrix.postTranslate((i - (i * f5)) / 2.0f, (i2 - (i2 * f2)) / 2.0f);
        return matrix;
    }

    protected bt n() {
        bt btVar = new bt(getContext());
        btVar.w(this.l);
        return btVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        A();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m(new jm3(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.e;
        if (surfaceView == null) {
            TextureView textureView = this.f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.o;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.v);
        return bundle;
    }

    protected void q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.s = new jm3(dimension, dimension2);
        }
        this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this.u = new tv();
        } else if (integer == 2) {
            this.u = new rx0();
        } else if (integer == 3) {
            this.u = new sx0();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    protected boolean r() {
        return this.f13000a != null;
    }

    public boolean s() {
        bt btVar = this.f13000a;
        return btVar == null || btVar.p();
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.l = cameraSettings;
    }

    public void setFramingRectSize(jm3 jm3Var) {
        this.s = jm3Var;
    }

    public void setMarginFraction(double d2) {
        if (d2 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.t = d2;
    }

    public void setPreviewScalingStrategy(g03 g03Var) {
        this.u = g03Var;
    }

    public void setTorch(boolean z) {
        this.v = z;
        bt btVar = this.f13000a;
        if (btVar != null) {
            btVar.A(z);
        }
    }

    public void setUseTextureView(boolean z) {
        this.d = z;
    }

    public boolean t() {
        return this.g;
    }

    public void u() {
        TextureView textureView;
        SurfaceView surfaceView;
        q54.a();
        Log.d(A, "pause()");
        this.i = -1;
        bt btVar = this.f13000a;
        if (btVar != null) {
            btVar.l();
            this.f13000a = null;
            this.g = false;
        } else {
            this.f13002c.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.p == null && (surfaceView = this.e) != null) {
            surfaceView.getHolder().removeCallback(this.w);
        }
        if (this.p == null && (textureView = this.f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.m = null;
        this.n = null;
        this.r = null;
        this.h.f();
        this.z.d();
    }

    public void v() {
        bt cameraInstance = getCameraInstance();
        u();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.p() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    protected void x() {
    }

    public void y() {
        q54.a();
        Log.d(A, "resume()");
        o();
        if (this.p != null) {
            C();
        } else {
            SurfaceView surfaceView = this.e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.w);
            } else {
                TextureView textureView = this.f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        D().onSurfaceTextureAvailable(this.f.getSurfaceTexture(), this.f.getWidth(), this.f.getHeight());
                    } else {
                        this.f.setSurfaceTextureListener(D());
                    }
                }
            }
        }
        requestLayout();
        this.h.e(getContext(), this.y);
    }
}
