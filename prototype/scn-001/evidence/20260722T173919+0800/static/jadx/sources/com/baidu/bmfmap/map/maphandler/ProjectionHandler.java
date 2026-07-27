package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.Projection;
import com.baidu.mapapi.model.LatLng;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ProjectionHandler extends BMapHandler {
    private static final String TAG = "ProjectionHandler";
    private Projection mProjection;

    public ProjectionHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mProjection = null;
    }

    private boolean geoPoint3toScreenLocation(MethodCall methodCall, MethodChannel.Result result) {
        Map map;
        Point pointGeoPoint3toScreenLocation;
        if (this.mProjection == null) {
            return false;
        }
        Map<String, Object> map2 = (Map) methodCall.arguments();
        if (map2 == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.error(String.valueOf(1), "MethodCall arguments is null", null);
            return false;
        }
        if (!map2.containsKey("coordinate") || !map2.containsKey(MediaFormat.KEY_HEIGHT) || (map = (Map) map2.get("coordinate")) == null) {
            return false;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng(map);
        Double d = (Double) new TypeConverter().getValue(map2, MediaFormat.KEY_HEIGHT);
        if (latLngMapToLatlng == null || d == null || (pointGeoPoint3toScreenLocation = this.mProjection.geoPoint3toScreenLocation(latLngMapToLatlng, d.intValue())) == null) {
            return false;
        }
        result.success(new HashMap<String, Object>(FlutterDataConveter.pointToMap(pointGeoPoint3toScreenLocation)) { // from class: com.baidu.bmfmap.map.maphandler.ProjectionHandler.1
            final /* synthetic */ Map val$pointMap;

            {
                this.val$pointMap = map;
                put("point", map);
            }
        });
        return true;
    }

    public boolean fromScreenLocation(MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "fromScreenLocation enter");
        }
        if (this.mProjection == null) {
            return false;
        }
        Map map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.error(String.valueOf(1), "MethodCall arguments is null", null);
            return false;
        }
        Point pointMapToPoint = FlutterDataConveter.mapToPoint((Map) map.get("point"));
        if (pointMapToPoint == null) {
            result.error(String.valueOf(4), "conver pointMap failed", null);
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "conver pointMap failed");
            }
            return false;
        }
        LatLng latLngFromScreenLocation = this.mProjection.fromScreenLocation(pointMapToPoint);
        if (latLngFromScreenLocation == null) {
            result.error(String.valueOf(5), "引擎调用失败", null);
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "fromScreenLocation failed");
            }
            return false;
        }
        Map<String, Double> mapLatLngToMap = FlutterDataConveter.latLngToMap(latLngFromScreenLocation);
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCallResult success");
        }
        result.success(new HashMap<String, Object>(mapLatLngToMap) { // from class: com.baidu.bmfmap.map.maphandler.ProjectionHandler.2
            final /* synthetic */ Map val$resultMap;

            {
                this.val$resultMap = mapLatLngToMap;
                put("coordinate", mapLatLngToMap);
            }
        });
        return true;
    }

    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCallResult");
        }
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null) {
            result.success(null);
        }
        if (bMFMapController != null && bMFMapController.getBaiduMap() != null) {
            this.mProjection = this.mMapController.getBaiduMap().getProjection();
        }
        if (methodCall == null) {
            result.success(null);
            return;
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "methodId is null");
            }
            result.success(null);
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/projection/coordinateFromScreenPoint":
                fromScreenLocation(methodCall, result);
                break;
            case "flutter_bmfmap/projection/screenPointfromCoordinate":
                toScreenLocation(methodCall, result);
                break;
            case "flutter_bmfmap/projection/screenPointFromMapPoint3":
                geoPoint3toScreenLocation(methodCall, result);
                break;
        }
    }

    public boolean toScreenLocation(MethodCall methodCall, MethodChannel.Result result) {
        if (this.mProjection == null) {
            return false;
        }
        Map map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.error(String.valueOf(1), "MethodCall arguments is null", null);
            return false;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("coordinate"));
        if (latLngMapToLatlng == null) {
            result.error(String.valueOf(4), "MethodCall arguments is null", null);
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == latLng");
            }
            return false;
        }
        Point screenLocation = this.mProjection.toScreenLocation(latLngMapToLatlng);
        if (screenLocation == null) {
            result.error(String.valueOf(5), "MethodCall arguments is null", null);
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == point");
            }
            return false;
        }
        Map<String, Double> mapPointToMap = FlutterDataConveter.pointToMap(screenLocation);
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "toScreenLocation success");
        }
        result.success(new HashMap<String, Object>(mapPointToMap) { // from class: com.baidu.bmfmap.map.maphandler.ProjectionHandler.3
            final /* synthetic */ Map val$pointMap;

            {
                this.val$pointMap = mapPointToMap;
                put("point", mapPointToMap);
            }
        });
        return true;
    }
}
