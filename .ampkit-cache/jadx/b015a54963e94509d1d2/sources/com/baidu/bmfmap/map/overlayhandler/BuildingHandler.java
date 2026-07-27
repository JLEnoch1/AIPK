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
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Building;
import com.baidu.mapapi.map.BuildingOptions;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.PrismOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BuildingHandler extends OverlayHandler {
    private static final String TAG = "PrismHandler";

    public BuildingHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    private boolean addPrismOverlay(Map<String, Object> map) {
        Overlay overlayAddOverlay;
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
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        if (this.mOverlayMap.containsKey(str)) {
            return false;
        }
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        if (!map.containsKey("buildInfo") || map.get("buildInfo") == null) {
            PrismOptions prismOptions = new PrismOptions();
            setPrismOptions(map, prismOptions);
            overlayAddOverlay = baiduMap.addOverlay(prismOptions);
        } else {
            BuildingOptions buildingOptions = new BuildingOptions();
            setOptions(map, buildingOptions);
            overlayAddOverlay = baiduMap.addOverlay(buildingOptions);
        }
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

    private BuildingInfo createBuildInfo(Map<String, Object> map) {
        Integer num;
        if (map == null || map.size() <= 0) {
            return null;
        }
        BuildingInfo buildingInfo = new BuildingInfo();
        Double d = (Double) map.get(MediaFormat.KEY_HEIGHT);
        Integer num2 = (Integer) map.get("accuracy");
        String str = (String) map.get("paths");
        HashMap map2 = (HashMap) map.get("center");
        if (!TextUtils.isEmpty(str)) {
            buildingInfo.setGeom(str);
        }
        if (map2 != null && map2.size() == 2) {
            buildingInfo.setCenter(new LatLng(((Double) map2.get("latitude")).doubleValue(), ((Double) map2.get("longitude")).doubleValue()));
        }
        if (map.containsKey("structId")) {
            String str2 = (String) map.get("structId");
            if (!TextUtils.isEmpty(str2)) {
                buildingInfo.setStructID(str2);
            }
        }
        if (map.containsKey("label") && (num = (Integer) map.get("label")) != null) {
            buildingInfo.setLabel(num.intValue());
        }
        if (d != null) {
            buildingInfo.setHeight(d.floatValue());
        }
        if (num2 != null) {
            buildingInfo.setAccuracy(num2.intValue());
        }
        return buildingInfo;
    }

    private boolean setOptions(Map<String, Object> map, BuildingOptions buildingOptions) {
        if (map == null || buildingOptions == null) {
            return false;
        }
        Map<String, Object> map2 = (Map) map.get("buildInfo");
        if (map2 == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "buildInfoMap is null");
            }
            return false;
        }
        BuildingInfo buildingInfoCreateBuildInfo = createBuildInfo(map2);
        if (buildingInfoCreateBuildInfo != null) {
            buildingOptions.setBuildingInfo(buildingInfoCreateBuildInfo);
        }
        String str = (String) map.get("topFaceColor");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = (String) map.get("sideFaceColor");
        String str3 = (String) map.get("sideFacTexture");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return false;
        }
        buildingOptions.setTopFaceColor(FlutterDataConveter.getColor(str).intValue());
        if (!TextUtils.isEmpty(str2)) {
            buildingOptions.setSideFaceColor(FlutterDataConveter.getColor(str2).intValue());
        }
        if (!TextUtils.isEmpty(str3)) {
            buildingOptions.customSideImage(FlutterDataConveter.getIcon(str3));
        }
        if (((Integer) new TypeConverter().getValue(map, MediaFormat.KEY_HEIGHT)) != null) {
            buildingOptions.setHeight(r0.intValue());
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool != null) {
            buildingOptions.visible(bool.booleanValue());
        }
        Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "isGrowthAnimation");
        if (bool2 != null) {
            buildingOptions.setAnimation(bool2.booleanValue());
        }
        Integer num = (Integer) new TypeConverter().getValue(map, "showLevel");
        if (num != null) {
            buildingOptions.setShowLevel(num.intValue());
        }
        Double d = (Double) new TypeConverter().getValue(map, "floorHeight");
        if (d != null) {
            buildingOptions.setFloorHeight(d.floatValue());
        }
        String str4 = (String) map.get("floorColor");
        if (!TextUtils.isEmpty(str4)) {
            buildingOptions.setFloorColor(FlutterDataConveter.getColor(str4).intValue());
        }
        String str5 = (String) map.get("floorSideTextureImage");
        if (!TextUtils.isEmpty(str5)) {
            buildingOptions.setFloorSideTextureImage(FlutterDataConveter.getIcon(str5));
        }
        Boolean bool3 = (Boolean) new TypeConverter().getValue(map, "isRoundedCorner");
        if (bool3 != null) {
            buildingOptions.setRoundedCornerEnable(bool3.booleanValue());
        }
        Double d2 = (Double) new TypeConverter().getValue(map, "roundedCornerRadius");
        if (d2 == null) {
            return true;
        }
        buildingOptions.setRoundedCornerRadius(d2.floatValue());
        return true;
    }

    private boolean setPrismOptions(Map<String, Object> map, PrismOptions prismOptions) {
        if (map == null || prismOptions == null) {
            return false;
        }
        List<LatLng> listMapToLatlngs = FlutterDataConveter.mapToLatlngs((List) map.get("coordinates"));
        if (listMapToLatlngs == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "latLngList is null");
            }
            return false;
        }
        String str = (String) map.get("topFaceColor");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = (String) map.get("sideFaceColor");
        String str3 = (String) map.get("sideFacTexture");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return false;
        }
        prismOptions.setPoints(listMapToLatlngs);
        prismOptions.setTopFaceColor(FlutterDataConveter.getColor(str).intValue());
        if (!TextUtils.isEmpty(str2)) {
            prismOptions.setSideFaceColor(FlutterDataConveter.getColor(str2).intValue());
        }
        if (!TextUtils.isEmpty(str3)) {
            prismOptions.customSideImage(FlutterDataConveter.getIcon(str3));
        }
        if (((Integer) new TypeConverter().getValue(map, MediaFormat.KEY_HEIGHT)) != null) {
            prismOptions.setHeight(r0.intValue());
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool == null) {
            return true;
        }
        prismOptions.visible(bool.booleanValue());
        return true;
    }

    private boolean updateBuildInfo(Map<String, Object> map, Building building) {
        Integer num;
        HashMap map2;
        Double d;
        Double d2;
        Map map3 = (Map) new TypeConverter().getValue(map, "value");
        if (map3 == null) {
            return false;
        }
        BuildingInfo buildingInfo = building.getBuildingInfo();
        if (buildingInfo == null) {
            buildingInfo = new BuildingInfo();
        }
        if (map3.containsKey(MediaFormat.KEY_HEIGHT) && (d2 = (Double) map3.get(MediaFormat.KEY_HEIGHT)) != null) {
            buildingInfo.setHeight(d2.floatValue());
        }
        if (map3.containsKey("accuracy") && (d = (Double) map3.get("accuracy")) != null) {
            buildingInfo.setAccuracy(d.intValue());
        }
        if (map3.containsKey("paths")) {
            String str = (String) map3.get("paths");
            if (!TextUtils.isEmpty(str)) {
                buildingInfo.setGeom(str);
            }
        }
        if (map3.containsKey("center") && (map2 = (HashMap) map3.get("center")) != null && map2.size() == 2) {
            buildingInfo.setCenter(new LatLng(((Double) map2.get("latitude")).doubleValue(), ((Double) map2.get("longitude")).doubleValue()));
        }
        if (map3.containsKey("structId")) {
            String str2 = (String) map3.get("structId");
            if (!TextUtils.isEmpty(str2)) {
                buildingInfo.setStructID(str2);
            }
        }
        if (map3.containsKey("label") && (num = (Integer) map3.get("label")) != null) {
            buildingInfo.setLabel(num.intValue());
        }
        building.setBuildingInfo(buildingInfo);
        return true;
    }

    private boolean updateCoordinates(Map<String, Object> map, Building building) {
        List<LatLng> listMapToLatlngs;
        List list = (List) new TypeConverter().getValue(map, "value");
        if (list == null || (listMapToLatlngs = FlutterDataConveter.mapToLatlngs(list)) == null) {
            return false;
        }
        building.setPoints(listMapToLatlngs);
        return true;
    }

    private boolean updateFloorHeight(Map<String, Object> map, Building building) {
        Double d = (Double) new TypeConverter().getValue(map, "value");
        if (d == null) {
            return false;
        }
        building.setFloorHeight(d.floatValue());
        return false;
    }

    private boolean updatePrismOverlay(Map<String, Object> map) {
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.mOverlayIdMap == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        Building building = (Building) this.mMapController.mOverlayIdMap.get(str);
        if (building == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "building is null");
            }
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "member is null");
            }
            return false;
        }
        str2.hashCode();
        switch (str2) {
        }
        return false;
    }

    private boolean updateSideFacTexturer(Map<String, Object> map, Building building) {
        BitmapDescriptor icon;
        String str = (String) new TypeConverter().getValue(map, "value");
        if (TextUtils.isEmpty(str) || (icon = FlutterDataConveter.getIcon(str)) == null) {
            return false;
        }
        building.setCustomSideImage(icon);
        return true;
    }

    private boolean updateSideFaceColor(Map<String, Object> map, Building building) {
        Integer color;
        String str = (String) new TypeConverter().getValue(map, "value");
        if (TextUtils.isEmpty(str) || (color = FlutterDataConveter.getColor(str)) == null) {
            return false;
        }
        building.setSideFaceColor(color.intValue());
        return true;
    }

    private boolean updateTopFaceColor(Map<String, Object> map, Building building) {
        Integer color;
        String str = (String) new TypeConverter().getValue(map, "value");
        if (TextUtils.isEmpty(str) || (color = FlutterDataConveter.getColor(str)) == null) {
            return false;
        }
        building.setTopFaceColor(color.intValue());
        return true;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        super.handlerMethodCall(methodCall, result);
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCall enter");
        }
        if (result == null) {
            return;
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.success(Boolean.FALSE);
        } else {
            String str = methodCall.method;
            str.hashCode();
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.PrismProtocol.MAP_UPDATE_PRISM_OVERLAY_MEMBER_METHOD) ? !str.equals(Constants.MethodProtocol.PrismProtocol.MAP_ADD_PRISM_OVERLAY_METHOD) ? false : addPrismOverlay(map) : updatePrismOverlay(map)));
        }
    }
}
