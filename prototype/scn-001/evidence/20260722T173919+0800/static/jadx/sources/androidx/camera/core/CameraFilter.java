package androidx.camera.core;

import androidx.annotation.NonNull;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalCameraFilter
public interface CameraFilter {
    @NonNull
    LinkedHashSet<Camera> filter(@NonNull LinkedHashSet<Camera> linkedHashSet);
}
