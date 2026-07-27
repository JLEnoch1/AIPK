package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.GroundOverlay;
import com.baidu.mapapi.map.GroundOverlayOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class GroundHandler extends OverlayHandler {
    private static final String TAG = "GroundHandler";
    private HashMap<String, BitmapDescriptor> mBitmapMap;
    private final HashMap<String, BitmapDescriptor> mMarkerBitmapMap;

    public GroundHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mBitmapMap = new HashMap<>();
        this.mMarkerBitmapMap = new HashMap<>();
    }

    private void setGroundOptions(String str, Map<String, Object> map, GroundOverlayOptions groundOverlayOptions) {
        LatLng latLngMapToLatlng;
        if (map == null) {
            return;
        }
        Double d = (Double) new TypeConverter().getValue(map, "anchorX");
        Double d2 = (Double) new TypeConverter().getValue(map, "anchorY");
        if (d != null && d2 != null) {
            groundOverlayOptions.anchor(d.floatValue(), d2.floatValue());
        }
        Map map2 = (Map) new TypeConverter().getValue(map, "position");
        if (map2 != null && (latLngMapToLatlng = FlutterDataConveter.mapToLatlng(map2)) != null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "position");
            }
            groundOverlayOptions.position(latLngMapToLatlng);
        }
        Double d3 = (Double) new TypeConverter().getValue(map, MediaFormat.KEY_WIDTH);
        Double d4 = (Double) new TypeConverter().getValue(map, MediaFormat.KEY_HEIGHT);
        if (d3 != null && d4 != null) {
            groundOverlayOptions.dimensions(d3.intValue(), d4.intValue());
        }
        LatLngBounds latLngBoundsMapToLatlngBounds = FlutterDataConveter.mapToLatlngBounds((Map) new TypeConverter().getValue(map, "bounds"));
        if (latLngBoundsMapToLatlngBounds != null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "bounds");
            }
            groundOverlayOptions.positionFromBounds(latLngBoundsMapToLatlngBounds);
        }
        Double d5 = (Double) new TypeConverter().getValue(map, "transparency");
        if (d5 != null) {
            groundOverlayOptions.transparency(d5.floatValue());
        }
        Integer num = (Integer) new TypeConverter().getValue(map, "zIndex");
        if (num != null) {
            groundOverlayOptions.zIndex(num.intValue());
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool != null) {
            groundOverlayOptions.visible(bool.booleanValue());
        }
        Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "clickable");
        if (bool2 != null) {
            groundOverlayOptions.setClickable(bool2.booleanValue());
        }
    }

    private boolean updateMember(Map<String, Object> map) {
        HashMap<String, Overlay> map2;
        GroundOverlay groundOverlay;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || (map2 = this.mOverlayMap) == null || !map2.containsKey(str) || (groundOverlay = (GroundOverlay) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "transparency":
                Double d = (Double) map.get("value");
                if (d == null) {
                    return false;
                }
                groundOverlay.setTransparency(d.floatValue());
                return true;
            case "clickable":
                Boolean bool = (Boolean) map.get("value");
                if (bool == null) {
                    return false;
                }
                groundOverlay.setClickable(bool.booleanValue());
                return true;
            case "bounds":
                LatLngBounds latLngBoundsMapToLatlngBounds = FlutterDataConveter.mapToLatlngBounds((Map) map.get("value"));
                if (latLngBoundsMapToLatlngBounds == null) {
                    return false;
                }
                groundOverlay.setPositionFromBounds(latLngBoundsMapToLatlngBounds);
                return true;
            case "anchorX":
                Double d2 = (Double) map.get("anchorX");
                if (d2 == null) {
                    return false;
                }
                groundOverlay.setAnchor(d2.floatValue(), groundOverlay.getAnchorY());
                return true;
            case "anchorY":
                Double d3 = (Double) map.get("anchorY");
                if (d3 == null) {
                    return false;
                }
                groundOverlay.setAnchor(groundOverlay.getAnchorX(), d3.floatValue());
                return true;
            case "image":
                String str3 = (String) map.get("value");
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                BitmapDescriptor bitmapDescriptor = this.mMarkerBitmapMap.get(str);
                if (bitmapDescriptor != null) {
                    bitmapDescriptor.recycle();
                    this.mMarkerBitmapMap.remove(str);
                }
                BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str3);
                if (bitmapDescriptorFromAsset == null) {
                    return false;
                }
                groundOverlay.setImage(bitmapDescriptorFromAsset);
                this.mMarkerBitmapMap.put(str, bitmapDescriptorFromAsset);
                return true;
            case "dimensions":
                Double d4 = (Double) map.get(MediaFormat.KEY_WIDTH);
                Double d5 = (Double) map.get(MediaFormat.KEY_HEIGHT);
                if (d4 == null || d5 == null) {
                    return false;
                }
                groundOverlay.setDimensions(d4.intValue(), d5.intValue());
                return true;
            case "position":
                LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("value"));
                if (latLngMapToLatlng == null) {
                    return false;
                }
                groundOverlay.setPosition(latLngMapToLatlng);
                return false;
            default:
                return false;
        }
    }

    public boolean addGround(Map<String, Object> map) {
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            return false;
        }
        if (this.mMapController.getBaiduMap() == null) {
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
        GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();
        String str2 = (String) new TypeConverter().getValue(map, "image");
        if (!TextUtils.isEmpty(str2)) {
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str2);
            if (bitmapDescriptorFromAsset != null) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "image");
                }
                groundOverlayOptions.image(bitmapDescriptorFromAsset);
                this.mBitmapMap.put(str, bitmapDescriptorFromAsset);
            }
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        setGroundOptions(str, map, groundOverlayOptions);
        Overlay overlayAddOverlay = this.mBaiduMap.addOverlay(groundOverlayOptions);
        if (overlayAddOverlay == null) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putString("image", str2);
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return false;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        super.clean();
        for (BitmapDescriptor bitmapDescriptor : this.mBitmapMap.values()) {
            if (bitmapDescriptor != null) {
                bitmapDescriptor.recycle();
            }
        }
        this.mBitmapMap.clear();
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
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.GroundProtocol.sMapUpdateGroundMemberMethod) ? !str.equals(Constants.MethodProtocol.GroundProtocol.sMapAddGroundMethod) ? false : addGround(map) : updateMember(map)));
        }
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean(String str) {
        super.clean(str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BitmapDescriptor bitmapDescriptor = this.mBitmapMap.get(str);
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
        }
        this.mBitmapMap.remove(str);
    }
}
