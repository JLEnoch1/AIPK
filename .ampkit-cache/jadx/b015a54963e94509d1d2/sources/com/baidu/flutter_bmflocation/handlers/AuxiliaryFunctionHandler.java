package com.baidu.flutter_bmflocation.handlers;

import com.baidu.flutter_bmflocation.Constants;
import com.baidu.flutter_bmflocation.MethodChannelManager;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationConst;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class AuxiliaryFunctionHandler extends MethodChannelHandler {
    private static final String TAG = LocationResultHandler.class.getSimpleName();
    private MyLocationListener myListener = new MyLocationListener();

    class MyLocationListener extends BDAbstractLocationListener {
        MyLocationListener() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onConnectHotSpotMessage(String str, int i) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 0) {
                linkedHashMap.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 1);
            } else if (i == 1) {
                linkedHashMap.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 2);
            } else if (i == -1) {
                linkedHashMap.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 5);
            }
            AuxiliaryFunctionHandler.this.sendResultCallback(Constants.MethodID.LOCATION_MONITORGEOFENCE, linkedHashMap, 0);
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
        }
    }

    public AuxiliaryFunctionHandler() {
        this.mMethodChannel = MethodChannelManager.getInstance().getLocationChannel();
    }

    @Override // com.baidu.flutter_bmflocation.handlers.MethodChannelHandler
    public void handleMethodCallResult(LocationClient locationClient, MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(locationClient, methodCall, result);
        if (locationClient == null) {
            sendReturnResult(false);
        }
        if (methodCall.method.equals(Constants.MethodID.LOCATION_NERWORKSTATE)) {
            locationClient.start();
            locationClient.registerLocationListener(this.myListener);
            locationClient.requestHotSpotState();
        }
    }
}
