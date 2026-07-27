package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.aoi.AoiResult;
import com.baidu.mapapi.search.aoi.AoiSearch;
import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener;
import com.baidu.mapapi.search.bean.option.aoi.AOIOptionBean;
import com.baidu.mapapi.search.bean.result.aoi.AOIResultBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AOISearchHandler extends MethodChannelHandler implements OnGetAoiSearchResultListener {
    private static final String TAG = "AOISearchHandler";
    private AoiSearch mAoiSearch = AoiSearch.newInstance();

    public AOISearchHandler() {
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        AoiSearch aoiSearch = this.mAoiSearch;
        if (aoiSearch != null) {
            aoiSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mAoiSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("AOISearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        AOIOptionBean aOIOptionBean = (AOIOptionBean) this.mGson.i(strR, AOIOptionBean.class);
        if (aOIOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (aOIOptionBean.locations == null) {
            sendReturnResult(false);
            return;
        }
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (aOIOptionBean.locations.contains(";")) {
            for (String str : aOIOptionBean.locations.split(";")) {
                if (!str.isEmpty()) {
                    String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 2) {
                        String str2 = strArrSplit[0];
                        try {
                            arrayList.add(new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(str2)));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        AoiSearchOption aoiSearchOption = new AoiSearchOption();
        aoiSearchOption.setLatLngList(arrayList);
        this.mAoiSearch.setOnGetAoiSearchResultListener(this);
        sendReturnResult(this.mAoiSearch.requestAoi(aoiSearchOption));
    }

    @Override // com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener
    public void onGetAoiResult(AoiResult aoiResult) {
        if (aoiResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        String strR = this.mGson.r(new AOIResultBean(aoiResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.AOISearchHandler.2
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
        methodChannel.invokeMethod(MethodID.AOISearchMethodID.AOI_SEARCH, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.AOISearchHandler.1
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
