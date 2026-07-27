package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class st {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SurfaceHolder f26303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SurfaceTexture f26304b;

    public st(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalArgumentException("surfaceHolder may not be null");
        }
        this.f26303a = surfaceHolder;
    }

    public void a(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.f26303a;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.f26304b);
        }
    }

    public st(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            this.f26304b = surfaceTexture;
            return;
        }
        throw new IllegalArgumentException("surfaceTexture may not be null");
    }
}
