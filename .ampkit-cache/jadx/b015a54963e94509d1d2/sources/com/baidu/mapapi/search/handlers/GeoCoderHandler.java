package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.bean.option.GeoCodeBean;
import com.baidu.mapapi.search.bean.option.LatLngBean;
import com.baidu.mapapi.search.bean.option.ReverseGeoCodeBean;
import com.baidu.mapapi.search.bean.result.GeoCodeResultBean;
import com.baidu.mapapi.search.bean.result.ReverseGeoCodeResultBean;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.GeoCodeResult;
import com.baidu.mapapi.search.geocode.GeoCoder;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class GeoCoderHandler extends MethodChannelHandler implements OnGetGeoCoderResultListener {
    private static final String Tag = "GeoCoderHandler";

    public GeoCoderHandler() {
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    private void searchGeoCode(MethodCall methodCall, MethodChannel.Result result) {
        GeoCodeBean geoCodeBean;
        GeoCoder geoCoderNewInstance = GeoCoder.newInstance();
        geoCoderNewInstance.setOnGetGeoCodeResultListener(this);
        HashMap map = (HashMap) methodCall.arguments;
        GeoCodeOption geoCodeOption = new GeoCodeOption();
        if (!map.containsKey("geoCodeSearchOption")) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("geoCodeSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (TextUtils.isEmpty(strR)) {
            sendReturnResult(false);
            return;
        }
        try {
            geoCodeBean = (GeoCodeBean) this.mGson.i(strR, GeoCodeBean.class);
        } catch (JsonSyntaxException e) {
            Log.e(Tag, "fromJson error: " + e);
            geoCodeBean = null;
        }
        if (geoCodeBean == null) {
            sendReturnResult(false);
            return;
        }
        String str = geoCodeBean.city;
        String str2 = geoCodeBean.address;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            sendReturnResult(false);
            return;
        }
        geoCodeOption.city(str.trim());
        geoCodeOption.address(str2.trim());
        sendReturnResult(geoCoderNewInstance.geocode(geoCodeOption));
        geoCoderNewInstance.destroy();
    }

    private void searchReverseGeoCode(MethodCall methodCall, MethodChannel.Result result) {
        ReverseGeoCodeBean reverseGeoCodeBean;
        HashMap map = (HashMap) methodCall.arguments;
        if (!map.containsKey("reverseGeoCodeSearchOption")) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("reverseGeoCodeSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (TextUtils.isEmpty(strR)) {
            sendReturnResult(false);
            return;
        }
        try {
            reverseGeoCodeBean = (ReverseGeoCodeBean) this.mGson.i(strR, ReverseGeoCodeBean.class);
        } catch (JsonSyntaxException e) {
            Log.e(Tag, "fromJson error: " + e);
            reverseGeoCodeBean = null;
        }
        if (reverseGeoCodeBean == null) {
            sendReturnResult(false);
            return;
        }
        boolean z = reverseGeoCodeBean.isLatestAdmin;
        LatLng latLng = reverseGeoCodeBean.location;
        int i = reverseGeoCodeBean.pageNum;
        int i2 = reverseGeoCodeBean.pageSize;
        int i3 = reverseGeoCodeBean.radius;
        GeoCoder geoCoderNewInstance = GeoCoder.newInstance();
        geoCoderNewInstance.setOnGetGeoCodeResultListener(this);
        ReverseGeoCodeOption reverseGeoCodeOption = new ReverseGeoCodeOption();
        if (latLng == null) {
            sendReturnResult(false);
            return;
        }
        reverseGeoCodeOption.location(latLng);
        reverseGeoCodeOption.pageNum(i);
        reverseGeoCodeOption.pageSize(i2);
        reverseGeoCodeOption.radius(i3);
        if (z) {
            reverseGeoCodeOption.newVersion(1);
        } else {
            reverseGeoCodeOption.newVersion(0);
        }
        sendReturnResult(geoCoderNewInstance.reverseGeoCode(reverseGeoCodeOption));
        geoCoderNewInstance.destroy();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null) {
            return;
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals(MethodID.BMFGeoAndReverseGeoMethodID.GEO_CODE)) {
            searchGeoCode(methodCall, result);
        } else if (str.equals(MethodID.BMFGeoAndReverseGeoMethodID.REVERSE_GEO_CODE)) {
            searchReverseGeoCode(methodCall, result);
        }
    }

    @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
    public void onGetGeoCodeResult(GeoCodeResult geoCodeResult) {
        HashMap map;
        if (geoCodeResult == null) {
            sendSearchResult(MethodID.BMFGeoAndReverseGeoMethodID.GEO_CODE, null, -1);
            return;
        }
        int errorCode = ParseErrorCode.getInstance().getErrorCode(geoCodeResult.error);
        GeoCodeResultBean geoCodeResultBean = new GeoCodeResultBean();
        geoCodeResultBean.confidence = geoCodeResult.getConfidence();
        geoCodeResultBean.level = geoCodeResult.getLevel();
        LatLng location = geoCodeResult.getLocation();
        if (location != null) {
            geoCodeResultBean.location = new LatLngBean(location.latitude, location.longitude);
        }
        geoCodeResultBean.precise = geoCodeResult.getPrecise();
        geoCodeResultBean.address = geoCodeResult.getAddress();
        try {
            map = (HashMap) this.mGson.j(this.mGson.r(geoCodeResultBean), new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.GeoCoderHandler.2
            }.getType());
        } catch (JsonSyntaxException e) {
            Log.e(Tag, "fromJson error: " + e);
            map = null;
        }
        if (map == null) {
            sendSearchResult(MethodID.BMFGeoAndReverseGeoMethodID.GEO_CODE, null, -1);
        } else {
            sendSearchResult(MethodID.BMFGeoAndReverseGeoMethodID.GEO_CODE, map, errorCode);
        }
    }

    @Override // com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener
    public void onGetReverseGeoCodeResult(ReverseGeoCodeResult reverseGeoCodeResult) {
        HashMap map;
        if (reverseGeoCodeResult == null) {
            sendSearchResult(MethodID.BMFGeoAndReverseGeoMethodID.REVERSE_GEO_CODE, null, -1);
            return;
        }
        int errorCode = ParseErrorCode.getInstance().getErrorCode(reverseGeoCodeResult.error);
        try {
            String strR = this.mGson.r(new ReverseGeoCodeResultBean(reverseGeoCodeResult));
            Log.e(Tag, "resultJson: " + strR);
            map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.GeoCoderHandler.3
            }.getType());
        } catch (JsonSyntaxException e) {
            Log.e(Tag, "fromJson error: " + e);
            map = null;
        }
        if (map == null) {
            sendSearchResult(MethodID.BMFGeoAndReverseGeoMethodID.REVERSE_GEO_CODE, null, -1);
        } else {
            sendSearchResult(MethodID.BMFGeoAndReverseGeoMethodID.REVERSE_GEO_CODE, map, errorCode);
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void sendSearchResult(Object obj, int i) {
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void sendSearchResult(String str, Object obj, int i) {
        MethodChannel methodChannel = this.mMethodChannel;
        if (methodChannel == null) {
            return;
        }
        methodChannel.invokeMethod(str, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.GeoCoderHandler.1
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
