package io.flutter.plugins.camera;

import android.app.Activity;
import android.hardware.camera2.CameraAccessException;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.camera.CameraPermissions;
import io.flutter.plugins.camera.features.CameraFeatureFactoryImpl;
import io.flutter.plugins.camera.features.Point;
import io.flutter.plugins.camera.features.autofocus.FocusMode;
import io.flutter.plugins.camera.features.exposurelock.ExposureMode;
import io.flutter.plugins.camera.features.flash.FlashMode;
import io.flutter.plugins.camera.features.resolution.ResolutionPreset;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
final class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Activity activity;

    @Nullable
    private Camera camera;
    private final CameraPermissions cameraPermissions;
    private final EventChannel imageStreamChannel;
    private final BinaryMessenger messenger;
    private final MethodChannel methodChannel;
    private final CameraPermissions.PermissionsRegistry permissionsRegistry;
    private final TextureRegistry textureRegistry;

    MethodCallHandlerImpl(Activity activity, BinaryMessenger binaryMessenger, CameraPermissions cameraPermissions, CameraPermissions.PermissionsRegistry permissionsRegistry, TextureRegistry textureRegistry) {
        this.activity = activity;
        this.messenger = binaryMessenger;
        this.cameraPermissions = cameraPermissions;
        this.permissionsRegistry = permissionsRegistry;
        this.textureRegistry = textureRegistry;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.flutter.io/camera_android");
        this.methodChannel = methodChannel;
        this.imageStreamChannel = new EventChannel(binaryMessenger, "plugins.flutter.io/camera_android/imageStream");
        methodChannel.setMethodCallHandler(this);
    }

    private void handleException(Exception exc, MethodChannel.Result result) {
        if (!(exc instanceof CameraAccessException)) {
            throw ((RuntimeException) exc);
        }
        result.error("CameraAccess", exc.getMessage(), null);
    }

    private void instantiateCamera(MethodCall methodCall, MethodChannel.Result result) throws CameraAccessException {
        String str = (String) methodCall.argument("cameraName");
        String str2 = (String) methodCall.argument("resolutionPreset");
        boolean zBooleanValue = ((Boolean) methodCall.argument("enableAudio")).booleanValue();
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = this.textureRegistry.createSurfaceTexture();
        this.camera = new Camera(this.activity, surfaceTextureEntryCreateSurfaceTexture, new CameraFeatureFactoryImpl(), new DartMessenger(this.messenger, surfaceTextureEntryCreateSurfaceTexture.id(), new Handler(Looper.getMainLooper())), new CameraPropertiesImpl(str, CameraUtils.getCameraManager(this.activity)), ResolutionPreset.valueOf(str2), zBooleanValue);
        HashMap map = new HashMap();
        map.put("cameraId", Long.valueOf(surfaceTextureEntryCreateSurfaceTexture.id()));
        result.success(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMethodCall$0(MethodCall methodCall, MethodChannel.Result result, String str, String str2) {
        if (str != null) {
            result.error(str, str2, null);
            return;
        }
        try {
            instantiateCamera(methodCall, result);
        } catch (Exception e) {
            handleException(e, result);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull final MethodCall methodCall, @NonNull final MethodChannel.Result result) {
        Double d;
        Double d2;
        String str = methodCall.method;
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2037208347:
                if (str.equals("availableCameras")) {
                    b2 = 0;
                }
                break;
            case -1982465099:
                if (str.equals("getMinZoomLevel")) {
                    b2 = 1;
                }
                break;
            case -1849130371:
                if (str.equals("getExposureOffsetStepSize")) {
                    b2 = 2;
                }
                break;
            case -1783353674:
                if (str.equals("getMinExposureOffset")) {
                    b2 = 3;
                }
                break;
            case -1352294148:
                if (str.equals("create")) {
                    b2 = 4;
                }
                break;
            case -1313121483:
                if (str.equals("lockCaptureOrientation")) {
                    b2 = 5;
                }
                break;
            case -1157944680:
                if (str.equals("prepareForVideoRecording")) {
                    b2 = 6;
                }
                break;
            case -1151868548:
                if (str.equals("setExposureOffset")) {
                    b2 = 7;
                }
                break;
            case -1127151527:
                if (str.equals("setFocusMode")) {
                    b2 = 8;
                }
                break;
            case -1120721617:
                if (str.equals("setZoomLevel")) {
                    b2 = 9;
                }
                break;
            case -1077837554:
                if (str.equals("unlockCaptureOrientation")) {
                    b2 = 10;
                }
                break;
            case -579183206:
                if (str.equals("setFocusPoint")) {
                    b2 = 11;
                }
                break;
            case 109225283:
                if (str.equals("resumeVideoRecording")) {
                    b2 = 12;
                }
                break;
            case 186649688:
                if (str.equals("stopVideoRecording")) {
                    b2 = ei.k;
                }
                break;
            case 196568648:
                if (str.equals("getMaxExposureOffset")) {
                    b2 = ei.l;
                }
                break;
            case 391927665:
                if (str.equals("setFlashMode")) {
                    b2 = ei.m;
                }
                break;
            case 770486092:
                if (str.equals("pauseVideoRecording")) {
                    b2 = 16;
                }
                break;
            case 871091088:
                if (str.equals("initialize")) {
                    b2 = 17;
                }
                break;
            case 888134860:
                if (str.equals("setExposureMode")) {
                    b2 = 18;
                }
                break;
            case 888641243:
                if (str.equals("resumePreview")) {
                    b2 = 19;
                }
                break;
            case 954656505:
                if (str.equals("startImageStream")) {
                    b2 = 20;
                }
                break;
            case 1018096247:
                if (str.equals("takePicture")) {
                    b2 = 21;
                }
                break;
            case 1120116920:
                if (str.equals("startVideoRecording")) {
                    b2 = 22;
                }
                break;
            case 1422316786:
                if (str.equals("pausePreview")) {
                    b2 = 23;
                }
                break;
            case 1656321690:
                if (str.equals("setDescriptionWhileRecording")) {
                    b2 = 24;
                }
                break;
            case 1671767583:
                if (str.equals("dispose")) {
                    b2 = 25;
                }
                break;
            case 1672159065:
                if (str.equals("stopImageStream")) {
                    b2 = 26;
                }
                break;
            case 1765152647:
                if (str.equals("setExposurePoint")) {
                    b2 = 27;
                }
                break;
            case 1838076131:
                if (str.equals("getMaxZoomLevel")) {
                    b2 = 28;
                }
                break;
        }
        Double d3 = null;
        Double d4 = null;
        switch (b2) {
            case 0:
                try {
                    result.success(CameraUtils.getAvailableCameras(this.activity));
                } catch (Exception e) {
                    handleException(e, result);
                }
                break;
            case 1:
                try {
                    result.success(Float.valueOf(this.camera.getMinZoomLevel()));
                } catch (Exception e2) {
                    handleException(e2, result);
                    return;
                }
                break;
            case 2:
                try {
                    result.success(Double.valueOf(this.camera.getExposureOffsetStepSize()));
                } catch (Exception e3) {
                    handleException(e3, result);
                    return;
                }
                break;
            case 3:
                try {
                    result.success(Double.valueOf(this.camera.getMinExposureOffset()));
                } catch (Exception e4) {
                    handleException(e4, result);
                    return;
                }
                break;
            case 4:
                Camera camera = this.camera;
                if (camera != null) {
                    camera.close();
                }
                this.cameraPermissions.requestPermissions(this.activity, this.permissionsRegistry, ((Boolean) methodCall.argument("enableAudio")).booleanValue(), new CameraPermissions.ResultCallback() { // from class: io.flutter.plugins.camera.w
                    @Override // io.flutter.plugins.camera.CameraPermissions.ResultCallback
                    public final void onResult(String str2, String str3) {
                        this.f22332a.lambda$onMethodCall$0(methodCall, result, str2, str3);
                    }
                });
                break;
            case 5:
                try {
                    this.camera.lockCaptureOrientation(CameraUtils.deserializeDeviceOrientation((String) methodCall.argument("orientation")));
                    result.success(null);
                } catch (Exception e5) {
                    handleException(e5, result);
                    return;
                }
                break;
            case 6:
                result.success(null);
                break;
            case 7:
                try {
                    this.camera.setExposureOffset(result, ((Double) methodCall.argument("offset")).doubleValue());
                } catch (Exception e6) {
                    handleException(e6, result);
                    return;
                }
                break;
            case 8:
                String str2 = (String) methodCall.argument(Constants.KEY_MODE);
                FocusMode valueForString = FocusMode.getValueForString(str2);
                if (valueForString == null) {
                    result.error("setFocusModeFailed", "Unknown focus mode " + str2, null);
                } else {
                    try {
                        this.camera.setFocusMode(result, valueForString);
                    } catch (Exception e7) {
                        handleException(e7, result);
                        return;
                    }
                }
                break;
            case 9:
                Double d5 = (Double) methodCall.argument("zoom");
                if (d5 == null) {
                    result.error("ZOOM_ERROR", "setZoomLevel is called without specifying a zoom level.", null);
                } else {
                    try {
                        this.camera.setZoomLevel(result, d5.floatValue());
                    } catch (Exception e8) {
                        handleException(e8, result);
                        return;
                    }
                }
                break;
            case 10:
                try {
                    this.camera.unlockCaptureOrientation();
                    result.success(null);
                } catch (Exception e9) {
                    handleException(e9, result);
                    return;
                }
                break;
            case 11:
                Boolean bool = (Boolean) methodCall.argument("reset");
                if (bool == null || !bool.booleanValue()) {
                    d3 = (Double) methodCall.argument("x");
                    d = (Double) methodCall.argument("y");
                } else {
                    d = null;
                }
                try {
                    this.camera.setFocusPoint(result, new Point(d3, d));
                } catch (Exception e10) {
                    handleException(e10, result);
                    return;
                }
                break;
            case 12:
                this.camera.resumeVideoRecording(result);
                break;
            case 13:
                this.camera.stopVideoRecording(result);
                break;
            case 14:
                try {
                    result.success(Double.valueOf(this.camera.getMaxExposureOffset()));
                } catch (Exception e11) {
                    handleException(e11, result);
                    return;
                }
                break;
            case 15:
                String str3 = (String) methodCall.argument(Constants.KEY_MODE);
                FlashMode valueForString2 = FlashMode.getValueForString(str3);
                if (valueForString2 == null) {
                    result.error("setFlashModeFailed", "Unknown flash mode " + str3, null);
                } else {
                    try {
                        this.camera.setFlashMode(result, valueForString2);
                    } catch (Exception e12) {
                        handleException(e12, result);
                        return;
                    }
                }
                break;
            case 16:
                this.camera.pauseVideoRecording(result);
                break;
            case 17:
                Camera camera2 = this.camera;
                if (camera2 == null) {
                    result.error("cameraNotFound", "Camera not found. Please call the 'create' method before calling 'initialize'.", null);
                } else {
                    try {
                        camera2.open((String) methodCall.argument("imageFormatGroup"));
                        result.success(null);
                    } catch (Exception e13) {
                        handleException(e13, result);
                        return;
                    }
                }
                break;
            case 18:
                String str4 = (String) methodCall.argument(Constants.KEY_MODE);
                ExposureMode valueForString3 = ExposureMode.getValueForString(str4);
                if (valueForString3 == null) {
                    result.error("setExposureModeFailed", "Unknown exposure mode " + str4, null);
                } else {
                    try {
                        this.camera.setExposureMode(result, valueForString3);
                    } catch (Exception e14) {
                        handleException(e14, result);
                        return;
                    }
                }
                break;
            case 19:
                this.camera.resumePreview();
                result.success(null);
                break;
            case 20:
                try {
                    this.camera.startPreviewWithImageStream(this.imageStreamChannel);
                    result.success(null);
                } catch (Exception e15) {
                    handleException(e15, result);
                    return;
                }
                break;
            case 21:
                this.camera.takePicture(result);
                break;
            case 22:
                this.camera.startVideoRecording(result, Objects.equals(methodCall.argument("enableStream"), Boolean.TRUE) ? this.imageStreamChannel : null);
                break;
            case 23:
                try {
                    this.camera.pausePreview();
                    result.success(null);
                } catch (Exception e16) {
                    handleException(e16, result);
                    return;
                }
                break;
            case 24:
                try {
                    this.camera.setDescriptionWhileRecording(result, new CameraPropertiesImpl((String) methodCall.argument("cameraName"), CameraUtils.getCameraManager(this.activity)));
                } catch (Exception e17) {
                    handleException(e17, result);
                    return;
                }
                break;
            case 25:
                Camera camera3 = this.camera;
                if (camera3 != null) {
                    camera3.dispose();
                }
                result.success(null);
                break;
            case 26:
                try {
                    this.camera.startPreview();
                    result.success(null);
                } catch (Exception e18) {
                    handleException(e18, result);
                    return;
                }
                break;
            case 27:
                Boolean bool2 = (Boolean) methodCall.argument("reset");
                if (bool2 == null || !bool2.booleanValue()) {
                    d4 = (Double) methodCall.argument("x");
                    d2 = (Double) methodCall.argument("y");
                } else {
                    d2 = null;
                }
                try {
                    this.camera.setExposurePoint(result, new Point(d4, d2));
                } catch (Exception e19) {
                    handleException(e19, result);
                    return;
                }
                break;
            case 28:
                try {
                    result.success(Float.valueOf(this.camera.getMaxZoomLevel()));
                } catch (Exception e20) {
                    handleException(e20, result);
                    return;
                }
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    void stopListening() {
        this.methodChannel.setMethodCallHandler(null);
    }
}
