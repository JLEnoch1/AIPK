package com.baidu.bmfmap.map.overlayhandler;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Overlay;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OverlayHandler {
    private static final String TAG = "OverlayHandler";
    protected BaiduMap mBaiduMap;
    protected BMFMapController mMapController;
    protected final HashMap<String, Overlay> mOverlayMap = new HashMap<>();

    public OverlayHandler(BMFMapController bMFMapController) {
        this.mMapController = bMFMapController;
        if (bMFMapController != null) {
            this.mBaiduMap = bMFMapController.getBaiduMap();
        }
    }

    private boolean removeOneOverLayById(MethodCall methodCall, MethodChannel.Result result) {
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            result.success(Boolean.FALSE);
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return false;
        }
        Overlay overlay = this.mOverlayMap.get(str);
        if (overlay == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "not found overlay with id:" + str);
            }
            result.success(Boolean.FALSE);
            return false;
        }
        overlay.remove();
        HashMap<String, Overlay> map2 = this.mOverlayMap;
        if (map2 != null) {
            map2.remove(str);
        }
        if (!Env.DEBUG.booleanValue()) {
            return true;
        }
        Log.d(TAG, "remove Overlay success");
        return true;
    }

    public void addOneOverlay(Map<String, Overlay> map) {
        HashMap<String, Overlay> map2 = this.mOverlayMap;
        if (map2 != null) {
            map2.putAll(map);
        }
    }

    public void clean() {
        HashMap<String, Overlay> map = this.mOverlayMap;
        if (map == null || map.size() <= 0) {
            return;
        }
        this.mOverlayMap.clear();
    }

    public void clean(String str) {
    }

    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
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
        if (str.equals(Constants.MethodProtocol.OverlayProtocol.sMapRemoveOverlayMethod)) {
            removeOneOverLayById(methodCall, result);
        }
    }
}
