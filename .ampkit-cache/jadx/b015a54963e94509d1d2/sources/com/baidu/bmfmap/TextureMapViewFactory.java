package com.baidu.bmfmap;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.map.FlutterTextureMapView;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.mapapi.map.BaiduMapOptions;
import com.baidu.mapapi.map.LogoPosition;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.beizi.fusion.widget.ScrollClickView;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TextureMapViewFactory extends PlatformViewFactory {
    private static final String TAG = "ViewFactory";
    private LifecycleProxy mLifecycleProxy;
    private BinaryMessenger mMessenger;

    public TextureMapViewFactory(BinaryMessenger binaryMessenger, LifecycleProxy lifecycleProxy) {
        super(StandardMessageCodec.INSTANCE);
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, TAG);
        }
        this.mMessenger = binaryMessenger;
        this.mLifecycleProxy = lifecycleProxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BMFMapController buildBMFMapController(Context context, int i, Object obj) {
        Boolean bool;
        Object obj2;
        Object obj3;
        Object obj4;
        Point graphicsPoint;
        Point graphicsPoint2;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        Boolean bool9;
        Point pointMapToPoint;
        Map<?, ?> map;
        LatLngBounds latLngBoundsVisibleMapBoundsImp;
        Integer num;
        Boolean bool10;
        Boolean bool11;
        Boolean bool12;
        Boolean bool13;
        Boolean bool14;
        Boolean bool15;
        Boolean bool16;
        Boolean bool17;
        Boolean bool18;
        Integer num2;
        Map<?, ?> map2;
        LatLng latLngMapToLatlng;
        Float f;
        Integer num3;
        Boolean bool19;
        Map<?, ?> map3;
        LatLng latLngMapToLatlng2;
        Map<?, ?> map4;
        Point pointMapToPoint2;
        Boolean bool20;
        Boolean bool21;
        Integer num4;
        Integer num5;
        Map<?, ?> map5 = FlutterDataConveter.toMap(obj);
        BMFMapBuilder bMFMapBuilder = new BMFMapBuilder();
        BaiduMapOptions baiduMapOptions = FlutterDataConveter.toBaiduMapOptions(obj);
        if (map5.containsKey("languageType") && (num5 = FlutterDataConveter.toInt(map5.get("languageType"))) != null) {
            bMFMapBuilder.languageType(num5);
        }
        if (map5.containsKey("fontSizeLevel") && (num4 = FlutterDataConveter.toInt(map5.get("fontSizeLevel"))) != null) {
            bMFMapBuilder.fontSizeLevel(num4);
        }
        if (map5.containsKey("backgroundColor")) {
            String str = (String) map5.get("backgroundColor");
            if (!TextUtils.isEmpty(str)) {
                bMFMapBuilder.backgroundColor(Integer.valueOf(FlutterDataConveter.strColorToInteger(str)));
            }
        }
        if (map5.containsKey("backgroundImage")) {
            String str2 = (String) map5.get("backgroundImage");
            if (!TextUtils.isEmpty(str2)) {
                bMFMapBuilder.backgroundImage(FlutterDataConveter.getIcon(str2));
            }
        }
        if (map5.containsKey("flingEnable") && (bool21 = FlutterDataConveter.toBoolean(map5.get("flingEnable"))) != null) {
            bMFMapBuilder.flingEnable(bool21.booleanValue());
        }
        if (map5.containsKey("doubleClickGesturesEnable") && (bool20 = FlutterDataConveter.toBoolean(map5.get("doubleClickGesturesEnable"))) != null) {
            bMFMapBuilder.doubleClickGesturesEnable(bool20.booleanValue());
        }
        if (map5.containsKey("pointGestures") && (map4 = FlutterDataConveter.toMap(map5.get("pointGestures"))) != null && (pointMapToPoint2 = FlutterDataConveter.mapToPoint(map4)) != null) {
            bMFMapBuilder.pointGestures(pointMapToPoint2);
        }
        if (map5.containsKey("latLngGestures") && (map3 = FlutterDataConveter.toMap(map5.get("latLngGestures"))) != null && (latLngMapToLatlng2 = FlutterDataConveter.mapToLatlng(map3)) != null) {
            bMFMapBuilder.latLngGestures(latLngMapToLatlng2);
        }
        if (map5.containsKey("showDEMLayer") && (bool19 = FlutterDataConveter.toBoolean(map5.get("showDEMLayer"))) != null) {
            bMFMapBuilder.setDEMEnable(bool19.booleanValue());
        }
        if (map5.containsKey("minZoomLevel") && (num3 = FlutterDataConveter.toInt(map5.get("minZoomLevel"))) != null) {
            bMFMapBuilder.minZoomLevel(num3.intValue());
        }
        if (map5.containsKey("zoomLevel") && (f = FlutterDataConveter.toFloat(map5.get("zoomLevel"))) != null) {
            bMFMapBuilder.zoomLevel(f.floatValue());
        }
        if (map5.containsKey("center") && (map2 = FlutterDataConveter.toMap(map5.get("center"))) != null && (latLngMapToLatlng = FlutterDataConveter.mapToLatlng(map2)) != null) {
            bMFMapBuilder.center(latLngMapToLatlng);
        }
        if (map5.containsKey("maxZoomLevel") && (num2 = FlutterDataConveter.toInt(map5.get("maxZoomLevel"))) != null) {
            bMFMapBuilder.maxZoomLevel(num2.intValue());
        }
        if (map5.containsKey("compassEnabled") && (bool18 = FlutterDataConveter.toBoolean(map5.get("compassEnabled"))) != null) {
            bMFMapBuilder.compassEnabled(bool18.booleanValue());
        }
        if (map5.containsKey("buildingsEnabled") && (bool17 = FlutterDataConveter.toBoolean(map5.get("buildingsEnabled"))) != null) {
            bMFMapBuilder.buildingsEnabled(bool17.booleanValue());
        }
        if (map5.containsKey("showMapPoi") && (bool16 = FlutterDataConveter.toBoolean(map5.get("showMapPoi"))) != null) {
            bMFMapBuilder.showMapPoi(bool16.booleanValue());
        }
        if (map5.containsKey("trafficEnabled") && (bool15 = FlutterDataConveter.toBoolean(map5.get("trafficEnabled"))) != null) {
            bMFMapBuilder.trafficEnabled(bool15.booleanValue());
        }
        if (map5.containsKey("rotateEnabled") && (bool14 = FlutterDataConveter.toBoolean(map5.get("rotateEnabled"))) != null) {
            bMFMapBuilder.rotateEnabled(bool14.booleanValue());
        }
        if (map5.containsKey("scrollEnabled") && (bool13 = FlutterDataConveter.toBoolean(map5.get("scrollEnabled"))) != null) {
            bMFMapBuilder.scrollEnabled(bool13.booleanValue());
        }
        if (map5.containsKey("overlookEnabled") && (bool12 = FlutterDataConveter.toBoolean(map5.get("overlookEnabled"))) != null) {
            bMFMapBuilder.overlookEnabled(bool12.booleanValue());
        }
        if (map5.containsKey("zoomEnabled") && (bool11 = FlutterDataConveter.toBoolean(map5.get("zoomEnabled"))) != null) {
            bMFMapBuilder.zoomEnabled(bool11.booleanValue());
        }
        if (map5.containsKey("showZoomControl") && (bool10 = FlutterDataConveter.toBoolean(map5.get("showZoomControl"))) != null) {
            bMFMapBuilder.showZoomControl(bool10);
        }
        if (map5.containsKey("logoPosition") && (num = FlutterDataConveter.toInt(map5.get("logoPosition"))) != null) {
            bMFMapBuilder.logoPosition(LogoPosition.values()[num.intValue()]);
        }
        if (map5.containsKey("visibleMapBounds") && (map = FlutterDataConveter.toMap(map5.get("visibleMapBounds"))) != null && (latLngBoundsVisibleMapBoundsImp = visibleMapBoundsImp(map)) != null) {
            bMFMapBuilder.visibleMapBounds(latLngBoundsVisibleMapBoundsImp);
        }
        if (map5.containsKey("compassPosition") && (pointMapToPoint = FlutterDataConveter.mapToPoint(FlutterDataConveter.toMap(map5.get("compassPosition")))) != null) {
            bMFMapBuilder.compassPosition(pointMapToPoint);
        }
        if (map5.containsKey("baiduHeatMapEnabled") && (bool9 = FlutterDataConveter.toBoolean(map5.get("baiduHeatMapEnabled"))) != null) {
            bMFMapBuilder.baiduHeatMapEnabled(bool9.booleanValue());
        }
        if (map5.containsKey("gesturesEnabled") && (bool8 = FlutterDataConveter.toBoolean(map5.get("gesturesEnabled"))) != null) {
            bMFMapBuilder.allGesturesEnabled(bool8.booleanValue());
        }
        if (map5.containsKey("zoomEnabledWithTap") && (bool7 = FlutterDataConveter.toBoolean(map5.get("zoomEnabledWithTap"))) != null) {
            bMFMapBuilder.zoomEnabledWithTap(bool7.booleanValue());
        }
        if (map5.containsKey("zoomEnabledWithDoubleClick") && (bool6 = FlutterDataConveter.toBoolean(map5.get("zoomEnabledWithDoubleClick"))) != null) {
            bMFMapBuilder.zoomEnabledWithDoubleClick(bool6.booleanValue());
        }
        if (map5.containsKey("changeCenterWithDoubleTouchPointEnabled") && (bool5 = FlutterDataConveter.toBoolean(map5.get("changeCenterWithDoubleTouchPointEnabled"))) != null) {
            bMFMapBuilder.changeCenterWithDoubleTouchPointEnabled(bool5.booleanValue());
        }
        if (map5.containsKey("showMapScaleBar") && (bool4 = FlutterDataConveter.toBoolean(map5.get("showMapScaleBar"))) != null) {
            bMFMapBuilder.showMapScaleBar(bool4.booleanValue());
        }
        if (map5.containsKey("baseIndoorMapEnabled") && (bool3 = FlutterDataConveter.toBoolean(map5.get("baseIndoorMapEnabled"))) != null) {
            bMFMapBuilder.baseIndoorMapEnabled(bool3.booleanValue());
        }
        if (map5.containsKey("showIndoorMapPoi") && (bool2 = FlutterDataConveter.toBoolean(map5.get("showIndoorMapPoi"))) != null) {
            bMFMapBuilder.showIndoorMapPoi(bool2.booleanValue());
        }
        if (map5.containsKey("mapScaleBarPosition") && (graphicsPoint2 = FlutterDataConveter.toGraphicsPoint(map5.get("mapScaleBarPosition"))) != null) {
            bMFMapBuilder.scaleControlPosition(graphicsPoint2);
        }
        if (map5.containsKey("mapZoomControlPosition") && (graphicsPoint = FlutterDataConveter.toGraphicsPoint(map5.get("mapZoomControlPosition"))) != null) {
            bMFMapBuilder.mapZoomControlPosition(graphicsPoint);
        }
        if (map5.containsKey("mapType") && (obj4 = map5.get("mapType")) != null) {
            bMFMapBuilder.mapType(FlutterDataConveter.toInt(obj4).intValue());
        }
        if (map5.containsKey("mapPadding") && (obj3 = map5.get("mapPadding")) != null) {
            Map<?, ?> map6 = FlutterDataConveter.toMap(obj3);
            Object obj5 = map6.get("top");
            Object obj6 = map6.get(ScrollClickView.DIR_LEFT);
            Object obj7 = map6.get("bottom");
            Object obj8 = map6.get(ScrollClickView.DIR_RIGHT);
            if (obj5 != null && obj6 != null && obj7 != null && obj8 != null) {
                bMFMapBuilder.viewPadding(FlutterDataConveter.toInt(obj6).intValue(), FlutterDataConveter.toInt(obj5).intValue(), FlutterDataConveter.toInt(obj8).intValue(), FlutterDataConveter.toInt(obj7).intValue());
            }
        }
        if (map5.containsKey("limitMapBounds") && (obj2 = map5.get("limitMapBounds")) != null) {
            bMFMapBuilder.limitMapBounds(FlutterDataConveter.toLatLngBounds(obj2));
        }
        if (map5.containsKey("showOperateLayer") && (bool = FlutterDataConveter.toBoolean(map5.get("showOperateLayer"))) != null) {
            bMFMapBuilder.showOperateLayer(bool.booleanValue());
        }
        return bMFMapBuilder.build(i, context, this.mMessenger, Constants.ViewType.sTextureMapView, baiduMapOptions);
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

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i, Object obj) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "create");
        }
        return new FlutterTextureMapView(context, buildBMFMapController(context, i, obj), this.mLifecycleProxy);
    }
}
