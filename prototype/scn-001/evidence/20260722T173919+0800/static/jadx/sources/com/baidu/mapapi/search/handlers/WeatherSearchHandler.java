package com.baidu.mapapi.search.handlers;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.MethodChannelManager;
import com.baidu.mapapi.search.MethodID;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.bean.option.WeatherOptionBean;
import com.baidu.mapapi.search.bean.result.weather.WeatherResultBean;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.utils.GsonFactory;
import com.baidu.mapapi.search.utils.ParseErrorCode;
import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherDataType;
import com.baidu.mapapi.search.weather.WeatherResult;
import com.baidu.mapapi.search.weather.WeatherSearch;
import com.baidu.mapapi.search.weather.WeatherSearchOption;
import com.baidu.mapapi.search.weather.WeatherServerType;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.a;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchHandler extends MethodChannelHandler implements OnGetWeatherResultListener {
    private static final String TAG = RecommendStopHandler.class.getSimpleName();
    private WeatherSearch mWeatherSearch;

    public WeatherSearchHandler() {
        WeatherSearch weatherSearchNewInstance = WeatherSearch.newInstance();
        this.mWeatherSearch = weatherSearchNewInstance;
        weatherSearchNewInstance.setWeatherSearchResultListener(this);
        this.mGson = GsonFactory.getInstance().getGson();
        this.mMethodChannel = MethodChannelManager.getInstance().getSearchChannel();
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void destroy() {
        WeatherSearch weatherSearch = this.mWeatherSearch;
        if (weatherSearch != null) {
            weatherSearch.destroy();
        }
    }

    @Override // com.baidu.mapapi.search.handlers.MethodChannelHandler
    public void handleMethodCallResult(MethodCall methodCall, MethodChannel.Result result) {
        super.handleMethodCallResult(methodCall, result);
        if (this.mGson == null || this.mWeatherSearch == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (map == null) {
            sendReturnResult(false);
            return;
        }
        HashMap map2 = (HashMap) map.get("weatherSearchOption");
        if (map2 == null) {
            sendReturnResult(false);
            return;
        }
        String strR = this.mGson.r(map2);
        if (strR == null) {
            sendReturnResult(false);
            return;
        }
        WeatherOptionBean weatherOptionBean = (WeatherOptionBean) this.mGson.i(strR, WeatherOptionBean.class);
        if (weatherOptionBean == null) {
            sendReturnResult(false);
            return;
        }
        WeatherSearchOption weatherSearchOption = new WeatherSearchOption();
        weatherSearchOption.weatherDataType(WeatherDataType.values()[weatherOptionBean.dataType]);
        weatherSearchOption.languageType(LanguageType.values()[weatherOptionBean.languageType]);
        weatherSearchOption.serverType(WeatherServerType.values()[weatherOptionBean.serverType]);
        if (!TextUtils.isEmpty(weatherOptionBean.districtID)) {
            weatherSearchOption.districtID(weatherOptionBean.districtID.trim());
        }
        LatLng latLng = weatherOptionBean.location;
        if (latLng != null) {
            weatherSearchOption.location(latLng);
        }
        sendReturnResult(this.mWeatherSearch.request(weatherSearchOption));
    }

    @Override // com.baidu.mapapi.search.weather.OnGetWeatherResultListener
    public void onGetWeatherResultListener(WeatherResult weatherResult) {
        if (this.mMethodChannel == null) {
            return;
        }
        if (weatherResult == null) {
            sendSearchResult(null, -1);
            return;
        }
        String strR = this.mGson.r(new WeatherResultBean(weatherResult));
        if (TextUtils.isEmpty(strR)) {
            sendSearchResult(null, -1);
            return;
        }
        try {
            HashMap map = (HashMap) this.mGson.j(strR, new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.handlers.WeatherSearchHandler.2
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
        methodChannel.invokeMethod(MethodID.BMFWeatherSearchMethodID.WEATHER_SEARCH, new HashMap<String, Object>(obj, i) { // from class: com.baidu.mapapi.search.handlers.WeatherSearchHandler.1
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
