package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.map.FlutterMapViewWrapper;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.LogoPosition;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.WinRound;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.beizi.fusion.widget.ScrollClickView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapStateHandler extends BMapHandler {
    private static final String TAG = "MapStateHandler";
    private FlutterMapViewWrapper mFlutterMapViewWrapper;

    public MapStateHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mFlutterMapViewWrapper = bMFMapController.getFlutterMapViewWrapper();
    }

    private void getMapApprovalNumber(MethodChannel.Result result) {
        if (this.mBaiduMap == null || result == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("approvalNumber", this.mBaiduMap.getMapApprovalNumber());
        result.success(map);
    }

    private void getMapCopyrightInfo(MethodChannel.Result result) {
        if (this.mBaiduMap == null || result == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("copyrightInformation", this.mBaiduMap.getMapCopyrightInfo());
        result.success(map);
    }

    private void getMapMappingQualification(MethodChannel.Result result) {
        if (this.mBaiduMap == null || result == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("mappingQualification", this.mBaiduMap.getMapMappingQualificationInfo());
        result.success(map);
    }

    private int getMapViewHeight() {
        FlutterMapViewWrapper flutterMapViewWrapper = this.mFlutterMapViewWrapper;
        if (flutterMapViewWrapper != null) {
            return flutterMapViewWrapper.getHeight();
        }
        return 0;
    }

    private int getMapViewWidth() {
        FlutterMapViewWrapper flutterMapViewWrapper = this.mFlutterMapViewWrapper;
        if (flutterMapViewWrapper != null) {
            return flutterMapViewWrapper.getWidth();
        }
        return 0;
    }

    private void mapSnapshot(final MethodChannel.Result result) {
        BaiduMap baiduMap = this.mBaiduMap;
        if (baiduMap == null) {
            result.success(null);
        } else {
            baiduMap.snapshot(new BaiduMap.SnapshotReadyCallback() { // from class: com.baidu.bmfmap.map.maphandler.MapStateHandler.2
                @Override // com.baidu.mapapi.map.BaiduMap.SnapshotReadyCallback
                public void onSnapshotReady(Bitmap bitmap) {
                    if (bitmap == null) {
                        result.success(null);
                        return;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    result.success(byteArrayOutputStream.toByteArray());
                }
            });
        }
    }

    private void setCompassImage(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("imagePath")) {
            result.success(Boolean.FALSE);
            return;
        }
        String str = (String) map.get("imagePath");
        if (str == null) {
            result.success(Boolean.FALSE);
            return;
        }
        this.mBaiduMap.setCompassIcon(BitmapDescriptorFactory.fromAsset("flutter_assets/" + str).getBitmap());
        result.success(Boolean.TRUE);
    }

    private void setCustomTrafficColor(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("smooth") || !map.containsKey("slow") || !map.containsKey("congestion") || !map.containsKey("severeCongestion")) {
            result.success(Boolean.FALSE);
            return;
        }
        String str = (String) map.get("smooth");
        String str2 = (String) map.get("slow");
        String str3 = (String) map.get("congestion");
        String str4 = (String) map.get("severeCongestion");
        if (str == null || str2 == null || str3 == null || str4 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        this.mBaiduMap.setCustomTrafficColor("#".concat(str4), "#".concat(str3), "#".concat(str2), "#".concat(str));
        result.success(Boolean.TRUE);
    }

    private void setMapUpdate(MethodCall methodCall, MethodChannel.Result result) {
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
        } else {
            result.success(Boolean.valueOf(updateMapState(map)));
        }
    }

    private void setNewCoordinateBounds(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("visibleMapBounds")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map<String, Object> map2 = (Map) map.get("visibleMapBounds");
        if (map2 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        LatLngBounds latLngBoundsVisibleMapBoundsImp = visibleMapBoundsImp(map2);
        if (latLngBoundsVisibleMapBoundsImp == null) {
            result.success(Boolean.FALSE);
        } else {
            this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBoundsVisibleMapBoundsImp));
            result.success(Boolean.TRUE);
        }
    }

    private void setVisibleMapBoundsWithPaddingMethod(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("visibleMapBounds") || !map.containsKey("insets")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map<String, Object> map2 = (Map) map.get("visibleMapBounds");
        Map map3 = (Map) map.get("insets");
        if (map2 == null || map3 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        LatLngBounds latLngBoundsVisibleMapBoundsImp = visibleMapBoundsImp(map2);
        if (latLngBoundsVisibleMapBoundsImp == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map3.containsKey(ScrollClickView.DIR_LEFT) || !map3.containsKey("top") || !map3.containsKey(ScrollClickView.DIR_RIGHT) || !map3.containsKey("bottom")) {
            result.success(Boolean.FALSE);
            return;
        }
        Double d = (Double) map3.get(ScrollClickView.DIR_LEFT);
        Double d2 = (Double) map3.get("top");
        Double d3 = (Double) map3.get(ScrollClickView.DIR_RIGHT);
        Double d4 = (Double) map3.get("bottom");
        if (d == null || d2 == null || d3 == null || d4 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBoundsVisibleMapBoundsImp, d.intValue(), d2.intValue(), d3.intValue(), d4.intValue()));
        result.success(Boolean.TRUE);
    }

    private void snapShotRect(MethodCall methodCall, final MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(null);
            return;
        }
        if (!map.containsKey("rect")) {
            result.success(null);
            return;
        }
        WinRound winRoundBmfRectToWinRound = FlutterDataConveter.bmfRectToWinRound((Map) map.get("rect"));
        if (winRoundBmfRectToWinRound == null) {
            result.success(null);
            return;
        }
        int i = winRoundBmfRectToWinRound.left;
        int i2 = winRoundBmfRectToWinRound.right;
        if (i > i2 || winRoundBmfRectToWinRound.top > winRoundBmfRectToWinRound.bottom) {
            result.success(null);
        } else if (i2 - i > getMapViewWidth() || winRoundBmfRectToWinRound.bottom - winRoundBmfRectToWinRound.top > getMapViewHeight()) {
            result.success(null);
        } else {
            this.mBaiduMap.snapshotScope(new Rect(winRoundBmfRectToWinRound.left, winRoundBmfRectToWinRound.top, winRoundBmfRectToWinRound.right, winRoundBmfRectToWinRound.bottom), new BaiduMap.SnapshotReadyCallback() { // from class: com.baidu.bmfmap.map.maphandler.MapStateHandler.1
                @Override // com.baidu.mapapi.map.BaiduMap.SnapshotReadyCallback
                public void onSnapshotReady(Bitmap bitmap) {
                    if (bitmap == null) {
                        result.success(null);
                        return;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    result.success(byteArrayOutputStream.toByteArray());
                }
            });
        }
    }

    private void updateMap() {
        this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().build()));
    }

    private void updateMapStatus(Map<String, Object> map) {
        boolean z;
        Double d;
        BaiduMap baiduMap = this.mBaiduMap;
        if (baiduMap == null) {
            return;
        }
        MapStatus.Builder builder = new MapStatus.Builder(baiduMap.getMapStatus());
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) new TypeConverter().getValue(map, "center"));
        boolean z2 = true;
        if (latLngMapToLatlng != null) {
            builder.target(latLngMapToLatlng);
            z = true;
        } else {
            z = false;
        }
        Double d2 = (Double) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        if (d2 != null) {
            builder.rotate(d2.floatValue());
            z = true;
        }
        if (map.containsKey("overlooking") && (d = (Double) map.get("overlooking")) != null) {
            builder.overlook(d.floatValue());
            z = true;
        }
        if (((Integer) new TypeConverter().getValue(map, "zoomLevel")) != null) {
            builder.zoom(r6.intValue());
        } else {
            z2 = z;
        }
        if (z2) {
            this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newMapStatus(builder.build()));
        }
    }

    private LatLngBounds visibleMapBoundsImp(Map<String, Object> map) {
        if (map.containsKey("northeast") && map.containsKey("southwest")) {
            HashMap map2 = (HashMap) map.get("northeast");
            HashMap map3 = (HashMap) map.get("southwest");
            if (map2 != null && map3 != null && map2.containsKey("latitude") && map2.containsKey("longitude") && map3.containsKey("latitude") && map3.containsKey("longitude")) {
                Double d = (Double) map2.get("latitude");
                Double d2 = (Double) map2.get("longitude");
                Double d3 = (Double) map3.get("latitude");
                Double d4 = (Double) map3.get("longitude");
                if (d != null && d2 != null && d3 != null && d4 != null) {
                    LatLng latLng = new LatLng(d.doubleValue(), d2.doubleValue());
                    LatLng latLng2 = new LatLng(d3.doubleValue(), d4.doubleValue());
                    LatLngBounds.Builder builder = new LatLngBounds.Builder();
                    builder.include(latLng);
                    builder.include(latLng2);
                    return builder.build();
                }
            }
        }
        return null;
    }

    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall == null) {
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/map/getMapCopyrightInformation":
                getMapCopyrightInfo(result);
                break;
            case "flutter_bmfmap/map/setCustomTrafficColor":
                setCustomTrafficColor(methodCall, result);
                break;
            case "flutter_bmfmap/map/setCompassImage":
                setCompassImage(methodCall, result);
                break;
            case "flutter_bmfmap/map/takeSnapshot":
                mapSnapshot(result);
                break;
            case "flutter_bmfmap/map/getMapApprovalNumber":
                getMapApprovalNumber(result);
                break;
            case "flutter_bmfmap/map/takeSnapshotWithRect":
                snapShotRect(methodCall, result);
                break;
            case "flutter_bmfmap/map/updateMapOptions":
                setMapUpdate(methodCall, result);
                break;
            case "flutter_bmfmap/map/setVisibleMapBounds":
                setNewCoordinateBounds(methodCall, result);
                break;
            case "flutter_bmfmap/map/setVisibleMapBoundsWithPadding":
                setVisibleMapBoundsWithPaddingMethod(methodCall, result);
                break;
            case "flutter_bmfmap/map/getMapMappingQualification":
                getMapMappingQualification(result);
                break;
        }
    }

    public boolean updateMapState(Map<String, Object> map) {
        Map map2;
        LatLngBounds latLngBoundsMapToLatlngBounds;
        if (map == null || this.mMapController == null || this.mFlutterMapViewWrapper == null) {
            return false;
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, "showDEMLayer");
        if (bool != null) {
            this.mMapController.setDEMEnable(bool);
        }
        String str = (String) new TypeConverter().getValue(map, "backgroundImage");
        if (str != null) {
            this.mMapController.setMapBackgroundImage(FlutterDataConveter.getIcon(str));
        }
        Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "showOperateLayer");
        if (bool2 != null) {
            this.mMapController.showOperateLayer(bool2);
            BMFMapStatus.getsInstance().setShowOperateLayerEnable(bool2.booleanValue());
        }
        Integer num = (Integer) new TypeConverter().getValue(map, "languageType");
        if (num != null) {
            this.mMapController.setMapLanguage(num);
        }
        Integer num2 = (Integer) new TypeConverter().getValue(map, "fontSizeLevel");
        if (num2 != null) {
            this.mMapController.setFontSizeLevel(num2);
        }
        String str2 = (String) new TypeConverter().getValue(map, "mapBackgroundColor");
        if (!TextUtils.isEmpty(str2)) {
            this.mMapController.setMapBackgroundColor(Integer.valueOf(FlutterDataConveter.strColorToInteger(str2)));
        }
        Integer num3 = (Integer) new TypeConverter().getValue(map, "mapType");
        if (num3 != null) {
            if (num3.intValue() == 0) {
                num3 = 3;
            }
            this.mMapController.setMapType(num3.intValue());
        }
        Point pointMapToPoint = FlutterDataConveter.mapToPoint((Map) new TypeConverter().getValue(map, "compassPosition"));
        if (pointMapToPoint != null) {
            this.mBaiduMap.setCompassPosition(pointMapToPoint);
        }
        updateMapStatus(map);
        LatLngBounds latLngBoundsMapToLatlngBounds2 = FlutterDataConveter.mapToLatlngBounds((Map) new TypeConverter().getValue(map, "visibleMapBounds"));
        if (latLngBoundsMapToLatlngBounds2 != null) {
            this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBoundsMapToLatlngBounds2));
        }
        Integer num4 = (Integer) new TypeConverter().getValue(map, "minZoomLevel");
        Integer num5 = (Integer) new TypeConverter().getValue(map, "maxZoomLevel");
        if (num4 != null && num5 != null) {
            this.mMapController.setMaxAndMinZoomLevel(num5.floatValue(), num4.floatValue());
        } else if (num4 == null && num5 != null) {
            this.mMapController.setMaxAndMinZoomLevel(num5.floatValue(), this.mBaiduMap.getMinZoomLevel());
        } else if (num4 != null && num5 == null) {
            this.mMapController.setMaxAndMinZoomLevel(this.mBaiduMap.getMaxZoomLevel(), num4.floatValue());
        }
        Boolean bool3 = (Boolean) new TypeConverter().getValue(map, "showZoomControl");
        if (bool3 != null) {
            this.mFlutterMapViewWrapper.showZoomControl(bool3);
        }
        Boolean bool4 = (Boolean) new TypeConverter().getValue(map, "buildingsEnabled");
        if (bool4 != null) {
            this.mMapController.setBuildingsEnabled(bool4);
        }
        Boolean bool5 = (Boolean) new TypeConverter().getValue(map, "showMapPoi");
        if (bool5 != null) {
            this.mMapController.showMapPoi(bool5);
        }
        Boolean bool6 = (Boolean) new TypeConverter().getValue(map, "trafficEnabled");
        if (bool6 != null) {
            this.mMapController.setTrafficEnabled(bool6);
        }
        if (map.containsKey("limitMapBounds") && (map2 = (Map) map.get("limitMapBounds")) != null && (latLngBoundsMapToLatlngBounds = FlutterDataConveter.mapToLatlngBounds(map2)) != null) {
            this.mMapController.setMapStatusLimits(latLngBoundsMapToLatlngBounds);
        }
        Boolean bool7 = (Boolean) new TypeConverter().getValue(map, "baiduHeatMapEnabled");
        if (bool7 != null) {
            this.mMapController.setBaiduHeatMapEnabled(bool7);
        }
        Boolean bool8 = (Boolean) new TypeConverter().getValue(map, "gesturesEnabled");
        if (bool8 != null) {
            this.mMapController.setAllGesturesEnabled(bool8);
        }
        Boolean bool9 = (Boolean) new TypeConverter().getValue(map, "flingEnable");
        if (bool9 != null) {
            this.mMapController.setFlingEnable(bool9);
        }
        Boolean bool10 = (Boolean) new TypeConverter().getValue(map, "doubleClickGesturesEnable");
        if (bool10 != null) {
            this.mMapController.setDoubleClickGesturesCenter(bool10);
        }
        Point pointMapToPoint2 = FlutterDataConveter.mapToPoint((Map) new TypeConverter().getValue(map, "pointGestures"));
        if (pointMapToPoint2 != null) {
            this.mMapController.setPointGesturesCenter(pointMapToPoint2);
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) new TypeConverter().getValue(map, "latLngGestures"));
        if (latLngMapToLatlng != null) {
            this.mMapController.setLatLngGesturesCenter(latLngMapToLatlng);
        }
        Boolean bool11 = (Boolean) new TypeConverter().getValue(map, "zoomEnabled");
        if (bool11 != null) {
            this.mMapController.setZoomGesturesEnabled(bool11);
        }
        Boolean bool12 = (Boolean) new TypeConverter().getValue(map, "scrollEnabled");
        if (bool12 != null) {
            this.mMapController.setScrollGesturesEnabled(bool12);
        }
        Boolean bool13 = (Boolean) new TypeConverter().getValue(map, "overlookEnabled");
        if (bool13 != null) {
            this.mMapController.setOverlookingGesturesEnabled(bool13);
        }
        Boolean bool14 = (Boolean) new TypeConverter().getValue(map, "rotateEnabled");
        if (bool14 != null) {
            this.mMapController.setRotateGesturesEnabled(bool14);
        }
        Boolean bool15 = (Boolean) new TypeConverter().getValue(map, "showMapScaleBar");
        if (bool15 != null) {
            this.mMapController.showScaleControl(bool15);
        }
        Point pointMapToPoint3 = FlutterDataConveter.mapToPoint((Map) new TypeConverter().getValue(map, "mapScaleBarPosition"));
        if (pointMapToPoint3 != null) {
            this.mMapController.setScaleControlPosition(pointMapToPoint3);
        }
        Integer num6 = (Integer) new TypeConverter().getValue(map, "logoPosition");
        if (num6 != null && num6.intValue() >= LogoPosition.logoPostionleftBottom.ordinal() && num6.intValue() <= LogoPosition.logoPostionRightTop.ordinal()) {
            this.mMapController.setLogoPosition(LogoPosition.values()[num6.intValue()]);
        }
        Map map3 = (Map) new TypeConverter().getValue(map, "mapPadding");
        if (map3 != null && map3.containsKey("top") && map3.containsKey(ScrollClickView.DIR_LEFT) && map3.containsKey("bottom") && map3.containsKey(ScrollClickView.DIR_RIGHT)) {
            Double d = (Double) map3.get("top");
            Double d2 = (Double) map3.get(ScrollClickView.DIR_LEFT);
            Double d3 = (Double) map3.get("bottom");
            Double d4 = (Double) map3.get(ScrollClickView.DIR_RIGHT);
            if (d != null && d2 != null && d3 != null && d4 != null) {
                this.mMapController.setViewPadding(d2.intValue(), d.intValue(), d4.intValue(), d3.intValue());
            }
        }
        if (((Boolean) new TypeConverter().getValue(map, "changeCenterWithDoubleTouchPointEnabled")) != null) {
            this.mMapController.setEnlargeCenterWithDoubleClickEnable(Boolean.valueOf(!r0.booleanValue()));
        }
        Boolean bool16 = (Boolean) new TypeConverter().getValue(map, "baseIndoorMapEnabled");
        if (bool16 != null) {
            this.mMapController.setIndoorEnable(bool16);
            BMFMapStatus.getsInstance().setBaseIndoorEnable(bool16.booleanValue());
        }
        Boolean bool17 = (Boolean) new TypeConverter().getValue(map, "showIndoorMapPoi");
        if (bool17 != null) {
            this.mMapController.showMapIndoorPoi(bool17);
            BMFMapStatus.getsInstance().setIndoorMapPoiEnable(bool17.booleanValue());
        }
        return true;
    }
}
