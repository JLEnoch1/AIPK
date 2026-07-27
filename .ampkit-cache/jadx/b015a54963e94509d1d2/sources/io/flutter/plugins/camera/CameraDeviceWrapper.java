package io.flutter.plugins.camera;

import android.annotation.TargetApi;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
interface CameraDeviceWrapper {
    void close();

    @NonNull
    CaptureRequest.Builder createCaptureRequest(int i) throws CameraAccessException;

    @TargetApi(28)
    void createCaptureSession(SessionConfiguration sessionConfiguration) throws CameraAccessException;

    void createCaptureSession(@NonNull List<Surface> list, @NonNull CameraCaptureSession.StateCallback stateCallback, @Nullable Handler handler) throws CameraAccessException;
}
