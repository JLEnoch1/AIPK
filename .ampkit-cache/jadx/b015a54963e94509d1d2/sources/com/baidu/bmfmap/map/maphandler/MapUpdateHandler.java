package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.map.FlutterMapViewWrapper;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.LogoPosition;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MapLayer;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.PoiTagType;
import com.baidu.mapapi.map.UiSettings;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapUpdateHandler extends BMapHandler {
    private static final String TAG = "MapUpdateHandler";
    private BaiduMap mBaiduMap;
    private FlutterMapViewWrapper mFlutterMapViewWrapper;

    /* JADX INFO: renamed from: com.baidu.bmfmap.map.maphandler.MapUpdateHandler$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$mapapi$map$LogoPosition;

        static {
            int[] iArr = new int[LogoPosition.values().length];
            $SwitchMap$com$baidu$mapapi$map$LogoPosition = iArr;
            try {
                iArr[LogoPosition.logoPostionleftBottom.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$LogoPosition[LogoPosition.logoPostionleftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$LogoPosition[LogoPosition.logoPostionCenterBottom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$LogoPosition[LogoPosition.logoPostionCenterTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$LogoPosition[LogoPosition.logoPostionRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$LogoPosition[LogoPosition.logoPostionRightTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public MapUpdateHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mBaiduMap = bMFMapController.getBaiduMap();
        this.mFlutterMapViewWrapper = bMFMapController.getFlutterMapViewWrapper();
    }

    private void getBaiduHeatMapEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("baiduHeatMapEnabled", Boolean.valueOf(this.mBaiduMap.isBaiduHeatMapEnabled()));
        result.success(map);
    }

    private void getBaseIndoorMapEnable(MethodChannel.Result result) {
        if (result == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("baseIndoorMapEnabled", Boolean.valueOf(BMFMapStatus.getsInstance().isBaseIndoorEnable()));
        result.success(map);
    }

    private void getBuildingsEnable(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("buildingsEnabled", Boolean.valueOf(this.mBaiduMap.isBuildingsEnabled()));
        result.success(map);
    }

    private void getGesturesEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        UiSettings uiSettings = this.mBaiduMap.getUiSettings();
        if (uiSettings.isRotateGesturesEnabled() && uiSettings.isScrollGesturesEnabled() && uiSettings.isOverlookingGesturesEnabled() && uiSettings.isZoomGesturesEnabled()) {
            map.put("gesturesEnabled", Boolean.TRUE);
            result.success(map);
        } else {
            map.put("gesturesEnabled", Boolean.FALSE);
            result.success(map);
        }
    }

    private void getLogoPosition(MethodChannel.Result result) {
        if (result == null) {
            return;
        }
        if (this.mFlutterMapViewWrapper == null) {
            result.success(null);
            return;
        }
        HashMap map = new HashMap();
        LogoPosition logoPosition = this.mFlutterMapViewWrapper.getLogoPosition();
        if (logoPosition == null) {
            result.success(null);
            return;
        }
        switch (AnonymousClass2.$SwitchMap$com$baidu$mapapi$map$LogoPosition[logoPosition.ordinal()]) {
            case 1:
                map.put("logoPosition", 0);
                break;
            case 2:
                map.put("logoPosition", 1);
                break;
            case 3:
                map.put("logoPosition", 2);
                break;
            case 4:
                map.put("logoPosition", 3);
                break;
            case 5:
                map.put("logoPosition", 4);
                break;
            case 6:
                map.put("logoPosition", 5);
                break;
        }
        result.success(map);
    }

    private void getMapFontLevel(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        int fontSizeLevel = this.mBaiduMap.getFontSizeLevel();
        if (fontSizeLevel == 0) {
            map.put("fontSizeLevel", 0);
        } else if (fontSizeLevel == 1) {
            map.put("fontSizeLevel", 1);
        } else if (fontSizeLevel == 2) {
            map.put("fontSizeLevel", 2);
        } else if (fontSizeLevel == 3) {
            map.put("fontSizeLevel", 3);
        }
        result.success(map);
    }

    private void getMapLanguage(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        MapLanguage mapLanguage = this.mBaiduMap.getMapLanguage();
        if (mapLanguage == MapLanguage.CHINESE) {
            map.put("languageType", 0);
        } else if (mapLanguage == MapLanguage.ENGLISH) {
            map.put("languageType", 1);
        }
        result.success(map);
    }

    private void getMapStatus(MethodCall methodCall, MethodChannel.Result result) {
        MapStatus mapStatus = this.mBaiduMap.getMapStatus();
        HashMap map = new HashMap();
        map.put("fLevel", Float.valueOf(mapStatus.zoom));
        map.put("fRotation", Float.valueOf(mapStatus.rotate));
        map.put("fOverlooking", Float.valueOf(mapStatus.overlook));
        map.put("targetScreenPt", FlutterDataConveter.pointToMap(mapStatus.targetScreen));
        map.put("targetGeoPt", FlutterDataConveter.latLngToMap(mapStatus.target));
        map.put("visibleMapBounds", FlutterDataConveter.latlngBoundsToMap(mapStatus.bound));
        result.success(new HashMap<String, Object>(map) { // from class: com.baidu.bmfmap.map.maphandler.MapUpdateHandler.1
            final /* synthetic */ HashMap val$mapStatusMap;

            {
                this.val$mapStatusMap = map;
                put("mapStatus", map);
            }
        });
    }

    private void getMapType(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        int mapType = this.mBaiduMap.getMapType();
        if (mapType == 3) {
            map.put("mapType", 0);
        } else if (mapType == 1) {
            map.put("mapType", 1);
        } else if (mapType == 2) {
            map.put("mapType", 2);
        }
        result.success(map);
    }

    private void getMaxZoomLevel(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("maxZoomLevel", Integer.valueOf((int) this.mBaiduMap.getMaxZoomLevel()));
        result.success(map);
    }

    private void getMinZoomLevel(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("minZoomLevel", Integer.valueOf((int) this.mBaiduMap.getMinZoomLevel()));
        result.success(map);
    }

    private void getOverlookEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("overlookEnabled", Boolean.valueOf(this.mBaiduMap.getUiSettings().isOverlookingGesturesEnabled()));
        result.success(map);
    }

    private void getOverlooking(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("overlooking", Double.valueOf(r1.overlook));
        result.success(map);
    }

    private void getRotateEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("rotateEnabled", Boolean.valueOf(this.mBaiduMap.getUiSettings().isRotateGesturesEnabled()));
        result.success(map);
    }

    private void getRotation(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        MapStatus mapStatus = this.mBaiduMap.getMapStatus();
        if (mapStatus == null) {
            return;
        }
        double d = mapStatus.rotate;
        if (d > 180.0d) {
            d -= 360.0d;
        }
        map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, Double.valueOf(d));
        result.success(map);
    }

    private void getScaleControlPosition(MethodChannel.Result result) {
        if (result == null) {
            return;
        }
        if (this.mFlutterMapViewWrapper == null) {
            result.success(null);
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Point scaleControlPosition = this.mFlutterMapViewWrapper.getScaleControlPosition();
        if (scaleControlPosition == null) {
            result.success(null);
            return;
        }
        double d = scaleControlPosition.x;
        double d2 = scaleControlPosition.y;
        map2.put("x", Double.valueOf(d));
        map2.put("y", Double.valueOf(d2));
        map.put("mapScaleBarPosition", map2);
        result.success(map);
    }

    private void getScrollEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("scrollEnabled", Boolean.valueOf(this.mBaiduMap.getUiSettings().isScrollGesturesEnabled()));
        result.success(map);
    }

    private void getShowIndoorMapPoiEnable(MethodChannel.Result result) {
        if (result == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("showIndoorMapPoi", Boolean.valueOf(BMFMapStatus.getsInstance().isIndoorMapPoiEnable()));
        result.success(map);
    }

    private void getShowOperateLayer(MethodChannel.Result result) {
        if (result == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("showOperateLayer", Boolean.valueOf(BMFMapStatus.getsInstance().isShowOperateLayerEnable()));
        result.success(map);
    }

    private void getTrafficEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("trafficEnabled", Boolean.valueOf(this.mBaiduMap.isTrafficEnabled()));
        result.success(map);
    }

    private void getVisibleMapBounds(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        MapStatus mapStatus = this.mBaiduMap.getMapStatus();
        if (mapStatus == null) {
            return;
        }
        map.put("visibleMapBounds", latLngBounds(mapStatus.bound));
        result.success(map);
    }

    private void getZoomEnabled(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.mBaiduMap.getMapStatus() == null) {
            return;
        }
        map.put("zoomEnabled", Boolean.valueOf(this.mBaiduMap.getUiSettings().isZoomGesturesEnabled()));
        result.success(map);
    }

    private void getZoomLevel(MethodChannel.Result result) {
        if (result == null || this.mBaiduMap == null) {
            return;
        }
        HashMap map = new HashMap();
        MapStatus mapStatus = this.mBaiduMap.getMapStatus();
        if (mapStatus == null) {
            return;
        }
        map.put("zoomLevel", Integer.valueOf((int) mapStatus.zoom));
        result.success(map);
    }

    private HashMap latLngBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            return null;
        }
        LatLng latLng = latLngBounds.northeast;
        LatLng latLng2 = latLngBounds.southwest;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (latLng == null) {
            return null;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        HashMap map3 = new HashMap();
        if (latLng2 == null) {
            return null;
        }
        map3.put("latitude", Double.valueOf(latLng2.latitude));
        map3.put("longitude", Double.valueOf(latLng2.longitude));
        map.put("northeast", map2);
        map.put("southwest", map3);
        return map;
    }

    private MapStatus mapStatusImp(Map<String, Object> map) {
        MapStatus.Builder builder = new MapStatus.Builder();
        Double d = (Double) map.get("fLevel");
        if (d != null) {
            builder.zoom(d.floatValue());
        }
        Double d2 = (Double) map.get("fRotation");
        if (d2 != null) {
            builder.rotate(d2.floatValue());
        }
        Double d3 = (Double) map.get("fOverlooking");
        if (d3 != null) {
            builder.overlook(d3.floatValue());
        }
        Map map2 = (Map) map.get("targetScreenPt");
        if (map2 != null && map2.containsKey("x") && map2.containsKey("y")) {
            Double d4 = (Double) map2.get("x");
            Double d5 = (Double) map2.get("y");
            if (d4 != null && d5 != null) {
                builder.targetScreen(new Point(d4.intValue(), d5.intValue()));
            }
        }
        Map map3 = (Map) map.get("targetGeoPt");
        if (map3 != null && map3.containsKey("latitude") && map3.containsKey("longitude")) {
            Double d6 = (Double) map3.get("latitude");
            Double d7 = (Double) map3.get("longitude");
            if (d6 != null && d7 != null) {
                builder.target(new LatLng(d6.doubleValue(), d7.doubleValue()));
            }
        }
        return builder.build();
    }

    private boolean setAnimateMapStatusImp(Map<String, Object> map, Integer num) {
        if (!map.containsKey("fLevel") || !map.containsKey("fRotation") || !map.containsKey("fOverlooking") || !map.containsKey("targetScreenPt") || !map.containsKey("targetGeoPt")) {
            return false;
        }
        this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.newMapStatus(mapStatusImp(map)), num.intValue());
        return true;
    }

    private boolean setAnimateNewLatLngZoomImp(Map<String, Double> map, Double d, Integer num) {
        if (map.containsKey("latitude") && map.containsKey("longitude")) {
            Double d2 = map.get("latitude");
            Double d3 = map.get("longitude");
            if (d2 != null && d3 != null) {
                this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(d2.doubleValue(), d3.doubleValue()), d.floatValue()), num.intValue());
                return true;
            }
        }
        return false;
    }

    private boolean setAnimateNewLatlngImp(Map<String, Double> map, Integer num) {
        if (map.containsKey("latitude") && map.containsKey("longitude")) {
            Double d = map.get("latitude");
            Double d2 = map.get("longitude");
            if (d != null && d2 != null) {
                this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLng(new LatLng(d.doubleValue(), d2.doubleValue())), num.intValue());
                return true;
            }
        }
        return false;
    }

    private void setMapStatus(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("mapStatus") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map<String, Object> map2 = (Map) map.get("mapStatus");
        Integer num = (Integer) map.get("animateDurationMs");
        if (map2 != null && num != null) {
            result.success(Boolean.valueOf(setAnimateMapStatusImp(map2, num)));
        } else if (map2 != null) {
            result.success(Boolean.valueOf(setMapStatusImp(map2)));
        } else {
            result.success(Boolean.FALSE);
        }
    }

    private boolean setMapStatusImp(Map<String, Object> map) {
        if (!map.containsKey("fLevel") || !map.containsKey("fRotation") || !map.containsKey("fOverlooking") || !map.containsKey("targetScreenPt") || !map.containsKey("targetGeoPt")) {
            return false;
        }
        this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newMapStatus(mapStatusImp(map)));
        return true;
    }

    private void setNewLatLngZoom(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("coordinate") || !map.containsKey("zoom") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map<String, Double> map2 = (Map) map.get("coordinate");
        Double d = (Double) map.get("zoom");
        Integer num = (Integer) map.get("animateDurationMs");
        if (map2 != null && d != null && num != null) {
            result.success(Boolean.valueOf(setAnimateNewLatLngZoomImp(map2, d, num)));
        } else if (map2 == null || d == null) {
            result.success(Boolean.FALSE);
        } else {
            result.success(Boolean.valueOf(setNewLatLngZoomImp(map2, d)));
        }
    }

    private boolean setNewLatLngZoomImp(Map<String, Double> map, Double d) {
        if (map.containsKey("latitude") && map.containsKey("longitude")) {
            Double d2 = map.get("latitude");
            Double d3 = map.get("longitude");
            if (d2 != null && d3 != null) {
                this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(d2.doubleValue(), d3.doubleValue()), d.floatValue()));
                return true;
            }
        }
        return false;
    }

    private void setNewLatlng(MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "setNewLatlng");
        }
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("coordinate") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Map<String, Double> map2 = (Map) map.get("coordinate");
        Integer num = (Integer) map.get("animateDurationMs");
        if (map2 != null && num != null) {
            result.success(Boolean.valueOf(setAnimateNewLatlngImp(map2, num)));
        } else if (map2 != null) {
            result.success(Boolean.valueOf(setNewLatlngImp(map2)));
        } else {
            result.success(Boolean.FALSE);
        }
    }

    private boolean setNewLatlngImp(Map<String, Double> map) {
        if (map.containsKey("latitude") && map.containsKey("longitude")) {
            Double d = map.get("latitude");
            Double d2 = map.get("longitude");
            if (d != null && d2 != null) {
                this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.newLatLng(new LatLng(d.doubleValue(), d2.doubleValue())));
                return true;
            }
        }
        return false;
    }

    private void setOverlayUnderPoi(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("isSwitch")) {
            result.success(Boolean.FALSE);
            return;
        }
        Boolean bool = (Boolean) map.get("isSwitch");
        if (bool == null) {
            result.success(Boolean.FALSE);
        } else {
            this.mBaiduMap.setOverlayUnderPoi(bool.booleanValue());
            result.success(Boolean.TRUE);
        }
    }

    private void setPoiTagEnable(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("poiTagEnable") || !map.containsKey("poiTagType")) {
            result.success(Boolean.FALSE);
            return;
        }
        Boolean bool = (Boolean) map.get("poiTagEnable");
        if (bool == null) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("poiTagType");
        if (num == null) {
            result.success(Boolean.FALSE);
        } else {
            this.mBaiduMap.setPoiTagEnable(PoiTagType.values()[num.intValue()], bool.booleanValue());
            result.success(Boolean.TRUE);
        }
    }

    private void setScrollBy(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("xPixel") || !map.containsKey("yPixel") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("xPixel");
        Integer num2 = (Integer) map.get("yPixel");
        Integer num3 = (Integer) map.get("animateDurationMs");
        if (num != null && num2 != null && num3 != null) {
            this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.scrollBy(num.intValue(), num2.intValue()), num3.intValue());
            result.success(Boolean.TRUE);
        } else {
            if (num == null || num2 == null) {
                result.success(Boolean.FALSE);
                return;
            }
            this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.scrollBy(num.intValue(), num2.intValue()));
            result.success(Boolean.TRUE);
        }
    }

    private void setSwitchLayerOrder(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("layer") || !map.containsKey("otherLayer")) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("layer");
        if (num == null) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num2 = (Integer) map.get("otherLayer");
        if (num2 == null) {
            result.success(Boolean.FALSE);
        } else {
            this.mBaiduMap.switchLayerOrder(num.intValue() == 1 ? MapLayer.MAP_LAYER_HEATMAP : num.intValue() == 2 ? MapLayer.BM_LAYER_OVERLAY : MapLayer.values()[num.intValue()], num2.intValue() == 1 ? MapLayer.MAP_LAYER_HEATMAP : num2.intValue() == 2 ? MapLayer.BM_LAYER_OVERLAY : MapLayer.values()[num2.intValue()]);
        }
    }

    private void setZoomBy(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("amount") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Double d = (Double) map.get("amount");
        Integer num = (Integer) map.get("animateDurationMs");
        if (d != null && num != null) {
            this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.zoomBy(d.floatValue()), num.intValue());
            result.success(Boolean.TRUE);
        } else {
            if (d == null) {
                result.success(Boolean.FALSE);
                return;
            }
            this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.zoomBy(d.floatValue()));
            result.success(Boolean.TRUE);
        }
    }

    private void setZoomPointBy(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("amount") || !map.containsKey("focus") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Double d = (Double) map.get("amount");
        Map map2 = (Map) map.get("focus");
        Integer num = (Integer) map.get("animateDurationMs");
        if (d != null && map2 != null && num != null) {
            Double d2 = (Double) map2.get("x");
            Double d3 = (Double) map2.get("y");
            if (d2 == null || d3 == null) {
                result.success(Boolean.FALSE);
                return;
            }
            this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.zoomBy(d.floatValue(), new Point(d2.intValue(), d3.intValue())), num.intValue());
            result.success(Boolean.TRUE);
            return;
        }
        if (d == null || map2 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        Double d4 = (Double) map2.get("x");
        Double d5 = (Double) map2.get("y");
        if (d4 == null || d5 == null) {
            result.success(Boolean.FALSE);
            return;
        }
        this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.zoomBy(d.floatValue(), new Point(d4.intValue(), d5.intValue())));
        result.success(Boolean.TRUE);
    }

    private void setZoomTo(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("zoom") || !map.containsKey("animateDurationMs")) {
            result.success(Boolean.FALSE);
            return;
        }
        Double d = (Double) map.get("zoom");
        Integer num = (Integer) map.get("animateDurationMs");
        if (d != null && num != null) {
            this.mBaiduMap.animateMapStatus(MapStatusUpdateFactory.zoomTo(d.floatValue()), num.intValue());
            result.success(Boolean.TRUE);
        } else {
            if (d == null) {
                result.success(Boolean.FALSE);
                return;
            }
            this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.zoomTo(d.floatValue()));
            result.success(Boolean.TRUE);
        }
    }

    private void zoomIN(MethodChannel.Result result) {
        if (this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.zoomIn());
        result.success(Boolean.TRUE);
    }

    private void zoomOut(MethodChannel.Result result) {
        if (this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        this.mBaiduMap.setMapStatus(MapStatusUpdateFactory.zoomOut());
        result.success(Boolean.TRUE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall == null) {
            result.success(Boolean.FALSE);
            return;
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return;
        }
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2066747088:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.MAP_GET_MAP_FONTSIZE_LEVEL_METHOD)) {
                    b2 = 0;
                }
                break;
            case -1898210097:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.SWITCH_LAYER_ORDER)) {
                    b2 = 1;
                }
                break;
            case -1867565577:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetMinZoomLevelMethod)) {
                    b2 = 2;
                }
                break;
            case -1798669712:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetZoomPointByMethod)) {
                    b2 = 3;
                }
                break;
            case -1769897311:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetBaseIndoorMapEnabledMethod)) {
                    b2 = 4;
                }
                break;
            case -1689693578:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.MAP_GET_MAPLANGUAGE_TYPE_METHOD)) {
                    b2 = 5;
                }
                break;
            case -1580510313:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetVisibleMapBoundsMethod)) {
                    b2 = 6;
                }
                break;
            case -1574348842:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapZoomInMethod)) {
                    b2 = 7;
                }
                break;
            case -1560167747:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapZoomOutMethod)) {
                    b2 = 8;
                }
                break;
            case -1428153674:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapGetMapStatusMethod)) {
                    b2 = 9;
                }
                break;
            case -1235920842:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetZoomEnabledMethod)) {
                    b2 = 10;
                }
                break;
            case -1230606770:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetZoomByMethod)) {
                    b2 = 11;
                }
                break;
            case -1230606222:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetZoomToMethod)) {
                    b2 = 12;
                }
                break;
            case -1003444257:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetGesturesEnabledMethod)) {
                    b2 = ei.k;
                }
                break;
            case -989611716:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetTrafficEnabledMethod)) {
                    b2 = ei.l;
                }
                break;
            case -705683015:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetZoomLevelMethod)) {
                    b2 = ei.m;
                }
                break;
            case -583263558:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetBuildingsEnabledMethod)) {
                    b2 = 16;
                }
                break;
            case -484132098:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetMapTypeMethod)) {
                    b2 = 17;
                }
                break;
            case -353039722:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetOverlookEnabledMethod)) {
                    b2 = 18;
                }
                break;
            case -108219220:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetLogoPositionMethod)) {
                    b2 = 19;
                }
                break;
            case 28385176:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetBaiduHeatMapEnabledMethod)) {
                    b2 = 20;
                }
                break;
            case 120838954:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetMapStatusMethod)) {
                    b2 = 21;
                }
                break;
            case 130951286:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetMapScaleBarPositionMethod)) {
                    b2 = 22;
                }
                break;
            case 476298609:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetCenterCoordinateMethod)) {
                    b2 = 23;
                }
                break;
            case 1288602071:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetOverlookingMethod)) {
                    b2 = 24;
                }
                break;
            case 1293039100:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetScrollEnabledMethod)) {
                    b2 = 25;
                }
                break;
            case 1403216814:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetRotateEnabledMethod)) {
                    b2 = 26;
                }
                break;
            case 1511963080:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetScrollByMethod)) {
                    b2 = 27;
                }
                break;
            case 1670478466:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.MAP_GET_SHOW_OPERATE_LAYER_METHOD)) {
                    b2 = 28;
                }
                break;
            case 1952975653:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetMaxZoomLevelMethod)) {
                    b2 = 29;
                }
                break;
            case 1962407990:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetRotationMethod)) {
                    b2 = 30;
                }
                break;
            case 2001030102:
                if (str.equals(Constants.MethodProtocol.BMFMapGetPropertyMethodId.sMapGetShowIndoorMapPoiMethod)) {
                    b2 = 31;
                }
                break;
            case 2070544235:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.SWITCH_OVERLAY_LAYER_AND_POI_LAYER)) {
                    b2 = 32;
                }
                break;
            case 2093146368:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetCenterZoomMethod)) {
                    b2 = Framer.ENTER_FRAME_PREFIX;
                }
                break;
            case 2143349462:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.SWITCH_OVERLAY_LAYER_AND_POI_TAG_TYPE)) {
                    b2 = 34;
                }
                break;
        }
        switch (b2) {
            case 0:
                getMapFontLevel(result);
                return;
            case 1:
                break;
            case 2:
                getMinZoomLevel(result);
                return;
            case 3:
                setZoomPointBy(methodCall, result);
                return;
            case 4:
                getBaseIndoorMapEnable(result);
                return;
            case 5:
                getMapLanguage(result);
                return;
            case 6:
                getVisibleMapBounds(result);
                return;
            case 7:
                zoomIN(result);
                return;
            case 8:
                zoomOut(result);
                return;
            case 9:
                getMapStatus(methodCall, result);
                return;
            case 10:
                getZoomEnabled(result);
                return;
            case 11:
                setZoomBy(methodCall, result);
                return;
            case 12:
                setZoomTo(methodCall, result);
                return;
            case 13:
                getGesturesEnabled(result);
                return;
            case 14:
                getTrafficEnabled(result);
                return;
            case 15:
                getZoomLevel(result);
                return;
            case 16:
                getBuildingsEnable(result);
                return;
            case 17:
                getMapType(result);
                return;
            case 18:
                getOverlookEnabled(result);
                return;
            case 19:
                getLogoPosition(result);
                return;
            case 20:
                getBaiduHeatMapEnabled(result);
                return;
            case 21:
                setMapStatus(methodCall, result);
                return;
            case 22:
                getScaleControlPosition(result);
                return;
            case 23:
                setNewLatlng(methodCall, result);
                return;
            case 24:
                getOverlooking(result);
                return;
            case 25:
                getScrollEnabled(result);
                return;
            case 26:
                getRotateEnabled(result);
                return;
            case 27:
                setScrollBy(methodCall, result);
                return;
            case 28:
                getShowOperateLayer(result);
                return;
            case 29:
                getMaxZoomLevel(result);
                return;
            case 30:
                getRotation(result);
                return;
            case 31:
                getShowIndoorMapPoiEnable(result);
                return;
            case 32:
                setOverlayUnderPoi(methodCall, result);
                return;
            case 33:
                setNewLatLngZoom(methodCall, result);
                return;
            case 34:
                setPoiTagEnable(methodCall, result);
                break;
            default:
                return;
        }
        setSwitchLayerOrder(methodCall, result);
    }
}
