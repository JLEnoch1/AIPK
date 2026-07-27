package com.baidu.bmfmap.map.overlayhandler;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.TitleOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MarkerHandler extends OverlayHandler {
    private static final String TAG = "MarkerHandler";
    private final HashMap<String, BitmapDescriptor> mMarkerBitmapMap;
    private final HashMap<String, Overlay> mMarkerMap;

    public MarkerHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mMarkerMap = new HashMap<>();
        this.mMarkerBitmapMap = new HashMap<>();
    }

    private boolean addMarker(MethodCall methodCall) {
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            return false;
        }
        return addMarkerImp(map);
    }

    private boolean addMarkerImp(Map<String, Object> map) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "addMarkerImp enter");
        }
        if (map == null || this.mMapController == null) {
            return false;
        }
        if (this.mBaiduMap == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "addOneInfoWindowImp mBaidumap is null");
            }
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("position")) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || this.mMarkerMap.containsKey(str)) {
            return false;
        }
        MarkerOptions markerOptions = new MarkerOptions();
        setScreenLockPoint(map, markerOptions);
        String str2 = map.containsKey(RemoteMessageConst.Notification.ICON) ? (String) map.get(RemoteMessageConst.Notification.ICON) : null;
        byte[] bArr = map.containsKey("iconData") ? (byte[]) map.get("iconData") : null;
        if (TextUtils.isEmpty(str2) && (bArr == null || bArr.length <= 0)) {
            return false;
        }
        byte[] bArr2 = bArr;
        if (!setMarkerOptions(map, markerOptions, str, str2, bArr)) {
            return false;
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = this.mBaiduMap.addOverlay(markerOptions);
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString(RemoteMessageConst.Notification.ICON, str2);
        }
        if (bArr2 != null && bArr2.length > 0) {
            bundle.putByteArray("iconData", bArr2);
        }
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mMarkerMap.put(str, overlayAddOverlay);
        return true;
    }

    private boolean addMarkers(MethodCall methodCall) {
        List list;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "addMarkers enter");
        }
        if (methodCall == null || (list = (List) methodCall.arguments()) == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            addMarkerImp((Map) it.next());
        }
        return true;
    }

    private boolean cleanAllMarker(MethodCall methodCall) {
        clean();
        return true;
    }

    private boolean removeMarker(MethodCall methodCall) {
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            return false;
        }
        removeMarkerImp(map);
        return true;
    }

    private boolean removeMarkerImp(Map<String, Object> map) {
        boolean z;
        if (this.mMarkerMap == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        Overlay overlay = this.mMarkerMap.get(str);
        BitmapDescriptor bitmapDescriptor = this.mMarkerBitmapMap.get(str);
        if (overlay != null) {
            overlay.remove();
            this.mMarkerMap.remove(str);
            z = true;
        } else {
            z = false;
        }
        if (bitmapDescriptor == null) {
            return false;
        }
        bitmapDescriptor.recycle();
        this.mMarkerBitmapMap.remove(str);
        return z;
    }

    private boolean removeMarkers(MethodCall methodCall) {
        List<Map<String, Object>> list = (List) methodCall.arguments();
        if (list == null) {
            return false;
        }
        for (Map<String, Object> map : list) {
            if (map != null) {
                removeMarkerImp(map);
            }
        }
        return true;
    }

    private boolean setMarkerOptions(Map<String, Object> map, MarkerOptions markerOptions, String str, String str2, byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapDescriptor bitmapDescriptorFromBitmap;
        Integer color;
        Integer color2;
        Double d;
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("position"));
        if (latLngMapToLatlng == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "latLng is null");
            }
            return false;
        }
        markerOptions.position(latLngMapToLatlng);
        if (!TextUtils.isEmpty(str2)) {
            bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str2);
        } else {
            if (bArr == null || bArr.length <= 0 || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length)) == null) {
                return false;
            }
            bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapDecodeByteArray);
        }
        if (bitmapDescriptorFromBitmap == null) {
            return false;
        }
        markerOptions.icon(bitmapDescriptorFromBitmap);
        this.mMarkerBitmapMap.put(str, bitmapDescriptorFromBitmap);
        Map<String, Object> map2 = (Map) new TypeConverter().getValue(map, "centerOffset");
        if (map2 != null && (d = (Double) new TypeConverter().getValue(map2, "y")) != null) {
            markerOptions.yOffset(d.intValue());
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, "enabled");
        if (map.containsKey("enabled")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "enbale" + bool);
            }
            markerOptions.clickable(bool.booleanValue());
        }
        Double d2 = (Double) new TypeConverter().getValue(map, "anchorX");
        Double d3 = (Double) new TypeConverter().getValue(map, "anchorY");
        if (d2 != null && d3 != null) {
            markerOptions.anchor(d2.floatValue(), d3.floatValue());
        }
        Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "draggable");
        if (bool2 != null) {
            markerOptions.draggable(bool2.booleanValue());
        }
        Integer num = (Integer) new TypeConverter().getValue(map, "zIndex");
        if (num != null) {
            markerOptions.zIndex(num.intValue());
        }
        Boolean bool3 = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool3 != null) {
            markerOptions.visible(bool3.booleanValue());
        }
        Double d4 = (Double) new TypeConverter().getValue(map, "scaleX");
        if (d4 != null) {
            markerOptions.scaleX(d4.floatValue());
        }
        Double d5 = (Double) new TypeConverter().getValue(map, "scaleY");
        if (d5 != null) {
            markerOptions.scaleY(d5.floatValue());
        }
        Double d6 = (Double) new TypeConverter().getValue(map, "alpha");
        if (d6 != null) {
            markerOptions.alpha(d6.floatValue());
        }
        Boolean bool4 = (Boolean) new TypeConverter().getValue(map, "isPerspective");
        if (bool4 != null) {
            markerOptions.perspective(bool4.booleanValue());
        }
        Boolean bool5 = (Boolean) new TypeConverter().getValue(map, "isOpenCollisionDetection");
        if (bool5 != null) {
            markerOptions.isJoinCollision(bool5.booleanValue());
        }
        Boolean bool6 = (Boolean) new TypeConverter().getValue(map, "isForceDisplay");
        if (bool6 != null) {
            markerOptions.isForceDisPlay(bool6.booleanValue());
        }
        Integer num2 = (Integer) new TypeConverter().getValue(map, "collisionDetectionPriority");
        if (num2 != null) {
            markerOptions.priority(num2.intValue());
        }
        Boolean bool7 = (Boolean) new TypeConverter().getValue(map, "isOpenCollisionDetectionWithMapPOI");
        if (bool7 != null) {
            markerOptions.poiCollided(bool7.booleanValue());
        }
        Boolean bool8 = (Boolean) new TypeConverter().getValue(map, "isOpenCollisionDetectionWithPaoPaoView");
        if (bool8 != null) {
            markerOptions.isJoinCollision(bool8.booleanValue());
        }
        Map map3 = (Map) new TypeConverter().getValue(map, "titleOptions");
        if (map3 != null) {
            TitleOptions titleOptions = new TitleOptions();
            String str3 = (String) map3.get("bgColor");
            if (!TextUtils.isEmpty(str3) && (color2 = FlutterDataConveter.getColor(str3)) != null) {
                titleOptions.titleBgColor(color2.intValue());
            }
            String str4 = (String) map3.get("fontColor");
            if (!TextUtils.isEmpty(str4) && (color = FlutterDataConveter.getColor(str4)) != null) {
                titleOptions.titleFontColor(color.intValue());
            }
            Integer num3 = (Integer) map3.get("fontSize");
            if (num3 != null) {
                titleOptions.titleFontSize(num3.intValue());
            }
            String str5 = (String) map3.get("text");
            if (!TextUtils.isEmpty(str5)) {
                titleOptions.text(str5);
            }
            Integer num4 = (Integer) map3.get("titleYOffset");
            Integer num5 = (Integer) map3.get("titleXOffset");
            if (num4 != null && num5 != null) {
                titleOptions.titleOffset(num5.intValue(), num4.intValue());
            }
            Double d7 = (Double) map3.get("titleRotate");
            if (d7 != null) {
                titleOptions.titleRotate(d7.floatValue());
            }
            Double d8 = (Double) map3.get("titleAnchorX");
            Double d9 = (Double) map3.get("titleAnchorY");
            if (d8 != null && d9 != null) {
                titleOptions.titleAnchor(d8.floatValue(), d9.floatValue());
            }
            markerOptions.titleOptions(titleOptions);
        }
        Double d10 = (Double) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        if (d10 == null) {
            return true;
        }
        markerOptions.rotate(d10.floatValue());
        return true;
    }

    private boolean setScreenLockPoint(Map<String, Object> map, MarkerOptions markerOptions) {
        Boolean bool;
        Map<String, Object> map2;
        if (map != null && markerOptions != null && (bool = (Boolean) new TypeConverter().getValue(map, "isLockedToScreen")) != null && bool.booleanValue() && (map2 = (Map) new TypeConverter().getValue(map, "screenPointToLock")) != null && map2.containsKey("x") && map2.containsKey("y")) {
            Double d = (Double) new TypeConverter().getValue(map2, "x");
            Double d2 = (Double) new TypeConverter().getValue(map2, "y");
            if (d != null && d2 != null) {
                markerOptions.fixedScreenPosition(new Point(d.intValue(), d2.intValue()));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private boolean updateMarkerMember(MethodCall methodCall, MethodChannel.Result result) {
        Map<String, Object> map;
        Marker marker;
        Object obj;
        Bitmap bitmapDecodeByteArray;
        Double d;
        Map map2;
        Point pointMapToPoint;
        if (this.mMarkerMap == null || (map = (Map) methodCall.arguments()) == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || !this.mMarkerBitmapMap.containsKey(str) || (marker = (Marker) this.mMarkerMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2) || (obj = map.get("value")) == null) {
            return false;
        }
        str2.hashCode();
        byte b2 = -1;
        switch (str2.hashCode()) {
            case -1609594047:
                if (str2.equals("enabled")) {
                    b2 = 0;
                }
                break;
            case -1413299531:
                if (str2.equals("anchor")) {
                    b2 = 1;
                }
                break;
            case -1202071886:
                if (str2.equals("isPerspective")) {
                    b2 = 2;
                }
                break;
            case -908189618:
                if (str2.equals("scaleX")) {
                    b2 = 3;
                }
                break;
            case -908189617:
                if (str2.equals("scaleY")) {
                    b2 = 4;
                }
                break;
            case -738411581:
                if (str2.equals("iconData")) {
                    b2 = 5;
                }
                break;
            case -731417480:
                if (str2.equals("zIndex")) {
                    b2 = 6;
                }
                break;
            case -304480883:
                if (str2.equals("draggable")) {
                    b2 = 7;
                }
                break;
            case -176699064:
                if (str2.equals("centerOffset")) {
                    b2 = 8;
                }
                break;
            case -40300674:
                if (str2.equals(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                    b2 = 9;
                }
                break;
            case 3226745:
                if (str2.equals(RemoteMessageConst.Notification.ICON)) {
                    b2 = 10;
                }
                break;
            case 92909918:
                if (str2.equals("alpha")) {
                    b2 = 11;
                }
                break;
            case 110371416:
                if (str2.equals("title")) {
                    b2 = 12;
                }
                break;
            case 466743410:
                if (str2.equals(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                    b2 = ei.k;
                }
                break;
            case 747804969:
                if (str2.equals("position")) {
                    b2 = ei.l;
                }
                break;
            case 1963730875:
                if (str2.equals("isLockedToScreen")) {
                    b2 = ei.m;
                }
                break;
        }
        switch (b2) {
            case 0:
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    return false;
                }
                marker.setClickable(bool.booleanValue());
                return true;
            case 1:
                Double d2 = (Double) obj;
                Double d3 = (Double) map.get("value1");
                if (d2 == null || d3 == null) {
                    return false;
                }
                marker.setAnchor(d2.floatValue(), d3.floatValue());
                return true;
            case 2:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null) {
                    return false;
                }
                marker.setPerspective(bool2.booleanValue());
                return true;
            case 3:
                Double d4 = (Double) obj;
                if (d4 == null) {
                    return false;
                }
                marker.setScaleX(d4.floatValue());
                return true;
            case 4:
                Double d5 = (Double) obj;
                if (d5 == null) {
                    return false;
                }
                marker.setScaleY(d5.floatValue());
                return true;
            case 5:
                byte[] bArr = (byte[]) obj;
                if (bArr == null || bArr.length <= 0 || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length)) == null) {
                    return false;
                }
                BitmapDescriptor bitmapDescriptor = this.mMarkerBitmapMap.get(str);
                if (bitmapDescriptor != null) {
                    bitmapDescriptor.recycle();
                    this.mMarkerBitmapMap.remove(str);
                }
                BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapDecodeByteArray);
                if (bitmapDescriptorFromBitmap == null) {
                    return false;
                }
                marker.setIcon(bitmapDescriptorFromBitmap);
                this.mMarkerBitmapMap.put(str, bitmapDescriptorFromBitmap);
                return true;
            case 6:
                Integer num = (Integer) obj;
                if (num == null) {
                    return false;
                }
                marker.setZIndex(num.intValue());
                return true;
            case 7:
                Boolean bool3 = (Boolean) obj;
                if (bool3 == null) {
                    return false;
                }
                marker.setDraggable(bool3.booleanValue());
                return true;
            case 8:
                Map<String, Object> map3 = (Map) obj;
                if (map3 == null || (d = (Double) new TypeConverter().getValue(map3, "y")) == null) {
                    return false;
                }
                marker.setYOffset(d.intValue());
                return true;
            case 9:
                Double d6 = (Double) obj;
                if (d6 == null) {
                    return false;
                }
                marker.setRotate(d6.floatValue());
                return false;
            case 10:
                String str3 = (String) obj;
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                BitmapDescriptor bitmapDescriptor2 = this.mMarkerBitmapMap.get(str);
                if (bitmapDescriptor2 != null) {
                    bitmapDescriptor2.recycle();
                    this.mMarkerBitmapMap.remove(str);
                }
                BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str3);
                if (bitmapDescriptorFromAsset == null) {
                    return false;
                }
                marker.setIcon(bitmapDescriptorFromAsset);
                this.mMarkerBitmapMap.put(str, bitmapDescriptorFromAsset);
                return true;
            case 11:
                Double d7 = (Double) obj;
                if (d7 == null) {
                    return false;
                }
                marker.setAlpha(d7.floatValue());
                return true;
            case 12:
                String str4 = (String) obj;
                if (TextUtils.isEmpty(str4)) {
                    return false;
                }
                marker.setTitle(str4);
                return true;
            case 13:
                Boolean bool4 = (Boolean) obj;
                if (bool4 == null) {
                    return false;
                }
                marker.setVisible(bool4.booleanValue());
                return true;
            case 14:
                LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) obj);
                if (latLngMapToLatlng == null) {
                    return false;
                }
                marker.setPosition(latLngMapToLatlng);
                return true;
            case 15:
                Boolean bool5 = (Boolean) obj;
                if (bool5 == null || !bool5.booleanValue() || (map2 = (Map) new TypeConverter().getValue(map, "screenPointToLock")) == null || map2.size() <= 0 || (pointMapToPoint = FlutterDataConveter.mapToPoint(map2)) == null) {
                    return false;
                }
                marker.setFixedScreenPosition(pointMapToPoint);
                return true;
            default:
                return false;
        }
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        HashMap<String, Overlay> map = this.mMarkerMap;
        if (map != null && map.size() > 0) {
            for (Overlay overlay : this.mMarkerMap.values()) {
                if (overlay != null) {
                    overlay.remove();
                }
            }
            this.mMarkerMap.clear();
        }
        HashMap<String, BitmapDescriptor> map2 = this.mMarkerBitmapMap;
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        for (BitmapDescriptor bitmapDescriptor : this.mMarkerBitmapMap.values()) {
            if (bitmapDescriptor != null) {
                bitmapDescriptor.recycle();
            }
        }
        this.mMarkerBitmapMap.clear();
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean zUpdateMarkerMember;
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
        zUpdateMarkerMember = false;
        switch (str) {
            case "flutter_bmfmap/marker/updateMarkerMember":
                zUpdateMarkerMember = updateMarkerMember(methodCall, result);
                break;
            case "flutter_bmfmap/marker/cleanAllMarkers":
                zUpdateMarkerMember = cleanAllMarker(methodCall);
                break;
            case "flutter_bmfmap/marker/removeMarker":
                zUpdateMarkerMember = removeMarker(methodCall);
                break;
            case "flutter_bmfmap/marker/removeMarkers":
                zUpdateMarkerMember = removeMarkers(methodCall);
                break;
            case "flutter_bmfmap/marker/addMarker":
                zUpdateMarkerMember = addMarker(methodCall);
                break;
            case "flutter_bmfmap/marker/addMarkers":
                zUpdateMarkerMember = addMarkers(methodCall);
                break;
        }
        result.success(Boolean.valueOf(zUpdateMarkerMember));
    }
}
