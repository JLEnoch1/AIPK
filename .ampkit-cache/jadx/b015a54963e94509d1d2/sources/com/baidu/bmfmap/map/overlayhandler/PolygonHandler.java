package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.CircleHoleOptions;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.map.HoleOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.OverlayOptions;
import com.baidu.mapapi.map.Polygon;
import com.baidu.mapapi.map.PolygonHoleOptions;
import com.baidu.mapapi.map.PolygonOptions;
import com.baidu.mapapi.map.PolylineDottedLineType;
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
public class PolygonHandler extends OverlayHandler {
    private static final String TAG = "PolygonHandler";

    public PolygonHandler(BMFMapController bMFMapController) {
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
        Iterator<Object> it = list.iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            Map<String, Object> map = (Map) it.next();
            if (map != null) {
                Integer num = (Integer) map.get("hollowShapeType");
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                OverlayOptions overlayOptionsCreatePolygonHoleOption = iIntValue != 0 ? iIntValue != 1 ? null : createPolygonHoleOption(map) : createCircleHoleOption(map);
                if (overlayOptionsCreatePolygonHoleOption == null) {
                    return null;
                }
                arrayList.add(overlayOptionsCreatePolygonHoleOption);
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

    private boolean updateCoordinates(Map<String, Object> map, Polygon polygon) {
        List<LatLng> listMapToLatlngs;
        List list = (List) new TypeConverter().getValue(map, "value");
        if (list == null || (listMapToLatlngs = FlutterDataConveter.mapToLatlngs(list)) == null) {
            return false;
        }
        polygon.setPoints(listMapToLatlngs);
        return true;
    }

    private boolean updateMember(Map<String, Object> map) {
        HashMap<String, Overlay> map2;
        Polygon polygon;
        List<HoleOptions> listCreateHoleOptionList;
        Stroke stroke;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || (map2 = this.mOverlayMap) == null || !map2.containsKey(str) || (polygon = (Polygon) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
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
                polygon.setHoleOptions(listCreateHoleOptionList);
                return true;
            case "fillColor":
                String str3 = (String) new TypeConverter().getValue(map, "value");
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                polygon.setFillColor(FlutterDataConveter.strColorToInteger(str3));
                return true;
            case "width":
                Integer num = (Integer) map.get("value");
                if (num == null || (stroke = polygon.getStroke()) == null) {
                    return false;
                }
                polygon.setStroke(new Stroke(num.intValue(), stroke.color));
                return true;
            case "coordinates":
                return updateCoordinates(map, polygon);
            case "strokeColor":
                String str4 = (String) map.get("value");
                if (TextUtils.isEmpty(str4)) {
                    return false;
                }
                int iStrColorToInteger = FlutterDataConveter.strColorToInteger(str4);
                Stroke stroke2 = polygon.getStroke();
                if (stroke2 == null) {
                    return false;
                }
                polygon.setStroke(new Stroke(stroke2.strokeWidth, iStrColorToInteger));
                return true;
            default:
                return false;
        }
    }

    public boolean addPolygon(Map<String, Object> map) {
        Boolean bool;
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
        if (!map.containsKey("id") || !map.containsKey("coordinates")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) map.get("id");
        if (TextUtils.isEmpty(str) || this.mOverlayMap.containsKey(str)) {
            return false;
        }
        PolygonOptions polygonOptions = new PolygonOptions();
        String str2 = (String) map.get("encodedGeoPoints");
        if (TextUtils.isEmpty(str2)) {
            List list = (List) map.get("coordinates");
            if (list.size() < 1) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "coordinates.size() < 1");
                }
                return false;
            }
            List<LatLng> listMapToLatlngs = FlutterDataConveter.mapToLatlngs(list);
            if (listMapToLatlngs == null) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "coordinatesList is null");
                }
                return false;
            }
            polygonOptions.points(listMapToLatlngs);
        } else {
            polygonOptions.points(str2, EncodePointType.values()[((Integer) map.get("encodePointType")).intValue()]);
        }
        if (map.containsKey(MediaFormat.KEY_WIDTH) && map.containsKey("strokeColor")) {
            int iIntValue = ((Integer) map.get(MediaFormat.KEY_WIDTH)).intValue();
            String str3 = (String) map.get("strokeColor");
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "strokeColorStr:" + str3);
            }
            if (!TextUtils.isEmpty(str3)) {
                polygonOptions.stroke(new Stroke(iIntValue, FlutterDataConveter.strColorToInteger(str3)));
            }
        }
        if (map.containsKey("fillColor")) {
            String str4 = (String) map.get("fillColor");
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "fillColorStr:" + str4);
            }
            if (!TextUtils.isEmpty(str4)) {
                polygonOptions.fillColor(FlutterDataConveter.strColorToInteger(str4));
            }
        }
        if (map.containsKey("zIndex")) {
            polygonOptions.zIndex(((Integer) map.get("zIndex")).intValue());
        }
        if (map.containsKey(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
            polygonOptions.visible(((Boolean) map.get(MapBundleKey.MapObjKey.OBJ_SL_VISI)).booleanValue());
        }
        List<Object> list2 = (List) map.get("hollowShapes");
        if (list2 != null && list2.size() > 0 && (listCreateHoleOptionList = createHoleOptionList(list2)) != null && listCreateHoleOptionList.size() > 0) {
            polygonOptions.addHoleOptions(listCreateHoleOptionList);
        }
        if (map.containsKey("lineDashType")) {
            Integer num = (Integer) map.get("lineDashType");
            if (num.intValue() == 1) {
                polygonOptions.dottedStroke(true);
                polygonOptions.dottedStrokeType(PolylineDottedLineType.DOTTED_LINE_SQUARE);
            } else if (num.intValue() == 2) {
                polygonOptions.dottedStroke(true);
                polygonOptions.dottedStrokeType(PolylineDottedLineType.DOTTED_LINE_CIRCLE);
            }
        }
        if (map.containsKey("clickable") && (bool = (Boolean) map.get("clickable")) != null) {
            polygonOptions.setClickable(bool.booleanValue());
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(polygonOptions);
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
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCall enter");
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
        } else {
            String str = methodCall.method;
            str.hashCode();
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.PolygonProtocol.sMapUpdatePolygonMemberMethod) ? !str.equals(Constants.MethodProtocol.PolygonProtocol.sMapAddPolygonMethod) ? false : addPolygon(map) : updateMember(map)));
        }
    }
}
