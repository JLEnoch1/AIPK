package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.route.BikingRoutePlanOptionBean;
import com.baidu.mapapi.search.bean.option.route.DrivingRoutePlanOptionBean;
import com.baidu.mapapi.search.bean.option.route.IndoorRoutePlanOptionBean;
import com.baidu.mapapi.search.bean.option.route.MassTransitRoutePlanOptionBean;
import com.baidu.mapapi.search.bean.option.route.TransitRoutePlanOptionBean;
import com.baidu.mapapi.search.bean.option.route.WalkingRoutePlanOptonBean;
import com.baidu.mapapi.search.bean.result.route.drivingroute.BMFDrivingRouteResultBean;
import com.baidu.mapapi.search.bean.result.route.indoorroute.BMFIndoorRouteResult;
import com.baidu.mapapi.search.bean.result.route.masstransirouteresult.BMFMassTransitRouteResult;
import com.baidu.mapapi.search.bean.result.route.ridingrouteresult.BMFRidingRouteResultBean;
import com.baidu.mapapi.search.bean.result.route.transirouteresult.BMFTransitRouteResult;
import com.baidu.mapapi.search.bean.result.route.walkingrouteresult.WalkingRouteReusltBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.BikingRouteResult;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.mapapi.search.route.IndoorRouteResult;
import com.baidu.mapapi.search.route.IntegralRouteResult;
import com.baidu.mapapi.search.route.MassTransitRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.RoutePlanSearch;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRouteResult;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import defpackage.sb1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class RouteLineSearchHandler extends MethodChannelHandler implements OnGetRoutePlanResultListener {
    private static final String TAG = "RouteLineSearchHandler";
    private sb1 mGson;
    private RoutePlanSearch mRouteSearch;

    public RouteLineSearchHandler() {
        this.mRouteSearch = null;
        this.mGson = null;
        RoutePlanSearch routePlanSearchNewInstance = RoutePlanSearch.newInstance();
        this.mRouteSearch = routePlanSearchNewInstance;
        routePlanSearchNewInstance.setOnGetRoutePlanResultListener(this);
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    private void handleDrivingSearch(HashMap<String, Object> map) {
        HashMap map2 = (HashMap) map.get("drivingRoutePlanOption");
        boolean zDrivingSearch = false;
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        DrivingRoutePlanOptionBean drivingRoutePlanOptionBean = (DrivingRoutePlanOptionBean) this.mGson.i(strR, DrivingRoutePlanOptionBean.class);
        if (drivingRoutePlanOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        try {
            zDrivingSearch = this.mRouteSearch.drivingSearch(drivingRoutePlanOptionBean.toOption());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
        sendReturnResult(zDrivingSearch);
    }

    private void handleIndoorSearch(HashMap<String, Object> map) {
        HashMap map2 = (HashMap) map.get("indoorRoutePlanOption");
        boolean zWalkingIndoorSearch = false;
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        IndoorRoutePlanOptionBean indoorRoutePlanOptionBean = (IndoorRoutePlanOptionBean) this.mGson.i(strR, IndoorRoutePlanOptionBean.class);
        if (indoorRoutePlanOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        try {
            zWalkingIndoorSearch = this.mRouteSearch.walkingIndoorSearch(indoorRoutePlanOptionBean.toOption());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
        sendReturnResult(zWalkingIndoorSearch);
    }

    private void handleMassTransitSearch(HashMap<String, Object> map) {
        HashMap map2 = (HashMap) map.get("massTransitRoutePlanOption");
        boolean zMasstransitSearch = false;
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        MassTransitRoutePlanOptionBean massTransitRoutePlanOptionBean = (MassTransitRoutePlanOptionBean) this.mGson.i(strR, MassTransitRoutePlanOptionBean.class);
        if (massTransitRoutePlanOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        try {
            zMasstransitSearch = this.mRouteSearch.masstransitSearch(massTransitRoutePlanOptionBean.toOption());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
        sendReturnResult(zMasstransitSearch);
    }

    private void handleRidingSearch(HashMap<String, Object> map) {
        HashMap map2 = (HashMap) map.get("ridingRoutePlanOption");
        boolean zBikingSearch = false;
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        BikingRoutePlanOptionBean bikingRoutePlanOptionBean = (BikingRoutePlanOptionBean) this.mGson.i(strR, BikingRoutePlanOptionBean.class);
        if (bikingRoutePlanOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        try {
            zBikingSearch = this.mRouteSearch.bikingSearch(bikingRoutePlanOptionBean.toOption());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
        sendReturnResult(zBikingSearch);
    }

    private void handleTransitSearch(HashMap<String, Object> map) {
        HashMap map2 = (HashMap) map.get("transitRoutePlanOption");
        boolean zTransitSearch = false;
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        TransitRoutePlanOptionBean transitRoutePlanOptionBean = (TransitRoutePlanOptionBean) this.mGson.i(strR, TransitRoutePlanOptionBean.class);
        if (transitRoutePlanOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        try {
            zTransitSearch = this.mRouteSearch.transitSearch(transitRoutePlanOptionBean.toOption());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
        sendReturnResult(zTransitSearch);
    }

    private void handleWalkingSearch(HashMap<String, Object> map) {
        PlanNode planNode;
        HashMap map2 = (HashMap) map.get("walkingRoutePlanOption");
        boolean zWalkingSearch = false;
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        WalkingRoutePlanOptonBean walkingRoutePlanOptonBean = (WalkingRoutePlanOptonBean) this.mGson.i(strR, WalkingRoutePlanOptonBean.class);
        if (walkingRoutePlanOptonBean == null) {
            sendReturnResult(false);
            return;
        }
        WalkingRoutePlanOption option = walkingRoutePlanOptonBean.toOption();
        if (option == null || (planNode = option.mFrom) == null || option.mTo == null) {
            sendReturnResult(false);
            return;
        }
        if ((TextUtils.isEmpty(planNode.getName()) && option.mFrom.getLocation() == null) || (TextUtils.isEmpty(option.mTo.getName()) && option.mTo.getLocation() == null)) {
            sendReturnResult(false);
            return;
        }
        try {
            zWalkingSearch = this.mRouteSearch.walkingSearch(option);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
        sendReturnResult(zWalkingSearch);
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        RoutePlanSearch routePlanSearch = this.mRouteSearch;
        if (routePlanSearch != null) {
            routePlanSearch.destroy();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mRouteSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap<String, Object> map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
        }
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "flutter_bmfsearch/routeSearch/massTransitSearch":
                handleMassTransitSearch(map);
                break;
            case "flutter_bmfsearch/routeSearch/ridingSearch":
                handleRidingSearch(map);
                break;
            case "flutter_bmfsearch/routeSearch/walkingSearch":
                handleWalkingSearch(map);
                break;
            case "flutter_bmfsearch/routeSearch/drivingSearch":
                handleDrivingSearch(map);
                break;
            case "flutter_bmfsearch/routeSearch/indoorRoutePlanSearch":
                handleIndoorSearch(map);
                break;
            case "flutter_bmfsearch/routeSearch/transitSearch":
                handleTransitSearch(map);
                break;
        }
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetBikingRouteResult(BikingRouteResult bikingRouteResult) {
        if (bikingRouteResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.RouteMethodID.sRidingSearch, null, -1);
            return;
        }
        String strR = this.mGson.r(new BMFRidingRouteResultBean(bikingRouteResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.RouteMethodID.sRidingSearch, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.6
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.RouteMethodID.sRidingSearch, null, -1);
            } else {
                sendSearchResult(MethodID.RouteMethodID.sRidingSearch, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetDrivingRouteResult(DrivingRouteResult drivingRouteResult) {
        if (drivingRouteResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.RouteMethodID.sDrivingSearch, null, -1);
            return;
        }
        String strR = this.mGson.r(new BMFDrivingRouteResultBean(drivingRouteResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.RouteMethodID.sDrivingSearch, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.4
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.RouteMethodID.sDrivingSearch, null, -1);
            } else {
                sendSearchResult(MethodID.RouteMethodID.sDrivingSearch, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetIndoorRouteResult(IndoorRouteResult indoorRouteResult) {
        if (indoorRouteResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.RouteMethodID.sIndoorRoutePlanSearch, null, -1);
            return;
        }
        String strR = this.mGson.r(new BMFIndoorRouteResult(indoorRouteResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.RouteMethodID.sIndoorRoutePlanSearch, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.5
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.RouteMethodID.sIndoorRoutePlanSearch, null, -1);
            } else {
                sendSearchResult(MethodID.RouteMethodID.sIndoorRoutePlanSearch, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetIntegralRouteResult(IntegralRouteResult integralRouteResult) {
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetMassTransitRouteResult(MassTransitRouteResult massTransitRouteResult) {
        if (massTransitRouteResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.RouteMethodID.sMassTransitSearch, null, -1);
            return;
        }
        String strR = this.mGson.r(new BMFMassTransitRouteResult(massTransitRouteResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.RouteMethodID.sMassTransitSearch, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.3
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.RouteMethodID.sMassTransitSearch, null, -1);
            } else {
                sendSearchResult(MethodID.RouteMethodID.sMassTransitSearch, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetTransitRouteResult(TransitRouteResult transitRouteResult) {
        if (transitRouteResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.RouteMethodID.sTransitSearch, null, -1);
            return;
        }
        String strR = this.mGson.r(new BMFTransitRouteResult(transitRouteResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.RouteMethodID.sTransitSearch, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.2
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.RouteMethodID.sTransitSearch, null, -1);
            } else {
                sendSearchResult(MethodID.RouteMethodID.sTransitSearch, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.route.OnGetRoutePlanResultListener
    public void onGetWalkingRouteResult(WalkingRouteResult walkingRouteResult) {
        if (walkingRouteResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.RouteMethodID.sWalkingSearch, null, -1);
            return;
        }
        String strR = this.mGson.r(new WalkingRouteReusltBean(walkingRouteResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.RouteMethodID.sWalkingSearch, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.1
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.RouteMethodID.sWalkingSearch, null, -1);
            } else {
                sendSearchResult(MethodID.RouteMethodID.sWalkingSearch, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void sendSearchResult(Object obj, int i) {
    }
}
