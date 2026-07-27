package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Circle;
import com.baidu.mapapi.map.CircleDottedStrokeType;
import com.baidu.mapapi.map.CircleHoleOptions;
import com.baidu.mapapi.map.CircleOptions;
import com.baidu.mapapi.map.HoleOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.OverlayOptions;
import com.baidu.mapapi.map.PolygonHoleOptions;
import com.baidu.mapapi.map.Stroke;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CircleHandler extends OverlayHandler {
    private static final String TAG = "CircleHandler";
    private boolean isGradientCircle;

    public CircleHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    private CircleHoleOptions createCircleHoleOption(Map<String, Object> map) {
        Object obj = map.get("center");
        if (obj == null) {
            return null;
        }
        CircleHoleOptions circleHoleOptions = new CircleHoleOptions();
        LatLng latLng = FlutterDataConveter.toLatLng(obj);
        if (latLng == null) {
            return null;
        }
        circleHoleOptions.center(latLng);
        Double d = (Double) new TypeConverter().getValue(map, "radius");
        if (d == null) {
            return null;
        }
        circleHoleOptions.radius(d.intValue());
        return circleHoleOptions;
    }

    private List<HoleOptions> createHoleOptionList(List<Object> list) {
        Integer num;
        Iterator<Object> it = list.iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            Map<String, Object> map = (Map) it.next();
            if (map != null && (num = (Integer) map.get("hollowShapeType")) != null) {
                int iIntValue = num.intValue();
                OverlayOptions overlayOptionsCreatePolygonHoleOption = iIntValue != 0 ? iIntValue != 1 ? null : createPolygonHoleOption(map) : createCircleHoleOption(map);
                if (overlayOptionsCreatePolygonHoleOption != null) {
                    arrayList.add(overlayOptionsCreatePolygonHoleOption);
                }
            }
        }
        return arrayList;
    }

    private PolygonHoleOptions createPolygonHoleOption(Map<String, Object> map) {
        List<LatLng> listMapToLatlngs = FlutterDataConveter.mapToLatlngs((List) new TypeConverter().getValue(map, "coordinates"));
        if (listMapToLatlngs == null || listMapToLatlngs.size() <= 0) {
            return null;
        }
        PolygonHoleOptions polygonHoleOptions = new PolygonHoleOptions();
        polygonHoleOptions.addPoints(listMapToLatlngs);
        return polygonHoleOptions;
    }

    private void setLineDashType(Map<String, Object> map, CircleOptions circleOptions) {
        Integer num;
        if (map == null || circleOptions == null || (num = (Integer) new TypeConverter().getValue(map, "lineDashType")) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            circleOptions.dottedStroke(false);
            return;
        }
        if (iIntValue == 1) {
            circleOptions.dottedStroke(true);
            circleOptions.dottedStrokeType(CircleDottedStrokeType.DOTTED_LINE_SQUARE);
        } else {
            if (iIntValue != 2) {
                return;
            }
            circleOptions.dottedStroke(true);
            circleOptions.dottedStrokeType(CircleDottedStrokeType.DOTTED_LINE_CIRCLE);
        }
    }

    private boolean updateLineDashType(Map<String, Object> map, Circle circle) {
        Integer num = (Integer) new TypeConverter().getValue(map, "value");
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            circle.setDottedStrokeType(CircleDottedStrokeType.DOTTED_LINE_SQUARE);
        } else if (iIntValue == 2) {
            circle.setDottedStrokeType(CircleDottedStrokeType.DOTTED_LINE_CIRCLE);
        }
        return true;
    }

    private boolean updateMember(Map<String, Object> map) {
        HashMap<String, Overlay> map2;
        Circle circle;
        List<HoleOptions> listCreateHoleOptionList;
        Stroke stroke;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || (map2 = this.mOverlayMap) == null || !map2.containsKey(str) || (circle = (Circle) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) map.get("member");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "hollowShapes":
                List<Object> list = (List) map.get("value");
                if (list == null || list.size() <= 0 || (listCreateHoleOptionList = createHoleOptionList(list)) == null || listCreateHoleOptionList.size() <= 0) {
                    return false;
                }
                circle.setHoleOptions(listCreateHoleOptionList);
                return true;
            case "clickable":
                Boolean bool = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool == null) {
                    return false;
                }
                circle.setClickable(bool.booleanValue());
                return false;
            case "center":
                LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("value"));
                if (latLngMapToLatlng == null) {
                    return false;
                }
                circle.setCenter(latLngMapToLatlng);
                return true;
            case "fillColor":
                String str3 = (String) map.get("value");
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                circle.setFillColor(FlutterDataConveter.strColorToInteger(str3));
                return true;
            case "radius":
                Double d = (Double) map.get("value");
                if (d == null) {
                    return false;
                }
                circle.setRadius(d.intValue());
                return true;
            case "width":
                Integer num = (Integer) map.get("value");
                if (num == null || (stroke = circle.getStroke()) == null) {
                    return false;
                }
                circle.setStroke(new Stroke(num.intValue(), stroke.color));
                return true;
            case "lineDashType":
                return updateLineDashType(map, circle);
            case "strokeColor":
                String str4 = (String) map.get("value");
                if (TextUtils.isEmpty(str4)) {
                    return false;
                }
                int iStrColorToInteger = FlutterDataConveter.strColorToInteger(str4);
                Stroke stroke2 = circle.getStroke();
                if (stroke2 == null) {
                    return false;
                }
                circle.setStroke(new Stroke(stroke2.strokeWidth, iStrColorToInteger));
                return true;
            case "dottedLine":
                Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool2 == null) {
                    return false;
                }
                circle.setDottedStroke(bool2.booleanValue());
                return false;
            default:
                return false;
        }
    }

    public boolean addCircle(Map<String, Object> map) {
        List<HoleOptions> listCreateHoleOptionList;
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            return false;
        }
        BaiduMap baiduMap = this.mMapController.getBaiduMap();
        if (baiduMap == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("center") || !map.containsKey("radius")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        CircleOptions circleOptions = new CircleOptions();
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || this.mOverlayMap.containsKey(str)) {
            return false;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("center"));
        if (latLngMapToLatlng != null) {
            circleOptions.center(latLngMapToLatlng);
        }
        circleOptions.radius((int) ((Double) map.get("radius")).doubleValue());
        if (map.containsKey(MediaFormat.KEY_WIDTH) && map.containsKey("strokeColor")) {
            int iIntValue = ((Integer) map.get(MediaFormat.KEY_WIDTH)).intValue();
            String str2 = (String) map.get("strokeColor");
            if (!TextUtils.isEmpty(str2)) {
                circleOptions.stroke(new Stroke(iIntValue, FlutterDataConveter.strColorToInteger(str2)));
            }
        }
        if (map.containsKey("fillColor")) {
            circleOptions.fillColor(FlutterDataConveter.strColorToInteger((String) map.get("fillColor")));
        }
        if (map.containsKey("zIndex")) {
            circleOptions.zIndex(((Integer) map.get("zIndex")).intValue());
        }
        if (map.containsKey(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
            circleOptions.visible(((Boolean) map.get(MapBundleKey.MapObjKey.OBJ_SL_VISI)).booleanValue());
        }
        List<Object> list = (List) map.get("hollowShapes");
        if (list != null && list.size() > 0 && (listCreateHoleOptionList = createHoleOptionList(list)) != null && listCreateHoleOptionList.size() > 0) {
            circleOptions.addHoleOptions(listCreateHoleOptionList);
        }
        Boolean bool = (Boolean) map.get("dottedLine");
        if (bool != null) {
            circleOptions.dottedStroke(bool.booleanValue());
        }
        setLineDashType(map, circleOptions);
        circleOptions.setIsGradientCircle(this.isGradientCircle);
        if (this.isGradientCircle) {
            if (map.containsKey("colorWeight")) {
                circleOptions.setColorWeight(((Double) map.get("colorWeight")).floatValue());
            }
            if (map.containsKey("radiusWeight")) {
                circleOptions.setRadiusWeight(((Double) map.get("radiusWeight")).floatValue());
            }
            if (map.containsKey("centerColor")) {
                String str3 = (String) map.get("centerColor");
                if (!TextUtils.isEmpty(str3)) {
                    circleOptions.setCenterColor(FlutterDataConveter.strColorToInteger(str3));
                }
            }
            if (map.containsKey("sideColor")) {
                String str4 = (String) map.get("sideColor");
                if (!TextUtils.isEmpty(str4)) {
                    circleOptions.setSideColor(FlutterDataConveter.strColorToInteger(str4));
                }
            }
        }
        Boolean bool2 = (Boolean) map.get("clickable");
        if (bool2 != null) {
            circleOptions.setClickable(bool2.booleanValue());
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(circleOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return true;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        super.clean();
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean zAddCircle;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCall enter");
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
                return;
            }
            return;
        }
        String str = methodCall.method;
        str.hashCode();
        zAddCircle = false;
        switch (str) {
            case "flutter_bmfmap/overlay/addGradientCircle":
                this.isGradientCircle = true;
                zAddCircle = addCircle(map);
                break;
            case "flutter_bmfmap/overlay/addCircle":
                zAddCircle = addCircle(map);
                break;
            case "flutter_bmfmap/overlay/updateCircleMember":
                zAddCircle = updateMember(map);
                break;
        }
        result.success(Boolean.valueOf(zAddCircle));
    }
}
