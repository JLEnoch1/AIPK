package com.baidu.bmfmap.map.overlayhandler;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.model.LatLng;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class InfoWindowHandler extends OverlayHandler {
    private static final String TAG = "InfoWindowHandler";
    private HashMap<String, BitmapDescriptor> mBitmapMap;
    private HashMap<String, InfoWindow> mInfoWindows;

    public InfoWindowHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mBitmapMap = new HashMap<>();
        this.mInfoWindows = new HashMap<>();
    }

    private void addInfoWindow(MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "addInfoWindow enter");
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map != null) {
            addOneInfoWindowImp(map);
        } else if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "argument is null");
        }
    }

    private void addInfoWindows(MethodCall methodCall, MethodChannel.Result result) {
        AbstractMap.SimpleEntry<String, InfoWindow> simpleEntryMapToInfoWindowEntry;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "addInfoWindows enter");
        }
        List<Map<String, Object>> list = (List) methodCall.arguments;
        if (list == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "arguments is null");
                return;
            }
            return;
        }
        if (this.mBaiduMap == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "addInfoWindows mBaidumap is null");
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, Object> map : list) {
            if (map != null && (simpleEntryMapToInfoWindowEntry = mapToInfoWindowEntry(map)) != null) {
                arrayList.add(simpleEntryMapToInfoWindowEntry.getValue());
                this.mInfoWindows.put(simpleEntryMapToInfoWindowEntry.getKey(), simpleEntryMapToInfoWindowEntry.getValue());
            }
        }
        if (arrayList.size() > 0) {
            this.mBaiduMap.showInfoWindows(arrayList);
        }
    }

    private void addOneInfoWindowImp(Map<String, Object> map) {
        if (this.mBaiduMap == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "addOneInfoWindowImp mBaidumap is null");
            }
        } else {
            AbstractMap.SimpleEntry<String, InfoWindow> simpleEntryMapToInfoWindowEntry = mapToInfoWindowEntry(map);
            if (simpleEntryMapToInfoWindowEntry == null) {
                return;
            }
            this.mInfoWindows.put(simpleEntryMapToInfoWindowEntry.getKey(), simpleEntryMapToInfoWindowEntry.getValue());
            this.mBaiduMap.showInfoWindow(simpleEntryMapToInfoWindowEntry.getValue());
        }
    }

    private AbstractMap.SimpleEntry<String, InfoWindow> mapToInfoWindowEntry(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        if (!map.containsKey("id")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return null;
        }
        final String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "TextUtils.isEmpty(id)");
            }
            return null;
        }
        if (this.mInfoWindows.containsKey(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "infowindow already added");
            }
            return null;
        }
        String str2 = (String) new TypeConverter().getValue(map, "image");
        if (TextUtils.isEmpty(str2)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "TextUtils.isEmpty(image)");
            }
            return null;
        }
        LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) new TypeConverter().getValue(map, "coordinate"));
        if (latLngMapToLatlng == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == latLng");
            }
            return null;
        }
        Double d = (Double) new TypeConverter().getValue(map, "yOffset");
        if (d == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == yOffSet");
            }
            return null;
        }
        if (((Boolean) new TypeConverter().getValue(map, "isAddWithBitmapDescriptor")) == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == isAddWithBitmapDescriptor");
            }
            return null;
        }
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str2);
        if (bitmapDescriptorFromAsset != null) {
            this.mBitmapMap.put(str, bitmapDescriptorFromAsset);
            return new AbstractMap.SimpleEntry<>(str, new InfoWindow(bitmapDescriptorFromAsset, latLngMapToLatlng, d.intValue(), new InfoWindow.OnInfoWindowClickListener() { // from class: com.baidu.bmfmap.map.overlayhandler.InfoWindowHandler.1
                @Override // com.baidu.mapapi.map.InfoWindow.OnInfoWindowClickListener
                public void onInfoWindowClick() {
                    BMFMapController bMFMapController = InfoWindowHandler.this.mMapController;
                    if (bMFMapController == null || bMFMapController.getMethodChannel() == null) {
                        return;
                    }
                    HashMap map2 = new HashMap();
                    map2.put("id", str);
                    InfoWindowHandler.this.mMapController.getMethodChannel().invokeMethod(Constants.MethodProtocol.InfoWindowProtocol.sMapDidClickedInfoWindowMethod, map2);
                }
            }));
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "null == bitmap");
        }
        return null;
    }

    private void removeInfoWindow(MethodCall methodCall, MethodChannel.Result result) {
        BaiduMap baiduMap = this.mMapController.getBaiduMap();
        if (baiduMap == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "addInfoWindows mBaidumap is null");
                return;
            }
            return;
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
                return;
            }
            return;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "TextUtils.isEmpty(id)");
                return;
            }
            return;
        }
        InfoWindow infoWindow = this.mInfoWindows.get(str);
        if (infoWindow == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == infoWindow");
                return;
            }
            return;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "removeInfoWindow success");
        }
        baiduMap.hideInfoWindow(infoWindow);
        this.mInfoWindows.remove(str);
        BitmapDescriptor bitmapDescriptor = this.mBitmapMap.get(str);
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
        }
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        for (BitmapDescriptor bitmapDescriptor : this.mBitmapMap.values()) {
            if (bitmapDescriptor != null) {
                bitmapDescriptor.recycle();
            }
        }
        HashMap<String, InfoWindow> map = this.mInfoWindows;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCallResult enter");
        }
        if (this.mMapController.getBaiduMap() == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "mBaidumap is null");
            }
            return;
        }
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/map/removeInfoWindow":
                removeInfoWindow(methodCall, result);
                break;
            case "flutter_bmfmap/map/addInfoWindow":
                addInfoWindow(methodCall, result);
                break;
            case "flutter_bmfmap/map/addInfoWindows":
                addInfoWindows(methodCall, result);
                break;
        }
    }
}
