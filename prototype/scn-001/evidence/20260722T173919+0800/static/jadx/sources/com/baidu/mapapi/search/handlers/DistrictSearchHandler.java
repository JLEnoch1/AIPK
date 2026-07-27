package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.DistrictOptionBean;
import com.baidu.mapapi.search.bean.result.DisrictResultBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapapi.search.district.DistrictSearch;
import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.MapTypeAdapter;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import defpackage.sb1;
import defpackage.tb1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DistrictSearchHandler extends MethodChannelHandler implements OnGetDistricSearchResultListener {
    private static final String TAG = "DistrictSearchHandler";
    private DistrictSearch mDistrictSearch = DistrictSearch.newInstance();

    public DistrictSearchHandler() {
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        DistrictSearch districtSearch = this.mDistrictSearch;
        if (districtSearch != null) {
            districtSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mDistrictSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("districtSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        DistrictOptionBean districtOptionBean = (DistrictOptionBean) this.mGson.i(strR, DistrictOptionBean.class);
        if (districtOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(districtOptionBean.city)) {
            sendReturnResult(false);
            return;
        }
        DistrictSearchOption districtSearchOption = new DistrictSearchOption();
        districtSearchOption.mCityName = districtOptionBean.city.trim();
        if (!TextUtils.isEmpty(districtOptionBean.district)) {
            districtSearchOption.mDistrictName = districtOptionBean.district.trim();
        }
        DistrictSearch districtSearchNewInstance = DistrictSearch.newInstance();
        districtSearchNewInstance.setOnDistrictSearchListener(this);
        sendReturnResult(districtSearchNewInstance.searchDistrict(districtSearchOption));
    }

    @Override // com.baidu.mapapi.search.district.OnGetDistricSearchResultListener
    public void onGetDistrictResult(DistrictResult districtResult) {
        if (districtResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        DisrictResultBean disrictResultBean = new DisrictResultBean(districtResult);
        sb1 sb1VarB = new tb1().d(new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.DistrictSearchHandler.2
        }.getType(), new MapTypeAdapter()).c().b();
        String strR = sb1VarB.r(disrictResultBean);
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) sb1VarB.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.DistrictSearchHandler.3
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
        methodChannel.invokeMethod(MethodID.BMFDistrictSearchMethodID.DISTRICT_SEARCH, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.DistrictSearchHandler.1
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
