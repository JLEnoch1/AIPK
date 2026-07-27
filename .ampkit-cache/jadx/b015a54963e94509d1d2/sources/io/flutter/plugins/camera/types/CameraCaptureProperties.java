package io.flutter.plugins.camera.types;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCaptureProperties {
    private Float lastLensAperture;
    private Long lastSensorExposureTime;
    private Integer lastSensorSensitivity;

    @Nullable
    public Float getLastLensAperture() {
        return this.lastLensAperture;
    }

    @Nullable
    public Long getLastSensorExposureTime() {
        return this.lastSensorExposureTime;
    }

    @Nullable
    public Integer getLastSensorSensitivity() {
        return this.lastSensorSensitivity;
    }

    public void setLastLensAperture(@NonNull Float f) {
        this.lastLensAperture = f;
    }

    public void setLastSensorExposureTime(@NonNull Long l) {
        this.lastSensorExposureTime = l;
    }

    public void setLastSensorSensitivity(@NonNull Integer num) {
        this.lastSensorSensitivity = num;
    }
}
