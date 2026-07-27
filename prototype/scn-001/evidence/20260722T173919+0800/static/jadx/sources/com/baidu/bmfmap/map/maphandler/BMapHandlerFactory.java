package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class BMapHandlerFactory {
    private HashMap<Integer, BMapHandler> mMapHandlerHashMap;

    public BMapHandlerFactory(BMFMapController bMFMapController) {
        init(bMFMapController);
    }

    private void init(BMFMapController bMFMapController) {
        if (this.mMapHandlerHashMap == null) {
            this.mMapHandlerHashMap = new HashMap<>();
        }
        this.mMapHandlerHashMap.put(0, new CustomMapHandler(bMFMapController));
        this.mMapHandlerHashMap.put(10, new ProjectionHandler(bMFMapController));
        this.mMapHandlerHashMap.put(1, new MapStateHandler(bMFMapController));
        this.mMapHandlerHashMap.put(2, new IndoorMapHandler(bMFMapController));
        this.mMapHandlerHashMap.put(6, new MapUpdateHandler(bMFMapController));
        this.mMapHandlerHashMap.put(7, new HeatMapHandler(bMFMapController));
        this.mMapHandlerHashMap.put(8, new TileMapHandler(bMFMapController));
        this.mMapHandlerHashMap.put(11, new ParticleMapHandler(bMFMapController));
        this.mMapHandlerHashMap.put(9, new LocationLayerHandler(bMFMapController));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void dispatchMethodHandler(Context context, MethodCall methodCall, MethodChannel.Result result) {
        BMapHandler bMapHandler;
        if (methodCall == null) {
            return;
        }
        String str = methodCall.method;
        if (Env.DEBUG.booleanValue()) {
            Log.d("BMapHandlerFactory", "dispatchMethodHandler: " + str);
        }
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2091586297:
                if (str.equals(Constants.MethodProtocol.IndoorMapProtocol.sGetFocusedBaseIndoorMapInfoMethod)) {
                    b2 = 0;
                }
                break;
            case -2072568199:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.sMapAddHeatMapMethod)) {
                    b2 = 1;
                }
                break;
            case -1962099251:
                if (str.equals(Constants.MethodProtocol.ProjectionMethodId.sFromScreenLocation)) {
                    b2 = 2;
                }
                break;
            case -1929588739:
                if (str.equals(Constants.MethodProtocol.IndoorMapProtocol.sShowBaseIndoorMapMethod)) {
                    b2 = 3;
                }
                break;
            case -1898210097:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.SWITCH_LAYER_ORDER)) {
                    b2 = 4;
                }
                break;
            case -1798669712:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetZoomPointByMethod)) {
                    b2 = 5;
                }
                break;
            case -1654298747:
                if (str.equals(Constants.MethodProtocol.CustomMapProtocol.sMapSetCustomMapStyleWithOptionMethod)) {
                    b2 = 6;
                }
                break;
            case -1574348842:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapZoomInMethod)) {
                    b2 = 7;
                }
                break;
            case -1560167747:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapZoomOutMethod)) {
                    b2 = 8;
                }
                break;
            case -1528148605:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapReassemble)) {
                    b2 = 9;
                }
                break;
            case -1453244879:
                if (str.equals(Constants.MethodProtocol.ProjectionMethodId.sToScreenLocation)) {
                    b2 = 10;
                }
                break;
            case -1428153674:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapGetMapStatusMethod)) {
                    b2 = 11;
                }
                break;
            case -1230606770:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetZoomByMethod)) {
                    b2 = 12;
                }
                break;
            case -1230606222:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetZoomToMethod)) {
                    b2 = ei.k;
                }
                break;
            case -1008577353:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.sSetHeatFrameAnimationIndexMethod)) {
                    b2 = ei.l;
                }
                break;
            case -989571967:
                if (str.equals(Constants.LocationLayerMethodId.sMapShowUserLocationMethod)) {
                    b2 = ei.m;
                }
                break;
            case -945336114:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapDidUpdateWidget)) {
                    b2 = 16;
                }
                break;
            case -913258790:
                if (str.equals(Constants.MethodProtocol.ParticleMethodId.CLOSE_MAP_PARTICLE_METHOD)) {
                    b2 = 17;
                }
                break;
            case -860658623:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.sShowHeatMapMethod)) {
                    b2 = 18;
                }
                break;
            case -648977114:
                if (str.equals(Constants.MethodProtocol.ProjectionMethodId.SCREEN_POINT_FROM_MAP_POINT_3METHOD)) {
                    b2 = 19;
                }
                break;
            case -628983127:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.MAP_COPYRINGHT_INFO)) {
                    b2 = 20;
                }
                break;
            case -594479557:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetCustomTrafficColorMethod)) {
                    b2 = 21;
                }
                break;
            case -535753459:
                if (str.equals(Constants.MethodProtocol.IndoorMapProtocol.sShowBaseIndoorMapPoiMethod)) {
                    b2 = 22;
                }
                break;
            case -315885477:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.sStartHeatFrameAnimationMethod)) {
                    b2 = 23;
                }
                break;
            case -262496467:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetCompassImageMethod)) {
                    b2 = 24;
                }
                break;
            case -48763814:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.sMapRemoveHeatMapMethod)) {
                    b2 = 25;
                }
                break;
            case 120838954:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetMapStatusMethod)) {
                    b2 = 26;
                }
                break;
            case 180270185:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapTakeSnapshotMethod)) {
                    b2 = 27;
                }
                break;
            case 286094896:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.MAP_APPROVAL_NUMBER)) {
                    b2 = 28;
                }
                break;
            case 476298609:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetCenterCoordinateMethod)) {
                    b2 = 29;
                }
                break;
            case 547330639:
                if (str.equals(Constants.MethodProtocol.CustomMapProtocol.sMapSetCustomMapStylePathMethod)) {
                    b2 = 30;
                }
                break;
            case 648235859:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapTakeSnapshotWithRectMethod)) {
                    b2 = 31;
                }
                break;
            case 897926313:
                if (str.equals(Constants.LocationLayerMethodId.sMapUserTrackingModeMethod)) {
                    b2 = 32;
                }
                break;
            case 1020464037:
                if (str.equals(Constants.MethodProtocol.TileMapProtocol.sAddTileMapMethod)) {
                    b2 = Framer.ENTER_FRAME_PREFIX;
                }
                break;
            case 1145075017:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapUpdateMethod)) {
                    b2 = 34;
                }
                break;
            case 1170729123:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetVisibleMapBoundsMethod)) {
                    b2 = 35;
                }
                break;
            case 1179824877:
                if (str.equals(Constants.LocationLayerMethodId.sMapUpdateLocationDisplayParamMethod)) {
                    b2 = 36;
                }
                break;
            case 1370887388:
                if (str.equals(Constants.MethodProtocol.TileMapProtocol.sRemoveTileMapMethod)) {
                    b2 = 37;
                }
                break;
            case 1511963080:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetScrollByMethod)) {
                    b2 = 38;
                }
                break;
            case 1549083223:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.sStopHeatFrameAnimationMethod)) {
                    b2 = 39;
                }
                break;
            case 1554760821:
                if (str.equals(Constants.MethodProtocol.HeatMapProtocol.MAP_UPDATE_HEATMAP_METHOD)) {
                    b2 = 40;
                }
                break;
            case 1693027244:
                if (str.equals(Constants.LocationLayerMethodId.sMapUpdateLocationDataMethod)) {
                    b2 = 41;
                }
                break;
            case 1695250733:
                if (str.equals(Constants.MethodProtocol.CustomMapProtocol.sMapSetCustomMapStyleEnableMethod)) {
                    b2 = 42;
                }
                break;
            case 1798164230:
                if (str.equals(Constants.MethodProtocol.IndoorMapProtocol.sSwitchBaseIndoorMapFloorMethod)) {
                    b2 = 43;
                }
                break;
            case 1834017736:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetVisibleMapBoundsWithPaddingMethod)) {
                    b2 = 44;
                }
                break;
            case 1850923641:
                if (str.equals(Constants.MethodProtocol.ParticleMethodId.SHOW_MAP_PARTICLE_METHOD)) {
                    b2 = Framer.STDIN_FRAME_PREFIX;
                }
                break;
            case 1949767557:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.MAP_MAPPING_QUALIFICATION)) {
                    b2 = 46;
                }
                break;
            case 1996758789:
                if (str.equals(Constants.MethodProtocol.ParticleMethodId.CUSTOM_MAP_PARTICLE_METHOD)) {
                    b2 = 47;
                }
                break;
            case 2070544235:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.SWITCH_OVERLAY_LAYER_AND_POI_LAYER)) {
                    b2 = 48;
                }
                break;
            case 2093146368:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.sMapSetCenterZoomMethod)) {
                    b2 = Framer.STDOUT_FRAME_PREFIX;
                }
                break;
            case 2143349462:
                if (str.equals(Constants.MethodProtocol.MapStateProtocol.SWITCH_OVERLAY_LAYER_AND_POI_TAG_TYPE)) {
                    b2 = Framer.STDERR_FRAME_PREFIX;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 3:
            case 22:
            case 43:
                bMapHandler = this.mMapHandlerHashMap.get(2);
                break;
            case 1:
            case 14:
            case 18:
            case 23:
            case 25:
            case 39:
            case 40:
                bMapHandler = this.mMapHandlerHashMap.get(7);
                break;
            case 2:
            case 10:
            case 19:
                bMapHandler = this.mMapHandlerHashMap.get(10);
                break;
            case 4:
            case 5:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 26:
            case 29:
            case 38:
            case 48:
            case 49:
            case 50:
                bMapHandler = this.mMapHandlerHashMap.get(6);
                break;
            case 6:
            case 30:
            case 42:
                bMapHandler = this.mMapHandlerHashMap.get(0);
                break;
            case 9:
            case 16:
            case 20:
            case 21:
            case 24:
            case 27:
            case 28:
            case 31:
            case 34:
            case 35:
            case 44:
            case 46:
                bMapHandler = this.mMapHandlerHashMap.get(1);
                break;
            case 15:
            case 32:
            case 36:
            case 41:
                bMapHandler = this.mMapHandlerHashMap.get(9);
                break;
            case 17:
            case 45:
            case 47:
                bMapHandler = this.mMapHandlerHashMap.get(11);
                break;
            case 33:
            case 37:
                bMapHandler = this.mMapHandlerHashMap.get(8);
                break;
            default:
                bMapHandler = !str.startsWith("flutter_bmfmap/map/get") ? null : this.mMapHandlerHashMap.get(6);
                break;
        }
        if (bMapHandler == null) {
            return;
        }
        bMapHandler.handlerMethodCallResult(context, methodCall, result);
    }

    public void release() {
        HashMap<Integer, BMapHandler> map = this.mMapHandlerHashMap;
        if (map == null || map.size() == 0) {
            return;
        }
        for (BMapHandler bMapHandler : this.mMapHandlerHashMap.values()) {
            if (bMapHandler != null) {
                bMapHandler.clean();
            }
        }
    }
}
