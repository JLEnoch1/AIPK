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
import com.baidu.mapapi.map.Dot;
import com.baidu.mapapi.map.DotOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DotHandler extends OverlayHandler {
    public static final String TAG = "DotHandler";

    public DotHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    private boolean updateMember(Map<String, Object> map) {
        HashMap<String, Overlay> map2;
        Dot dot;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || (map2 = this.mOverlayMap) == null || !map2.containsKey(str) || (dot = (Dot) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "center":
                LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("value"));
                if (latLngMapToLatlng == null) {
                    return false;
                }
                dot.setCenter(latLngMapToLatlng);
                return true;
            case "radius":
                Double d = (Double) map.get("value");
                if (d == null) {
                    return false;
                }
                dot.setRadius(d.intValue());
                return true;
            case "color":
                String str3 = (String) map.get("value");
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                dot.setColor(FlutterDataConveter.strColorToInteger(str3));
                return true;
            case "visible":
                Boolean bool = (Boolean) map.get("value");
                if (bool == null) {
                    return false;
                }
                dot.setVisible(bool.booleanValue());
                return true;
            default:
                return false;
        }
    }

    public boolean addDot(Map<String, Object> map) {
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
        if (!map.containsKey("id")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain" + map.toString());
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || this.mOverlayMap.containsKey(str)) {
            return false;
        }
        DotOptions dotOptions = new DotOptions();
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) new TypeConverter().getValue(map, "center"));
        if (latLngMapToLatlng == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "center is null");
            }
            return false;
        }
        dotOptions.center(latLngMapToLatlng);
        Double d = (Double) new TypeConverter().getValue(map, "radius");
        if (d == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "radius is null");
            }
            return false;
        }
        dotOptions.radius(d.intValue());
        String str2 = (String) new TypeConverter().getValue(map, RemoteMessageConst.Notification.COLOR);
        if (TextUtils.isEmpty(str2)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "colorStr is null");
            }
            return false;
        }
        dotOptions.color(FlutterDataConveter.strColorToInteger(str2));
        Integer num = (Integer) new TypeConverter().getValue(map, "zIndex");
        if (num != null) {
            dotOptions.zIndex(num.intValue());
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool != null) {
            dotOptions.visible(bool.booleanValue());
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(dotOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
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
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.DotProtocol.sMapAddDotMethod) ? !str.equals(Constants.MethodProtocol.DotProtocol.sMapUpdateDotMemberMethod) ? false : updateMember(map) : addDot(map)));
        }
    }
}
