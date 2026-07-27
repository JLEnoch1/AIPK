package androidx.camera.core;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.baidu.mapapi.map.WeightedLatLng;
import defpackage.gv1;

/* JADX INFO: loaded from: classes.dex */
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OperationCanceledException(@NonNull String str) {
            super(str);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OperationCanceledException(@NonNull String str, @NonNull Throwable th) {
            super(str, th);
        }
    }

    @NonNull
    gv1<Void> cancelFocusAndMetering();

    @NonNull
    gv1<Void> enableTorch(boolean z);

    @NonNull
    @ExperimentalExposureCompensation
    gv1<Integer> setExposureCompensationIndex(int i);

    @NonNull
    gv1<Void> setLinearZoom(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f);

    @NonNull
    gv1<Void> setZoomRatio(float f);

    @NonNull
    gv1<FocusMeteringResult> startFocusAndMetering(@NonNull FocusMeteringAction focusMeteringAction);
}
