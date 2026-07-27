package com.baidu.bmfmap.map;

import android.text.TextUtils;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.location.LocationConst;
import com.baidu.mapapi.map.offline.MKOLSearchRecord;
import com.baidu.mapapi.map.offline.MKOLUpdateElement;
import com.baidu.mapapi.map.offline.MKOfflineMap;
import com.baidu.mapapi.map.offline.MKOfflineMapListener;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OfflineHandler implements MethodChannel.MethodCallHandler {
    private MethodChannel channel;
    private MKOfflineMap mMKOfflineMap;

    private void destroyOffline(MethodChannel.Result result) {
        MKOfflineMap mKOfflineMap = this.mMKOfflineMap;
        if (mKOfflineMap == null) {
            result.success(Boolean.FALSE);
        } else {
            mKOfflineMap.destroy();
            result.success(Boolean.TRUE);
        }
    }

    private void getAllUpdateInfo(MethodChannel.Result result) {
        MKOfflineMap mKOfflineMap = this.mMKOfflineMap;
        if (mKOfflineMap == null) {
            result.success(null);
            return;
        }
        ArrayList<MKOLUpdateElement> allUpdateInfo = mKOfflineMap.getAllUpdateInfo();
        if (allUpdateInfo == null || allUpdateInfo.size() == 0) {
            result.success(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (int i = 0; i < allUpdateInfo.size(); i++) {
            HashMap map2 = new HashMap();
            int i2 = allUpdateInfo.get(i).cityID;
            int i3 = allUpdateInfo.get(i).ratio;
            String str = allUpdateInfo.get(i).cityName;
            int i4 = allUpdateInfo.get(i).size;
            int i5 = allUpdateInfo.get(i).serversize;
            int i6 = allUpdateInfo.get(i).level;
            boolean z = allUpdateInfo.get(i).update;
            LatLng latLng = allUpdateInfo.get(i).geoPt;
            HashMap map3 = new HashMap();
            map3.put("latitude", Double.valueOf(latLng.latitude));
            map3.put("longitude", Double.valueOf(latLng.longitude));
            map2.put("cityID", Integer.valueOf(i2));
            map2.put(MapBundleKey.OfflineMapKey.OFFLINE_RATION, Integer.valueOf(i3));
            map2.put("cityName", str);
            map2.put("geoPt", map3);
            map2.put("size", Integer.valueOf(i4));
            map2.put("serversize", Integer.valueOf(i5));
            map2.put(MapBundleKey.MapObjKey.OBJ_LEVEL, Integer.valueOf(i6));
            map2.put("update", Boolean.valueOf(z));
            arrayList.add(map2);
        }
        map.put("updateElements", arrayList);
        result.success(map);
    }

    private void getHotCityList(MethodChannel.Result result) {
        ArrayList<MKOLSearchRecord> arrayList;
        MKOfflineMap mKOfflineMap = this.mMKOfflineMap;
        if (mKOfflineMap == null) {
            result.success(null);
            return;
        }
        ArrayList<MKOLSearchRecord> hotCityList = mKOfflineMap.getHotCityList();
        if (hotCityList == null) {
            result.success(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        int i = 0;
        while (i < hotCityList.size()) {
            HashMap map2 = new HashMap();
            int i2 = hotCityList.get(i).cityID;
            int i3 = hotCityList.get(i).cityType;
            int i4 = (int) hotCityList.get(i).dataSize;
            String str = hotCityList.get(i).cityName;
            ArrayList<MKOLSearchRecord> arrayList3 = hotCityList.get(i).childCities;
            ArrayList arrayList4 = new ArrayList();
            if (arrayList3 == null || arrayList3.size() <= 0) {
                arrayList = hotCityList;
            } else {
                arrayList = hotCityList;
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    HashMap map3 = new HashMap();
                    HashMap map4 = map;
                    int i6 = arrayList3.get(i5).cityID;
                    int i7 = i;
                    int i8 = arrayList3.get(i5).cityType;
                    ArrayList arrayList5 = arrayList2;
                    int i9 = i3;
                    int i10 = (int) arrayList3.get(i5).dataSize;
                    String str2 = arrayList3.get(i5).cityName;
                    map3.put("cityID", Integer.valueOf(i6));
                    map3.put("cityType", Integer.valueOf(i8));
                    map3.put("dataSize", Integer.valueOf(i10));
                    map3.put("cityName", str2);
                    arrayList4.add(map3);
                    i5++;
                    i3 = i9;
                    map = map4;
                    i = i7;
                    arrayList2 = arrayList5;
                    str = str;
                }
            }
            ArrayList arrayList6 = arrayList2;
            map2.put("cityID", Integer.valueOf(i2));
            map2.put("dataSize", Integer.valueOf(i4));
            map2.put("cityName", str);
            map2.put("cityType", Integer.valueOf(i3));
            map2.put("childCities", arrayList4);
            arrayList6.add(map2);
            i++;
            arrayList2 = arrayList6;
            hotCityList = arrayList;
            map = map;
        }
        HashMap map5 = map;
        map5.put("searchCityRecord", arrayList2);
        result.success(map5);
    }

    private void getOfflineCityList(MethodChannel.Result result) {
        ArrayList<MKOLSearchRecord> arrayList;
        MKOfflineMap mKOfflineMap = this.mMKOfflineMap;
        if (mKOfflineMap == null) {
            result.success(null);
            return;
        }
        ArrayList<MKOLSearchRecord> offlineCityList = mKOfflineMap.getOfflineCityList();
        if (offlineCityList == null) {
            result.success(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        int i = 0;
        while (i < offlineCityList.size()) {
            HashMap map2 = new HashMap();
            int i2 = offlineCityList.get(i).cityID;
            int i3 = offlineCityList.get(i).cityType;
            int i4 = (int) offlineCityList.get(i).dataSize;
            String str = offlineCityList.get(i).cityName;
            ArrayList<MKOLSearchRecord> arrayList3 = offlineCityList.get(i).childCities;
            ArrayList arrayList4 = new ArrayList();
            if (arrayList3 == null || arrayList3.size() <= 0) {
                arrayList = offlineCityList;
            } else {
                arrayList = offlineCityList;
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    HashMap map3 = new HashMap();
                    HashMap map4 = map;
                    int i6 = arrayList3.get(i5).cityID;
                    int i7 = i;
                    int i8 = arrayList3.get(i5).cityType;
                    ArrayList arrayList5 = arrayList2;
                    int i9 = i3;
                    int i10 = (int) arrayList3.get(i5).dataSize;
                    String str2 = arrayList3.get(i5).cityName;
                    map3.put("cityID", Integer.valueOf(i6));
                    map3.put("cityType", Integer.valueOf(i8));
                    map3.put("dataSize", Integer.valueOf(i10));
                    map3.put("cityName", str2);
                    arrayList4.add(map3);
                    i5++;
                    i3 = i9;
                    map = map4;
                    i = i7;
                    arrayList2 = arrayList5;
                    str = str;
                }
            }
            ArrayList arrayList6 = arrayList2;
            map2.put("cityID", Integer.valueOf(i2));
            map2.put("dataSize", Integer.valueOf(i4));
            map2.put("cityName", str);
            map2.put("cityType", Integer.valueOf(i3));
            map2.put("childCities", arrayList4);
            arrayList6.add(map2);
            i++;
            arrayList2 = arrayList6;
            offlineCityList = arrayList;
            map = map;
        }
        HashMap map5 = map;
        map5.put("searchCityRecord", arrayList2);
        result.success(map5);
    }

    private void getUpdateInfo(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mMKOfflineMap == null) {
            result.success(null);
            return;
        }
        if (!map.containsKey("cityID")) {
            result.success(null);
            return;
        }
        MKOLUpdateElement updateInfo = this.mMKOfflineMap.getUpdateInfo(((Integer) map.get("cityID")).intValue());
        if (updateInfo == null) {
            result.success(null);
            return;
        }
        HashMap map2 = new HashMap();
        int i = updateInfo.cityID;
        int i2 = updateInfo.ratio;
        int i3 = updateInfo.status;
        String str = updateInfo.cityName;
        int i4 = updateInfo.size;
        int i5 = updateInfo.serversize;
        int i6 = updateInfo.level;
        boolean z = updateInfo.update;
        LatLng latLng = updateInfo.geoPt;
        HashMap map3 = new HashMap();
        map3.put("latitude", Double.valueOf(latLng.latitude));
        map3.put("longitude", Double.valueOf(latLng.longitude));
        map2.put("cityID", Integer.valueOf(i));
        map2.put(MapBundleKey.OfflineMapKey.OFFLINE_RATION, Integer.valueOf(i2));
        map2.put("status", Integer.valueOf(i3));
        map2.put("cityName", str);
        map2.put("geoPt", map3);
        map2.put("size", Integer.valueOf(i4));
        map2.put("serversize", Integer.valueOf(i5));
        map2.put(MapBundleKey.MapObjKey.OBJ_LEVEL, Integer.valueOf(i6));
        map2.put("update", Boolean.valueOf(z));
        result.success(map2);
    }

    private void initOfflineMap(MethodChannel.Result result) {
        MKOfflineMap mKOfflineMap = new MKOfflineMap();
        this.mMKOfflineMap = mKOfflineMap;
        mKOfflineMap.init(new MKOfflineMapListener() { // from class: com.baidu.bmfmap.map.OfflineHandler.1
            @Override // com.baidu.mapapi.map.offline.MKOfflineMapListener
            public void onGetOfflineMapState(int i, int i2) {
                HashMap map = new HashMap();
                map.put("type", Integer.valueOf(i));
                map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, Integer.valueOf(i2));
                OfflineHandler.this.channel.invokeMethod(Constants.MethodProtocol.BMFOfflineMethodId.sMapOfflineCallBackMethod, map);
            }
        });
        result.success(Boolean.TRUE);
    }

    private void pauseOfflineMap(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mMKOfflineMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("cityID")) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("cityID");
        if (num != null) {
            result.success(Boolean.valueOf(this.mMKOfflineMap.pause(num.intValue())));
        }
    }

    private void removeOfflineMap(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mMKOfflineMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("cityID")) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("cityID");
        if (num != null) {
            result.success(Boolean.valueOf(this.mMKOfflineMap.remove(num.intValue())));
        }
    }

    private void seachCityList(MethodCall methodCall, MethodChannel.Result result) {
        ArrayList<MKOLSearchRecord> arrayList;
        if (this.mMKOfflineMap == null) {
            result.success(null);
            return;
        }
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mMKOfflineMap == null) {
            result.success(null);
            return;
        }
        if (!map.containsKey("cityName")) {
            result.success(null);
            return;
        }
        String str = (String) map.get("cityName");
        if (str == null) {
            result.success(null);
            return;
        }
        ArrayList<MKOLSearchRecord> arrayListSearchCity = this.mMKOfflineMap.searchCity(str);
        if (arrayListSearchCity == null) {
            result.success(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = new HashMap();
        int i = 0;
        while (i < arrayListSearchCity.size()) {
            HashMap map3 = new HashMap();
            int i2 = arrayListSearchCity.get(i).cityID;
            int i3 = arrayListSearchCity.get(i).cityType;
            int i4 = (int) arrayListSearchCity.get(i).dataSize;
            String str2 = arrayListSearchCity.get(i).cityName;
            ArrayList<MKOLSearchRecord> arrayList3 = arrayListSearchCity.get(i).childCities;
            ArrayList arrayList4 = new ArrayList();
            if (arrayList3 == null || arrayList3.size() <= 0) {
                arrayList = arrayListSearchCity;
            } else {
                arrayList = arrayListSearchCity;
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    HashMap map4 = new HashMap();
                    HashMap map5 = map2;
                    int i6 = arrayList3.get(i5).cityID;
                    int i7 = i;
                    int i8 = arrayList3.get(i5).cityType;
                    ArrayList arrayList5 = arrayList2;
                    int i9 = i3;
                    int i10 = (int) arrayList3.get(i5).dataSize;
                    String str3 = arrayList3.get(i5).cityName;
                    map4.put("cityID", Integer.valueOf(i6));
                    map4.put("cityType", Integer.valueOf(i8));
                    map4.put("dataSize", Integer.valueOf(i10));
                    map4.put("cityName", str3);
                    arrayList4.add(map4);
                    i5++;
                    i3 = i9;
                    map2 = map5;
                    i = i7;
                    arrayList2 = arrayList5;
                    str2 = str2;
                }
            }
            ArrayList arrayList6 = arrayList2;
            map3.put("cityID", Integer.valueOf(i2));
            map3.put("dataSize", Integer.valueOf(i4));
            map3.put("cityName", str2);
            map3.put("cityType", Integer.valueOf(i3));
            map3.put("childCities", arrayList4);
            arrayList6.add(map3);
            i++;
            arrayList2 = arrayList6;
            arrayListSearchCity = arrayList;
            map2 = map2;
        }
        HashMap map6 = map2;
        map6.put("searchCityRecord", arrayList2);
        result.success(map6);
    }

    private void statOfflineMap(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mMKOfflineMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("cityID")) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("cityID");
        if (num != null) {
            result.success(Boolean.valueOf(this.mMKOfflineMap.start(num.intValue())));
        }
    }

    private void updateOffline(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null || this.mMKOfflineMap == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey("cityID")) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) map.get("cityID");
        if (num != null) {
            result.success(Boolean.valueOf(this.mMKOfflineMap.update(num.intValue())));
        }
    }

    public void init(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "flutter_bmfmap/offlineMap");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall == null) {
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/offlineMap/pauseOfflineMap":
                pauseOfflineMap(methodCall, result);
                break;
            case "flutter_bmfmap/offlineMap/searchCityList":
                seachCityList(methodCall, result);
                break;
            case "flutter_bmfmap/offlineMap/destroyOfflineMap":
                destroyOffline(result);
                break;
            case "flutter_bmfmap/offlineMap/getOfflineCityList":
                getOfflineCityList(result);
                break;
            case "flutter_bmfmap/offlineMap/updateOfflineMap":
                updateOffline(methodCall, result);
                break;
            case "flutter_bmfmap/offlineMap/initOfflineMap":
                initOfflineMap(result);
                break;
            case "flutter_bmfmap/offlineMap/getUpdateInfo":
                getUpdateInfo(methodCall, result);
                break;
            case "flutter_bmfmap/offlineMap/startOfflineMap":
                statOfflineMap(methodCall, result);
                break;
            case "flutter_bmfmap/offlineMap/getAllUpdateInfo":
                getAllUpdateInfo(result);
                break;
            case "flutter_bmfmap/offlineMap/removeOfflineMap":
                removeOfflineMap(methodCall, result);
                break;
            case "flutter_bmfmap/offlineMap/getHotCityList":
                getHotCityList(result);
                break;
        }
    }

    public void unInit(BinaryMessenger binaryMessenger) {
    }
}
