package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.LocationShareUrlOptionBean;
import com.baidu.mapapi.search.bean.option.PlanNodeBean;
import com.baidu.mapapi.search.bean.option.PoiDetailShareUrlOptionBean;
import com.baidu.mapapi.search.bean.option.RoutePlanShareUrlOptionBean;
import com.baidu.mapapi.search.bean.result.ShareUrlResultBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.mapapi.search.share.OnGetShareUrlResultListener;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.mapapi.search.share.ShareUrlResult;
import com.baidu.mapapi.search.share.ShareUrlSearch;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import defpackage.sb1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ShareUrlHandler extends MethodChannelHandler implements OnGetShareUrlResultListener {
    public static final String TAG = "ShareUrlHandler";
    private sb1 mGson;
    MethodChannel mMethodChannel;
    private ShareUrlSearch mShareUrlSearch;

    public ShareUrlHandler() {
        ShareUrlSearch shareUrlSearchNewInstance = ShareUrlSearch.newInstance();
        this.mShareUrlSearch = shareUrlSearchNewInstance;
        shareUrlSearchNewInstance.setOnGetShareUrlResultListener(this);
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    private void handleLocationShareCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("reverseGeoShareURLOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        LocationShareUrlOptionBean locationShareUrlOptionBean = (LocationShareUrlOptionBean) this.mGson.i(strR, LocationShareUrlOptionBean.class);
        if (locationShareUrlOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(locationShareUrlOptionBean.name)) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(locationShareUrlOptionBean.snippet)) {
            sendReturnResult(false);
            return;
        }
        if (locationShareUrlOptionBean.location == null) {
            sendReturnResult(false);
            return;
        }
        LocationShareURLOption locationShareURLOption = new LocationShareURLOption();
        locationShareURLOption.mLocation = locationShareUrlOptionBean.location;
        locationShareURLOption.mName = locationShareUrlOptionBean.name;
        locationShareURLOption.mSnippet = locationShareUrlOptionBean.snippet;
        sendReturnResult(this.mShareUrlSearch.requestLocationShareUrl(locationShareURLOption));
    }

    private void handlePoiDetailShareCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("poiDetailShareURLOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        PoiDetailShareUrlOptionBean poiDetailShareUrlOptionBean = (PoiDetailShareUrlOptionBean) this.mGson.i(strR, PoiDetailShareUrlOptionBean.class);
        if (poiDetailShareUrlOptionBean == null) {
            sendReturnResult(false);
        } else {
            if (TextUtils.isEmpty(poiDetailShareUrlOptionBean.uid)) {
                sendReturnResult(false);
                return;
            }
            PoiDetailShareURLOption poiDetailShareURLOption = new PoiDetailShareURLOption();
            poiDetailShareURLOption.mUid = poiDetailShareUrlOptionBean.uid.trim();
            sendReturnResult(this.mShareUrlSearch.requestPoiDetailShareUrl(poiDetailShareURLOption));
        }
    }

    private void handleRoutePlanShareCallResult(MethodCall methodCall, MethodChannel.Result result) {
        PlanNode planNodeWithCityCodeAndPlaceName;
        PlanNode planNodeWithCityCodeAndPlaceName2;
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("routePlanShareURLOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        RoutePlanShareUrlOptionBean routePlanShareUrlOptionBean = (RoutePlanShareUrlOptionBean) this.mGson.i(strR, RoutePlanShareUrlOptionBean.class);
        if (routePlanShareUrlOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (routePlanShareUrlOptionBean.from == null) {
            sendReturnResult(false);
            return;
        }
        if (routePlanShareUrlOptionBean.to == null) {
            sendReturnResult(false);
            return;
        }
        int i = routePlanShareUrlOptionBean.routePlanType;
        if (i < 0 || i > RouteShareURLOption.RouteShareMode.values().length) {
            sendReturnResult(false);
            return;
        }
        RouteShareURLOption routeShareURLOption = new RouteShareURLOption();
        routeShareURLOption.mCityCode = routePlanShareUrlOptionBean.cityID;
        PlanNodeBean planNodeBean = routePlanShareUrlOptionBean.from;
        LatLng latLng = planNodeBean.f4955pt;
        if (latLng != null && routePlanShareUrlOptionBean.to.f4955pt != null) {
            planNodeWithCityCodeAndPlaceName = PlanNode.withLocation(latLng);
            planNodeWithCityCodeAndPlaceName2 = PlanNode.withLocation(routePlanShareUrlOptionBean.to.f4955pt);
        } else if (!TextUtils.isEmpty(planNodeBean.cityName) && !TextUtils.isEmpty(routePlanShareUrlOptionBean.from.name) && !TextUtils.isEmpty(routePlanShareUrlOptionBean.to.cityName) && !TextUtils.isEmpty(routePlanShareUrlOptionBean.to.name)) {
            PlanNodeBean planNodeBean2 = routePlanShareUrlOptionBean.from;
            planNodeWithCityCodeAndPlaceName = PlanNode.withCityNameAndPlaceName(planNodeBean2.cityName, planNodeBean2.name);
            PlanNodeBean planNodeBean3 = routePlanShareUrlOptionBean.to;
            planNodeWithCityCodeAndPlaceName2 = PlanNode.withCityNameAndPlaceName(planNodeBean3.cityName, planNodeBean3.name);
        } else if (routePlanShareUrlOptionBean.cityID < 0 || TextUtils.isEmpty(routePlanShareUrlOptionBean.from.name) || TextUtils.isEmpty(routePlanShareUrlOptionBean.to.name)) {
            planNodeWithCityCodeAndPlaceName = null;
            planNodeWithCityCodeAndPlaceName2 = null;
        } else {
            planNodeWithCityCodeAndPlaceName = PlanNode.withCityCodeAndPlaceName(routePlanShareUrlOptionBean.cityID, routePlanShareUrlOptionBean.from.name);
            planNodeWithCityCodeAndPlaceName2 = PlanNode.withCityCodeAndPlaceName(routePlanShareUrlOptionBean.cityID, routePlanShareUrlOptionBean.to.name);
        }
        if (planNodeWithCityCodeAndPlaceName == null || planNodeWithCityCodeAndPlaceName2 == null) {
            sendReturnResult(false);
            return;
        }
        routeShareURLOption.from(planNodeWithCityCodeAndPlaceName).to(planNodeWithCityCodeAndPlaceName2);
        routeShareURLOption.mCityCode = routePlanShareUrlOptionBean.cityID;
        routeShareURLOption.mPn = routePlanShareUrlOptionBean.routeIndex;
        routeShareURLOption.mMode = RouteShareURLOption.RouteShareMode.values()[routePlanShareUrlOptionBean.routePlanType];
        sendReturnResult(this.mShareUrlSearch.requestRouteShareUrl(routeShareURLOption));
    }

    private void onGetResultImp(ShareUrlResult shareUrlResult, String str) {
        if (this.mMethodChannel == null) {
            return;
        }
        if (shareUrlResult == null) {
            sendSearchResult((Object) null, -1, str);
            return;
        }
        String strR = this.mGson.r(new ShareUrlResultBean(shareUrlResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult((Object) null, -1, str);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.ShareUrlHandler.2
            }.getType());
            String str2 = (String) map.get("error");
            if (TextUtils.isEmpty(str2)) {
                sendSearchResult((Object) null, -1, str);
            } else {
                sendSearchResult(map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str2)), str);
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        ShareUrlSearch shareUrlSearch = this.mShareUrlSearch;
        if (shareUrlSearch != null) {
            shareUrlSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mShareUrlSearch == null || this.mGson == null) {
            return;
        }
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "flutter_bmfsearch/shareURL/requestPoiDetailShareURL":
                handlePoiDetailShareCallResult(methodCall, result);
                break;
            case "flutter_bmfsearch/shareURL/requestRoutePlanShareURL":
                handleRoutePlanShareCallResult(methodCall, result);
                break;
            case "flutter_bmfsearch/shareURL/requestLocationShareURL":
                handleLocationShareCallResult(methodCall, result);
                break;
        }
    }

    @Override // com.baidu.mapapi.search.share.OnGetShareUrlResultListener
    public void onGetLocationShareUrlResult(ShareUrlResult shareUrlResult) {
        onGetResultImp(shareUrlResult, MethodID.ShareUrlMethodID.REQUEST_LOCATION_SHARE_URL);
    }

    @Override // com.baidu.mapapi.search.share.OnGetShareUrlResultListener
    public void onGetPoiDetailShareUrlResult(ShareUrlResult shareUrlResult) {
        onGetResultImp(shareUrlResult, MethodID.ShareUrlMethodID.REQUEST_POIDETAIL_SHARE_URL);
    }

    @Override // com.baidu.mapapi.search.share.OnGetShareUrlResultListener
    public void onGetRouteShareUrlResult(ShareUrlResult shareUrlResult) {
        onGetResultImp(shareUrlResult, MethodID.ShareUrlMethodID.REQUEST_ROUTEPLAN_SHARE_URL);
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void sendSearchResult(Object obj, int i) {
    }

    public void sendSearchResult(Object obj, int i, String str) {
        MethodChannel methodChannel = this.mMethodChannel;
        if (methodChannel == null) {
            return;
        }
        methodChannel.invokeMethod(str, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.ShareUrlHandler.1
            final /* synthetic */ int val$errorCode;
            final /* synthetic */ Object val$value;

            {
                this.val$value = obj;
                this.val$errorCode = i;
                put("result", obj);
                put("errorCode", Integer.valueOf(i));
            }
        });
    }
}
