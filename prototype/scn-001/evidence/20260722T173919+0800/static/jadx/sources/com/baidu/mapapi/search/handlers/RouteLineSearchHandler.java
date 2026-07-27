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
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleMethodCallResult(io.flutter.plugin.common.MethodCall r4, io.flutter.plugin.common.MethodChannel.Result r5) {
        /*
            r3 = this;
            super.handleMethodCallResult(r4, r5)
            sb1 r5 = r3.mGson
            r0 = 0
            if (r5 == 0) goto L83
            com.baidu.mapapi.search.route.RoutePlanSearch r5 = r3.mRouteSearch
            if (r5 != 0) goto Le
            goto L83
        Le:
            java.lang.Object r5 = r4.arguments
            java.util.HashMap r5 = (java.util.HashMap) r5
            if (r5 != 0) goto L18
            r3.sendReturnResult(r0)
            return
        L18:
            java.lang.String r4 = r4.method
            r4.hashCode()
            int r1 = r4.hashCode()
            r2 = -1
            switch(r1) {
                case -1976137158: goto L5e;
                case -1408046486: goto L53;
                case -968023692: goto L48;
                case 1440310594: goto L3d;
                case 1727142010: goto L32;
                case 1737500238: goto L27;
                default: goto L25;
            }
        L25:
            r0 = -1
            goto L67
        L27:
            java.lang.String r0 = "flutter_bmfsearch/routeSearch/transitSearch"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L30
            goto L25
        L30:
            r0 = 5
            goto L67
        L32:
            java.lang.String r0 = "flutter_bmfsearch/routeSearch/indoorRoutePlanSearch"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L3b
            goto L25
        L3b:
            r0 = 4
            goto L67
        L3d:
            java.lang.String r0 = "flutter_bmfsearch/routeSearch/drivingSearch"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L46
            goto L25
        L46:
            r0 = 3
            goto L67
        L48:
            java.lang.String r0 = "flutter_bmfsearch/routeSearch/walkingSearch"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L51
            goto L25
        L51:
            r0 = 2
            goto L67
        L53:
            java.lang.String r0 = "flutter_bmfsearch/routeSearch/ridingSearch"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L5c
            goto L25
        L5c:
            r0 = 1
            goto L67
        L5e:
            java.lang.String r1 = "flutter_bmfsearch/routeSearch/massTransitSearch"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L67
            goto L25
        L67:
            switch(r0) {
                case 0: goto L7f;
                case 1: goto L7b;
                case 2: goto L77;
                case 3: goto L73;
                case 4: goto L6f;
                case 5: goto L6b;
                default: goto L6a;
            }
        L6a:
            goto L82
        L6b:
            r3.handleTransitSearch(r5)
            goto L82
        L6f:
            r3.handleIndoorSearch(r5)
            goto L82
        L73:
            r3.handleDrivingSearch(r5)
            goto L82
        L77:
            r3.handleWalkingSearch(r5)
            goto L82
        L7b:
            r3.handleRidingSearch(r5)
            goto L82
        L7f:
            r3.handleMassTransitSearch(r5)
        L82:
            return
        L83:
            r3.sendReturnResult(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapapi.search.handlers.RouteLineSearchHandler.handleMethodCallResult(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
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
