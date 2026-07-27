package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.Arc;
import com.baidu.mapapi.map.ArcOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ArcLineHandler extends OverlayHandler {
    private static final String TAG = "ArcLineHandler";

    public ArcLineHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    private boolean updateCoordinates(Map<String, Object> map, Arc arc) {
        List<LatLng> listMapToLatlngs;
        List list = (List) new TypeConverter().getValue(map, "value");
        if (list == null || (listMapToLatlngs = FlutterDataConveter.mapToLatlngs(list)) == null || listMapToLatlngs.size() < 3) {
            return false;
        }
        arc.setPoints(listMapToLatlngs.get(0), listMapToLatlngs.get(1), listMapToLatlngs.get(2));
        return true;
    }

    private boolean updateMember(Map<String, Object> map) {
        HashMap<String, Overlay> map2;
        Arc arc;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || (map2 = this.mOverlayMap) == null || !map2.containsKey(str) || (arc = (Arc) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "clickable":
                Boolean bool = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool != null) {
                    return false;
                }
                arc.setClickable(bool.booleanValue());
                return true;
            case "color":
                String str3 = (String) new TypeConverter().getValue(map, "value");
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                arc.setColor(FlutterDataConveter.strColorToInteger(str3));
                return true;
            case "width":
                Integer num = (Integer) new TypeConverter().getValue(map, "value");
                if (num == null) {
                    return false;
                }
                arc.setWidth(num.intValue());
                return true;
            case "coordinates":
                return updateCoordinates(map, arc);
            default:
                return false;
        }
    }

    public boolean addArcLine(Map<String, Object> map) {
        if (map == null || this.mBaiduMap == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("coordinates")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        ArcOptions arcOptions = new ArcOptions();
        String str = (String) map.get("id");
        if (TextUtils.isEmpty(str) || this.mOverlayMap.containsKey(str)) {
            return false;
        }
        List list = (List) map.get("coordinates");
        if (list == null || list.size() < 3) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "latlngs.size() < 3");
            }
            return false;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) list.get(0));
        LatLng latLngMapToLatlng2 = FlutterDataConveter.mapToLatlng((Map) list.get(1));
        LatLng latLngMapToLatlng3 = FlutterDataConveter.mapToLatlng((Map) list.get(2));
        if (latLngMapToLatlng == null || latLngMapToLatlng2 == null || latLngMapToLatlng3 == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == latLngStart\n        || null == latLngMiddle\n        || null == latLngEnd");
            }
            return false;
        }
        arcOptions.points(latLngMapToLatlng, latLngMapToLatlng2, latLngMapToLatlng3);
        if (map.containsKey(MediaFormat.KEY_WIDTH)) {
            arcOptions.width(((Integer) map.get(MediaFormat.KEY_WIDTH)).intValue());
        }
        if (map.containsKey(RemoteMessageConst.Notification.COLOR)) {
            arcOptions.color(FlutterDataConveter.strColorToInteger((String) map.get(RemoteMessageConst.Notification.COLOR)));
        }
        if (map.containsKey("zIndex")) {
            arcOptions.zIndex(((Integer) map.get("zIndex")).intValue());
        }
        if (map.containsKey(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
            arcOptions.visible(((Boolean) map.get(MapBundleKey.MapObjKey.OBJ_SL_VISI)).booleanValue());
        }
        if (map.containsKey("clickable")) {
            arcOptions.setClickable(((Boolean) map.get("clickable")).booleanValue());
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = this.mBaiduMap.addOverlay(arcOptions);
        if (overlayAddOverlay != null) {
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            if (map2 != null && map2.size() > 0) {
                bundle.putSerializable("customMap", map2);
            }
            overlayAddOverlay.setExtraInfo(bundle);
            this.mOverlayMap.put(str, overlayAddOverlay);
            this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        }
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
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.ArclineProtocol.sMapUpdateArclineMemberMethod) ? !str.equals(Constants.MethodProtocol.ArclineProtocol.sMapAddArclinelineMethod) ? false : addArcLine(map) : updateMember(map)));
        }
    }
}
