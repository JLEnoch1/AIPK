package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.platform.comapi.map.MapController;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes.dex */
public class LocationLayerHandler extends BMapHandler {
    public LocationLayerHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setCustomLocation(MethodCall methodCall, MethodChannel.Result result) {
        BitmapDescriptor bitmapDescriptorFromAsset;
        int color;
        int color2;
        Boolean bool;
        Integer num;
        int iIntValue;
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("userlocationDisplayParam")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map map2 = (Map) map.get("userlocationDisplayParam");
        if (map2 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        MyLocationConfiguration.LocationMode locationMode = MyLocationConfiguration.LocationMode.NORMAL;
        if (map2.containsKey("userTrackingMode") && (num = (Integer) map2.get("userTrackingMode")) != null && (iIntValue = num.intValue()) != 0 && iIntValue != 1) {
            if (iIntValue == 2) {
                locationMode = MyLocationConfiguration.LocationMode.FOLLOWING;
            } else if (iIntValue == 3) {
                locationMode = MyLocationConfiguration.LocationMode.COMPASS;
            }
        }
        MyLocationConfiguration.LocationMode locationMode2 = locationMode;
        boolean zBooleanValue = (!map2.containsKey("enableDirection") || (bool = (Boolean) map2.get("enableDirection")) == null) ? false : bool.booleanValue();
        if (map2.containsKey("locationViewImage")) {
            String str = (String) map2.get("locationViewImage");
            if (TextUtils.isEmpty(str)) {
                bitmapDescriptorFromAsset = null;
            } else {
                bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str);
            }
        }
        BitmapDescriptor bitmapDescriptor = bitmapDescriptorFromAsset;
        if (map2.containsKey("accuracyCircleStrokeColor")) {
            String str2 = (String) map2.get("accuracyCircleStrokeColor");
            if (TextUtils.isEmpty(str2)) {
                color = 4653056;
            } else {
                try {
                    color = Color.parseColor("#".concat(str2));
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                    color = 4653056;
                }
            }
        }
        if (map2.containsKey("accuracyCircleFillColor")) {
            String str3 = (String) map2.get("accuracyCircleFillColor");
            if (TextUtils.isEmpty(str3)) {
                color2 = 4521984;
            } else {
                try {
                    color2 = Color.parseColor("#".concat(str3));
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                    color2 = 4521984;
                }
            }
        }
        this.mBaiduMap.setMyLocationConfiguration(new MyLocationConfiguration(locationMode2, zBooleanValue, bitmapDescriptor, color2, color));
        result.success(Boolean.TRUE);
    }

    private void setLocationEnabled(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW)) {
            result.success(Boolean.FALSE);
            return;
        }
        Boolean bool = (Boolean) map.get(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW);
        if (bool == null) {
            result.success(Boolean.FALSE);
        } else {
            this.mBaiduMap.setMyLocationEnabled(bool.booleanValue());
            result.success(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setLoctype(MethodCall methodCall, MethodChannel.Result result) {
        BitmapDescriptor bitmapDescriptorFromAsset;
        Boolean bool;
        Integer num;
        int iIntValue;
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        MyLocationConfiguration.LocationMode locationMode = MyLocationConfiguration.LocationMode.NORMAL;
        if (map.containsKey("userTrackingMode") && (num = (Integer) map.get("userTrackingMode")) != null && (iIntValue = num.intValue()) != 0 && iIntValue != 1) {
            if (iIntValue == 2) {
                locationMode = MyLocationConfiguration.LocationMode.FOLLOWING;
            } else if (iIntValue == 3) {
                locationMode = MyLocationConfiguration.LocationMode.COMPASS;
            }
        }
        boolean zBooleanValue = (!map.containsKey("enableDirection") || (bool = (Boolean) map.get("enableDirection")) == null) ? false : bool.booleanValue();
        if (map.containsKey("customMarker")) {
            String str = (String) map.get("customMarker");
            if (TextUtils.isEmpty(str)) {
                bitmapDescriptorFromAsset = null;
            } else {
                bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str);
            }
        }
        this.mBaiduMap.setMyLocationConfiguration(new MyLocationConfiguration(locationMode, zBooleanValue, bitmapDescriptorFromAsset));
        result.success(Boolean.TRUE);
    }

    private void setUpdateLocationData(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        MyLocationData.Builder builder = new MyLocationData.Builder();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("userLocation")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map map2 = (Map) map.get("userLocation");
        if (map2 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map2.containsKey(MapController.LOCATION_LAYER_TAG)) {
            result.success(Boolean.FALSE);
            return;
        }
        Map map3 = (Map) map2.get(MapController.LOCATION_LAYER_TAG);
        if (map3 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map3.containsKey("coordinate")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map map4 = (Map) map3.get("coordinate");
        if (map4 != null && map4.containsKey("latitude") && map4.containsKey("longitude")) {
            Double d = (Double) map4.get("latitude");
            Double d2 = (Double) map4.get("longitude");
            if (d != null && d2 != null) {
                builder.latitude(d.doubleValue());
                builder.longitude(d2.doubleValue());
            }
        }
        Double d3 = (Double) map3.get("course");
        if (d3 != null) {
            builder.direction(d3.floatValue());
        }
        Double d4 = (Double) map3.get("speed");
        if (d4 != null) {
            builder.speed(d4.floatValue());
        }
        Double d5 = (Double) map3.get("accuracy");
        if (d5 != null) {
            builder.accuracy(d5.floatValue());
        }
        Integer num = (Integer) map3.get("satellitesNum");
        if (num != null) {
            builder.satellitesNum(num.intValue());
        }
        this.mBaiduMap.setMyLocationData(builder.build());
        result.success(Boolean.TRUE);
    }

    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall == null) {
            result.success(Boolean.FALSE);
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/userLocation/showUserLocation":
                setLocationEnabled(methodCall, result);
                break;
            case "flutter_bmfmap/userLocation/userTrackingMode":
                setLoctype(methodCall, result);
                break;
            case "flutter_bmfmap/userLocation/updateLocationDisplayParam":
                setCustomLocation(methodCall, result);
                break;
            case "flutter_bmfmap/userLocation/updateLocationData":
                setUpdateLocationData(methodCall, result);
                break;
        }
    }
}
