package com.baidu.bmfmap.map.overlayhandler;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.map.PolylineDottedLineType;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PolylineHandler extends OverlayHandler {
    private static final int GEODESIC_LINE = 1;
    private static final int GRADIENT_LINE = 2;
    private static final int SIMPLE_LINE = 0;
    private static final String TAG = "PolylineHandler";
    private final HashMap<String, List<BitmapDescriptor>> mBitmapMap;

    public PolylineHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mBitmapMap = new HashMap<>();
    }

    private boolean addGeodesicPolyLine(Map<String, Object> map) {
        BaiduMap baiduMap = this.mMapController.getBaiduMap();
        if (baiduMap == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("coordinates")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        if (this.mOverlayMap.containsKey(str)) {
            return false;
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<>();
        String str2 = (String) map.get("strokeColor");
        String str3 = (String) map.get("textureImage");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList2.add(str3);
        }
        setOptions(str, map, polylineOptions, null, arrayList, arrayList2, 1);
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(polylineOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putStringArrayList("textures", arrayList2);
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return true;
    }

    private boolean addGradientPolyLine(Map<String, Object> map) {
        BaiduMap baiduMap = this.mMapController.getBaiduMap();
        if (baiduMap == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("coordinates")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        if (this.mOverlayMap.containsKey(str)) {
            return false;
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList<Integer> arrayList = (ArrayList) map.get("indexs");
        setOptions(str, map, polylineOptions, arrayList, (ArrayList) map.get("colors"), null, 2);
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(polylineOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putIntegerArrayList("indexs", arrayList);
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return true;
    }

    private boolean addPolyLine(Map<String, Object> map) {
        BaiduMap baiduMap = this.mMapController.getBaiduMap();
        if (baiduMap == null) {
            return false;
        }
        if (!map.containsKey("id") || !map.containsKey("coordinates") || !map.containsKey("indexs")) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument does not contain");
            }
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "id is null");
            }
            return false;
        }
        if (this.mOverlayMap.containsKey(str)) {
            return false;
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList<Integer> arrayList = (ArrayList) map.get("indexs");
        List<String> list = (ArrayList) map.get("colors");
        ArrayList<String> arrayList2 = (ArrayList) map.get("textures");
        setOptions(str, map, polylineOptions, arrayList, list, arrayList2, 0);
        HashMap map2 = map.containsKey("customMap") ? (HashMap) map.get("customMap") : null;
        Overlay overlayAddOverlay = baiduMap.addOverlay(polylineOptions);
        if (overlayAddOverlay == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putIntegerArrayList("indexs", arrayList);
        bundle.putStringArrayList("textures", arrayList2);
        if (map2 != null && map2.size() > 0) {
            bundle.putSerializable("customMap", map2);
        }
        overlayAddOverlay.setExtraInfo(bundle);
        this.mOverlayMap.put(str, overlayAddOverlay);
        this.mMapController.mOverlayIdMap.put(str, overlayAddOverlay);
        return true;
    }

    private void clearTextureBitMap(String str) {
        List<BitmapDescriptor> list;
        if (TextUtils.isEmpty(str) || (list = this.mBitmapMap.get(str)) == null) {
            return;
        }
        for (BitmapDescriptor bitmapDescriptor : list) {
            if (bitmapDescriptor != null) {
                bitmapDescriptor.recycle();
            }
        }
        this.mBitmapMap.remove(str);
    }

    private List<Integer> correctColors(List<Integer> list, List<Integer> list2, int i) {
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            if (num.intValue() < list2.size()) {
                arrayList.add(num);
            } else {
                arrayList.add(Integer.valueOf(list2.size() - 1));
            }
        }
        int size = arrayList.size();
        int iIntValue = ((Integer) arrayList.get(size - 1)).intValue();
        int i2 = i - 1;
        if (size < i2) {
            while (size < i2) {
                arrayList.add(Integer.valueOf(iIntValue));
                size++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList2.add(list2.get(((Integer) arrayList.get(i3)).intValue()));
        }
        return arrayList2;
    }

    private void setLineCapType(Map<String, Object> map, PolylineOptions polylineOptions) {
        Integer num;
        if (map == null || polylineOptions == null || (num = (Integer) new TypeConverter().getValue(map, "lineCapType")) == null || num.intValue() < 0 || num.intValue() > PolylineOptions.LineCapType.values().length) {
            return;
        }
        polylineOptions.lineCapType(PolylineOptions.LineCapType.values()[num.intValue()]);
    }

    private void setLineDashType(Map<String, Object> map, PolylineOptions polylineOptions) {
        Integer num;
        if (map == null || polylineOptions == null || (num = (Integer) new TypeConverter().getValue(map, "lineDashType")) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            polylineOptions.dottedLineType(PolylineDottedLineType.DOTTED_LINE_SQUARE);
        } else {
            if (iIntValue != 2) {
                return;
            }
            polylineOptions.dottedLineType(PolylineDottedLineType.DOTTED_LINE_CIRCLE);
        }
    }

    private void setLineDirectionCross180Type(Map<String, Object> map, PolylineOptions polylineOptions) {
        Integer num;
        if (map == null || polylineOptions == null || (num = (Integer) new TypeConverter().getValue(map, "lineDirectionCross180")) == null || num.intValue() < 0 || num.intValue() > PolylineOptions.LineDirectionCross180.values().length) {
            return;
        }
        polylineOptions.lineDirectionCross180(PolylineOptions.LineDirectionCross180.values()[num.intValue()]);
    }

    private void setLineJoinType(Map<String, Object> map, PolylineOptions polylineOptions) {
        Integer num;
        if (map == null || polylineOptions == null || (num = (Integer) new TypeConverter().getValue(map, "lineJoinType")) == null || num.intValue() < 0 || num.intValue() > PolylineOptions.LineJoinType.values().length) {
            return;
        }
        polylineOptions.lineJoinType(PolylineOptions.LineJoinType.values()[num.intValue()]);
    }

    private boolean setOptions(String str, Map<String, Object> map, PolylineOptions polylineOptions, List<Integer> list, List<String> list2, List<String> list3, int i) {
        List<BitmapDescriptor> icons;
        List<Integer> colors;
        if (map == null || polylineOptions == null || ((i == 0 || i == 2) && list == null)) {
            return false;
        }
        if ((list2 != null && list2.size() > 0) || (list3 != null && list3.size() > 0)) {
            List<LatLng> listMapToLatlngs = FlutterDataConveter.mapToLatlngs((List) map.get("coordinates"));
            if (listMapToLatlngs == null) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "latLngList is null");
                }
                return false;
            }
            polylineOptions.points(listMapToLatlngs);
            Integer num = (Integer) new TypeConverter().getValue(map, MediaFormat.KEY_WIDTH);
            if (num != null) {
                polylineOptions.width(num.intValue());
            }
            Boolean bool = (Boolean) new TypeConverter().getValue(map, "clickable");
            if (bool != null) {
                polylineOptions.clickable(bool.booleanValue());
            }
            Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "isKeepScale");
            if (bool2 != null) {
                polylineOptions.keepScale(bool2.booleanValue());
            }
            Boolean bool3 = (Boolean) new TypeConverter().getValue(map, "isFocus");
            if (bool3 != null) {
                polylineOptions.focus(bool3.booleanValue());
            }
            Integer num2 = (Integer) new TypeConverter().getValue(map, "zIndex");
            if (num2 != null) {
                polylineOptions.zIndex(num2.intValue());
            }
            Boolean bool4 = (Boolean) new TypeConverter().getValue(map, MapBundleKey.MapObjKey.OBJ_SL_VISI);
            if (bool4 != null) {
                polylineOptions.visible(bool4.booleanValue());
            }
            Boolean bool5 = (Boolean) new TypeConverter().getValue(map, "isThined");
            if (bool5 != null) {
                polylineOptions.isThined(bool5.booleanValue());
            }
            Boolean bool6 = (Boolean) new TypeConverter().getValue(map, "dottedLine");
            if (bool6 != null) {
                polylineOptions.dottedLine(bool6.booleanValue());
            }
            if (list2 != null && list2.size() > 0 && (colors = FlutterDataConveter.getColors(list2)) != null) {
                if (colors.size() == 1) {
                    polylineOptions.color(colors.get(0).intValue());
                } else {
                    polylineOptions.colorsValues(correctColors(list, colors, listMapToLatlngs.size()));
                }
            }
            if ((list2 == null || list2.size() <= 0) && list3 != null && list3.size() > 0 && (icons = FlutterDataConveter.getIcons(list3)) != null) {
                if (icons.size() == 1) {
                    polylineOptions.customTexture(icons.get(0));
                } else {
                    polylineOptions.textureIndex(list);
                    polylineOptions.customTextureList(icons);
                }
                clearTextureBitMap(str);
                this.mBitmapMap.put(str, icons);
            }
            setLineDashType(map, polylineOptions);
            setLineCapType(map, polylineOptions);
            setLineJoinType(map, polylineOptions);
            setLineDirectionCross180Type(map, polylineOptions);
            if (i == 1) {
                polylineOptions.isGeodesic(true);
            } else if (i == 2) {
                polylineOptions.isGradient(true);
            }
            Integer num3 = (Integer) new TypeConverter().getValue(map, "lineBloomMode");
            if (num3 != null) {
                polylineOptions.bloomType(PolylineOptions.LineBloomType.values()[num3.intValue()]);
            }
            Double d = (Double) new TypeConverter().getValue(map, "lineBloomWidth");
            if (d != null) {
                polylineOptions.bloomWidth(d.intValue());
            }
            Double d2 = (Double) new TypeConverter().getValue(map, "lineBloomAlpha");
            if (d2 != null) {
                polylineOptions.bloomAlpha(d2.intValue());
            }
            Double d3 = (Double) new TypeConverter().getValue(map, "lineBloomGradientASPeed");
            if (d3 != null) {
                polylineOptions.setBloomGradientASpeed(d3.floatValue());
            }
            Integer num4 = (Integer) new TypeConverter().getValue(map, "lineBloomBlurTimes");
            if (num4 != null) {
                polylineOptions.setBloomBlurTimes(num4.intValue());
            }
            return true;
        }
        return false;
    }

    private boolean updateColors(Map<String, Object> map, Polyline polyline) {
        List<Integer> listCorrectColors;
        List list = (List) new TypeConverter().getValue(map, "value");
        List<Integer> list2 = (List) new TypeConverter().getValue(map, "indexs");
        List<LatLng> points = polyline.getPoints();
        if (list == null || list.size() <= 0 || list2 == null || list2.size() <= 0 || points == null || points.size() <= 0 || (listCorrectColors = correctColors(list2, FlutterDataConveter.getColors(list), points.size())) == null) {
            return false;
        }
        if (listCorrectColors.size() == 1) {
            polyline.setColor(listCorrectColors.get(0).intValue());
        } else {
            int[] iArr = new int[listCorrectColors.size()];
            for (int i = 0; i < listCorrectColors.size(); i++) {
                iArr[i] = listCorrectColors.get(i).intValue();
            }
            polyline.setColorList(iArr);
        }
        polyline.setPoints(points);
        return true;
    }

    private boolean updateCoordinates(Map<String, Object> map, Polyline polyline) {
        List<LatLng> listMapToLatlngs;
        List list = (List) new TypeConverter().getValue(map, "value");
        if (list == null || (listMapToLatlngs = FlutterDataConveter.mapToLatlngs(list)) == null) {
            return false;
        }
        polyline.setPoints(listMapToLatlngs);
        return true;
    }

    private boolean updateGeodesicLineMember(Map<String, Object> map) {
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController != null && bMFMapController.mOverlayIdMap != null) {
            String str = (String) new TypeConverter().getValue(map, "id");
            if (TextUtils.isEmpty(str)) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "id is null");
                }
                return false;
            }
            if (((Polyline) this.mMapController.mOverlayIdMap.get(str)) == null) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "polyline is null");
                }
                return false;
            }
            String str2 = (String) new TypeConverter().getValue(map, "member");
            if (TextUtils.isEmpty(str2)) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "member is null");
                }
                return false;
            }
            if (new TypeConverter().getValue(map, "value") == null) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(TAG, "argument does not contain");
                }
                return false;
            }
            str2.hashCode();
        }
        return false;
    }

    private boolean updateIndexs(Map<String, Object> map, Polyline polyline) {
        List list = (List) new TypeConverter().getValue(map, "value");
        if (list == null) {
            return false;
        }
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = ((Integer) list.get(i)).intValue();
        }
        polyline.setIndexs(iArr);
        List<LatLng> points = polyline.getPoints();
        if (points == null) {
            return true;
        }
        polyline.setPoints(points);
        return true;
    }

    private boolean updateLineCapType(Map<String, Object> map, Polyline polyline) {
        Integer num = (Integer) new TypeConverter().getValue(map, "value");
        if (num == null || num.intValue() < 0 || num.intValue() > PolylineOptions.LineCapType.values().length) {
            return false;
        }
        polyline.setLineCapType(PolylineOptions.LineCapType.values()[num.intValue()]);
        return true;
    }

    private boolean updateLineDashType(Map<String, Object> map, Polyline polyline) {
        Integer num = (Integer) new TypeConverter().getValue(map, "value");
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            polyline.setDottedLineType(PolylineDottedLineType.DOTTED_LINE_SQUARE);
        } else if (iIntValue == 2) {
            polyline.setDottedLineType(PolylineDottedLineType.DOTTED_LINE_CIRCLE);
        }
        return true;
    }

    private boolean updateLineDirectionCross180Type(Map<String, Object> map, Polyline polyline) {
        Integer num = (Integer) new TypeConverter().getValue(map, "value");
        if (num == null || num.intValue() < 0 || num.intValue() > PolylineOptions.LineDirectionCross180.values().length) {
            return false;
        }
        polyline.setLineDirectionCross180(PolylineOptions.LineDirectionCross180.values()[num.intValue()]);
        return true;
    }

    private boolean updateLineJoinType(Map<String, Object> map, Polyline polyline) {
        Integer num = (Integer) new TypeConverter().getValue(map, "value");
        if (num == null || num.intValue() < 0 || num.intValue() > PolylineOptions.LineJoinType.values().length) {
            return false;
        }
        polyline.setLineJoinType(PolylineOptions.LineJoinType.values()[num.intValue()]);
        return true;
    }

    private boolean updateLineStrokeColor(Map<String, Object> map, Polyline polyline) {
        Integer color;
        String str = (String) new TypeConverter().getValue(map, "value");
        if (TextUtils.isEmpty(str) || (color = FlutterDataConveter.getColor(str)) == null) {
            return false;
        }
        polyline.setColor(color.intValue());
        return true;
    }

    private boolean updateLineTextureImager(Map<String, Object> map, Polyline polyline) {
        BitmapDescriptor icon;
        String str = (String) new TypeConverter().getValue(map, "value");
        if (TextUtils.isEmpty(str) || (icon = FlutterDataConveter.getIcon(str)) == null) {
            return false;
        }
        polyline.setTexture(icon);
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private boolean updateMember(Map<String, Object> map, int i) {
        Polyline polyline;
        if (map == null) {
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str) || !this.mOverlayMap.containsKey(str) || (polyline = (Polyline) this.mOverlayMap.get(str)) == null) {
            return false;
        }
        String str2 = (String) new TypeConverter().getValue(map, "member");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.hashCode();
        byte b2 = -1;
        switch (str2.hashCode()) {
            case -1964681502:
                if (str2.equals("clickable")) {
                    b2 = 0;
                }
                break;
            case -1523983104:
                if (str2.equals("textureImage")) {
                    b2 = 1;
                }
                break;
            case -1354842768:
                if (str2.equals("colors")) {
                    b2 = 2;
                }
                break;
            case -1184239135:
                if (str2.equals("indexs")) {
                    b2 = 3;
                }
                break;
            case -1002647880:
                if (str2.equals("textures")) {
                    b2 = 4;
                }
                break;
            case -731417480:
                if (str2.equals("zIndex")) {
                    b2 = 5;
                }
                break;
            case -580740421:
                if (str2.equals("isKeepScale")) {
                    b2 = 6;
                }
                break;
            case -496509774:
                if (str2.equals("lineBloomMode")) {
                    b2 = 7;
                }
                break;
            case -226773979:
                if (str2.equals("lineBloomGradientASPeed")) {
                    b2 = 8;
                }
                break;
            case -200668478:
                if (str2.equals("isThined")) {
                    b2 = 9;
                }
                break;
            case 113126854:
                if (str2.equals(MediaFormat.KEY_WIDTH)) {
                    b2 = 10;
                }
                break;
            case 466743410:
                if (str2.equals(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                    b2 = 11;
                }
                break;
            case 664141168:
                if (str2.equals("lineBloomBlurTimes")) {
                    b2 = 12;
                }
                break;
            case 880327168:
                if (str2.equals("lineDashType")) {
                    b2 = ei.k;
                }
                break;
            case 938678168:
                if (str2.equals("lineCapType")) {
                    b2 = ei.l;
                }
                break;
            case 1064677812:
                if (str2.equals("lineDirectionCross180")) {
                    b2 = ei.m;
                }
                break;
            case 1776906287:
                if (str2.equals("lineBloomAlpha")) {
                    b2 = 16;
                }
                break;
            case 1797123223:
                if (str2.equals("lineBloomWidth")) {
                    b2 = 17;
                }
                break;
            case 1871919611:
                if (str2.equals("coordinates")) {
                    b2 = 18;
                }
                break;
            case 1905781771:
                if (str2.equals("strokeColor")) {
                    b2 = 19;
                }
                break;
            case 1924548926:
                if (str2.equals("dottedLine")) {
                    b2 = 20;
                }
                break;
            case 2006653848:
                if (str2.equals("lineJoinType")) {
                    b2 = 21;
                }
                break;
            case 2059010510:
                if (str2.equals("isFocus")) {
                    b2 = 22;
                }
                break;
        }
        switch (b2) {
            case 0:
                Boolean bool = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool == null) {
                    return false;
                }
                polyline.setClickable(bool.booleanValue());
                return true;
            case 1:
                return updateLineTextureImager(map, polyline);
            case 2:
                return updateColors(map, polyline);
            case 3:
                return updateIndexs(map, polyline);
            case 4:
                return updateTextures(map, polyline);
            case 5:
                Integer num = (Integer) new TypeConverter().getValue(map, "value");
                if (num == null) {
                    return false;
                }
                polyline.setZIndex(num.intValue());
                return true;
            case 6:
                Boolean bool2 = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool2 == null) {
                    return false;
                }
                polyline.setIsKeepScale(bool2.booleanValue());
                return true;
            case 7:
                Integer num2 = (Integer) new TypeConverter().getValue(map, "value");
                if (num2 == null) {
                    return false;
                }
                polyline.setLineBloomType(PolylineOptions.LineBloomType.values()[num2.intValue()]);
                return true;
            case 8:
                Double d = (Double) new TypeConverter().getValue(map, "value");
                if (d == null) {
                    return false;
                }
                polyline.setBloomGradientASpeed(d.floatValue());
                return true;
            case 9:
                Boolean bool3 = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool3 == null) {
                    return false;
                }
                polyline.setThined(bool3.booleanValue());
                return true;
            case 10:
                Integer num3 = (Integer) new TypeConverter().getValue(map, "value");
                if (num3 == null) {
                    return false;
                }
                polyline.setWidth(num3.intValue());
                return true;
            case 11:
                Boolean bool4 = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool4 == null) {
                    return false;
                }
                polyline.setVisible(bool4.booleanValue());
                return true;
            case 12:
                Integer num4 = (Integer) new TypeConverter().getValue(map, "value");
                if (num4 == null) {
                    return false;
                }
                polyline.setBloomBlurTimes(num4.intValue());
                return true;
            case 13:
                if (i == 1) {
                    polyline.setDottedLine(true);
                }
                return updateLineDashType(map, polyline);
            case 14:
                return updateLineCapType(map, polyline);
            case 15:
                return updateLineDirectionCross180Type(map, polyline);
            case 16:
                Double d2 = (Double) new TypeConverter().getValue(map, "value");
                if (d2 == null) {
                    return false;
                }
                polyline.setBloomAlpha(d2.intValue());
                return true;
            case 17:
                Double d3 = (Double) new TypeConverter().getValue(map, "value");
                if (d3 == null) {
                    return false;
                }
                polyline.setBloomWidth(d3.intValue());
                return true;
            case 18:
                return updateCoordinates(map, polyline);
            case 19:
                return updateLineStrokeColor(map, polyline);
            case 20:
                Boolean bool5 = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool5 == null) {
                    return false;
                }
                polyline.setDottedLine(bool5.booleanValue());
                return true;
            case 21:
                return updateLineJoinType(map, polyline);
            case 22:
                Boolean bool6 = (Boolean) new TypeConverter().getValue(map, "value");
                if (bool6 == null) {
                    return false;
                }
                polyline.setFocus(bool6.booleanValue());
                return true;
            default:
                return false;
        }
    }

    private boolean updateTextures(Map<String, Object> map, Polyline polyline) {
        List<BitmapDescriptor> icons;
        List list = (List) new TypeConverter().getValue(map, "value");
        if (list == null || list.size() <= 0 || (icons = FlutterDataConveter.getIcons(list)) == null) {
            return false;
        }
        if (icons.size() == 1) {
            polyline.setTexture(icons.get(0));
        } else {
            polyline.setTextureList(icons);
        }
        List<LatLng> points = polyline.getPoints();
        if (points != null) {
            polyline.setPoints(points);
        }
        String string = polyline.getExtraInfo().getString("id");
        clearTextureBitMap(string);
        this.mBitmapMap.put(string, icons);
        return true;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean() {
        super.clean();
        for (List<BitmapDescriptor> list : this.mBitmapMap.values()) {
            if (list != null) {
                for (BitmapDescriptor bitmapDescriptor : list) {
                    if (bitmapDescriptor != null) {
                        bitmapDescriptor.recycle();
                    }
                }
            }
        }
        this.mBitmapMap.clear();
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean zUpdateMember;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCall enter");
        }
        if (result == null) {
            return;
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.success(Boolean.FALSE);
            return;
        }
        String str = methodCall.method;
        str.hashCode();
        zUpdateMember = false;
        switch (str) {
            case "flutter_bmfmap/overlay/updateGradientLinMember":
                zUpdateMember = updateMember(map, 2);
                break;
            case "flutter_bmfmap/overlay/updateGeodesicLineMember":
                zUpdateMember = updateMember(map, 1);
                break;
            case "flutter_bmfmap/overlay/addPolyline":
                zUpdateMember = addPolyLine(map);
                break;
            case "flutter_bmfmap/overlay/updatePolylineMember":
                zUpdateMember = updateMember(map, 0);
                break;
            case "flutter_bmfmap/overlay/addGradientLine":
                zUpdateMember = addGradientPolyLine(map);
                break;
            case "flutter_bmfmap/overlay/addGeodesicLine":
                zUpdateMember = addGeodesicPolyLine(map);
                break;
        }
        result.success(Boolean.valueOf(zUpdateMember));
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void clean(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.clean(str);
        List<BitmapDescriptor> list = this.mBitmapMap.get(str);
        if (list == null) {
            return;
        }
        for (BitmapDescriptor bitmapDescriptor : list) {
            if (bitmapDescriptor != null) {
                bitmapDescriptor.recycle();
            }
        }
        this.mBitmapMap.remove(str);
    }
}
