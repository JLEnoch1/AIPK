package androidx.camera.view.preview.transform;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.ScaleTransformation;

/* JADX INFO: loaded from: classes.dex */
final class ScaleTransform {

    /* JADX INFO: Access modifiers changed from: private */
    interface FloatBiFunction {
        float apply(float f, float f2);
    }

    private ScaleTransform() {
    }

    private static ScaleTransformation computeScale(@NonNull View view, @NonNull View view2, @NonNull FloatBiFunction floatBiFunction, int i) {
        float width;
        float height;
        float scaleY;
        if (view.getWidth() == 0 || view.getHeight() == 0 || view2.getWidth() == 0 || view2.getHeight() == 0) {
            return new ScaleTransformation(1.0f);
        }
        int rotationDegrees = (int) RotationTransform.getRotationDegrees(view2, i);
        if (rotationDegrees == 0 || rotationDegrees == 180) {
            width = view2.getWidth() * view2.getScaleX();
            height = view2.getHeight();
            scaleY = view2.getScaleY();
        } else {
            width = view2.getHeight() * view2.getScaleY();
            height = view2.getWidth();
            scaleY = view2.getScaleX();
        }
        return new ScaleTransformation(floatBiFunction.apply(view.getWidth() / width, view.getHeight() / (height * scaleY)));
    }

    static ScaleTransformation fill(@NonNull View view, @NonNull View view2, int i) {
        return computeScale(view, view2, new FloatBiFunction() { // from class: androidx.camera.view.preview.transform.a
            @Override // androidx.camera.view.preview.transform.ScaleTransform.FloatBiFunction
            public final float apply(float f, float f2) {
                return Math.max(f, f2);
            }
        }, i);
    }

    static ScaleTransformation fit(@NonNull View view, @NonNull View view2, int i) {
        return computeScale(view, view2, new FloatBiFunction() { // from class: androidx.camera.view.preview.transform.b
            @Override // androidx.camera.view.preview.transform.ScaleTransform.FloatBiFunction
            public final float apply(float f, float f2) {
                return Math.min(f, f2);
            }
        }, i);
    }
}
