package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.poi.PoiBoundSearchOptionBean;
import com.baidu.mapapi.search.bean.option.poi.PoiCitySearchOptionBean;
import com.baidu.mapapi.search.bean.option.poi.PoiDetailSearchOptionBean;
import com.baidu.mapapi.search.bean.option.poi.PoiIndoorSearchOptionBean;
import com.baidu.mapapi.search.bean.option.poi.PoiNearbySearchOptionBean;
import com.baidu.mapapi.search.bean.result.poi.PoiDetailResultBean;
import com.baidu.mapapi.search.bean.result.poi.PoiDetailSearchResultBean;
import com.baidu.mapapi.search.bean.result.poi.PoiIndoorResultBean;
import com.baidu.mapapi.search.bean.result.poi.PoiResultBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiDetailResult;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.mapapi.search.poi.PoiDetailSearchResult;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.mapapi.search.poi.PoiIndoorResult;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;
import com.baidu.mapapi.search.poi.PoiResult;
import com.baidu.mapapi.search.poi.PoiSearch;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class PoiSearchHandler extends MethodChannelHandler implements OnGetPoiSearchResultListener {
    private static final String TAG = "PoiSearchHandler";
    private PoiSearch mPoiSearch;
    private int mPoiSearchHandleType;

    public PoiSearchHandler(int i) {
        this.mPoiSearch = null;
        this.mPoiSearchHandleType = 7;
        PoiSearch poiSearchNewInstance = PoiSearch.newInstance();
        this.mPoiSearch = poiSearchNewInstance;
        poiSearchNewInstance.setOnGetPoiSearchResultListener(this);
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
        this.mPoiSearchHandleType = i;
    }

    private String getPoiResultMethodId() {
        int i = this.mPoiSearchHandleType;
        return i != 7 ? i != 8 ? i != 9 ? "" : MethodID.PoiMethodID.POI_SEARCH_NEARBY : MethodID.PoiMethodID.POI_SEARCH_INBOUNDS : MethodID.PoiMethodID.POI_SEARCHIN_CITY;
    }

    private void handlePoiCitySearchCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("poiCitySearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        PoiCitySearchOptionBean poiCitySearchOptionBean = (PoiCitySearchOptionBean) this.mGson.i(strR, PoiCitySearchOptionBean.class);
        if (poiCitySearchOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        PoiCitySearchOption poiCitySearchOption = poiCitySearchOptionBean.toPoiCitySearchOption();
        if (poiCitySearchOption == null) {
            sendReturnResult(false);
        } else {
            sendReturnResult(this.mPoiSearch.searchInCity(poiCitySearchOption));
        }
    }

    private void handlePoiDetailSearchCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("poiDetailSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        PoiDetailSearchOptionBean poiDetailSearchOptionBean = (PoiDetailSearchOptionBean) this.mGson.i(strR, PoiDetailSearchOptionBean.class);
        if (poiDetailSearchOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        PoiDetailSearchOption poiDetaioSearchOption = poiDetailSearchOptionBean.toPoiDetaioSearchOption();
        if (poiDetaioSearchOption == null) {
            sendReturnResult(false);
        } else {
            sendReturnResult(this.mPoiSearch.searchPoiDetail(poiDetaioSearchOption));
        }
    }

    private void handlePoiInBoundsSearchCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("poiBoundSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        PoiBoundSearchOptionBean poiBoundSearchOptionBean = (PoiBoundSearchOptionBean) this.mGson.i(strR, PoiBoundSearchOptionBean.class);
        if (poiBoundSearchOptionBean == null) {
            sendReturnResult(false);
        } else {
            sendReturnResult(this.mPoiSearch.searchInBound(poiBoundSearchOptionBean.toPoiBoundsSeatchOption()));
        }
    }

    private void handlePoiIndoorSearchCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("poiIndoorSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        PoiIndoorSearchOptionBean poiIndoorSearchOptionBean = (PoiIndoorSearchOptionBean) this.mGson.i(strR, PoiIndoorSearchOptionBean.class);
        if (poiIndoorSearchOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        PoiIndoorOption poiIndoorSearchOption = poiIndoorSearchOptionBean.toPoiIndoorSearchOption();
        if (poiIndoorSearchOption == null) {
            sendReturnResult(false);
        } else {
            sendReturnResult(this.mPoiSearch.searchPoiIndoor(poiIndoorSearchOption));
        }
    }

    private void handlePoiNearbySearchCallResult(MethodCall methodCall, MethodChannel.Result result) {
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("poiNearbySearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        PoiNearbySearchOptionBean poiNearbySearchOptionBean = (PoiNearbySearchOptionBean) this.mGson.i(strR, PoiNearbySearchOptionBean.class);
        if (poiNearbySearchOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        PoiNearbySearchOption poiNearbySearchOption = poiNearbySearchOptionBean.toPoiNearbySearchOption();
        if (poiNearbySearchOption == null) {
            sendReturnResult(false);
        } else {
            sendReturnResult(this.mPoiSearch.searchNearby(poiNearbySearchOption));
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        PoiSearch poiSearch = this.mPoiSearch;
        if (poiSearch != null) {
            poiSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mPoiSearch == null) {
            return;
        }
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "flutter_bmfsearch/poiSearch/poiSearchInCity":
                handlePoiCitySearchCallResult(methodCall, result);
                break;
            case "flutter_bmfsearch/poiSearch/poiSearchNearBy":
                handlePoiNearbySearchCallResult(methodCall, result);
                break;
            case "flutter_bmfsearch/poiSearch/poiIndoorSearch":
                handlePoiIndoorSearchCallResult(methodCall, result);
                break;
            case "flutter_bmfsearch/poiSearch/poiDetailSearch":
                handlePoiDetailSearchCallResult(methodCall, result);
                break;
            case "flutter_bmfsearch/poiSearch/poiSearchInbounds":
                handlePoiInBoundsSearchCallResult(methodCall, result);
                break;
        }
    }

    @Override // com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener
    public void onGetPoiDetailResult(PoiDetailResult poiDetailResult) {
        if (poiDetailResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.PoiMethodID.POI_DETAIL_SEARCH, null, -1);
            return;
        }
        PoiDetailResultBean poiDetailResultBean = new PoiDetailResultBean(poiDetailResult);
        PoiDetailSearchResultBean poiDetailSearchResultBean = new PoiDetailSearchResultBean();
        poiDetailSearchResultBean.error = poiDetailResultBean.error;
        poiDetailSearchResultBean.id = poiDetailResultBean.id;
        poiDetailSearchResultBean.totalPOINum = 1;
        poiDetailSearchResultBean.poiInfoList.add(poiDetailResultBean);
        String strR = this.mGson.r(poiDetailSearchResultBean);
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.PoiSearchHandler.2
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
            } else {
                sendSearchResult(MethodID.PoiMethodID.POI_DETAIL_SEARCH, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener
    public void onGetPoiIndoorResult(PoiIndoorResult poiIndoorResult) {
        if (poiIndoorResult == null || this.mMethodChannel == null) {
            sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
            return;
        }
        String strR = this.mGson.r(new PoiIndoorResultBean(poiIndoorResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.PoiSearchHandler.4
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
            } else {
                sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener
    public void onGetPoiResult(PoiResult poiResult) {
        String poiResultMethodId = getPoiResultMethodId();
        if (TextUtils.isEmpty(poiResultMethodId)) {
            return;
        }
        if (poiResult == null || this.mMethodChannel == null) {
            sendSearchResult(poiResultMethodId, null, -1);
            return;
        }
        String strR = this.mGson.r(new PoiResultBean(poiResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(poiResultMethodId, null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.PoiSearchHandler.1
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(poiResultMethodId, null, -1);
            } else {
                sendSearchResult(poiResultMethodId, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void sendSearchResult(Object obj, int i) {
    }

    public PoiSearchHandler() {
        this.mPoiSearch = null;
        this.mPoiSearchHandleType = 7;
        PoiSearch poiSearchNewInstance = PoiSearch.newInstance();
        this.mPoiSearch = poiSearchNewInstance;
        poiSearchNewInstance.setOnGetPoiSearchResultListener(this);
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener
    public void onGetPoiDetailResult(PoiDetailSearchResult poiDetailSearchResult) {
        Log.d(TAG, "onGetPoiDetailResult");
        if (poiDetailSearchResult != null && this.mMethodChannel != null) {
            String strR = this.mGson.r(new PoiDetailSearchResultBean(poiDetailSearchResult));
            if (TextUtils.isEmpty(strR)) {
                sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
                return;
            }
            try {
                HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.PoiSearchHandler.3
                }.getType());
                String str = (String) map.get("error");
                if (TextUtils.isEmpty(str)) {
                    sendSearchResult(MethodID.PoiMethodID.POI_INDOOR_SEARCH, null, -1);
                    return;
                } else {
                    sendSearchResult(MethodID.PoiMethodID.POI_DETAIL_SEARCH, map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
                    return;
                }
            } catch (JsonSyntaxException e) {
                Log.e(TAG, e.toString());
                return;
            }
        }
        sendSearchResult(MethodID.PoiMethodID.POI_DETAIL_SEARCH, null, -1);
    }
}
