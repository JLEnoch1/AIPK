package androidx.camera.view.preview.transform;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class RotationTransform {
    static final int ROTATION_AUTOMATIC = -1;

    private RotationTransform() {
    }

    static float getRotationDegrees(@NonNull View view, int i) {
        return i != -1 ? SurfaceRotation.rotationDegreesFromSurfaceRotation(i) : getRotationDegrees(view);
    }

    static float getRotationDegrees(@NonNull View view) {
        if (view.getDisplay() == null) {
            return 0.0f;
        }
        return SurfaceRotation.rotationDegreesFromSurfaceRotation(r0.getRotation());
    }
}
