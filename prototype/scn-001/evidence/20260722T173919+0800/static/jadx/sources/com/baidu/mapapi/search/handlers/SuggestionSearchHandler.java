package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.SuggestionOptionBean;
import com.baidu.mapapi.search.bean.result.sugesstion.SuggestionResultBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionResult;
import com.baidu.mapapi.search.sug.SuggestionSearch;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import defpackage.sb1;
import defpackage.tb1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SuggestionSearchHandler extends MethodChannelHandler implements OnGetSuggestionResultListener {
    private static final String TAG = "SuggestionSearchHandler";
    SuggestionSearch mSuggestionSearch = SuggestionSearch.newInstance();

    public SuggestionSearchHandler() {
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        SuggestionSearch suggestionSearch = this.mSuggestionSearch;
        if (suggestionSearch != null) {
            suggestionSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("suggestionSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        sb1 sb1VarB = new tb1().c().b();
        String strR = sb1VarB.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        SuggestionOptionBean suggestionOptionBean = (SuggestionOptionBean) sb1VarB.i(strR, SuggestionOptionBean.class);
        if (suggestionOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(suggestionOptionBean.cityname)) {
            sendReturnResult(false);
            return;
        }
        if (TextUtils.isEmpty(suggestionOptionBean.keyword)) {
            sendReturnResult(false);
            return;
        }
        SuggestionSearchOption suggestionSearchOption = new SuggestionSearchOption();
        suggestionSearchOption.mCity = suggestionOptionBean.cityname.trim();
        suggestionSearchOption.mKeyword = suggestionOptionBean.keyword.trim();
        suggestionSearchOption.mLocation = suggestionOptionBean.location;
        suggestionSearchOption.mCityLimit = Boolean.valueOf(suggestionOptionBean.cityLimit);
        this.mSuggestionSearch.setOnGetSuggestionResultListener(this);
        sendReturnResult(this.mSuggestionSearch.requestSuggestion(suggestionSearchOption));
    }

    @Override // com.baidu.mapapi.search.sug.OnGetSuggestionResultListener
    public void onGetSuggestionResult(SuggestionResult suggestionResult) {
        if (this.mMethodChannel == null) {
            return;
        }
        if (suggestionResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        String strR = this.mGson.r(new SuggestionResultBean(suggestionResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.SuggestionSearchHandler.2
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
        methodChannel.invokeMethod(MethodID.SuggestionMethodID.SUGGESTION_METHOD_NAME, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.SuggestionSearchHandler.1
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
