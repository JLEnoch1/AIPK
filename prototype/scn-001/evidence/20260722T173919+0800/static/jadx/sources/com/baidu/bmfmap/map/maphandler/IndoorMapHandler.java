package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Env;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes.dex */
public class IndoorMapHandler extends BMapHandler {
    private static final String TAG = "IndoorMapHandler";

    /* JADX INFO: renamed from: com.baidu.bmfmap.map.maphandler.IndoorMapHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError;

        static {
            int[] iArr = new int[MapBaseIndoorMapInfo.SwitchFloorError.values().length];
            $SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError = iArr;
            try {
                iArr[MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError[MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError[MapBaseIndoorMapInfo.SwitchFloorError.FOCUSED_ID_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError[MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_OVERLFLOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError[MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_INFO_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static class BMFBaseIndoorMapInfo {
        private ArrayList<String> listStrFloors;
        private String strID = "";
        private String strFloor = "";

        BMFBaseIndoorMapInfo() {
        }
    }

    public IndoorMapHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    private void getFocusedBaseIndoorMapInfo(MethodCall methodCall, MethodChannel.Result result) {
        BaiduMap baiduMap = this.mBaiduMap;
        if (baiduMap == null) {
            return;
        }
        MapBaseIndoorMapInfo focusedBaseIndoorMapInfo = baiduMap.getFocusedBaseIndoorMapInfo();
        BMFBaseIndoorMapInfo bMFBaseIndoorMapInfo = new BMFBaseIndoorMapInfo();
        if (focusedBaseIndoorMapInfo != null) {
            bMFBaseIndoorMapInfo.strFloor = focusedBaseIndoorMapInfo.getCurFloor();
            bMFBaseIndoorMapInfo.strID = focusedBaseIndoorMapInfo.getID();
            bMFBaseIndoorMapInfo.listStrFloors = focusedBaseIndoorMapInfo.getFloors();
        }
        HashMap map = new HashMap();
        map.put("listStrFloors", bMFBaseIndoorMapInfo.listStrFloors);
        map.put("strFloor", bMFBaseIndoorMapInfo.strFloor);
        map.put("strID", bMFBaseIndoorMapInfo.strID);
        result.success(map);
    }

    private void setIndoorMap(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mBaiduMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW)) {
            result.success(Boolean.FALSE);
        }
        boolean zBooleanValue = ((Boolean) map.get(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW)).booleanValue();
        this.mBaiduMap.setIndoorEnable(zBooleanValue);
        BMFMapStatus.getsInstance().setBaseIndoorEnable(zBooleanValue);
        result.success(Boolean.TRUE);
    }

    private void setIndoorMapPoi(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (this.mBaiduMap == null) {
            return;
        }
        if (!map.containsKey("showIndoorPoi")) {
            result.success(Boolean.FALSE);
        }
        boolean zBooleanValue = ((Boolean) map.get("showIndoorPoi")).booleanValue();
        this.mBaiduMap.showMapIndoorPoi(zBooleanValue);
        BMFMapStatus.getsInstance().setIndoorMapPoiEnable(zBooleanValue);
        result.success(Boolean.TRUE);
    }

    private void switchIndoorMapFloor(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = new HashMap();
        Map map2 = (Map) methodCall.arguments();
        int i = 1;
        if (map2 == null || this.mBaiduMap == null) {
            map.put("result", 1);
            result.success(map);
            return;
        }
        if (!map2.containsKey("floorId") || !map2.containsKey("indoorId")) {
            map.put("result", 1);
            result.success(map);
            return;
        }
        String str = (String) map2.get("floorId");
        String str2 = (String) map2.get("indoorId");
        if (str.isEmpty() || str2.isEmpty()) {
            return;
        }
        int i2 = AnonymousClass1.$SwitchMap$com$baidu$mapapi$map$MapBaseIndoorMapInfo$SwitchFloorError[this.mBaiduMap.switchBaseIndoorMapFloor(str, str2).ordinal()];
        if (i2 == 1) {
            i = 0;
        } else if (i2 != 2) {
            if (i2 == 3) {
                i = 2;
            } else if (i2 == 4) {
                i = 3;
            } else if (i2 == 5) {
                i = 4;
            }
        }
        map.put("result", Integer.valueOf(i));
        result.success(map);
    }

    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCallResult enter");
        }
        if (methodCall == null) {
            result.success(Boolean.FALSE);
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/map/getFocusedBaseIndoorMapInfo":
                getFocusedBaseIndoorMapInfo(methodCall, result);
                break;
            case "flutter_bmfmap/map/showBaseIndoorMap":
                setIndoorMap(methodCall, result);
                break;
            case "flutter_bmfmap/map/showBaseIndoorMapPoi":
                setIndoorMapPoi(methodCall, result);
                break;
            case "flutter_bmfmap/map/switchBaseIndoorMapFloor":
                switchIndoorMapFloor(methodCall, result);
                break;
        }
    }
}
