package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.RecommendOptionBean;
import com.baidu.mapapi.search.bean.result.recommend.RecommendStopBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener;
import com.baidu.mapapi.search.recommendstop.RecommendStopResult;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearch;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecommendStopHandler extends MethodChannelHandler implements OnGetRecommendStopResultListener {
    private static final String TAG = "RecommendStopHandler";
    private RecommendStopSearch mRecommendStopSearch;

    public RecommendStopHandler() {
        RecommendStopSearch recommendStopSearchNewInstance = RecommendStopSearch.newInstance();
        this.mRecommendStopSearch = recommendStopSearchNewInstance;
        recommendStopSearchNewInstance.setOnGetRecommendStopResultListener(this);
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        RecommendStopSearch recommendStopSearch = this.mRecommendStopSearch;
        if (recommendStopSearch != null) {
            recommendStopSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mRecommendStopSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("recommendStopSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        RecommendOptionBean recommendOptionBean = (RecommendOptionBean) this.mGson.i(strR, RecommendOptionBean.class);
        if (recommendOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        RecommendStopSearchOption recommendStopSearchOption = new RecommendStopSearchOption();
        recommendStopSearchOption.location(recommendOptionBean.location);
        recommendStopSearchOption.setNeedStationInfo(recommendOptionBean.isNeedStationInfo);
        sendReturnResult(this.mRecommendStopSearch.requestRecommendStop(recommendStopSearchOption));
    }

    @Override // com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener
    public void onGetRecommendStopResult(RecommendStopResult recommendStopResult) {
        if (this.mMethodChannel == null) {
            return;
        }
        if (recommendStopResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        String strR = this.mGson.r(new RecommendStopBean(recommendStopResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.RecommendStopHandler.2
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
        methodChannel.invokeMethod(MethodID.BMFRecommendStopSearchMethodID.RECOMMEND_STOP_SEARCH, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.RecommendStopHandler.1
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
