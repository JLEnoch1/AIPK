package com.baidu.bmfmap.map;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.baidu.bmfmap.cluster.listener.ClusterMapStatusChangeListener;
import com.baidu.bmfmap.cluster.listener.ClusterMarkerClickListener;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.MapTaskManager;
import com.baidu.bmfmap.utils.ThreadPoolUtil;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.mapapi.map.Arc;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.Building;
import com.baidu.mapapi.map.Building3DListener;
import com.baidu.mapapi.map.Circle;
import com.baidu.mapapi.map.GroundOverlay;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapPoi;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MultiPoint;
import com.baidu.mapapi.map.MultiPointItem;
import com.baidu.mapapi.map.Polygon;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.agoo.a.a.b;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class MapListener implements BaiduMap.OnMapClickListener, BaiduMap.OnMapLoadedCallback, BaiduMap.OnMapStatusChangeListener, BaiduMap.OnMapRenderCallback, BaiduMap.OnMapDrawFrameCallback, BaiduMap.OnBaseIndoorMapListener, BaiduMap.OnMarkerClickListener, BaiduMap.OnPolylineClickListener, BaiduMap.OnMapDoubleClickListener, BaiduMap.OnMapLongClickListener, BaiduMap.OnMarkerDragListener, BaiduMap.OnMapRenderValidDataListener, BaiduMap.OnMyLocationClickListener, BaiduMap.OnMultiPointClickListener, BaiduMap.OnHeatMapDrawFrameCallBack, BaiduMap.OnCircleClickListener, BaiduMap.OnPolygonClickListener, BaiduMap.OnGroundOverlayClickListener, BaiduMap.OnArcClickListener, Building3DListener {
    private static final int DRAW_FRAME_MESSAGE = 0;
    private static final int FRAME_INDEX_MESSAGE = 1;
    private static final String TAG = "MapListener";
    private BaiduMap mBaiduMap;
    private ClusterMapStatusChangeListener mClusterMapStatusChangeListener;
    private ClusterMarkerClickListener mClusterMarkerClickListener;
    private final Handler mHandler = new Handler() { // from class: com.baidu.bmfmap.map.MapListener.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message != null && message.what == 0) {
                if (message.obj != null) {
                    MapListener.this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapOnDrawMapFrameCallback, (HashMap) message.obj);
                }
            } else {
                if (message == null || message.what != 1 || message.obj == null) {
                    return;
                }
                MapListener.this.mMethodChannel.invokeMethod(Constants.MethodProtocol.HeatMapProtocol.sHeatMapFrameAnimationIndexCallbackMethod, (HashMap) message.obj);
            }
        }
    };
    private MethodChannel mMethodChannel;
    private int mReason;

    private enum OverlayType {
        None,
        Text,
        Ground,
        Arcline,
        Circle,
        Polyline,
        Polygon,
        MultiPoint,
        Prism,
        ThreeDModel,
        GradientLine
    }

    public MapListener(FlutterMapViewWrapper flutterMapViewWrapper, MethodChannel methodChannel) {
        this.mMethodChannel = methodChannel;
        if (flutterMapViewWrapper == null) {
            return;
        }
        this.mBaiduMap = flutterMapViewWrapper.getBaiduMap();
    }

    private HashMap arcLineClick(Arc arc) {
        Bundle extraInfo;
        if (arc == null || (extraInfo = arc.getExtraInfo()) == null) {
            return null;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", string);
        map.put("zIndex", Integer.valueOf(arc.getZIndex()));
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, Boolean.valueOf(arc.isVisible()));
        if (arc.getStartPoint() == null || arc.getMiddlePoint() == null || arc.getEndPoint() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(arc.getStartPoint());
        arrayList.add(arc.getMiddlePoint());
        arrayList.add(arc.getEndPoint());
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            HashMap map2 = new HashMap();
            map2.put("latitude", Double.valueOf(((LatLng) arrayList.get(i)).latitude));
            map2.put("longitude", Double.valueOf(((LatLng) arrayList.get(i)).longitude));
            arrayList2.add(map2);
        }
        map.put("coordinates", arrayList2);
        map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(arc.getWidth()));
        map.put(RemoteMessageConst.Notification.COLOR, Integer.toHexString(arc.getColor()));
        map.put("lineDashType", 0);
        map.put("clickable", Boolean.valueOf(arc.isClickable()));
        HashMap map3 = (HashMap) extraInfo.getSerializable("customMap");
        if (map3 != null && map3.size() > 0) {
            map.put("customMap", map3);
        }
        return map;
    }

    private HashMap circleClick(Circle circle) {
        Bundle extraInfo;
        if (circle == null || (extraInfo = circle.getExtraInfo()) == null) {
            return null;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", string);
        map.put("zIndex", Integer.valueOf(circle.getZIndex()));
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, Boolean.valueOf(circle.isVisible()));
        HashMap map2 = new HashMap();
        map2.put("latitude", Double.valueOf(circle.getCenter().latitude));
        map2.put("longitude", Double.valueOf(circle.getCenter().longitude));
        map.put("center", map2);
        map.put("radius", Double.valueOf(circle.getRadius()));
        map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(circle.getStroke().strokeWidth));
        map.put("strokeColor", Integer.toHexString(circle.getStroke().color));
        map.put("fillColor", Integer.toHexString(circle.getFillColor()));
        map.put("lineDashType", Integer.valueOf(circle.getDottedStrokeType()));
        map.put("clickable", Boolean.valueOf(circle.isClickable()));
        HashMap map3 = (HashMap) extraInfo.getSerializable("customMap");
        if (map3 != null && map3.size() > 0) {
            map.put("customMap", map3);
        }
        return map;
    }

    private Map<String, Object> createMarkerMap(Marker marker) {
        if (marker == null) {
            return null;
        }
        Bundle extraInfo = marker.getExtraInfo();
        if (extraInfo == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "bundle is null");
            }
            return null;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "marker id is null ");
            }
            return null;
        }
        String string2 = extraInfo.getString(RemoteMessageConst.Notification.ICON);
        byte[] byteArray = extraInfo.getByteArray("iconData");
        if (TextUtils.isEmpty(string2) && (byteArray == null || byteArray.length <= 0)) {
            return null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("id", string);
        map2.put("title", marker.getTitle());
        if (!TextUtils.isEmpty(string2)) {
            map2.put(RemoteMessageConst.Notification.ICON, string2);
        }
        if (byteArray != null && byteArray.length > 0) {
            map.put("data", byteArray);
            map2.put("iconData", map);
        }
        map2.put("position", FlutterDataConveter.latLngToMap(marker.getPosition()));
        map2.put("isLockedToScreen", Boolean.valueOf(marker.isFixed()));
        HashMap map3 = new HashMap();
        map3.put("y", Double.valueOf(marker.getYOffset()));
        map3.put("x", Double.valueOf(0.0d));
        map2.put("centerOffset", map3);
        map2.put("enabled", Boolean.valueOf(marker.isClickable()));
        map2.put("draggable", Boolean.valueOf(marker.isDraggable()));
        map2.put("scaleX", Float.valueOf(marker.getScaleX()));
        map2.put("scaleY", Float.valueOf(marker.getScaleY()));
        map2.put("alpha", Float.valueOf(marker.getAlpha()));
        map2.put("isPerspective", Boolean.valueOf(marker.isPerspective()));
        map2.put("isPerspective", Boolean.valueOf(marker.isPerspective()));
        map2.put("screenPointToLock", FlutterDataConveter.pointToMap(marker.getFixedPosition()));
        HashMap map4 = (HashMap) extraInfo.getSerializable("customMap");
        if (map4 != null && map4.size() > 0) {
            map2.put("customMap", map4);
        }
        return map2;
    }

    private HashMap groundClick(GroundOverlay groundOverlay) {
        Bundle extraInfo;
        if (groundOverlay == null || (extraInfo = groundOverlay.getExtraInfo()) == null) {
            return null;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String string2 = extraInfo.getString("image");
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", string);
        map.put("zIndex", Integer.valueOf(groundOverlay.getZIndex()));
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, Boolean.valueOf(groundOverlay.isVisible()));
        map.put("image", string2);
        map.put(MediaFormat.KEY_WIDTH, Double.valueOf(groundOverlay.getWidth()));
        map.put(MediaFormat.KEY_HEIGHT, Double.valueOf(groundOverlay.getHeight()));
        map.put("anchorX", Double.valueOf(groundOverlay.getAnchorX()));
        map.put("anchorY", Double.valueOf(groundOverlay.getAnchorY()));
        if (groundOverlay.getPosition() != null) {
            HashMap map2 = new HashMap();
            map2.put("latitude", Double.valueOf(groundOverlay.getPosition().latitude));
            map2.put("longitude", Double.valueOf(groundOverlay.getPosition().longitude));
            map.put("position", map2);
        }
        if (groundOverlay.getBounds() != null && groundOverlay.getBounds().northeast != null && groundOverlay.getBounds().southwest != null) {
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            map4.put("latitude", Double.valueOf(groundOverlay.getBounds().northeast.latitude));
            map4.put("longitude", Double.valueOf(groundOverlay.getBounds().northeast.longitude));
            map3.put("northeast", map4);
            map5.put("latitude", Double.valueOf(groundOverlay.getBounds().southwest.latitude));
            map5.put("longitude", Double.valueOf(groundOverlay.getBounds().southwest.longitude));
            map3.put("southwest", map5);
            map.put("bounds", map3);
        }
        map.put("transparency", Double.valueOf(groundOverlay.getTransparency()));
        map.put("clickable", Boolean.valueOf(groundOverlay.isClickable()));
        HashMap map6 = (HashMap) extraInfo.getSerializable("customMap");
        if (map6 != null && map6.size() > 0) {
            map.put("customMap", map6);
        }
        return map;
    }

    private HashMap latLngBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            return null;
        }
        LatLng latLng = latLngBounds.northeast;
        LatLng latLng2 = latLngBounds.southwest;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (latLng == null) {
            return null;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        HashMap map3 = new HashMap();
        if (latLng2 == null) {
            return null;
        }
        map3.put("latitude", Double.valueOf(latLng2.latitude));
        map3.put("longitude", Double.valueOf(latLng2.longitude));
        map.put("northeast", map2);
        map.put("southwest", map3);
        return map;
    }

    private HashMap polygonClick(Polygon polygon) {
        Bundle extraInfo;
        if (polygon == null || (extraInfo = polygon.getExtraInfo()) == null) {
            return null;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", string);
        map.put("zIndex", Integer.valueOf(polygon.getZIndex()));
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, Boolean.valueOf(polygon.isVisible()));
        List<LatLng> points = polygon.getPoints();
        ArrayList arrayList = new ArrayList();
        if (points != null) {
            for (int i = 0; i < points.size(); i++) {
                HashMap map2 = new HashMap();
                map2.put("latitude", Double.valueOf(points.get(i).latitude));
                map2.put("longitude", Double.valueOf(points.get(i).longitude));
                arrayList.add(map2);
            }
        }
        map.put("coordinates", arrayList);
        map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(polygon.getStroke().strokeWidth));
        map.put("strokeColor", Integer.toHexString(polygon.getStroke().color));
        map.put("fillColor", Integer.toHexString(polygon.getFillColor()));
        map.put("lineDashType", 0);
        map.put("clickable", Boolean.valueOf(polygon.isClickable()));
        HashMap map3 = (HashMap) extraInfo.getSerializable("customMap");
        if (map3 != null && map3.size() > 0) {
            map.put("customMap", map3);
        }
        return map;
    }

    private HashMap polylineClick(Polyline polyline) {
        Bundle extraInfo;
        ArrayList<Integer> integerArrayList;
        if (polyline == null || (extraInfo = polyline.getExtraInfo()) == null) {
            return null;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string) || (integerArrayList = extraInfo.getIntegerArrayList("indexs")) == null) {
            return null;
        }
        ArrayList<String> stringArrayList = extraInfo.getStringArrayList("textures");
        HashMap map = new HashMap();
        List<LatLng> points = polyline.getPoints();
        ArrayList arrayList = new ArrayList();
        if (points != null) {
            for (int i = 0; i < points.size(); i++) {
                HashMap map2 = new HashMap();
                map2.put("latitude", Double.valueOf(points.get(i).latitude));
                map2.put("longitude", Double.valueOf(points.get(i).longitude));
                arrayList.add(map2);
            }
        }
        map.put("id", string);
        map.put("coordinates", arrayList);
        ArrayList arrayList2 = new ArrayList();
        int[] colorList = polyline.getColorList();
        if (colorList != null) {
            for (int i2 : colorList) {
                arrayList2.add(Integer.toHexString(i2));
            }
        }
        map.put("colors", arrayList2);
        map.put(RemoteMessageConst.Notification.COLOR, Integer.valueOf(polyline.getColor()));
        map.put("dottedLine", Boolean.FALSE);
        map.put("lineDashType", Integer.valueOf(polyline.getDottedLineType()));
        map.put("lineCapType", 0);
        map.put("lineJoinType", 0);
        map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(polyline.getWidth()));
        map.put("zIndex", Integer.valueOf(polyline.getZIndex()));
        map.put("indexs", integerArrayList);
        map.put("textures", stringArrayList);
        map.put("lineDirectionCross180", Integer.valueOf(polyline.getLineDirectionCross180().ordinal()));
        map.put("isThined", Boolean.valueOf(polyline.isThined()));
        map.put("clickable", Boolean.valueOf(polyline.isClickable()));
        map.put("isKeepScale", Boolean.valueOf(polyline.isIsKeepScale()));
        map.put("isFocus", Boolean.valueOf(polyline.isFocus()));
        map.put("lineBloomMode", Integer.valueOf(polyline.getLineBloomType().ordinal()));
        map.put("lineBloomWidth", Double.valueOf(Integer.valueOf(polyline.getBloomWidth()).doubleValue()));
        map.put("lineBloomAlpha", Double.valueOf(Integer.valueOf(polyline.getBloomAlpha()).doubleValue()));
        map.put("lineBloomGradientASPeed", Double.valueOf(Float.valueOf(polyline.getBloomGradientASpeed()).doubleValue()));
        HashMap map3 = (HashMap) extraInfo.getSerializable("customMap");
        if (map3 != null && map3.size() > 0) {
            map.put("customMap", map3);
        }
        return map;
    }

    private Map<String, Object> setMultiPoint(MultiPoint multiPoint) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(MediaFormat.KEY_WIDTH, Double.valueOf(multiPoint.getPointSizeWidth()));
        map2.put(MediaFormat.KEY_HEIGHT, Double.valueOf(multiPoint.getPointSizeHeight()));
        map.put("pointSize", map2);
        HashMap map3 = new HashMap();
        map3.put("x", Double.valueOf(multiPoint.getAnchorX()));
        map3.put("y", Double.valueOf(multiPoint.getAnchorY()));
        map.put("anchor", map3);
        return map;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnHeatMapDrawFrameCallBack
    public void frameIndex(int i) {
        if (this.mMethodChannel == null) {
            return;
        }
        final HashMap map = new HashMap();
        map.put("index", Integer.valueOf(i));
        ThreadPoolUtil.getInstance().execute(new Runnable() { // from class: com.baidu.bmfmap.map.MapListener.5
            @Override // java.lang.Runnable
            public void run() {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = map;
                MapListener.this.mHandler.sendMessage(messageObtain);
            }
        });
    }

    public void init() {
        BaiduMap baiduMap = this.mBaiduMap;
        if (baiduMap == null) {
            return;
        }
        baiduMap.setOnMapClickListener(this);
        this.mBaiduMap.setOnMapLoadedCallback(this);
        this.mBaiduMap.setOnMapStatusChangeListener(this);
        this.mBaiduMap.setOnMapDrawFrameCallback(this);
        this.mBaiduMap.setOnMapRenderCallbadk(this);
        this.mBaiduMap.setOnBaseIndoorMapListener(this);
        this.mBaiduMap.setOnMarkerClickListener(this);
        this.mBaiduMap.setOnPolylineClickListener(this);
        this.mBaiduMap.setOnMapDoubleClickListener(this);
        this.mBaiduMap.setOnMapLongClickListener(this);
        this.mBaiduMap.setOnMarkerDragListener(this);
        this.mBaiduMap.setOnMapRenderValidDataListener(this);
        this.mBaiduMap.setOnMyLocationClickListener(this);
        this.mBaiduMap.setOnMultiPointClickListener(this);
        this.mBaiduMap.setOnCircleClickListener(this);
        this.mBaiduMap.setOnPolygonClickListener(this);
        this.mBaiduMap.setOnGroundOverlayClickListener(this);
        this.mBaiduMap.setOnArcClickListener(this);
        this.mBaiduMap.setOn3DBuildingListener(this);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnArcClickListener
    public boolean onArcClick(Arc arc) {
        Log.d("overlay", "arc click");
        HashMap mapArcLineClick = arcLineClick(arc);
        HashMap map = new HashMap();
        map.put("overlayType", Integer.valueOf(OverlayType.Arcline.ordinal()));
        map.put("overlay", mapArcLineClick);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.PolylineProtocol.sMapOnClickedOverlayCallback, map);
        return true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnBaseIndoorMapListener
    public void onBaseIndoorMapMode(boolean z, MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
        if (this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(AgooConstants.MESSAGE_FLAG, Boolean.valueOf(z));
        HashMap map2 = new HashMap();
        if (z) {
            if (mapBaseIndoorMapInfo == null) {
                return;
            }
            String curFloor = mapBaseIndoorMapInfo.getCurFloor();
            String id = mapBaseIndoorMapInfo.getID();
            ArrayList<String> floors = mapBaseIndoorMapInfo.getFloors();
            map2.put("strFloor", curFloor);
            map2.put("strID", id);
            map2.put("listStrFloors", floors);
        }
        map.put("info", map2);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapInOrOutBaseIndoorMapCallback, map);
    }

    @Override // com.baidu.mapapi.map.Building3DListener
    public void onBuildingFloorAnimationStop(Building building) {
        Bundle extraInfo;
        if (building == null || (extraInfo = building.getExtraInfo()) == null) {
            return;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string) || building.getTopFaceColor() == 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("id", string);
        map.put("zIndex", Integer.valueOf(building.getZIndex()));
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, Boolean.valueOf(building.isVisible()));
        map.put("topFaceColor", Integer.toHexString(building.getTopFaceColor()));
        map.put("sideFaceColor", Integer.toHexString(building.getSideFaceColor()));
        map.put(MediaFormat.KEY_HEIGHT, Integer.valueOf(Float.valueOf(building.getHeight()).intValue()));
        BuildingInfo buildingInfo = building.getBuildingInfo();
        if (buildingInfo != null && buildingInfo.getHeight() > 0.0f && !TextUtils.isEmpty(buildingInfo.getGeom())) {
            HashMap map2 = new HashMap();
            map2.put(MediaFormat.KEY_HEIGHT, Double.valueOf(buildingInfo.getHeight()));
            map2.put("paths", buildingInfo.getGeom());
            map2.put("accuracy", Integer.valueOf(buildingInfo.getAccuracy()));
            HashMap map3 = new HashMap();
            LatLng center = buildingInfo.getCenter();
            if (center != null) {
                map3.put("latitude", Double.valueOf(center.latitude));
                map3.put("longitude", Double.valueOf(center.longitude));
            }
            map2.put("center", map3);
            map.put("buildInfo", map2);
        }
        map.put("showLevel", Integer.valueOf(building.getShowLevel()));
        map.put("floorColor", Integer.toHexString(building.getFloorColor()));
        map.put("floorHeight", Float.valueOf(building.getFloorHeight()));
        List<LatLng> points = building.getPoints();
        ArrayList arrayList = new ArrayList();
        if (points != null && points.size() > 0) {
            for (int i = 0; i < points.size(); i++) {
                HashMap map4 = new HashMap();
                map4.put("latitude", Double.valueOf(points.get(i).latitude));
                map4.put("longitude", Double.valueOf(points.get(i).longitude));
                arrayList.add(map4);
            }
        }
        map.put("coordinates", arrayList);
        HashMap map5 = new HashMap();
        map5.put("prismOverlay", map);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.PrismProtocol.PRISM_OVERLAY_ANIMATION_DID_END_CALLBACK, map5);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnCircleClickListener
    public boolean onCircleClick(Circle circle) {
        Log.d("overlay", "circle click");
        HashMap mapCircleClick = circleClick(circle);
        HashMap map = new HashMap();
        map.put("overlayType", Integer.valueOf(OverlayType.Circle.ordinal()));
        map.put("overlay", mapCircleClick);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.PolylineProtocol.sMapOnClickedOverlayCallback, map);
        return true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnGroundOverlayClickListener
    public boolean onGroundOverlayClick(GroundOverlay groundOverlay) {
        HashMap mapGroundClick = groundClick(groundOverlay);
        HashMap map = new HashMap();
        map.put("overlayType", Integer.valueOf(OverlayType.Ground.ordinal()));
        map.put("overlay", mapGroundClick);
        Log.d("overlay", "ground click");
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.PolylineProtocol.sMapOnClickedOverlayCallback, map);
        return true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapClickListener
    public void onMapClick(LatLng latLng) {
        if (latLng == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        map.put("coord", map2);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapOnClickedMapBlankCallback, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapDoubleClickListener
    public void onMapDoubleClick(LatLng latLng) {
        if (latLng == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        map.put("coord", map2);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapOnDoubleClickCallback, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapDrawFrameCallback
    public void onMapDrawFrame(MapStatus mapStatus) {
        HashMap mapLatLngBounds;
        if (mapStatus == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        if (mapStatus.targetScreen == null) {
            return;
        }
        map.put("x", Double.valueOf(r1.x));
        map.put("y", Double.valueOf(r1.y));
        HashMap map2 = new HashMap();
        LatLng latLng = mapStatus.target;
        if (latLng == null) {
            return;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        LatLngBounds latLngBounds = mapStatus.bound;
        if (latLngBounds == null || (mapLatLngBounds = latLngBounds(latLngBounds)) == null) {
            return;
        }
        final HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("fLevel", Double.valueOf(mapStatus.zoom));
        double d = mapStatus.rotate;
        if (d > 180.0d) {
            d -= 360.0d;
        }
        map4.put("fRotation", Double.valueOf(d));
        map4.put("fOverlooking", Double.valueOf(mapStatus.overlook));
        map4.put("targetScreenPt", map);
        map4.put("targetGeoPt", map2);
        map4.put("visibleMapBounds", mapLatLngBounds);
        map3.put("mapStatus", map4);
        ThreadPoolUtil.getInstance().execute(new Runnable() { // from class: com.baidu.bmfmap.map.MapListener.3
            @Override // java.lang.Runnable
            public void run() {
                Message messageObtain = Message.obtain();
                messageObtain.what = 0;
                messageObtain.obj = map3;
                MapListener.this.mHandler.sendMessage(messageObtain);
            }
        });
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapDrawFrameCallback
    public void onMapDrawFrame(GL10 gl10, MapStatus mapStatus) {
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapLoadedCallback
    public void onMapLoaded() {
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapDidLoadCallback, "");
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapLongClickListener
    public void onMapLongClick(LatLng latLng) {
        if (latLng == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        map.put("coord", map2);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapOnLongClickCallback, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapClickListener
    public void onMapPoiClick(MapPoi mapPoi) {
        if (mapPoi == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        if (mapPoi.getPosition() != null) {
            map.put("latitude", Double.valueOf(mapPoi.getPosition().latitude));
            map.put("longitude", Double.valueOf(mapPoi.getPosition().longitude));
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("text", mapPoi.getName());
        map3.put("uid", mapPoi.getUid());
        map3.put("pt", map);
        map2.put("poi", map3);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapOnClickedMapPoiCallback, map2);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapRenderCallback
    public void onMapRenderFinished() {
        HashMap map = new HashMap();
        map.put(b.JSON_SUCCESS, Boolean.TRUE);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapDidFinishRenderCallback, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapRenderValidDataListener
    public void onMapRenderValidData(boolean z, int i, String str) {
        HashMap map = new HashMap();
        map.put("isValid", Boolean.valueOf(z));
        map.put("errorCode", Integer.valueOf(i));
        map.put("errorMessage", str);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapRenderValidDataCallback, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public void onMapStatusChange(MapStatus mapStatus) {
        HashMap mapLatLngBounds;
        ClusterMapStatusChangeListener clusterMapStatusChangeListener = this.mClusterMapStatusChangeListener;
        if (clusterMapStatusChangeListener != null) {
            clusterMapStatusChangeListener.onMapStatusChange(mapStatus);
        }
        if (mapStatus == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        if (mapStatus.targetScreen == null) {
            return;
        }
        map.put("x", Double.valueOf(r1.x));
        map.put("y", Double.valueOf(r1.y));
        HashMap map2 = new HashMap();
        LatLng latLng = mapStatus.target;
        if (latLng == null) {
            return;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        LatLngBounds latLngBounds = mapStatus.bound;
        if (latLngBounds == null || (mapLatLngBounds = latLngBounds(latLngBounds)) == null) {
            return;
        }
        final HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("fLevel", Double.valueOf(mapStatus.zoom));
        double d = mapStatus.rotate;
        if (d > 180.0d) {
            d -= 360.0d;
        }
        map4.put("fRotation", Double.valueOf(d));
        map4.put("fOverlooking", Double.valueOf(mapStatus.overlook));
        map4.put("targetScreenPt", map);
        map4.put("targetGeoPt", map2);
        map4.put("visibleMapBounds", mapLatLngBounds);
        map3.put("mapStatus", map4);
        MapTaskManager.postToMainThread(new Runnable() { // from class: com.baidu.bmfmap.map.MapListener.2
            @Override // java.lang.Runnable
            public void run() {
                MapListener.this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapRegionDidChangeCallback, map3);
            }
        }, 0L);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public void onMapStatusChangeFinish(MapStatus mapStatus) {
        HashMap mapLatLngBounds;
        ClusterMapStatusChangeListener clusterMapStatusChangeListener = this.mClusterMapStatusChangeListener;
        if (clusterMapStatusChangeListener != null) {
            clusterMapStatusChangeListener.onMapStatusChangeFinish(mapStatus);
        }
        if (mapStatus == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        if (mapStatus.targetScreen == null) {
            return;
        }
        map.put("x", Double.valueOf(r1.x));
        map.put("y", Double.valueOf(r1.y));
        HashMap map2 = new HashMap();
        LatLng latLng = mapStatus.target;
        if (latLng == null) {
            return;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        LatLngBounds latLngBounds = mapStatus.bound;
        if (latLngBounds == null || (mapLatLngBounds = latLngBounds(latLngBounds)) == null) {
            return;
        }
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("fLevel", Double.valueOf(mapStatus.zoom));
        double d = mapStatus.rotate;
        if (d > 180.0d) {
            d -= 360.0d;
        }
        map4.put("fRotation", Double.valueOf(d));
        map4.put("fOverlooking", Double.valueOf(mapStatus.overlook));
        map4.put("targetScreenPt", map);
        map4.put("targetGeoPt", map2);
        map4.put("visibleMapBounds", mapLatLngBounds);
        map3.put("mapStatus", map4);
        map3.put(MediationConstant.KEY_REASON, Integer.valueOf(this.mReason - 1));
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapRegionDidChangeWithReasonCallback, map3);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapStatusDidChangedCallback, "");
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public void onMapStatusChangeStart(MapStatus mapStatus) {
        HashMap mapLatLngBounds;
        ClusterMapStatusChangeListener clusterMapStatusChangeListener = this.mClusterMapStatusChangeListener;
        if (clusterMapStatusChangeListener != null) {
            clusterMapStatusChangeListener.onMapStatusChangeStart(mapStatus);
        }
        if (mapStatus == null || this.mMethodChannel == null) {
            return;
        }
        HashMap map = new HashMap();
        if (mapStatus.targetScreen == null) {
            return;
        }
        map.put("x", Double.valueOf(r1.x));
        map.put("y", Double.valueOf(r1.y));
        HashMap map2 = new HashMap();
        LatLng latLng = mapStatus.target;
        if (latLng == null) {
            return;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        LatLngBounds latLngBounds = mapStatus.bound;
        if (latLngBounds == null || (mapLatLngBounds = latLngBounds(latLngBounds)) == null) {
            return;
        }
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("fLevel", Double.valueOf(mapStatus.zoom));
        double d = mapStatus.rotate;
        if (d > 180.0d) {
            d -= 360.0d;
        }
        map4.put("fRotation", Double.valueOf(d));
        map4.put("fOverlooking", Double.valueOf(mapStatus.overlook));
        map4.put("targetScreenPt", map);
        map4.put("targetGeoPt", map2);
        map4.put("visibleMapBounds", mapLatLngBounds);
        map3.put("mapStatus", map4);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapRegionWillChangeCallback, map3);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "onMarkerClick");
        }
        ClusterMarkerClickListener clusterMarkerClickListener = this.mClusterMarkerClickListener;
        if (clusterMarkerClickListener != null) {
            clusterMarkerClickListener.onMarkerClick(marker);
        }
        if (this.mMethodChannel == null) {
            return false;
        }
        Bundle extraInfo = marker.getExtraInfo();
        if (extraInfo == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "bundle is null");
            }
            return false;
        }
        if (TextUtils.isEmpty(extraInfo.getString("id"))) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "marker id is null ");
            }
            return false;
        }
        Map<String, Object> mapCreateMarkerMap = createMarkerMap(marker);
        if (mapCreateMarkerMap == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("marker", mapCreateMarkerMap);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MarkerProtocol.sMapClickedmarkedMethod, map);
        return true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerDragListener
    public void onMarkerDrag(Marker marker) {
        Map<String, Object> mapCreateMarkerMap;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "onMarkerDrag");
        }
        if (this.mMethodChannel == null || (mapCreateMarkerMap = createMarkerMap(marker)) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("marker", mapCreateMarkerMap);
        map.put("oldState", Integer.valueOf(Constants.MethodProtocol.MarkerProtocol.MarkerDragState.Starting.ordinal()));
        map.put("newState", Integer.valueOf(Constants.MethodProtocol.MarkerProtocol.MarkerDragState.Dragging.ordinal()));
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MarkerProtocol.sMapDragMarkerMethod, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerDragListener
    public void onMarkerDragEnd(Marker marker) {
        Map<String, Object> mapCreateMarkerMap;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "onMarkerDrag");
        }
        if (this.mMethodChannel == null || (mapCreateMarkerMap = createMarkerMap(marker)) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("marker", mapCreateMarkerMap);
        map.put("oldState", Integer.valueOf(Constants.MethodProtocol.MarkerProtocol.MarkerDragState.Dragging.ordinal()));
        map.put("newState", Integer.valueOf(Constants.MethodProtocol.MarkerProtocol.MarkerDragState.Ending.ordinal()));
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MarkerProtocol.sMapDragMarkerMethod, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerDragListener
    public void onMarkerDragStart(Marker marker) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "onMarkerDrag");
        }
        Map<String, Object> mapCreateMarkerMap = createMarkerMap(marker);
        if (mapCreateMarkerMap == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("marker", mapCreateMarkerMap);
        map.put("oldState", Integer.valueOf(Constants.MethodProtocol.MarkerProtocol.MarkerDragState.None.ordinal()));
        map.put("newState", Integer.valueOf(Constants.MethodProtocol.MarkerProtocol.MarkerDragState.Starting.ordinal()));
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MarkerProtocol.sMapDragMarkerMethod, map);
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMultiPointClickListener
    public boolean onMultiPointClick(MultiPoint multiPoint, MultiPointItem multiPointItem) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "onMultiPointClick");
        }
        if (this.mMethodChannel == null) {
            Log.d(TAG, "onMultiPointClick mMethodChannel");
            return false;
        }
        if (multiPoint == null || multiPointItem == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "onMultiPointClick multiPoint or multiPointItem  is null");
            }
            return false;
        }
        Bundle extraInfo = multiPoint.getExtraInfo();
        if (extraInfo == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "bundle is null");
            }
            return false;
        }
        String string = extraInfo.getString("id");
        if (TextUtils.isEmpty(string)) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "MultiPoint id is null ");
            }
            return false;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        LatLng point = multiPointItem.getPoint();
        map3.put("latitude", Double.valueOf(point.latitude));
        map3.put("longitude", Double.valueOf(point.longitude));
        map2.put("coordinate", map3);
        map2.put("title", multiPointItem.getTitle());
        Map<String, Object> multiPoint2 = setMultiPoint(multiPoint);
        String str = (String) extraInfo.get(RemoteMessageConst.Notification.ICON);
        if (TextUtils.isEmpty(str)) {
            multiPoint2.put(RemoteMessageConst.Notification.ICON, str);
        } else {
            multiPoint2.put(RemoteMessageConst.Notification.ICON, "");
        }
        multiPoint2.put("id", string);
        map.put("multiPointOverlay", multiPoint2);
        map.put(MapController.ITEM_LAYER_TAG, map2);
        HashMap map4 = (HashMap) extraInfo.getSerializable("customMap");
        if (map4 != null && map4.size() > 0) {
            map.put("customMap", map4);
        }
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.MAP_ON_CLICK_MULTI_POINT_OVERLAY_ITEM_CALLBACK, map, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.MapListener.4
            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void error(String str2, @Nullable String str3, @Nullable Object obj) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(MapListener.TAG, "onMultiPointClick is error: errorCode " + str2 + " errorMessage " + str3);
                }
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void notImplemented() {
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void success(@Nullable Object obj) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(MapListener.TAG, "onMultiPointClick mMethodChannel is success: ");
                }
            }
        });
        return false;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMyLocationClickListener
    public boolean onMyLocationClick() {
        return false;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnPolygonClickListener
    public boolean onPolygonClick(Polygon polygon) {
        Log.d("overlay", "polygon click");
        HashMap mapPolygonClick = polygonClick(polygon);
        HashMap map = new HashMap();
        map.put("overlayType", Integer.valueOf(OverlayType.Polygon.ordinal()));
        map.put("overlay", mapPolygonClick);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.PolylineProtocol.sMapOnClickedOverlayCallback, map);
        return true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnPolylineClickListener
    public boolean onPolylineClick(Polyline polyline) {
        Log.d("overlay", "polyline click");
        HashMap mapPolylineClick = polylineClick(polyline);
        HashMap map = new HashMap();
        map.put("overlayType", Integer.valueOf(OverlayType.Polyline.ordinal()));
        map.put("overlay", mapPolylineClick);
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.PolylineProtocol.sMapOnClickedOverlayCallback, map);
        return true;
    }

    public void release() {
        BaiduMap baiduMap = this.mBaiduMap;
        if (baiduMap == null) {
            return;
        }
        baiduMap.setOnMapClickListener(null);
        this.mBaiduMap.setOnMapLoadedCallback(null);
        this.mBaiduMap.setOnMapStatusChangeListener(null);
        this.mBaiduMap.setOnMapRenderCallbadk(null);
        this.mBaiduMap.setOnBaseIndoorMapListener(null);
        this.mBaiduMap.setOnMarkerClickListener(null);
        this.mBaiduMap.setOnPolylineClickListener(null);
        this.mBaiduMap.setOnMapDoubleClickListener(null);
        this.mBaiduMap.setOnMapLongClickListener(null);
        this.mBaiduMap.setOnMarkerDragListener(null);
        this.mBaiduMap.setOnMapRenderValidDataListener(null);
        this.mBaiduMap.setOnMyLocationClickListener(null);
        this.mBaiduMap.setOnMultiPointClickListener(null);
        this.mBaiduMap.setOnCircleClickListener(null);
        this.mBaiduMap.setOnPolygonClickListener(null);
        this.mBaiduMap.setOnGroundOverlayClickListener(null);
        this.mBaiduMap.setOnArcClickListener(null);
        this.mBaiduMap.setOn3DBuildingListener(null);
    }

    public void setOnClusterMapStatusChangeListener(ClusterMapStatusChangeListener clusterMapStatusChangeListener) {
        this.mClusterMapStatusChangeListener = clusterMapStatusChangeListener;
    }

    public void setOnClusterMarkerClickListener(ClusterMarkerClickListener clusterMarkerClickListener) {
        this.mClusterMarkerClickListener = clusterMarkerClickListener;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public void onMapStatusChangeStart(MapStatus mapStatus, int i) {
        HashMap mapLatLngBounds;
        ClusterMapStatusChangeListener clusterMapStatusChangeListener = this.mClusterMapStatusChangeListener;
        if (clusterMapStatusChangeListener != null) {
            clusterMapStatusChangeListener.onMapStatusChangeStart(mapStatus, i);
        }
        if (mapStatus == null || this.mMethodChannel == null) {
            return;
        }
        this.mReason = i;
        HashMap map = new HashMap();
        if (mapStatus.targetScreen == null) {
            return;
        }
        map.put("x", Double.valueOf(r0.x));
        map.put("y", Double.valueOf(r0.y));
        HashMap map2 = new HashMap();
        LatLng latLng = mapStatus.target;
        if (latLng == null) {
            return;
        }
        map2.put("latitude", Double.valueOf(latLng.latitude));
        map2.put("longitude", Double.valueOf(latLng.longitude));
        LatLngBounds latLngBounds = mapStatus.bound;
        if (latLngBounds == null || (mapLatLngBounds = latLngBounds(latLngBounds)) == null) {
            return;
        }
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put("fLevel", Double.valueOf(mapStatus.zoom));
        double d = mapStatus.rotate;
        if (d > 180.0d) {
            d -= 360.0d;
        }
        map4.put("fRotation", Double.valueOf(d));
        map4.put("fOverlooking", Double.valueOf(mapStatus.overlook));
        map4.put("targetScreenPt", map);
        map4.put("targetGeoPt", map2);
        map4.put("visibleMapBounds", mapLatLngBounds);
        map3.put("mapStatus", map4);
        map3.put(MediationConstant.KEY_REASON, Integer.valueOf(this.mReason - 1));
        this.mMethodChannel.invokeMethod(Constants.MethodProtocol.MapStateProtocol.sMapRegionWillChangeWithReasonCallback, map3);
    }
}
