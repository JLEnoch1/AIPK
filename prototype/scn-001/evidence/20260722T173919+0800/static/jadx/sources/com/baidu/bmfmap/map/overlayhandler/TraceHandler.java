package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.BMFFileUtils;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.LatLng;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class TraceHandler extends OverlayHandler implements TraceAnimationListener {
    private static final String TAG = "TraceHandler";
    private BMFFileUtils mFileUtils;
    protected final HashMap<String, TraceOverlay> mTraceOverlayMap;

    public TraceHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mTraceOverlayMap = new HashMap<>();
        this.mFileUtils = BMFFileUtils.getInstance();
    }

    private BM3DModelOptions addBM3DModelOverlay(Map<String, Object> map) throws Throwable {
        if (this.mFileUtils == null) {
            return null;
        }
        String str = (String) map.get("modelPath");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "modelPath is null");
            }
            return null;
        }
        String str2 = (String) map.get("modelName");
        if (TextUtils.isEmpty(str2)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "modelName is null");
            }
            return null;
        }
        String dirPath = this.mFileUtils.getDirPath(str);
        if (TextUtils.isEmpty(dirPath)) {
            return null;
        }
        BM3DModelOptions bM3DModelOptions = new BM3DModelOptions();
        bM3DModelOptions.setModelPath(dirPath);
        bM3DModelOptions.setModelName(str2);
        Integer num = (Integer) map.get("yawAxis");
        if (num != null) {
            bM3DModelOptions.setYawAxis(BM3DModelOptions.ModelYawAxis.values()[num.intValue()]);
        }
        Integer num2 = (Integer) map.get("type");
        if (num2 != null) {
            bM3DModelOptions.setBM3DModelType(BM3DModelOptions.BM3DModelType.values()[num2.intValue()]);
        }
        Double d = (Double) map.get("offsetX");
        Double d2 = (Double) map.get("offsetX");
        Double d3 = (Double) map.get("offsetX");
        if (d != null && d2 != null && d3 != null) {
            bM3DModelOptions.setOffset(d.floatValue(), d2.floatValue(), d3.floatValue());
        }
        Double d4 = (Double) map.get("rotateX");
        Double d5 = (Double) map.get("rotateY");
        Double d6 = (Double) map.get("rotateZ");
        if (d4 != null && d5 != null && d6 != null) {
            bM3DModelOptions.setRotate(d4.floatValue(), d5.floatValue(), d6.floatValue());
        }
        Double d7 = (Double) map.get("scale");
        if (d7 != null) {
            bM3DModelOptions.setScale(d7.floatValue());
        }
        Boolean bool = (Boolean) map.get("zoomFixed");
        if (bool != null) {
            bM3DModelOptions.setZoomFixed(bool.booleanValue());
        }
        Boolean bool2 = (Boolean) map.get("animationIsEnable");
        if (bool2 != null) {
            bM3DModelOptions.setSkeletonAnimationEnable(bool2.booleanValue());
        }
        Integer num3 = (Integer) map.get("animationRepeatCount");
        if (bool2 != null) {
            bM3DModelOptions.animationRepeatCount(num3.intValue());
        }
        Integer num4 = (Integer) map.get("animationIndex");
        if (num4 != null) {
            bM3DModelOptions.animationIndex(num4.intValue());
        }
        Double d8 = (Double) map.get("animationSpeed");
        if (d8 != null) {
            bM3DModelOptions.animationSpeed(d8.floatValue());
        }
        return bM3DModelOptions;
    }

    private boolean addTraceOverlay(Map<String, Object> map) {
        BaiduMap baiduMap;
        Integer color;
        BM3DModelOptions bM3DModelOptionsAddBM3DModelOverlay;
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || (baiduMap = bMFMapController.getBaiduMap()) == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("coordinates")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        final String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        if (this.mTraceOverlayMap.containsKey(str)) {
            return false;
        }
        List<LatLng> listMapToLatlngs = FlutterDataConveter.mapToLatlngs((List) map.get("coordinates"));
        if (listMapToLatlngs == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "latLngList is null");
            }
            return false;
        }
        final TraceOptions traceOptions = new TraceOptions();
        traceOptions.points(listMapToLatlngs);
        Map map2 = (Map) map.get("traceOverlayAnimateOption");
        if (map2 != null && map2.size() > 0) {
            Boolean bool = (Boolean) map2.get("animate");
            if (bool != null) {
                traceOptions.animate(bool.booleanValue());
            }
            Double d = (Double) map2.get("delay");
            if (d != null) {
                traceOptions.animationDuration(d.intValue() * 1000);
            }
            Double d2 = (Double) map2.get("duration");
            if (d2 != null) {
                traceOptions.animationTime(d2.intValue() * 1000);
            }
            Integer num = (Integer) map2.get("easingCurve");
            if (num != null) {
                traceOptions.animationType(TraceOptions.TraceAnimateType.values()[num.intValue()]);
            }
            Boolean bool2 = (Boolean) map2.get("trackMove");
            if (bool2 != null) {
                traceOptions.setTrackMove(bool2.booleanValue());
            }
            Boolean bool3 = (Boolean) map2.get("isPointMove");
            if (bool3 != null) {
                traceOptions.setPointMove(bool3.booleanValue());
            }
            Boolean bool4 = (Boolean) map2.get("isRotateWhenTrack");
            if (bool4 != null) {
                traceOptions.setRotateWhenTrack(bool4.booleanValue());
            }
            String str2 = (String) map2.get(RemoteMessageConst.Notification.ICON);
            if (!TextUtils.isEmpty(str2)) {
                traceOptions.icon(BitmapDescriptorFactory.fromAsset("flutter_assets/" + str2));
            }
            Map<String, Object> map3 = (Map) map2.get("modelOption");
            if (map3 != null && map3.size() > 0 && (bM3DModelOptionsAddBM3DModelOverlay = addBM3DModelOverlay(map3)) != null) {
                traceOptions.icon3D(bM3DModelOptionsAddBM3DModelOverlay);
            }
        }
        Integer num2 = (Integer) map.get(MediaFormat.KEY_WIDTH);
        if (num2 != null) {
            traceOptions.width(num2.intValue());
        }
        String str3 = (String) map.get("fillColor");
        if (!TextUtils.isEmpty(str3) && (color = FlutterDataConveter.getColor(str3)) != null) {
            traceOptions.color(color.intValue());
        }
        List list = (List) map.get("strokeColors");
        if (list != null && list.size() > 0) {
            int[] iArr = new int[list.size()];
            for (int i = 0; i < list.size(); i++) {
                iArr[i] = FlutterDataConveter.getColor((String) list.get(i)).intValue();
            }
            traceOptions.colors(iArr);
        }
        Boolean bool5 = (Boolean) map.get("isGradientColor");
        if (bool5 != null) {
            traceOptions.useColorArray(bool5.booleanValue());
        }
        Boolean bool6 = (Boolean) map.get("isTrackBloom");
        if (bool6 != null) {
            traceOptions.setTrackBloom(bool6.booleanValue());
        }
        Double d3 = (Double) map.get("bloomSpeed");
        if (d3 != null) {
            traceOptions.setBloomSpeed(Double.valueOf(d3.doubleValue()).floatValue());
        }
        Boolean bool7 = (Boolean) map.get("isThined");
        if (bool7 != null) {
            traceOptions.setDataReduction(bool7.booleanValue());
        }
        Boolean bool8 = (Boolean) map.get("isCornerSmooth");
        if (bool8 != null) {
            traceOptions.setDataSmooth(bool8.booleanValue());
        }
        final Double d4 = (Double) map.get("fromValue");
        final Double d5 = (Double) map.get("toValue");
        final String str4 = (String) map.get("strokeColor");
        TraceOverlay traceOverlayAddTraceOverlay = baiduMap.addTraceOverlay(traceOptions, new TraceAnimationListener() { // from class: com.baidu.bmfmap.map.overlayhandler.TraceHandler.1
            @Override // com.baidu.mapapi.map.track.TraceAnimationListener
            public void onTraceAnimationFinish() {
                MethodChannel methodChannel = TraceHandler.this.mMapController.getMethodChannel();
                if (methodChannel == null) {
                    if (Env.DEBUG.booleanValue()) {
                        Log.d(TraceHandler.TAG, "onTraceAnimationFinish:  methodChannel is null");
                    }
                } else {
                    Log.e(TraceHandler.TAG, "onTraceAnimationFinish: ");
                    HashMap map4 = new HashMap();
                    map4.put("traceOverlay", TraceHandler.this.traceOverlayOptionMap(traceOptions, d4, d5, str4, str));
                    map4.put(AgooConstants.MESSAGE_FLAG, Boolean.TRUE);
                    methodChannel.invokeMethod(Constants.MethodProtocol.TraceProtocol.TRACE_OVERLAY_ANIMATION_DID_END_CALLBACK, map4, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.overlayhandler.TraceHandler.1.4
                        @Override // io.flutter.plugin.common.MethodChannel.Result
                        public void error(String str5, @Nullable String str6, @Nullable Object obj) {
                            if (Env.DEBUG.booleanValue()) {
                                Log.d(TraceHandler.TAG, "onTraceAnimationFinish error:  errorCode : " + str5 + " errorMessage: " + str6);
                            }
                        }

                        @Override // io.flutter.plugin.common.MethodChannel.Result
                        public void notImplemented() {
                        }

                        @Override // io.flutter.plugin.common.MethodChannel.Result
                        public void success(@Nullable Object obj) {
                            if (Env.DEBUG.booleanValue()) {
                                Log.e(TraceHandler.TAG, "onTraceAnimationFinish is success: ");
                            }
                        }
                    });
                }
            }

            @Override // com.baidu.mapapi.map.track.TraceAnimationListener
            public void onTraceAnimationUpdate(int i2) {
                MethodChannel methodChannel = TraceHandler.this.mMapController.getMethodChannel();
                if (methodChannel == null) {
                    return;
                }
                HashMap map4 = new HashMap();
                map4.put("traceOverlay", TraceHandler.this.traceOverlayOptionMap(traceOptions, d4, d5, str4, str));
                map4.put(NotificationCompat.CATEGORY_PROGRESS, Double.valueOf(i2));
                if (i2 == 0) {
                    methodChannel.invokeMethod(Constants.MethodProtocol.TraceProtocol.TRACE_OVERLAY_ANIMATION_DID_START_CALLBACK, map4, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.overlayhandler.TraceHandler.1.1
                        @Override // io.flutter.plugin.common.MethodChannel.Result
                        public void error(String str5, @Nullable String str6, @Nullable Object obj) {
                            if (Env.DEBUG.booleanValue()) {
                                Log.d(TraceHandler.TAG, "error:  errorCode : " + str5 + " errorMessage: " + str6);
                            }
                        }

                        @Override // io.flutter.plugin.common.MethodChannel.Result
                        public void notImplemented() {
                        }

                        @Override // io.flutter.plugin.common.MethodChannel.Result
                        public void success(@Nullable Object obj) {
                            if (Env.DEBUG.booleanValue()) {
                                Log.d(TraceHandler.TAG, "onTraceAnimationUpdate methodChannel is success: ");
                            }
                        }
                    });
                }
                methodChannel.invokeMethod(Constants.MethodProtocol.TraceProtocol.TRACE_OVERLAY_ANIMATION_RUNNING_PROGRESS_CALLBACK, map4, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.overlayhandler.TraceHandler.1.2
                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void error(String str5, @Nullable String str6, @Nullable Object obj) {
                        if (Env.DEBUG.booleanValue()) {
                            Log.d(TraceHandler.TAG, "onTraceAnimationUpdate error:  errorCode : " + str5 + " errorMessage: " + str6);
                        }
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void notImplemented() {
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void success(@Nullable Object obj) {
                        if (Env.DEBUG.booleanValue()) {
                            Log.d(TraceHandler.TAG, "onTraceAnimationUpdate methodChannel is success: ");
                        }
                    }
                });
            }

            @Override // com.baidu.mapapi.map.track.TraceAnimationListener
            public void onTraceUpdatePosition(LatLng latLng) {
                MethodChannel methodChannel = TraceHandler.this.mMapController.getMethodChannel();
                if (latLng == null || methodChannel == null) {
                    return;
                }
                HashMap map4 = new HashMap();
                HashMap map5 = new HashMap();
                map5.put("latitude", Double.valueOf(latLng.latitude));
                map5.put("longitude", Double.valueOf(latLng.longitude));
                map4.put("coord", map5);
                methodChannel.invokeMethod(Constants.MethodProtocol.TraceProtocol.TRACE_OVERLAY_ANIMATION_UPDATE_POSITION_CALLBACK, map4, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.overlayhandler.TraceHandler.1.3
                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void error(String str5, @Nullable String str6, @Nullable Object obj) {
                        if (Env.DEBUG.booleanValue()) {
                            Log.d(TraceHandler.TAG, "onTraceUpdatePosition error:  errorCode : " + str5 + " errorMessage: " + str6);
                        }
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void notImplemented() {
                    }

                    @Override // io.flutter.plugin.common.MethodChannel.Result
                    public void success(@Nullable Object obj) {
                        if (Env.DEBUG.booleanValue()) {
                            Log.d(TraceHandler.TAG, "onTraceUpdatePosition methodChannel is success: ");
                        }
                    }
                });
            }
        });
        if (traceOverlayAddTraceOverlay == null) {
            return false;
        }
        new Bundle().putString("id", str);
        this.mTraceOverlayMap.put(str, traceOverlayAddTraceOverlay);
        return true;
    }

    private boolean pauseOneTraceOverLayById(Map<String, Object> map) {
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.getBaiduMap() == null) {
            return false;
        }
        if (!map.containsKey("id")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TraceOverlay traceOverlay = this.mTraceOverlayMap.get(str);
        if (traceOverlay != null) {
            traceOverlay.pause();
            if (!Env.DEBUG.booleanValue()) {
                return true;
            }
            Log.d(TAG, "resume trace Overlay success");
            return true;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "not found overlay with id:" + str);
        }
        return false;
    }

    private boolean removeOneTraceOverLayById(Map<String, Object> map) {
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.getBaiduMap() == null) {
            return false;
        }
        if (!map.containsKey("id")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TraceOverlay traceOverlay = this.mTraceOverlayMap.get(str);
        if (traceOverlay == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "not found overlay with id:" + str);
            }
            return false;
        }
        traceOverlay.remove();
        HashMap<String, TraceOverlay> map2 = this.mTraceOverlayMap;
        if (map2 != null) {
            map2.remove(str);
        }
        if (!Env.DEBUG.booleanValue()) {
            return true;
        }
        Log.d(TAG, "remove Overlay success");
        return true;
    }

    private boolean resumeOneTraceOverLayById(Map<String, Object> map) {
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.getBaiduMap() == null) {
            return false;
        }
        if (!map.containsKey("id")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TraceOverlay traceOverlay = this.mTraceOverlayMap.get(str);
        if (traceOverlay != null) {
            traceOverlay.resume();
            if (!Env.DEBUG.booleanValue()) {
                return true;
            }
            Log.d(TAG, "pause trace Overlay success");
            return true;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "not found overlay with id:" + str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> traceOverlayOptionMap(TraceOptions traceOptions, Double d, Double d2, String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        HashMap map2 = new HashMap();
        map2.put("animate", Boolean.valueOf(traceOptions.isAnimation()));
        map2.put("delay", Double.valueOf(traceOptions.getAnimationDuration()));
        map2.put("duration", Double.valueOf(traceOptions.getAnimationTime()));
        Double dValueOf = Double.valueOf(0.0d);
        if (d != null) {
            map2.put("fromValue", d);
        } else {
            map2.put("fromValue", dValueOf);
        }
        if (d2 != null) {
            map2.put("toValue", d2);
        } else {
            map2.put("toValue", dValueOf);
        }
        map2.put("trackMove", Boolean.valueOf(traceOptions.isTrackMove()));
        map2.put("easingCurve", Integer.valueOf(traceOptions.getAnimateType().ordinal()));
        map2.put("isPointMove", Boolean.valueOf(traceOptions.isPointMove()));
        map2.put("isRotateWhenTrack", Boolean.valueOf(traceOptions.isRotateWhenTrack()));
        map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(traceOptions.getWidth()));
        map.put("fillColor", Integer.toHexString(traceOptions.getColor()));
        if (str != null) {
            map.put("strokeColor", str);
        } else {
            map.put("strokeColor", "");
        }
        map.put("traceOverlayAnimateOption", map2);
        ArrayList arrayList = new ArrayList();
        List<LatLng> points = traceOptions.getPoints();
        if (points != null) {
            for (int i = 0; i < points.size(); i++) {
                HashMap map3 = new HashMap();
                map3.put("latitude", Double.valueOf(points.get(i).latitude));
                map3.put("longitude", Double.valueOf(points.get(i).longitude));
                arrayList.add(map3);
            }
        }
        map.put("coordinates", arrayList);
        map.put("id", str2);
        return map;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        super.clean();
        HashMap<String, TraceOverlay> map = this.mTraceOverlayMap;
        if (map == null || map.size() <= 0) {
            return;
        }
        this.mTraceOverlayMap.clear();
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean zRemoveOneTraceOverLayById;
        super.handlerMethodCall(methodCall, result);
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCall enter");
        }
        if (result == null) {
            return;
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.success(Boolean.FALSE);
            return;
        }
        String str = methodCall.method;
        str.hashCode();
        zRemoveOneTraceOverLayById = false;
        switch (str) {
            case "flutter_bmfmap/overlay/removeTraceOverlay":
                zRemoveOneTraceOverLayById = removeOneTraceOverLayById(map);
                break;
            case "flutter_bmfmap/overlay/resumeTraceOverlayDraw":
                zRemoveOneTraceOverLayById = resumeOneTraceOverLayById(map);
                break;
            case "flutter_bmfmap/overlay/addTraceOverlay":
                zRemoveOneTraceOverLayById = addTraceOverlay(map);
                break;
            case "flutter_bmfmap/overlay/pauseTraceOverlayDraw":
                zRemoveOneTraceOverLayById = pauseOneTraceOverLayById(map);
                break;
        }
        result.success(Boolean.valueOf(zRemoveOneTraceOverLayById));
    }

    @Override // com.baidu.mapapi.map.track.TraceAnimationListener
    public void onTraceAnimationFinish() {
    }

    @Override // com.baidu.mapapi.map.track.TraceAnimationListener
    public void onTraceAnimationUpdate(int i) {
    }

    @Override // com.baidu.mapapi.map.track.TraceAnimationListener
    public void onTraceUpdatePosition(LatLng latLng) {
    }
}
