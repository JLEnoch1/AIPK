package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.BMFFileUtils;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BM3DModel;
import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BM3DModelHandler extends OverlayHandler {
    private static final String TAG = "BM3DModelHandler";
    private BMFFileUtils mFileUtils;

    public BM3DModelHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mFileUtils = BMFFileUtils.getInstance();
    }

    private boolean addBM3DModelOverlay(Map<String, Object> map) throws Throwable {
        BaiduMap baiduMap;
        Map map2;
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || this.mFileUtils == null || (baiduMap = bMFMapController.getBaiduMap()) == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("center") || !map.containsKey("option")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        if (this.mOverlayMap.containsKey(str) || (map2 = (Map) map.get("center")) == null || map2.size() <= 0) {
            return false;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng(map2);
        if (latLngMapToLatlng == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "position is null");
            }
            return false;
        }
        Map map3 = (Map) map.get("option");
        String str2 = (String) map3.get("modelPath");
        if (TextUtils.isEmpty(str2)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "modelPath is null");
            }
            return false;
        }
        String str3 = (String) map3.get("modelName");
        if (TextUtils.isEmpty(str3)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "modelName is null");
            }
            return false;
        }
        String dirPath = this.mFileUtils.getDirPath(str2);
        if (TextUtils.isEmpty(dirPath)) {
            return false;
        }
        BM3DModelOptions bM3DModelOptions = new BM3DModelOptions();
        bM3DModelOptions.setPosition(latLngMapToLatlng);
        bM3DModelOptions.setModelPath(dirPath);
        bM3DModelOptions.setModelName(str3);
        Integer num = (Integer) map3.get("type");
        if (num != null) {
            bM3DModelOptions.setBM3DModelType(BM3DModelOptions.BM3DModelType.values()[num.intValue()]);
        }
        Double d = (Double) map3.get("offsetX");
        Double d2 = (Double) map3.get("offsetX");
        Double d3 = (Double) map3.get("offsetX");
        if (d != null && d2 != null && d3 != null) {
            bM3DModelOptions.setOffset(d.floatValue(), d2.floatValue(), d3.floatValue());
        }
        Double d4 = (Double) map3.get("rotateX");
        Double d5 = (Double) map3.get("rotateY");
        Double d6 = (Double) map3.get("rotateZ");
        if (d4 != null && d5 != null && d6 != null) {
            bM3DModelOptions.setRotate(d4.floatValue(), d5.floatValue(), d6.floatValue());
        }
        Double d7 = (Double) map3.get("scale");
        if (d7 != null) {
            bM3DModelOptions.setScale(d7.floatValue());
        }
        Boolean bool = (Boolean) map3.get("zoomFixed");
        if (bool != null) {
            bM3DModelOptions.setZoomFixed(bool.booleanValue());
        }
        Boolean bool2 = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool2 != null) {
            bM3DModelOptions.visible(bool2.booleanValue());
        }
        Boolean bool3 = (Boolean) map3.get("animationIsEnable");
        if (bool3 != null) {
            bM3DModelOptions.setSkeletonAnimationEnable(bool3.booleanValue());
        }
        Integer num2 = (Integer) map3.get("animationRepeatCount");
        if (bool3 != null) {
            bM3DModelOptions.animationRepeatCount(num2.intValue());
        }
        Integer num3 = (Integer) map3.get("animationIndex");
        if (num3 != null) {
            bM3DModelOptions.animationIndex(num3.intValue());
        }
        Double d8 = (Double) map3.get("animationSpeed");
        if (d8 != null) {
            bM3DModelOptions.animationSpeed(d8.floatValue());
        }
        HashMap map4 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(bM3DModelOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        if (map4 != null && map4.size() > 0) {
            bundle.putSerializable("customMap", map4);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return true;
    }

    private void imp3DModeOption(HashMap<String, Object> map, BM3DModel bM3DModel) throws Throwable {
        String str = (String) map.get("modelPath");
        BMFFileUtils bMFFileUtils = this.mFileUtils;
        if (bMFFileUtils == null) {
            return;
        }
        String dirPath = bMFFileUtils.getDirPath(str);
        if (!TextUtils.isEmpty(dirPath)) {
            bM3DModel.setModelPath(dirPath);
        }
        String str2 = (String) map.get("modelName");
        if (!TextUtils.isEmpty(str2)) {
            bM3DModel.setModelName(str2);
        }
        Double d = (Double) map.get("scale");
        if (d != null) {
            bM3DModel.setScale(d.floatValue());
        }
        Boolean bool = (Boolean) map.get("zoomFixed");
        if (bool != null) {
            bM3DModel.setZoomFixed(bool.booleanValue());
        }
        Double d2 = (Double) map.get("rotateX");
        Double d3 = (Double) map.get("rotateY");
        Double d4 = (Double) map.get("rotateZ");
        if (d2 != null && d3 != null && d4 != null) {
            bM3DModel.setRotate(d2.floatValue(), d3.floatValue(), d4.floatValue());
        }
        Double d5 = (Double) map.get("offsetX");
        Double d6 = (Double) map.get("offsetY");
        Double d7 = (Double) map.get("offsetZ");
        if (d5 != null && d6 != null && d7 != null) {
            bM3DModel.setOffset(d5.floatValue(), d6.floatValue(), d7.floatValue());
        }
        Boolean bool2 = (Boolean) map.get("animationIsEnable");
        if (bool2 != null) {
            bM3DModel.setSkeletonAnimationEnable(bool2.booleanValue());
        }
        Integer num = (Integer) map.get("animationRepeatCount");
        if (bool2 != null) {
            bM3DModel.setAnimationRepeatCount(num.intValue());
        }
        Integer num2 = (Integer) map.get("animationIndex");
        if (num2 != null) {
            bM3DModel.setAnimationIndex(num2.intValue());
        }
        Double d8 = (Double) map.get("animationSpeed");
        if (d8 != null) {
            bM3DModel.setAnimationSpeed(d8.floatValue());
        }
    }

    private boolean update3DModeCenter(Object obj, BM3DModel bM3DModel) {
        HashMap map = (HashMap) obj;
        if (map == null) {
            return false;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng(map);
        if (latLngMapToLatlng != null) {
            bM3DModel.setPosition(latLngMapToLatlng);
            return true;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "position is null");
        }
        return false;
    }

    private boolean update3DModeOption(Object obj, BM3DModel bM3DModel) throws Throwable {
        HashMap map = (HashMap) obj;
        if (map == null) {
            if (!Env.DEBUG.booleanValue()) {
                return false;
            }
            Log.d(TAG, "argument does not contain");
            return false;
        }
        HashMap<String, Object> map2 = (HashMap) map.get("option");
        if (map2 == null) {
            return true;
        }
        imp3DModeOption(map2, bM3DModel);
        return true;
    }

    private boolean update3DModel(Map<String, Object> map) {
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.mOverlayIdMap == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        BM3DModel bM3DModel = (BM3DModel) this.mMapController.mOverlayIdMap.get(str);
        if (bM3DModel == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "bm3DModel is null");
            }
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "member is null");
            }
            return false;
        }
        Object value = new TypeConverter().getValue(map, "value");
        if (value == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        str2.hashCode();
        switch (str2) {
        }
        return false;
    }

    private boolean updateCenter3DModeOption(Object obj, BM3DModel bM3DModel) throws Throwable {
        LatLng latLngMapToLatlng;
        HashMap map = (HashMap) obj;
        if (map == null) {
            if (!Env.DEBUG.booleanValue()) {
                return false;
            }
            Log.d(TAG, "argument does not contain");
            return false;
        }
        HashMap<String, Object> map2 = (HashMap) map.get("option");
        if (map2 != null) {
            imp3DModeOption(map2, bM3DModel);
        }
        HashMap map3 = (HashMap) map.get("center");
        if (map3 == null || (latLngMapToLatlng = FlutterDataConveter.mapToLatlng(map3)) == null) {
            return true;
        }
        bM3DModel.setPosition(latLngMapToLatlng);
        return true;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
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
        } else {
            String str = methodCall.method;
            str.hashCode();
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.BM3DModelProtocol.MAP_ADD_3DMODEL_OVERLAY_METHOD) ? !str.equals(Constants.MethodProtocol.BM3DModelProtocol.MAP_UPDATE_3DMODEL_OVERLAY_MEMBER_METHOD) ? false : update3DModel(map) : addBM3DModelOverlay(map)));
        }
    }
}
