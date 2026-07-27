package com.baidu.bmfmap.map.overlayhandler;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.Text;
import com.baidu.mapapi.map.TextOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TextHandler extends OverlayHandler {
    private static final String TAG = "TextHandler";

    public TextHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    private void setTextOptions(Map<String, Object> map, TextOptions textOptions) {
        if (map == null || textOptions == null) {
            return;
        }
        String str = (String) new TypeConverter().getValue(map, "bgColor");
        if (!TextUtils.isEmpty(str)) {
            textOptions.bgColor(FlutterDataConveter.strColorToInteger(str));
        }
        String str2 = (String) new TypeConverter().getValue(map, "fontColor");
        if (!TextUtils.isEmpty(str2)) {
            textOptions.fontColor(FlutterDataConveter.strColorToInteger(str2));
        }
        Integer num = (Integer) new TypeConverter().getValue(map, "fontSize");
        if (num != null) {
            textOptions.fontSize(num.intValue());
        }
        Integer num2 = (Integer) new TypeConverter().getValue(map, "alignX");
        Integer num3 = (Integer) new TypeConverter().getValue(map, "alignY");
        if (num2 != null && num3 != null) {
            textOptions.align(num2.intValue(), num3.intValue());
        }
        Double d = (Double) new TypeConverter().getValue(map, "rotate");
        if (d != null) {
            textOptions.rotate(d.floatValue());
        }
        Integer num4 = (Integer) new TypeConverter().getValue(map, "zIndex");
        if (num4 != null) {
            textOptions.zIndex(num4.intValue());
        }
        Boolean bool = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
        if (bool != null) {
            textOptions.visible(bool.booleanValue());
        }
        Map<String, Object> map2 = (Map) new TypeConverter().getValue(map, "typeFace");
        if (map2 != null) {
            String str3 = (String) new TypeConverter().getValue(map2, "familyName");
            Integer num5 = (Integer) new TypeConverter().getValue(map2, "textStype");
            if (TextUtils.isEmpty(str3) || num5.intValue() < 0 || num5.intValue() > 4) {
                return;
            }
            textOptions.typeface(Typeface.create(str3, num5.intValue()));
        }
    }

    private boolean updateMember(Map<String, Object> map) {
        HashMap<String, Overlay> map2;
        Text text;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || (map2 = this.mOverlayMap) == null || !map2.containsKey(str) || (text = (Text) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.hashCode();
        switch (str2) {
            case "fontColor":
                String str3 = (String) map.get("value");
                if (TextUtils.isEmpty(str3)) {
                    return false;
                }
                text.setFontColor(FlutterDataConveter.strColorToInteger(str3));
                return true;
            case "rotate":
                Double d = (Double) map.get("value");
                if (d == null) {
                    return false;
                }
                text.setRotate(d.floatValue());
                return true;
            case "typeFace":
                Map map3 = (Map) map.get("value");
                if (map3 == null) {
                    return false;
                }
                String str4 = (String) map3.get("familyName");
                Integer num = (Integer) map3.get("textStype");
                if (TextUtils.isEmpty(str4) || num.intValue() < 0 || num.intValue() > 4) {
                    return false;
                }
                text.setTypeface(Typeface.create(str4, num.intValue()));
                return true;
            case "bgColor":
                String str5 = (String) map.get("value");
                if (TextUtils.isEmpty(str5)) {
                    return false;
                }
                text.setBgColor(FlutterDataConveter.strColorToInteger(str5));
                return true;
            case "text":
                String str6 = (String) map.get("value");
                if (str6 == null) {
                    return false;
                }
                text.setText(str6);
                return true;
            case "align":
                Integer num2 = (Integer) map.get("alignX");
                Integer num3 = (Integer) map.get("alignY");
                if (num2 == null || num3 == null) {
                    return false;
                }
                text.setAlign(num2.intValue(), num3.intValue());
                return true;
            case "fontSize":
                Integer num4 = (Integer) map.get("value");
                if (num4 == null) {
                    return false;
                }
                text.setFontSize(num4.intValue());
                return true;
            case "visible":
                Boolean bool = (Boolean) map.get("value");
                if (bool == null) {
                    return false;
                }
                text.setVisible(bool.booleanValue());
                return true;
            case "position":
                LatLng latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map.get("value"));
                if (latLngMapToLatlng == null) {
                    return false;
                }
                text.setPosition(latLngMapToLatlng);
                return true;
            default:
                return false;
        }
    }

    public boolean addText(Map<String, Object> map) {
        BaiduMap baiduMap;
        LatLng latLngMapToLatlng;
        if (map == null || this.mBaiduMap == null || (baiduMap = this.mMapController.getBaiduMap()) == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("text") || !map.containsKey("position")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain" + map.toString());
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || this.mOverlayMap.containsKey(str)) {
            return false;
        }
        TextOptions textOptions = new TextOptions();
        Object obj = map.get("position");
        if (obj != null && (latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) obj)) != null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "pos");
            }
            textOptions.position(latLngMapToLatlng);
        }
        String str2 = (String) new TypeConverter().getValue(map, "text");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        textOptions.text(str2);
        setTextOptions(map, textOptions);
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(textOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return true;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        super.clean();
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCall enter");
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
        } else {
            String str = methodCall.method;
            str.hashCode();
            result.success(Boolean.valueOf(!str.equals(Constants.MethodProtocol.TextProtocol.sMapUpdateTextMemberMethod) ? !str.equals(Constants.MethodProtocol.TextProtocol.sMapAddTextMethod) ? false : addText(map) : updateMember(map)));
        }
    }
}
