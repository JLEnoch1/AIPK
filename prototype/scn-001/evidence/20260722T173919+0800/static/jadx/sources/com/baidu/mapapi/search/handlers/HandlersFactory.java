package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import com.baidu.mapapi.search.MethodID;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HandlersFactory {
    public static final String TAG = "HandlersFactory";
    private static volatile HandlersFactory sInstance;
    public Map<Integer, MethodChannelHandler> methodHandlerMap;

    private HandlersFactory() {
        HashMap map = new HashMap();
        this.methodHandlerMap = map;
        map.put(0, new DistrictSearchHandler());
        this.methodHandlerMap.put(1, new GeoCoderHandler());
        this.methodHandlerMap.put(2, new BusLineSearchHandler());
        this.methodHandlerMap.put(3, new PoiSearchHandler());
        this.methodHandlerMap.put(8, new PoiSearchHandler(8));
        this.methodHandlerMap.put(9, new PoiSearchHandler(9));
        this.methodHandlerMap.put(4, new RouteLineSearchHandler());
        this.methodHandlerMap.put(5, new ShareUrlHandler());
        this.methodHandlerMap.put(6, new SuggestionSearchHandler());
        this.methodHandlerMap.put(10, new RecommendStopHandler());
        this.methodHandlerMap.put(11, new WeatherSearchHandler());
        this.methodHandlerMap.put(12, new BuildingSearchHandler());
        this.methodHandlerMap.put(13, new AOISearchHandler());
    }

    public static HandlersFactory getInstance() {
        if (sInstance == null) {
            synchronized (HandlersFactory.class) {
                if (sInstance == null) {
                    sInstance = new HandlersFactory();
                }
            }
        }
        return sInstance;
    }

    public void destroy() {
        for (MethodChannelHandler methodChannelHandler : this.methodHandlerMap.values()) {
            if (methodChannelHandler != null) {
                methodChannelHandler.destroy();
            }
        }
        sInstance = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void dispatchMethodHandler(MethodCall methodCall, MethodChannel.Result result) {
        MethodChannelHandler methodChannelHandler;
        if (methodCall == null || result == null) {
            return;
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1976137158:
                if (str.equals(MethodID.RouteMethodID.sMassTransitSearch)) {
                    b2 = 0;
                }
                break;
            case -1505163878:
                if (str.equals(MethodID.BMFWeatherSearchMethodID.WEATHER_SEARCH)) {
                    b2 = 1;
                }
                break;
            case -1408046486:
                if (str.equals(MethodID.RouteMethodID.sRidingSearch)) {
                    b2 = 2;
                }
                break;
            case -1367000600:
                if (str.equals(MethodID.AOISearchMethodID.AOI_SEARCH)) {
                    b2 = 3;
                }
                break;
            case -1341401834:
                if (str.equals(MethodID.PoiMethodID.POI_SEARCHIN_CITY)) {
                    b2 = 4;
                }
                break;
            case -1205666939:
                if (str.equals(MethodID.PoiMethodID.POI_SEARCH_NEARBY)) {
                    b2 = 5;
                }
                break;
            case -1084195079:
                if (str.equals(MethodID.PoiMethodID.POI_INDOOR_SEARCH)) {
                    b2 = 6;
                }
                break;
            case -968023692:
                if (str.equals(MethodID.RouteMethodID.sWalkingSearch)) {
                    b2 = 7;
                }
                break;
            case -656449812:
                if (str.equals(MethodID.ShareUrlMethodID.REQUEST_POIDETAIL_SHARE_URL)) {
                    b2 = 8;
                }
                break;
            case -653620617:
                if (str.equals(MethodID.PoiMethodID.POI_DETAIL_SEARCH)) {
                    b2 = 9;
                }
                break;
            case -517495357:
                if (str.equals(MethodID.ShareUrlMethodID.REQUEST_ROUTEPLAN_SHARE_URL)) {
                    b2 = 10;
                }
                break;
            case -503835815:
                if (str.equals(MethodID.BMFGeoAndReverseGeoMethodID.GEO_CODE)) {
                    b2 = 11;
                }
                break;
            case -443033824:
                if (str.equals(MethodID.BuildingSearchMethodID.BUILDING_SEARCH)) {
                    b2 = 12;
                }
                break;
            case -424206143:
                if (str.equals(MethodID.BMFGeoAndReverseGeoMethodID.REVERSE_GEO_CODE)) {
                    b2 = ei.k;
                }
                break;
            case -305877024:
                if (str.equals(MethodID.SuggestionMethodID.SUGGESTION_METHOD_NAME)) {
                    b2 = ei.l;
                }
                break;
            case 296093568:
                if (str.equals(MethodID.PoiMethodID.POI_SEARCH_INBOUNDS)) {
                    b2 = ei.m;
                }
                break;
            case 519262938:
                if (str.equals(MethodID.BuslineSearchMethodID.BUSLINE_SEARCH)) {
                    b2 = 16;
                }
                break;
            case 946026464:
                if (str.equals(MethodID.BMFDistrictSearchMethodID.DISTRICT_SEARCH)) {
                    b2 = 17;
                }
                break;
            case 1076093998:
                if (str.equals(MethodID.BMFRecommendStopSearchMethodID.RECOMMEND_STOP_SEARCH)) {
                    b2 = 18;
                }
                break;
            case 1440310594:
                if (str.equals(MethodID.RouteMethodID.sDrivingSearch)) {
                    b2 = 19;
                }
                break;
            case 1569992260:
                if (str.equals(MethodID.ShareUrlMethodID.REQUEST_LOCATION_SHARE_URL)) {
                    b2 = 20;
                }
                break;
            case 1727142010:
                if (str.equals(MethodID.RouteMethodID.sIndoorRoutePlanSearch)) {
                    b2 = 21;
                }
                break;
            case 1737500238:
                if (str.equals(MethodID.RouteMethodID.sTransitSearch)) {
                    b2 = 22;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 2:
            case 7:
            case 19:
            case 21:
            case 22:
                methodChannelHandler = this.methodHandlerMap.get(4);
                break;
            case 1:
                methodChannelHandler = this.methodHandlerMap.get(11);
                break;
            case 3:
                methodChannelHandler = this.methodHandlerMap.get(13);
                break;
            case 4:
            case 6:
            case 9:
                methodChannelHandler = this.methodHandlerMap.get(3);
                break;
            case 5:
                methodChannelHandler = this.methodHandlerMap.get(9);
                break;
            case 8:
            case 10:
            case 20:
                methodChannelHandler = this.methodHandlerMap.get(5);
                break;
            case 11:
            case 13:
                methodChannelHandler = this.methodHandlerMap.get(1);
                break;
            case 12:
                methodChannelHandler = this.methodHandlerMap.get(12);
                break;
            case 14:
                methodChannelHandler = this.methodHandlerMap.get(6);
                break;
            case 15:
                methodChannelHandler = this.methodHandlerMap.get(8);
                break;
            case 16:
                methodChannelHandler = this.methodHandlerMap.get(2);
                break;
            case 17:
                methodChannelHandler = this.methodHandlerMap.get(0);
                break;
            case 18:
                methodChannelHandler = this.methodHandlerMap.get(10);
                break;
            default:
                methodChannelHandler = null;
                break;
        }
        if (methodChannelHandler != null) {
            methodChannelHandler.handleMethodCallResult(methodCall, result);
        }
    }
}
