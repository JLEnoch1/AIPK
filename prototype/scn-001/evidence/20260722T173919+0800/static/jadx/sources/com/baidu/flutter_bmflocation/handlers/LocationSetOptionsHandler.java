package com.baidu.flutter_bmflocation.handlers;

import android.util.Log;
import com.baidu.flutter_bmflocation.MethodChannelManager;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LocationSetOptionsHandler extends MethodChannelHandler {
    private static final String TAG = "LocationSetOptionsHandler";

    public LocationSetOptionsHandler() {
        this.mMethodChannel = MethodChannelManager.getInstance().getLocationChannel();
    }

    private boolean updateOption(LocationClient locationClient, Map map, MethodChannel.Result result) {
        if (map == null) {
            return false;
        }
        LocationClientOption locationClientOption = new LocationClientOption();
        if (map.containsKey("isNeedAddress") && map.get("isNeedAddress") != null) {
            if (((Boolean) map.get("isNeedAddress")).booleanValue()) {
                locationClientOption.setIsNeedAddress(true);
            } else {
                locationClientOption.setIsNeedAddress(false);
            }
        }
        if (map.containsKey("locationMode") && map.get("locationMode") != null) {
            if (((Integer) map.get("locationMode")).intValue() == 0) {
                locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
            } else if (((Integer) map.get("locationMode")).intValue() == 1) {
                locationClientOption.setLocationMode(LocationClientOption.LocationMode.Device_Sensors);
            } else if (((Integer) map.get("locationMode")).intValue() == 2) {
                locationClientOption.setLocationMode(LocationClientOption.LocationMode.Battery_Saving);
            } else {
                locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
            }
        }
        if (map.containsKey("locationPurpose") && map.get("locationPurpose") != null) {
            if (((Integer) map.get("locationPurpose")).intValue() == 0) {
                locationClientOption.setLocationPurpose(LocationClientOption.BDLocationPurpose.SignIn);
            } else if (((Integer) map.get("locationPurpose")).intValue() == 1) {
                locationClientOption.setLocationPurpose(LocationClientOption.BDLocationPurpose.Transport);
            } else if (((Integer) map.get("locationPurpose")).intValue() == 2) {
                locationClientOption.setLocationPurpose(LocationClientOption.BDLocationPurpose.Sport);
            }
        }
        if (map.containsKey("isNeedAltitude") && map.get("isNeedAltitude") != null) {
            if (((Boolean) map.get("isNeedAltitude")).booleanValue()) {
                locationClientOption.setIsNeedAltitude(true);
            } else {
                locationClientOption.setIsNeedAltitude(false);
            }
        }
        if (map.containsKey("openGps") && map.get("openGps") != null) {
            if (((Boolean) map.get("openGps")).booleanValue()) {
                locationClientOption.setOpenGps(true);
            } else {
                locationClientOption.setOpenGps(false);
            }
        }
        if (map.containsKey("isNeedLocationDescribe") && map.get("isNeedLocationDescribe") != null) {
            if (((Boolean) map.get("isNeedLocationDescribe")).booleanValue()) {
                locationClientOption.setIsNeedLocationDescribe(true);
            } else {
                locationClientOption.setIsNeedLocationDescribe(false);
            }
        }
        if (map.containsKey("scanspan") && map.get("scanspan") != null) {
            locationClientOption.setScanSpan(((Integer) map.get("scanspan")).intValue());
        }
        if (map.containsKey("coorType") && map.get("coorType") != null) {
            locationClientOption.setCoorType((String) map.get("coorType"));
        }
        if (map.containsKey("coordType") && map.get("coordType") != null) {
            if (((Integer) map.get("coordType")).intValue() == 0) {
                locationClientOption.setCoorType("gcj02");
            } else if (((Integer) map.get("coordType")).intValue() == 1) {
                locationClientOption.setCoorType("wgs84");
            } else if (((Integer) map.get("coordType")).intValue() == 2) {
                locationClientOption.setCoorType("bd09ll");
            } else {
                locationClientOption.setCoorType("gcj02");
            }
        }
        if (map.containsKey("isNeedLocationPoiList") && map.get("isNeedLocationPoiList") != null) {
            if (((Boolean) map.get("isNeedLocationPoiList")).booleanValue()) {
                locationClientOption.setIsNeedLocationPoiList(true);
            } else {
                locationClientOption.setIsNeedLocationPoiList(false);
            }
        }
        if (map.containsKey("isNeedNewVersionRgc") && map.get("isNeedNewVersionRgc") != null) {
            if (((Boolean) map.get("isNeedNewVersionRgc")).booleanValue()) {
                locationClientOption.setNeedNewVersionRgc(true);
            } else {
                locationClientOption.setNeedNewVersionRgc(false);
            }
        }
        locationClientOption.setProdName("flutter");
        locationClient.setLocOption(locationClientOption);
        return true;
    }

    @Override // com.baidu.flutter_bmflocation.handlers.MethodChannelHandler
    public void handleMethodCallResult(LocationClient locationClient, MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(locationClient, methodCall, result);
        if (locationClient == null) {
            sendReturnResult(false);
        }
        try {
            sendReturnResult(updateOption(locationClient, (Map) methodCall.arguments, result));
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }
}
