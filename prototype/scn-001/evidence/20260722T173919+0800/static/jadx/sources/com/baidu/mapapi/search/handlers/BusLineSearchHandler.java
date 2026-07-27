package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.BuslineOptionBean;
import com.baidu.mapapi.search.bean.result.busline.BusLineResultBean;
import com.baidu.mapapi.search.busline.BusLineResult;
import com.baidu.mapapi.search.busline.BusLineSearch;
import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class BusLineSearchHandler extends MethodChannelHandler implements OnGetBusLineSearchResultListener {
    private static final String TAG = "BusLineSearchHandler";
    private BusLineSearch mBusLineSearch = BusLineSearch.newInstance();

    public BusLineSearchHandler() {
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        BusLineSearch busLineSearch = this.mBusLineSearch;
        if (busLineSearch != null) {
            busLineSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mBusLineSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("busLineSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        BuslineOptionBean buslineOptionBean = (BuslineOptionBean) this.mGson.i(strR, BuslineOptionBean.class);
        if (buslineOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(buslineOptionBean.city)) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(buslineOptionBean.busLineUid)) {
            sendReturnResult(false);
            return;
        }
        BusLineSearchOption busLineSearchOption = new BusLineSearchOption();
        busLineSearchOption.mCity = buslineOptionBean.city.trim();
        busLineSearchOption.mUid = buslineOptionBean.busLineUid.trim();
        this.mBusLineSearch.setOnGetBusLineSearchResultListener(this);
        sendReturnResult(this.mBusLineSearch.searchBusLine(busLineSearchOption));
    }

    @Override // com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener
    public void onGetBusLineResult(BusLineResult busLineResult) {
        if (busLineResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        String strR = this.mGson.r(new BusLineResultBean(busLineResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.BusLineSearchHandler.2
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
        methodChannel.invokeMethod(MethodID.BuslineSearchMethodID.BUSLINE_SEARCH, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.BusLineSearchHandler.1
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
