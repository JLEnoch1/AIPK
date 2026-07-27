package com.baidu.bmfmap.map.overlayhandler;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.Overlay;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OverlayHandlerFactory {
    private static final String TAG = "OverlayHandlerFactory";
    private BMFMapController mBmfMapController;
    private HashMap<Integer, OverlayHandler> overlayHandlerHashMap;

    public OverlayHandlerFactory(BMFMapController bMFMapController) {
        init(bMFMapController);
    }

    private void init(BMFMapController bMFMapController) {
        if (bMFMapController == null) {
            return;
        }
        this.mBmfMapController = bMFMapController;
        HashMap<Integer, OverlayHandler> map = new HashMap<>();
        this.overlayHandlerHashMap = map;
        map.put(1, new CircleHandler(bMFMapController));
        this.overlayHandlerHashMap.put(2, new DotHandler(bMFMapController));
        this.overlayHandlerHashMap.put(3, new PolygonHandler(bMFMapController));
        this.overlayHandlerHashMap.put(4, new PolylineHandler(bMFMapController));
        this.overlayHandlerHashMap.put(5, new TextHandler(bMFMapController));
        this.overlayHandlerHashMap.put(6, new ArcLineHandler(bMFMapController));
        this.overlayHandlerHashMap.put(7, new GroundHandler(bMFMapController));
        this.overlayHandlerHashMap.put(9, new InfoWindowHandler(bMFMapController));
        this.overlayHandlerHashMap.put(8, new MarkerHandler(bMFMapController));
        this.overlayHandlerHashMap.put(10, new BuildingHandler(bMFMapController));
        this.overlayHandlerHashMap.put(11, new BM3DModelHandler(bMFMapController));
        this.overlayHandlerHashMap.put(12, new MultiPointHandler(bMFMapController));
        this.overlayHandlerHashMap.put(13, new TraceHandler(bMFMapController));
        this.overlayHandlerHashMap.put(14, new MarkerClusterHandler(bMFMapController));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean dispatchMethodHandler(MethodCall methodCall, MethodChannel.Result result) {
        OverlayHandler overlayHandler;
        if (methodCall == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "dispatchMethodHandler: null == call");
            }
            return false;
        }
        String str = methodCall.method;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "dispatchMethodHandler: " + str);
        }
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2038509016:
                if (str.equals(Constants.MethodProtocol.PolylineProtocol.MAP_UPDATE_GRADIENT_LINE_MEMBER_METHOD)) {
                    b2 = 0;
                }
                break;
            case -1997976049:
                if (str.equals(Constants.MethodProtocol.BM3DModelProtocol.MAP_ADD_3DMODEL_OVERLAY_METHOD)) {
                    b2 = 1;
                }
                break;
            case -1484764212:
                if (str.equals(Constants.MethodProtocol.ClusterProtocol.UPDATE_CLUSTERS_METHOD)) {
                    b2 = 2;
                }
                break;
            case -1316055175:
                if (str.equals(Constants.MethodProtocol.TraceProtocol.MAP_REMOVE_TRACE_OVERLAY_METHOD)) {
                    b2 = 3;
                }
                break;
            case -1229406212:
                if (str.equals(Constants.MethodProtocol.PrismProtocol.MAP_UPDATE_PRISM_OVERLAY_MEMBER_METHOD)) {
                    b2 = 4;
                }
                break;
            case -1058765587:
                if (str.equals(Constants.MethodProtocol.ArclineProtocol.sMapUpdateArclineMemberMethod)) {
                    b2 = 5;
                }
                break;
            case -912475174:
                if (str.equals(Constants.MethodProtocol.TextProtocol.sMapUpdateTextMemberMethod)) {
                    b2 = 6;
                }
                break;
            case -856301380:
                if (str.equals(Constants.MethodProtocol.PolylineProtocol.MAP_UPDATE_GEODESIC_LINE_MEMBER_METHOD)) {
                    b2 = 7;
                }
                break;
            case -810258301:
                if (str.equals(Constants.MethodProtocol.OverlayProtocol.MAP_REMOVE_ALL_OVERLAY_METHOD)) {
                    b2 = 8;
                }
                break;
            case -712748025:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapUpdateMarkerMemberMethod)) {
                    b2 = 9;
                }
                break;
            case -560470217:
                if (str.equals(Constants.MethodProtocol.PolylineProtocol.sMapAddPolylineMethod)) {
                    b2 = 10;
                }
                break;
            case -514184350:
                if (str.equals(Constants.MethodProtocol.OverlayProtocol.sMapRemoveOverlayMethod)) {
                    b2 = 11;
                }
                break;
            case -492625705:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapCleanAllMarkersMethod)) {
                    b2 = 12;
                }
                break;
            case -410746912:
                if (str.equals(Constants.MethodProtocol.InfoWindowProtocol.sRemoveInfoWindowMapMethod)) {
                    b2 = ei.k;
                }
                break;
            case -404934138:
                if (str.equals(Constants.MethodProtocol.TraceProtocol.MAP_RESUME_TRACE_OVERLAY_METHOD)) {
                    b2 = ei.l;
                }
                break;
            case -339026917:
                if (str.equals(Constants.MethodProtocol.ClusterProtocol.CLEAN_CLUSTER_METHOD)) {
                    b2 = ei.m;
                }
                break;
            case -317672126:
                if (str.equals(Constants.MethodProtocol.TraceProtocol.MAP_ADD_TRACE_OVERLAY_METHOD)) {
                    b2 = 16;
                }
                break;
            case -245746821:
                if (str.equals(Constants.MethodProtocol.TraceProtocol.MAP_PAUSE_TRACE_OVERLAY_METHOD)) {
                    b2 = 17;
                }
                break;
            case -203030586:
                if (str.equals(Constants.MethodProtocol.PrismProtocol.MAP_ADD_PRISM_OVERLAY_METHOD)) {
                    b2 = 18;
                }
                break;
            case -145259532:
                if (str.equals(Constants.MethodProtocol.GroundProtocol.sMapUpdateGroundMemberMethod)) {
                    b2 = 19;
                }
                break;
            case 62657665:
                if (str.equals(Constants.MethodProtocol.InfoWindowProtocol.sAddInfoWindowMapMethod)) {
                    b2 = 20;
                }
                break;
            case 103506346:
                if (str.equals(Constants.MethodProtocol.ClusterProtocol.SET_MAX_DISTANCE_ZOOM_METHOD)) {
                    b2 = 21;
                }
                break;
            case 195292333:
                if (str.equals(Constants.MethodProtocol.PolylineProtocol.sMapUpdatePolylineMemberMethod)) {
                    b2 = 22;
                }
                break;
            case 234950882:
                if (str.equals(Constants.MethodProtocol.MultiPointProtocol.MAP_ADD_MULTIPOINT_OVERLAY_METHOD)) {
                    b2 = 23;
                }
                break;
            case 446227080:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapRemoveMarkerMethod)) {
                    b2 = 24;
                }
                break;
            case 464279210:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapDidSelectMarkerMethod)) {
                    b2 = 25;
                }
                break;
            case 561949783:
                if (str.equals(Constants.MethodProtocol.CirclelineProtocol.MAP_ADD_GRADIENT_CIRCLE_METHOD)) {
                    b2 = 26;
                }
                break;
            case 587092338:
                if (str.equals(Constants.MethodProtocol.DotProtocol.sMapAddDotMethod)) {
                    b2 = 27;
                }
                break;
            case 920315013:
                if (str.equals(Constants.MethodProtocol.BM3DModelProtocol.MAP_UPDATE_3DMODEL_OVERLAY_MEMBER_METHOD)) {
                    b2 = 28;
                }
                break;
            case 926880775:
                if (str.equals(Constants.MethodProtocol.CirclelineProtocol.sMapAddCirclelineMethod)) {
                    b2 = 29;
                }
                break;
            case 948137707:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapRemoveMarkersMethod)) {
                    b2 = 30;
                }
                break;
            case 1001968955:
                if (str.equals(Constants.MethodProtocol.PolylineProtocol.MAP_ADD_GRADIENT_LINE_METHOD)) {
                    b2 = 31;
                }
                break;
            case 1020460580:
                if (str.equals(Constants.MethodProtocol.TextProtocol.sMapAddTextMethod)) {
                    b2 = 32;
                }
                break;
            case 1049637054:
                if (str.equals(Constants.MethodProtocol.GroundProtocol.sMapAddGroundMethod)) {
                    b2 = Framer.ENTER_FRAME_PREFIX;
                }
                break;
            case 1111316025:
                if (str.equals(Constants.MethodProtocol.ClusterProtocol.SET_CLUSTER_MARKER_COORDINATE_METHOD)) {
                    b2 = 34;
                }
                break;
            case 1136308358:
                if (str.equals(Constants.MethodProtocol.PolylineProtocol.MAP_ADD_GEODESIC_LINE_METHOD)) {
                    b2 = 35;
                }
                break;
            case 1152364497:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapAddMarkerMethod)) {
                    b2 = 36;
                }
                break;
            case 1363561154:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapAddMarkersMethod)) {
                    b2 = 37;
                }
                break;
            case 1432568047:
                if (str.equals(Constants.MethodProtocol.ArclineProtocol.sMapAddArclinelineMethod)) {
                    b2 = 38;
                }
                break;
            case 1633601840:
                if (str.equals(Constants.MethodProtocol.DotProtocol.sMapUpdateDotMemberMethod)) {
                    b2 = 39;
                }
                break;
            case 1655857633:
                if (str.equals(Constants.MethodProtocol.PolygonProtocol.sMapUpdatePolygonMemberMethod)) {
                    b2 = 40;
                }
                break;
            case 1783031011:
                if (str.equals(Constants.MethodProtocol.PolygonProtocol.sMapAddPolygonMethod)) {
                    b2 = 41;
                }
                break;
            case 1907821693:
                if (str.equals(Constants.MethodProtocol.CirclelineProtocol.sMapUpdateCircleMemberMethod)) {
                    b2 = 42;
                }
                break;
            case 1942387730:
                if (str.equals(Constants.MethodProtocol.InfoWindowProtocol.sAddInfoWindowsMapMethod)) {
                    b2 = 43;
                }
                break;
            case 2059198284:
                if (str.equals(Constants.MethodProtocol.MarkerProtocol.sMapDidDeselectMarkerMethod)) {
                    b2 = 44;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 7:
            case 10:
            case 22:
            case 31:
            case 35:
                overlayHandler = this.overlayHandlerHashMap.get(4);
                break;
            case 1:
            case 28:
                overlayHandler = this.overlayHandlerHashMap.get(11);
                break;
            case 2:
            case 15:
            case 21:
            case 34:
                overlayHandler = this.overlayHandlerHashMap.get(14);
                break;
            case 3:
            case 14:
            case 16:
            case 17:
                overlayHandler = this.overlayHandlerHashMap.get(13);
                break;
            case 4:
            case 18:
                overlayHandler = this.overlayHandlerHashMap.get(10);
                break;
            case 5:
            case 38:
                overlayHandler = this.overlayHandlerHashMap.get(6);
                break;
            case 6:
            case 32:
                overlayHandler = this.overlayHandlerHashMap.get(5);
                break;
            case 8:
                BMFMapController bMFMapController = this.mBmfMapController;
                if (bMFMapController != null && bMFMapController.getBaiduMap() != null) {
                    this.mBmfMapController.getBaiduMap().clear();
                }
                overlayHandler = null;
                break;
            case 9:
            case 12:
            case 24:
            case 25:
            case 30:
            case 36:
            case 37:
            case 44:
                overlayHandler = this.overlayHandlerHashMap.get(8);
                break;
            case 11:
                removeOneOverLayById(methodCall, result);
                overlayHandler = null;
                break;
            case 13:
            case 20:
            case 43:
                overlayHandler = this.overlayHandlerHashMap.get(9);
                break;
            case 19:
            case 33:
                overlayHandler = this.overlayHandlerHashMap.get(7);
                break;
            case 23:
                overlayHandler = this.overlayHandlerHashMap.get(12);
                break;
            case 26:
            case 29:
            case 42:
                overlayHandler = this.overlayHandlerHashMap.get(1);
                break;
            case 27:
            case 39:
                overlayHandler = this.overlayHandlerHashMap.get(2);
                break;
            case 40:
            case 41:
                overlayHandler = this.overlayHandlerHashMap.get(3);
                break;
            default:
                overlayHandler = null;
                break;
        }
        if (overlayHandler == null) {
            return false;
        }
        overlayHandler.handlerMethodCall(methodCall, result);
        return true;
    }

    public void release() {
        HashMap<Integer, OverlayHandler> map = this.overlayHandlerHashMap;
        if (map == null || map.size() == 0) {
            return;
        }
        for (OverlayHandler overlayHandler : this.overlayHandlerHashMap.values()) {
            if (overlayHandler != null) {
                overlayHandler.clean();
            }
        }
    }

    public boolean removeOneOverLayById(MethodCall methodCall, MethodChannel.Result result) {
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            result.success(Boolean.FALSE);
            return false;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return false;
        }
        Overlay overlay = this.mBmfMapController.mOverlayIdMap.get(str);
        if (overlay != null) {
            overlay.remove();
            if (!Env.DEBUG.booleanValue()) {
                return true;
            }
            Log.d(TAG, "remove Overlay success");
            return true;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "not found overlay with id:" + str);
        }
        result.success(Boolean.FALSE);
        return false;
    }
}
