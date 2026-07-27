package defpackage;

import android.hardware.Camera;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class vt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Camera f27202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27203b;

    private vt(@NonNull Camera camera, int i) {
        if (camera == null) {
            throw new NullPointerException("Camera cannot be null");
        }
        this.f27202a = camera;
        this.f27203b = i;
    }

    public static vt a(Camera camera, int i) {
        if (camera == null) {
            return null;
        }
        return new vt(camera, i);
    }
}
