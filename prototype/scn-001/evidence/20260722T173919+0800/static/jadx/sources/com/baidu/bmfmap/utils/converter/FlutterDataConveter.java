package com.baidu.bmfmap.utils.converter;

import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BaiduMapOptions;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.LogoPosition;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.Projection;
import com.baidu.mapapi.map.WeightedLatLng;
import com.baidu.mapapi.map.WinRound;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.beizi.fusion.widget.ScrollClickView;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FlutterDataConveter {
    public static LatLngBounds bmfRectToLatLngBounds(BaiduMap baiduMap, Map<String, Object> map) {
        if (baiduMap == null || map == null) {
            return null;
        }
        WinRound winRoundBmfRectToWinRound = bmfRectToWinRound(map);
        Point point = new Point();
        point.x = winRoundBmfRectToWinRound.left;
        point.y = winRoundBmfRectToWinRound.top;
        Point point2 = new Point();
        point2.x = winRoundBmfRectToWinRound.right;
        point2.y = winRoundBmfRectToWinRound.bottom;
        Projection projection = baiduMap.getProjection();
        LatLng latLngFromScreenLocation = projection.fromScreenLocation(point);
        return new LatLngBounds.Builder().include(latLngFromScreenLocation).include(projection.fromScreenLocation(point2)).build();
    }

    public static WinRound bmfRectToWinRound(Map<String, Object> map) {
        Point pointMapToPoint;
        Map<String, Object> map2;
        if (map == null || !map.containsKey(LiveConfigKey.ORIGIN) || !map.containsKey("size") || (pointMapToPoint = mapToPoint((Map) map.get(LiveConfigKey.ORIGIN))) == null || (map2 = (Map) map.get("size")) == null) {
            return null;
        }
        Double d = (Double) new TypeConverter().getValue(map2, MediaFormat.KEY_WIDTH);
        Double d2 = (Double) new TypeConverter().getValue(map2, MediaFormat.KEY_HEIGHT);
        if (d == null || d2 == null) {
            return null;
        }
        WinRound winRound = new WinRound();
        int i = pointMapToPoint.x;
        winRound.left = i;
        winRound.top = pointMapToPoint.y;
        winRound.right = i + d.intValue();
        winRound.bottom = pointMapToPoint.y + d2.intValue();
        return winRound;
    }

    public static Integer getColor(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new Integer(strColorToInteger(str));
    }

    public static List<Integer> getColors(List<String> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            arrayList.add(Integer.valueOf(strColorToInteger(str)));
        }
        return arrayList;
    }

    public static BitmapDescriptor getIcon(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str);
        if (bitmapDescriptorFromAsset == null) {
            return null;
        }
        return bitmapDescriptorFromAsset;
    }

    public static List<BitmapDescriptor> getIcons(List<String> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(BitmapDescriptorFactory.fromAsset("flutter_assets/" + it.next()));
        }
        return arrayList;
    }

    public static WinRound insetsToWinRound(Map<String, Object> map) {
        if (map == null || !map.containsKey("top") || !map.containsKey(ScrollClickView.DIR_LEFT) || !map.containsKey("bottom") || !map.containsKey(ScrollClickView.DIR_RIGHT)) {
            return null;
        }
        Double d = (Double) new TypeConverter().getValue(map, "top");
        Double d2 = (Double) new TypeConverter().getValue(map, ScrollClickView.DIR_LEFT);
        Double d3 = (Double) new TypeConverter().getValue(map, "bottom");
        Double d4 = (Double) new TypeConverter().getValue(map, ScrollClickView.DIR_RIGHT);
        if (d == null || d2 == null || d3 == null || d4 == null) {
            return null;
        }
        WinRound winRound = new WinRound();
        winRound.left = d2.intValue();
        winRound.top = d.intValue();
        winRound.right = d4.intValue();
        winRound.bottom = d3.intValue();
        return winRound;
    }

    private static String intToHexValue(int i) {
        String hexString = Integer.toHexString(i & 255);
        while (hexString.length() < 2) {
            hexString = "0" + hexString;
        }
        return hexString.toUpperCase();
    }

    public static Map<String, Double> latLngToMap(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(latLng.latitude));
        map.put("longitude", Double.valueOf(latLng.longitude));
        map.put("latitudeE6", Double.valueOf(latLng.latitudeE6));
        map.put("longitudeE6", Double.valueOf(latLng.longitudeE6));
        return map;
    }

    public static Map<String, Object> latlngBoundsToMap(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            return null;
        }
        LatLng latLng = latLngBounds.southwest;
        LatLng latLng2 = latLngBounds.northeast;
        Map<String, Double> mapLatLngToMap = latLngToMap(latLng);
        Map<String, Double> mapLatLngToMap2 = latLngToMap(latLng2);
        HashMap map = new HashMap();
        map.put("southwest", mapLatLngToMap);
        map.put("northeast", mapLatLngToMap2);
        return map;
    }

    public static LatLng mapToLatlng(Map<String, Object> map) {
        if (map == null || !map.containsKey("latitude") || !map.containsKey("longitude")) {
            return null;
        }
        Object obj = map.get("latitude");
        Object obj2 = map.get("longitude");
        if (obj == null || obj2 == null) {
            return null;
        }
        return new LatLng(((Double) obj).doubleValue(), ((Double) obj2).doubleValue());
    }

    public static LatLngBounds mapToLatlngBounds(Map<String, Object> map) {
        if (map != null && map.containsKey("northeast") && map.containsKey("southwest")) {
            Map map2 = (Map) map.get("northeast");
            Map map3 = (Map) map.get("southwest");
            if (map2 != null && map3 != null) {
                LatLng latLngMapToLatlng = mapToLatlng(map2);
                return new LatLngBounds.Builder().include(latLngMapToLatlng).include(mapToLatlng(map3)).build();
            }
        }
        return null;
    }

    public static List<LatLng> mapToLatlngs(List<Map<String, Double>> list) {
        LatLng latLngMapToLatlng;
        if (list == null) {
            return null;
        }
        Iterator<Map<String, Double>> it = list.iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext() && (latLngMapToLatlng = mapToLatlng(it.next())) != null) {
            arrayList.add(latLngMapToLatlng);
        }
        if (arrayList.size() != list.size()) {
            return null;
        }
        return arrayList;
    }

    public static Point mapToPoint(Map<String, Object> map) {
        if (map != null && map.containsKey("x") && map.containsKey("y")) {
            Object obj = map.get("x");
            Object obj2 = map.get("y");
            if (obj != null && obj2 != null) {
                return new Point((int) ((Double) obj).doubleValue(), (int) ((Double) obj2).doubleValue());
            }
        }
        return null;
    }

    public static List<WeightedLatLng> mapToWeightedLatLngList(List<Map<String, Object>> list) {
        Object obj;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, Object> map : list) {
            if (map == null || !map.containsKey("pt") || !map.containsKey("intensity") || (obj = map.get("intensity")) == null) {
                return null;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            Object obj2 = map.get("pt");
            if (obj2 == null) {
                return null;
            }
            arrayList.add(new WeightedLatLng(mapToLatlng((Map) obj2), dDoubleValue));
        }
        return arrayList;
    }

    public static Map<String, Double> pointToMap(Point point) {
        if (point == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("x", Double.valueOf(point.x));
        map.put("y", Double.valueOf(point.y));
        return map;
    }

    public static int strColorToInteger(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 8) {
            return 0;
        }
        return Color.argb(Integer.parseInt(str.substring(0, 2), 16), Integer.parseInt(str.substring(2, 4), 16), Integer.parseInt(str.substring(4, 6), 16), Integer.parseInt(str.substring(6, 8), 16));
    }

    public static BaiduMapOptions toBaiduMapOptions(Object obj) {
        Float f;
        Float f2;
        Float f3;
        Integer num;
        Point graphicsPoint;
        Boolean bool;
        Point graphicsPoint2;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        if (obj == null) {
            return null;
        }
        Map<?, ?> map = toMap(obj);
        BaiduMapOptions baiduMapOptions = new BaiduMapOptions();
        Object obj2 = map.get("mapType");
        if (obj2 != null) {
            baiduMapOptions.mapType(toInt(obj2).intValue());
        }
        if (map.containsKey("compassEnabled") && (bool7 = toBoolean(map.get("compassEnabled"))) != null) {
            baiduMapOptions.compassEnabled(bool7.booleanValue());
        }
        if (map.containsKey("rotateEnabled") && (bool6 = toBoolean(map.get("rotateEnabled"))) != null) {
            baiduMapOptions.rotateGesturesEnabled(bool6.booleanValue());
        }
        if (map.containsKey("zoomEnabled") && (bool5 = toBoolean(map.get("zoomEnabled"))) != null) {
            baiduMapOptions.zoomGesturesEnabled(bool5.booleanValue());
        }
        if (map.containsKey("scrollEnabled") && (bool4 = toBoolean(map.get("scrollEnabled"))) != null) {
            baiduMapOptions.scrollGesturesEnabled(bool4.booleanValue());
        }
        if (map.containsKey("overlookEnabled") && (bool3 = toBoolean(map.get("overlookEnabled"))) != null) {
            baiduMapOptions.overlookingGesturesEnabled(bool3.booleanValue());
        }
        if (map.containsKey("showMapScaleBar") && (bool2 = toBoolean(map.get("showMapScaleBar"))) != null) {
            baiduMapOptions.scaleControlEnabled(bool2.booleanValue());
        }
        if (map.containsKey("mapScaleBarPosition") && (graphicsPoint2 = toGraphicsPoint(map.get("mapScaleBarPosition"))) != null) {
            baiduMapOptions.scaleControlPosition(graphicsPoint2);
        }
        if (map.containsKey("showZoomControl") && (bool = toBoolean(map.get("showZoomControl"))) != null) {
            baiduMapOptions.zoomControlsEnabled(bool.booleanValue());
        }
        if (map.containsKey("mapZoomControlPosition") && (graphicsPoint = toGraphicsPoint(map.get("mapZoomControlPosition"))) != null) {
            baiduMapOptions.zoomControlsPosition(graphicsPoint);
        }
        if (map.containsKey("logoPosition") && (num = toInt(map.get("logoPosition"))) != null) {
            baiduMapOptions.logoPosition(LogoPosition.values()[num.intValue()]);
        }
        MapStatus.Builder builder = new MapStatus.Builder();
        if (map.containsKey("center")) {
            builder.target(toLatLng(map.get("center")));
        }
        if (map.containsKey("overlooking") && (f3 = toFloat(map.get("overlooking"))) != null) {
            builder.overlook(f3.floatValue());
        }
        if (map.containsKey(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION) && (f2 = toFloat(map.get(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION))) != null) {
            builder.rotate(f2.floatValue());
        }
        if (map.containsKey("zoomLevel") && (f = toFloat(map.get("zoomLevel"))) != null) {
            builder.zoom(f.floatValue());
        }
        baiduMapOptions.mapStatus(builder.build());
        return baiduMapOptions;
    }

    public static Boolean toBoolean(Object obj) {
        if (obj != null) {
            return (Boolean) obj;
        }
        return null;
    }

    public static Double toDouble(Object obj) {
        if (obj != null) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        return null;
    }

    public static Float toFloat(Object obj) {
        if (obj != null) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        return null;
    }

    public static Point toGraphicsPoint(Object obj) {
        Map<?, ?> map = toMap(obj);
        if (map == null) {
            return null;
        }
        Object obj2 = map.get("x");
        Object obj3 = map.get("y");
        if (obj2 == null || obj3 == null) {
            return null;
        }
        return new Point(toInt(obj2).intValue(), toInt(obj3).intValue());
    }

    public static Integer toInt(Object obj) {
        if (obj != null) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        return null;
    }

    public static LatLng toLatLng(Object obj) {
        Map<?, ?> map = toMap(obj);
        if (map == null) {
            return null;
        }
        Object obj2 = map.get("latitude");
        Object obj3 = map.get("longitude");
        if (obj2 == null || obj3 == null) {
            return null;
        }
        return new LatLng(toDouble(obj2).doubleValue(), toDouble(obj3).doubleValue());
    }

    public static LatLngBounds toLatLngBounds(Object obj) {
        Map<?, ?> map = toMap(obj);
        if (map == null) {
            return null;
        }
        Object obj2 = map.get("northeast");
        Object obj3 = map.get("southwest");
        if (obj2 != null && obj3 != null) {
            LatLng latLng = toLatLng(obj2);
            LatLng latLng2 = toLatLng(obj3);
            if (latLng != null && latLng2 != null) {
                return new LatLngBounds.Builder().include(latLng).include(latLng2).build();
            }
        }
        return null;
    }

    public static List<?> toList(Object obj) {
        return (List) obj;
    }

    public static Map<?, ?> toMap(Object obj) {
        if (obj != null) {
            return (Map) obj;
        }
        return null;
    }
}
