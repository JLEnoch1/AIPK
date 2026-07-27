package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.BuildingOptionBean;
import com.baidu.mapapi.search.bean.result.building.BuildingResultBean;
import com.baidu.mapapi.search.building.BuildingResult;
import com.baidu.mapapi.search.building.BuildingSearch;
import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class BuildingSearchHandler extends MethodChannelHandler implements OnGetBuildingSearchResultListener {
    private static final String TAG = "BuildingSearchHandler";
    private BuildingSearch mBuildingSearch = BuildingSearch.newInstance();

    public BuildingSearchHandler() {
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        BuildingSearch buildingSearch = this.mBuildingSearch;
        if (buildingSearch != null) {
            buildingSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mBuildingSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("buildingSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        BuildingOptionBean buildingOptionBean = (BuildingOptionBean) this.mGson.i(strR, BuildingOptionBean.class);
        if (buildingOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (buildingOptionBean.location == null) {
            sendReturnResult(false);
            return;
        }
        BuildingSearchOption buildingSearchOption = new BuildingSearchOption();
        buildingSearchOption.setLatLng(buildingOptionBean.location);
        this.mBuildingSearch.setOnGetBuildingSearchResultListener(this);
        sendReturnResult(this.mBuildingSearch.requestBuilding(buildingSearchOption));
    }

    @Override // com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener
    public void onGetBuildingResult(BuildingResult buildingResult) {
        if (buildingResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        String strR = this.mGson.r(new BuildingResultBean(buildingResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.BuildingSearchHandler.1
            }.getType());
            String str = (String) map.get("error");
            if (TextUtils.isEmpty(str)) {
                sendSearchResult(null, -1);
            } else {
                sendSearchResult(map, ParseErrorCode.getInstance().getErrorCode(SearchResult.ERRORNO.valueOf(str)));
            }
        } catch (JsonSyntaxException e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void sendSearchResult(Object obj, int i) {
        MethodChannel methodChannel = this.mMethodChannel;
        if (methodChannel == null) {
            return;
        }
        methodChannel.invokeMethod(MethodID.BuildingSearchMethodID.BUILDING_SEARCH, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.BuildingSearchHandler.2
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
