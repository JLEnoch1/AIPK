package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.bmfmap.BMFMapController;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private void setCustomLocation(io.flutter.plugin.common.MethodCall r8, io.flutter.plugin.common.MethodChannel.Result r9) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.bmfmap.map.maphandler.LocationLayerHandler.setCustomLocation(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private void setLoctype(io.flutter.plugin.common.MethodCall r5, io.flutter.plugin.common.MethodChannel.Result r6) {
        /*
            r4 = this;
            java.lang.Object r5 = r5.arguments()
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L87
            com.baidu.mapapi.map.BaiduMap r0 = r4.mBaiduMap
            if (r0 != 0) goto Le
            goto L87
        Le:
            com.baidu.mapapi.map.MyLocationConfiguration$LocationMode r0 = com.baidu.mapapi.map.MyLocationConfiguration.LocationMode.NORMAL
            java.lang.String r1 = "userTrackingMode"
            boolean r2 = r5.containsKey(r1)
            if (r2 == 0) goto L36
            java.lang.Object r1 = r5.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L36
            int r1 = r1.intValue()
            if (r1 == 0) goto L36
            r2 = 1
            if (r1 == r2) goto L36
            r2 = 2
            if (r1 == r2) goto L34
            r2 = 3
            if (r1 == r2) goto L31
            goto L36
        L31:
            com.baidu.mapapi.map.MyLocationConfiguration$LocationMode r0 = com.baidu.mapapi.map.MyLocationConfiguration.LocationMode.COMPASS
            goto L36
        L34:
            com.baidu.mapapi.map.MyLocationConfiguration$LocationMode r0 = com.baidu.mapapi.map.MyLocationConfiguration.LocationMode.FOLLOWING
        L36:
            java.lang.String r1 = "enableDirection"
            boolean r2 = r5.containsKey(r1)
            if (r2 == 0) goto L4b
            java.lang.Object r1 = r5.get(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L4b
            boolean r1 = r1.booleanValue()
            goto L4c
        L4b:
            r1 = 0
        L4c:
            java.lang.String r2 = "customMarker"
            boolean r3 = r5.containsKey(r2)
            if (r3 == 0) goto L76
            java.lang.Object r5 = r5.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto L76
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "flutter_assets/"
            r2.append(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            com.baidu.mapapi.map.BitmapDescriptor r5 = com.baidu.mapapi.map.BitmapDescriptorFactory.fromAsset(r5)
            goto L77
        L76:
            r5 = 0
        L77:
            com.baidu.mapapi.map.BaiduMap r2 = r4.mBaiduMap
            com.baidu.mapapi.map.MyLocationConfiguration r3 = new com.baidu.mapapi.map.MyLocationConfiguration
            r3.<init>(r0, r1, r5)
            r2.setMyLocationConfiguration(r3)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r6.success(r5)
            return
        L87:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r6.success(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.bmfmap.map.maphandler.LocationLayerHandler.setLoctype(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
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
