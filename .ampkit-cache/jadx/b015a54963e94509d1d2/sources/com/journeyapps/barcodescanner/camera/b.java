package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import defpackage.f03;
import defpackage.hn2;
import defpackage.jm3;
import defpackage.jn3;
import defpackage.oj0;
import defpackage.st;
import defpackage.ui;
import defpackage.w5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final String n = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f13027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Camera.CameraInfo f13028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ui f13029c;
    private w5 d;
    private boolean e;
    private String f;
    private oj0 h;
    private jm3 i;
    private jm3 j;
    private Context l;
    private CameraSettings g = new CameraSettings();
    private int k = -1;
    private final a m = new a();

    private final class a implements Camera.PreviewCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f03 f13030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private jm3 f13031b;

        public a() {
        }

        public void a(f03 f03Var) {
            this.f13030a = f03Var;
        }

        public void b(jm3 jm3Var) {
            this.f13031b = jm3Var;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            jm3 jm3Var = this.f13031b;
            f03 f03Var = this.f13030a;
            if (jm3Var == null || f03Var == null) {
                Log.d(b.n, "Got preview callback, but no handler or resolution available");
                if (f03Var != null) {
                    f03Var.b(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                jn3 jn3Var = new jn3(bArr, jm3Var.f23116a, jm3Var.f23117b, camera.getParameters().getPreviewFormat(), b.this.f());
                if (b.this.f13028b.facing == 1) {
                    jn3Var.e(true);
                }
                f03Var.a(jn3Var);
            } catch (RuntimeException e) {
                Log.e(b.n, "Camera preview failed", e);
                f03Var.b(e);
            }
        }
    }

    public b(Context context) {
        this.l = context;
    }

    private int c() {
        int iC = this.h.c();
        int i = 0;
        if (iC != 0) {
            if (iC == 1) {
                i = 90;
            } else if (iC == 2) {
                i = 180;
            } else if (iC == 3) {
                i = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.f13028b;
        int i2 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
        Log.i(n, "Camera Display Orientation: " + i2);
        return i2;
    }

    private Camera.Parameters g() {
        Camera.Parameters parameters = this.f13027a.getParameters();
        String str = this.f;
        if (str == null) {
            this.f = parameters.flatten();
        } else {
            parameters.unflatten(str);
        }
        return parameters;
    }

    private static List<jm3> i(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new jm3(previewSize.width, previewSize.height);
                arrayList.add(new jm3(previewSize.width, previewSize.height));
            }
            return arrayList;
        }
        for (Camera.Size size : supportedPreviewSizes) {
            arrayList.add(new jm3(size.width, size.height));
        }
        return arrayList;
    }

    private void n(int i) {
        this.f13027a.setDisplayOrientation(i);
    }

    private void p(boolean z) {
        Camera.Parameters parametersG = g();
        if (parametersG == null) {
            Log.w(n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = n;
        Log.i(str, "Initial camera parameters: " + parametersG.flatten());
        if (z) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        com.journeyapps.barcodescanner.camera.a.g(parametersG, this.g.a(), z);
        if (!z) {
            com.journeyapps.barcodescanner.camera.a.k(parametersG, false);
            if (this.g.h()) {
                com.journeyapps.barcodescanner.camera.a.i(parametersG);
            }
            if (this.g.e()) {
                com.journeyapps.barcodescanner.camera.a.c(parametersG);
            }
            if (this.g.g()) {
                com.journeyapps.barcodescanner.camera.a.l(parametersG);
                com.journeyapps.barcodescanner.camera.a.h(parametersG);
                com.journeyapps.barcodescanner.camera.a.j(parametersG);
            }
        }
        List<jm3> listI = i(parametersG);
        if (listI.size() == 0) {
            this.i = null;
        } else {
            jm3 jm3VarA = this.h.a(listI, j());
            this.i = jm3VarA;
            parametersG.setPreviewSize(jm3VarA.f23116a, jm3VarA.f23117b);
        }
        if (Build.DEVICE.equals("glass-1")) {
            com.journeyapps.barcodescanner.camera.a.e(parametersG);
        }
        Log.i(str, "Final camera parameters: " + parametersG.flatten());
        this.f13027a.setParameters(parametersG);
    }

    private void r() {
        try {
            int iC = c();
            this.k = iC;
            n(iC);
        } catch (Exception unused) {
            Log.w(n, "Failed to set rotation.");
        }
        try {
            p(false);
        } catch (Exception unused2) {
            try {
                p(true);
            } catch (Exception unused3) {
                Log.w(n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f13027a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.j = this.i;
        } else {
            this.j = new jm3(previewSize.width, previewSize.height);
        }
        this.m.b(this.j);
    }

    public void d() {
        Camera camera = this.f13027a;
        if (camera != null) {
            camera.release();
            this.f13027a = null;
        }
    }

    public void e() {
        if (this.f13027a == null) {
            throw new RuntimeException("Camera not open");
        }
        r();
    }

    public int f() {
        return this.k;
    }

    public jm3 h() {
        if (this.j == null) {
            return null;
        }
        return j() ? this.j.c() : this.j;
    }

    public boolean j() {
        int i = this.k;
        if (i != -1) {
            return i % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    public boolean k() {
        String flashMode;
        Camera.Parameters parameters = this.f13027a.getParameters();
        if (parameters == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return "on".equals(flashMode) || "torch".equals(flashMode);
    }

    public void l() {
        Camera cameraB = hn2.b(this.g.b());
        this.f13027a = cameraB;
        if (cameraB == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iA = hn2.a(this.g.b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f13028b = cameraInfo;
        Camera.getCameraInfo(iA, cameraInfo);
    }

    public void m(f03 f03Var) {
        Camera camera = this.f13027a;
        if (camera == null || !this.e) {
            return;
        }
        this.m.a(f03Var);
        camera.setOneShotPreviewCallback(this.m);
    }

    public void o(CameraSettings cameraSettings) {
        this.g = cameraSettings;
    }

    public void q(oj0 oj0Var) {
        this.h = oj0Var;
    }

    public void s(st stVar) throws IOException {
        stVar.a(this.f13027a);
    }

    public void t(boolean z) {
        if (this.f13027a != null) {
            try {
                if (z != k()) {
                    ui uiVar = this.f13029c;
                    if (uiVar != null) {
                        uiVar.j();
                    }
                    Camera.Parameters parameters = this.f13027a.getParameters();
                    com.journeyapps.barcodescanner.camera.a.k(parameters, z);
                    if (this.g.f()) {
                        com.journeyapps.barcodescanner.camera.a.d(parameters, z);
                    }
                    this.f13027a.setParameters(parameters);
                    ui uiVar2 = this.f13029c;
                    if (uiVar2 != null) {
                        uiVar2.i();
                    }
                }
            } catch (RuntimeException e) {
                Log.e(n, "Failed to set torch", e);
            }
        }
    }

    public void u() {
        Camera camera = this.f13027a;
        if (camera == null || this.e) {
            return;
        }
        camera.startPreview();
        this.e = true;
        this.f13029c = new ui(this.f13027a, this.g);
        w5 w5Var = new w5(this.l, this, this.g);
        this.d = w5Var;
        w5Var.d();
    }

    public void v() {
        ui uiVar = this.f13029c;
        if (uiVar != null) {
            uiVar.j();
            this.f13029c = null;
        }
        w5 w5Var = this.d;
        if (w5Var != null) {
            w5Var.e();
            this.d = null;
        }
        Camera camera = this.f13027a;
        if (camera == null || !this.e) {
            return;
        }
        camera.stopPreview();
        this.m.a(null);
        this.e = false;
    }
}
