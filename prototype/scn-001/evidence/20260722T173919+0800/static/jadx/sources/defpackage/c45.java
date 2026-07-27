package defpackage;

import android.app.Activity;
import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.view.SurfaceHolder;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class c45 extends p55 {
    public Camera d;
    public xt4 e;
    public SurfaceHolder f;
    public int g;
    public int h;
    public boolean i;

    public c45(Context context, g75 g75Var) {
        this.f25127a = g75Var;
        this.i = false;
        int iC = c(g75Var.f21476a);
        this.g = iC;
        if (iC != -1) {
            this.h = f(context, iC);
            this.f25128b = b(context, this.g);
            this.f25129c = this.g != 0;
        }
    }

    public static int a() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == 0) {
                return i;
            }
        }
        return -1;
    }

    public static int b(Context context, int i) {
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        int i2 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i2 = 90;
            } else if (rotation == 2) {
                i2 = 180;
            } else if (rotation == 3) {
                i2 = 270;
            }
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        StringBuilder sbA = ko4.a("cameraInfo = ");
        sbA.append(cameraInfo.orientation);
        sbA.append("degree = ");
        sbA.append(i2);
        Log.i("DeviceCamera", sbA.toString());
        return (360 - ((cameraInfo.orientation + i2) % 360)) % 360;
    }

    public static int c(String str) {
        int iE;
        if (str.equals("0")) {
            iE = a();
            if (iE == -1) {
                return e();
            }
        } else {
            if (!str.equals("1")) {
                return -1;
            }
            iE = e();
            if (iE == -1) {
                return a();
            }
        }
        return iE;
    }

    public static void d(c45 c45Var, SurfaceHolder surfaceHolder) {
        if (c45Var.f == surfaceHolder) {
            return;
        }
        c45Var.f = surfaceHolder;
        Camera camera = c45Var.d;
        if (camera == null) {
            return;
        }
        if (surfaceHolder == null) {
            camera.stopPreview();
            c45Var.i = false;
            return;
        }
        try {
            camera.setPreviewDisplay(surfaceHolder);
        } catch (IOException e) {
            e.printStackTrace();
        }
        c45Var.d.startPreview();
        c45Var.i = true;
    }

    public static int e() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == 1) {
                return i;
            }
        }
        return -1;
    }

    public static int f(Context context, int i) {
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        int i2 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i2 = 90;
            } else if (rotation == 2) {
                i2 = 180;
            } else if (rotation == 3) {
                i2 = 270;
            }
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i2) % 360)) % 360 : ((cameraInfo.orientation - i2) + 360) % 360;
    }

    public final void g() throws Exception {
        boolean z;
        Camera.Parameters parameters = this.d.getParameters();
        parameters.setPreviewFormat(17);
        if (parameters.getSupportedFocusModes().contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
        }
        Iterator<Camera.Size> it = parameters.getSupportedPreviewSizes().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Camera.Size next = it.next();
            int i = next.width;
            g75 g75Var = this.f25127a;
            int i2 = g75Var.f21477b;
            if (i == i2) {
                int i3 = next.height;
                int i4 = g75Var.f21478c;
                if (i3 == i4) {
                    parameters.setPreviewSize(i2, i4);
                    z = true;
                    break;
                }
            }
        }
        if (!z) {
            throw new Exception("invalid preview size");
        }
        this.d.setParameters(parameters);
    }
}
