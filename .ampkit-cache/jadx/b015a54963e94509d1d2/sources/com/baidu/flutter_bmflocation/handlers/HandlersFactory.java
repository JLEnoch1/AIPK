package com.baidu.flutter_bmflocation.handlers;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.flutter_bmflocation.Constants;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.location.LocationClient;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HandlersFactory {
    public static final String TAG = "HandlersFactory";
    static MethodChannelHandler methodChannelHandler;
    private static volatile HandlersFactory sInstance;
    private GeoFenceClient mGeoFenceClient;
    private LocationClient mLocationClient;
    public Map<String, MethodChannelHandler> methodHandlerMap;

    private HandlersFactory() {
        HashMap map = new HashMap();
        this.methodHandlerMap = map;
        map.put(Constants.MethodID.LOCATION_SETOPTIONS, new LocationSetOptionsHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_SERIESLOC, new LocationResultHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_STOPLOC, new LocationResultHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_CIRCLEGEOFENCE, new GeofenceHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_POLYGONGEOFENCE, new GeofenceHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_GETALLGEOFENCEID, new GeofenceHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_NERWORKSTATE, new AuxiliaryFunctionHandler());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_STARTHEADING, HeadingResultHandler.getInstance());
        this.methodHandlerMap.put(Constants.MethodID.LOCATION_STOPHEADING, HeadingResultHandler.getInstance());
    }

    public static HandlersFactory getInstance(Context context) {
        if (sInstance == null) {
            synchronized (HandlersFactory.class) {
                if (sInstance == null) {
                    sInstance = new HandlersFactory();
                    if (sInstance.mLocationClient == null) {
                        try {
                            sInstance.mLocationClient = new LocationClient(context);
                        } catch (Exception unused) {
                        }
                    }
                    if (sInstance.mGeoFenceClient == null) {
                        try {
                            sInstance.mGeoFenceClient = new GeoFenceClient(context);
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        }
        return sInstance;
    }

    public void dispatchMethodHandler(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall == null || result == null) {
            return;
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmflocation/stopUpdatingHeading":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_STOPHEADING);
                break;
            case "flutter_bmfgeofence/getAllGeofenceId":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_GETALLGEOFENCEID);
                break;
            case "flutter_bmflocation/seriesLocation":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_SERIESLOC);
                break;
            case "flutter_bmfgeofence/circleGeofence":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_CIRCLEGEOFENCE);
                break;
            case "flutter_bmflocation/startUpdatingHeading":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_STARTHEADING);
                break;
            case "flutter_bmflocation/networkState":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_NERWORKSTATE);
                break;
            case "flutter_bmflocation/setOptions":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_SETOPTIONS);
                break;
            case "flutter_bmflocation/stopLocation":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_STOPLOC);
                break;
            case "flutter_bmfgeofence/polygonGeofence":
                methodChannelHandler = this.methodHandlerMap.get(Constants.MethodID.LOCATION_POLYGONGEOFENCE);
                break;
        }
        MethodChannelHandler methodChannelHandler2 = methodChannelHandler;
        if (methodChannelHandler2 != null) {
            methodChannelHandler2.updateChannel();
            if (str.equals(Constants.MethodID.LOCATION_CIRCLEGEOFENCE) || str.equals(Constants.MethodID.LOCATION_POLYGONGEOFENCE) || str.equals(Constants.MethodID.LOCATION_REMOVEGEOFENCE) || str.equals(Constants.MethodID.LOCATION_GETALLGEOFENCEID)) {
                methodChannelHandler.handleMethodGeofenceCallResult(context, this.mGeoFenceClient, methodCall, result);
            } else if (str.equals(Constants.MethodID.LOCATION_STARTHEADING) || str.equals(Constants.MethodID.LOCATION_STOPHEADING)) {
                methodChannelHandler.handleMethodHeadingCallResult(context, methodCall, result);
            } else {
                methodChannelHandler.handleMethodCallResult(this.mLocationClient, methodCall, result);
            }
        }
    }
}
