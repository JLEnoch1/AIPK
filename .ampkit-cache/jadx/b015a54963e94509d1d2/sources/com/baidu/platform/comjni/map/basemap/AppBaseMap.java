package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import com.baidu.platform.comapi.map.j;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class AppBaseMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NABaseMap f6045b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f6044a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReadWriteLock f6046c = new ReentrantReadWriteLock(true);

    public AppBaseMap() {
        this.f6045b = null;
        this.f6045b = new NABaseMap();
    }

    public static void renderClearShaderCache(String str) {
        NABaseMap.renderClearShaderCache(str);
    }

    public void AddItemData(Bundle bundle) {
        AddItemData(bundle, false);
    }

    public long AddLayer(int i, int i2, String str) {
        return this.f6045b.addLayer(i, i2, str);
    }

    public void AddPopupData(Bundle bundle) {
        this.f6045b.addPopupData(bundle);
    }

    public void AddRtPopData(Bundle bundle) {
        this.f6045b.addRtPopData(bundle);
    }

    public void AddStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (this.f6044a != 0) {
            this.f6045b.addStreetCustomMarker(bundle, bitmap);
        }
    }

    public void BeginLocationLayerAnimation() {
        this.f6045b.beginLocationLayerAnimation();
    }

    public void ClearLayer(long j) {
        this.f6045b.clearLayer(j);
    }

    public void ClearLocationLayerData(Bundle bundle) {
        this.f6045b.clearLocationLayerData(bundle);
    }

    public void ClearMistmapLayer() {
        this.f6045b.clearMistmapLayer();
    }

    public void ClearSDKLayer(long j) {
        this.f6045b.clearSDKLayer(j);
    }

    public boolean CloseCache() {
        return this.f6045b.closeCache();
    }

    public boolean Create() {
        try {
            this.f6046c.writeLock().lock();
            this.f6044a = this.f6045b.create();
            this.f6046c.writeLock().unlock();
            return true;
        } catch (Throwable th) {
            this.f6046c.writeLock().unlock();
            throw th;
        }
    }

    public boolean CreateByDuplicate(long j) {
        long jCreateByDuplicate = this.f6045b.createByDuplicate(j);
        this.f6044a = jCreateByDuplicate;
        return jCreateByDuplicate != 0;
    }

    public long CreateDuplicate() {
        return this.f6045b.createDuplicate();
    }

    public int Draw() {
        if (this.f6044a != 0) {
            return this.f6045b.draw();
        }
        return 0;
    }

    public String GeoPtToScrPoint(int i, int i2) {
        return this.f6045b.geoPtToScrPoint(i, i2);
    }

    public float GetAdapterZoomUnitsEx() {
        return this.f6045b.getAdapterZoomUnitsEx();
    }

    public int GetCacheSize(int i) {
        return this.f6045b.getCacheSize(i);
    }

    public String GetCityInfoByID(int i) {
        return this.f6045b.getCityInfoByID(i);
    }

    public Bundle GetDrawingMapStatus() {
        return this.f6045b.getDrawingMapStatus();
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return this.f6045b.getFZoomToBoundF(bundle, bundle2);
    }

    public String GetFocusedBaseIndoorMapInfo() {
        if (this.f6044a != 0) {
            return this.f6045b.getFocusedBaseIndoorMapInfo();
        }
        return null;
    }

    public long GetId() {
        return this.f6044a;
    }

    public int GetMapRenderType() {
        return this.f6045b.getMapRenderType();
    }

    public Bundle GetMapStatus(boolean z) {
        return this.f6045b.getMapStatus(z);
    }

    public String GetNearlyObjID(long j, int i, int i2, int i3) {
        return this.f6045b.getNearlyObjID(j, i, i2, i3);
    }

    public int GetVMPMapCityInfo(Bundle bundle) {
        return this.f6045b.getVMPMapCityInfo(bundle);
    }

    public float GetZoomToBound(Bundle bundle, int i, int i2) {
        return this.f6045b.getZoomToBound(bundle, i, i2);
    }

    public float GetZoomToBoundF(Bundle bundle) {
        return this.f6045b.getZoomToBoundF(bundle);
    }

    @Deprecated
    public boolean Init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2) {
        return this.f6044a != 0 && this.f6045b.init(str, str2, str3, str4, str5, str6, str7, i, i2, i3, i4, i5, i6, i7, z, z2);
    }

    public boolean IsBaseIndoorMapMode() {
        return this.f6044a != 0 && this.f6045b.isBaseIndoorMapMode();
    }

    public boolean IsPointInFocusBarBorder(double d, double d2, double d3) {
        return this.f6044a != 0 && this.f6045b.isPointInFocusBarBorder(d, d2, d3);
    }

    public boolean IsPointInFocusIDRBorder(double d, double d2) {
        return this.f6044a != 0 && this.f6045b.isPointInFocusIDRBorder(d, d2);
    }

    public boolean IsStreetArrowShown() {
        return this.f6045b.isStreetArrowShown();
    }

    public boolean IsStreetCustomMarkerShown() {
        return this.f6045b.isStreetCustomMarkerShown();
    }

    public boolean IsStreetPOIMarkerShown() {
        return this.f6044a != 0 && this.f6045b.isStreetPOIMarkerShown();
    }

    public boolean IsStreetRoadClickable() {
        return this.f6045b.isStreetRoadClickable();
    }

    public boolean LayersIsShow(long j) {
        return this.f6045b.layersIsShow(j);
    }

    public void MoveToScrPoint(int i, int i2) {
        this.f6045b.moveToScrPoint(i, i2);
    }

    public void OnBackground() {
        try {
            this.f6046c.readLock().lock();
            if (this.f6044a != 0) {
                this.f6045b.onBackground();
            }
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public void OnForeground() {
        try {
            this.f6046c.readLock().lock();
            if (this.f6044a != 0) {
                this.f6045b.onForeground();
            }
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public String OnHotcityGet() {
        return this.f6045b.onHotcityGet();
    }

    public void OnPause() {
        try {
            this.f6046c.readLock().lock();
            if (this.f6044a != 0) {
                this.f6045b.onPause();
            }
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public boolean OnRecordAdd(int i) {
        return this.f6045b.onRecordAdd(i);
    }

    public String OnRecordGetAll() {
        return this.f6045b.onRecordGetAll();
    }

    public String OnRecordGetAt(int i) {
        return this.f6045b.onRecordGetAt(i);
    }

    public boolean OnRecordImport(boolean z, boolean z2) {
        return this.f6045b.onRecordImport(z, z2);
    }

    public boolean OnRecordReload(int i, boolean z) {
        return this.f6045b.onRecordReload(i, z);
    }

    public boolean OnRecordRemove(int i, boolean z) {
        return this.f6045b.onRecordRemove(i, z);
    }

    public boolean OnRecordStart(int i, boolean z, int i2) {
        return this.f6045b.onRecordStart(i, z, i2);
    }

    public boolean OnRecordSuspend(int i, boolean z, int i2) {
        return this.f6045b.onRecordSuspend(i, z, i2);
    }

    public void OnResume() {
        try {
            this.f6046c.readLock().lock();
            if (this.f6044a != 0) {
                this.f6045b.onResume();
            }
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public String OnSchcityGet(String str) {
        return this.f6045b.onSchcityGet(str);
    }

    public boolean OnUsrcityMsgInterval(int i) {
        return this.f6045b.onUsrcityMsgInterval(i);
    }

    public int OnWifiRecordAdd(int i) {
        return this.f6045b.onWifiRecordAdd(i);
    }

    public boolean Release() {
        try {
            this.f6046c.writeLock().lock();
            long j = this.f6044a;
            if (j == 0) {
                this.f6046c.writeLock().unlock();
                return false;
            }
            BaseMapCallback.release(j);
            this.f6045b.dispose();
            this.f6044a = 0L;
            this.f6046c.writeLock().unlock();
            return true;
        } catch (Throwable th) {
            this.f6046c.writeLock().unlock();
            throw th;
        }
    }

    public void Remo() {
    }

    public boolean RemoveItemData(Bundle bundle) {
        return this.f6045b.removeItemData(bundle);
    }

    public void RemoveLayer(long j) {
        this.f6045b.removeLayer(j);
    }

    public void RemoveStreetAllCustomMarker() {
        this.f6045b.removeStreetAllCustomMarker();
    }

    public void RemoveStreetCustomMaker(String str) {
        this.f6045b.removeStreetCustomMaker(str);
    }

    public void ResetImageRes() {
        if (this.f6044a != 0) {
            this.f6045b.resetImageRes();
        }
    }

    public boolean ResumeCache() {
        return this.f6045b.resumeCache();
    }

    public boolean SaveCache() {
        try {
            return this.f6045b.saveCache();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void SaveScreenToLocal(String str, String str2) {
        this.f6045b.saveScreenToLocal(str, str2);
    }

    public String ScrPtToGeoPoint(int i, int i2) {
        return this.f6045b.scrPtToGeoPoint(i, i2);
    }

    public void SetAllStreetCustomMarkerVisibility(boolean z) {
        if (this.f6044a != 0) {
            this.f6045b.setAllStreetCustomMarkerVisibility(z);
        }
    }

    public boolean SetCallback(a aVar) {
        if (aVar != null) {
            long j = this.f6044a;
            if (j != 0 && BaseMapCallback.setMapCallback(j, aVar)) {
                return true;
            }
        }
        return false;
    }

    public void SetFocus(long j, long j2, boolean z, Bundle bundle) {
        this.f6045b.setFocus(j, j2, z, bundle);
    }

    public boolean SetItsPreTime(int i, int i2, int i3) {
        return this.f6045b.setItsPreTime(i, i2, i3);
    }

    public boolean SetLayerSceneMode(long j, int i) {
        return this.f6045b.setLayerSceneMode(j, i);
    }

    public void SetLayersClickable(long j, boolean z) {
        this.f6045b.setLayersClickable(j, z);
    }

    public void SetLocationLayerData(Bundle bundle) {
        this.f6045b.setLocationLayerData(bundle);
    }

    public int SetMapControlMode(int i) {
        return this.f6045b.setMapControlMode(i);
    }

    public void SetMapStatus(Bundle bundle) {
        this.f6045b.setMapStatus(bundle);
    }

    public void SetNewMapStatus(Bundle bundle) {
        this.f6045b.setNewMapStatus(bundle);
    }

    public boolean SetSDKLayerCallback(MapSDKLayerDataInterface mapSDKLayerDataInterface) {
        if (mapSDKLayerDataInterface != null) {
            long j = this.f6044a;
            if (j != 0 && BaseMapCallback.setMapSDKCallback(j, mapSDKLayerDataInterface)) {
                return true;
            }
        }
        return false;
    }

    public void SetStreetArrowShow(boolean z) {
        this.f6045b.setStreetArrowShow(z);
    }

    public void SetStreetMarkerClickable(String str, boolean z) {
        this.f6045b.setStreetMarkerClickable(str, z);
    }

    public void SetStreetRoadClickable(boolean z) {
        this.f6045b.setStreetRoadClickable(z);
    }

    public void SetStyleMode(int i) {
        this.f6045b.setStyleMode(i);
    }

    public void SetTargetStreetCustomMarkerVisibility(boolean z, String str) {
        if (this.f6044a != 0) {
            this.f6045b.setTargetStreetCustomMarkerVisibility(z, str);
        }
    }

    public void ShowBaseIndoorMap(boolean z) {
        this.f6045b.showBaseIndoorMap(z);
    }

    public void ShowHotMap(boolean z, int i) {
        this.f6045b.showHotMap(z, i);
    }

    public void ShowLayers(long j, boolean z) {
        if (this.f6044a != 0) {
            this.f6045b.showLayers(j, z);
        }
    }

    public void ShowMistMap(boolean z, String str) {
        this.f6045b.showMistMap(z, str);
    }

    public void ShowSatelliteMap(boolean z) {
        this.f6045b.showSatelliteMap(z);
    }

    public void ShowStreetPOIMarker(boolean z) {
        if (this.f6044a != 0) {
            this.f6045b.showStreetPOIMarker(z);
        }
    }

    public void ShowStreetRoadMap(boolean z) {
        this.f6045b.showStreetRoadMap(z);
    }

    public void ShowTrafficMap(boolean z) {
        this.f6045b.showTrafficMap(z);
    }

    public void StartIndoorAnimation() {
        this.f6045b.startIndoorAnimation();
    }

    public boolean SwitchBaseIndoorMapFloor(String str, String str2) {
        return this.f6045b.switchBaseIndoorMapFloor(str, str2);
    }

    public boolean SwitchLayer(long j, long j2) {
        return this.f6045b.switchLayer(j, j2);
    }

    public void UpdateLayers(long j) {
        this.f6045b.updateLayers(j);
    }

    public void add3DModelIDForFilterList(String str) {
        this.f6045b.add3DModelIDForFilterList(str);
    }

    public boolean addBmLayerBelow(long j, long j2, int i, int i2) {
        return this.f6045b.addBmLayerBelow(j, j2, i, i2);
    }

    public void addHexagonMapData(long j, Bundle bundle) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.addHexagonMapData(j, bundle);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f6045b.addOneOverlayItem(bundle);
    }

    public void addOverlayItems(Bundle[] bundleArr, int i) {
        this.f6045b.addOverlayItems(bundleArr, i);
    }

    public boolean addSDKTileData(Bundle bundle) {
        return this.f6045b.nativeAddTileOverlay(this.f6044a, bundle);
    }

    public void cancelPreload(int i) {
        this.f6045b.cancelPreload(i);
    }

    public boolean cleanCache(int i, boolean z) {
        return this.f6045b.cleanCache(i, z);
    }

    public boolean cleanSDKTileDataCache(long j) {
        return this.f6045b.nativeCleanSDKTileDataCache(this.f6044a, j);
    }

    public void clearFullscreenMaskColor() {
        this.f6045b.clearFullscreenMaskColor();
    }

    public void clearHeatMapLayerCache(long j) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHeatMapLayerCache(j);
    }

    public void clearHexagonLayerCache(long j) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHexagonLayerCache(j);
    }

    public void clearParticleSystemMemory() {
        this.f6045b.clearParticleSystemMemory();
    }

    public void clearUniversalLayer() {
        this.f6045b.clearUniversalLayer();
    }

    public void closeParticleEffect(String str) {
        this.f6045b.closeParticleEffect(str);
    }

    public void closeParticleEffectByType(int i) {
        this.f6045b.closeParticleEffectByType(i);
    }

    public boolean customParticleEffectByType(int i, Bundle bundle) {
        return this.f6045b.customParticleEffectByType(i, bundle);
    }

    public void enablePOIAnimation(boolean z) {
        try {
            this.f6046c.readLock().lock();
            this.f6045b.enablePOIAnimation(z);
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public void entryFeedTopic(int i, String str, String str2) {
        this.f6045b.entrySearchTopic(i, str, str2);
    }

    public void entrySearchTopic(int i) {
        this.f6045b.entrySearchTopic(i, "", "");
    }

    public void exitSearchTopic() {
        this.f6045b.exitSearchTopic();
    }

    public void focusTrafficUGCLabel() {
        this.f6045b.focusTrafficUGCLabel();
    }

    public String geoPt3ToScrPoint(int i, int i2, int i3) {
        return this.f6045b.geoPt3ToScrPoint(i, i2, i3);
    }

    public boolean get3DModelEnable() {
        return this.f6045b.get3DModelEnable();
    }

    public Bundle getBaseRoadData() {
        NABaseMap nABaseMap;
        if (isSupBackgroundDraw() && (nABaseMap = this.f6045b) != null) {
            return nABaseMap.getBaseRoadData();
        }
        return null;
    }

    public boolean getCityInfoByBound(Bundle bundle) {
        return this.f6045b.getCityInfoByBound(bundle);
    }

    public String getCurDrawPoiInfo(int i) {
        return this.f6045b.getCurDrawPoiInfo(i);
    }

    public boolean getCustomTrafficColorEnable() {
        return this.f6045b.getCustomTrafficColorEnable();
    }

    public boolean getDEMEnable() {
        return this.f6045b.getDEMEnable();
    }

    public float getDpiScale() {
        return this.f6045b.getDpiScale();
    }

    public boolean getDrawHouseHeightEnable() {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.getDrawHouseHeightEnable();
    }

    public int getFontSizeLevel() {
        return this.f6045b.getFontSizeLevel();
    }

    public int getHouseSmoothLevel() {
        return this.f6045b.getHouseSmoothLevel();
    }

    public int getIndoorMapShowMode(String str) {
        return this.f6045b.getIndoorMapShowMode(str);
    }

    public long getLayerIDByTag(String str) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return 0L;
        }
        return nABaseMap.getLayerIDByTag(str);
    }

    public boolean getMapBarData(Bundle bundle) {
        return this.f6045b.getMapBarData(bundle);
    }

    public int getMapLanguage() {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return 0;
        }
        return nABaseMap.getMapLanguage();
    }

    public int getMapScene() {
        return this.f6045b.getMapScene();
    }

    public int getMapSceneAttr() {
        return this.f6045b.getMapSceneAttr();
    }

    public Bundle getMapStatusLimits() {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return null;
        }
        return nABaseMap.getMapStatusLimits();
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        return this.f6045b.getMapStatusLimitsLevel(iArr);
    }

    public int getMapTheme() {
        return this.f6045b.getMapTheme();
    }

    public String getPoiMarkData(int i, int i2, int i3, int i4, boolean z) {
        return this.f6045b.getPoiMarkData(i, i2, i3, i4, z);
    }

    public boolean getPoiTagEnable(int i) {
        return this.f6045b.getPoiTagEnable(i);
    }

    public float[] getProjectionMatrix() {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getProjectMatrix(fArr);
        return fArr;
    }

    public String getProjectionPt(String str) {
        return this.f6045b.getProjectionPt(str);
    }

    public int getScaleLevel(int i, int i2) {
        return this.f6045b.getScaleLevel(i, i2);
    }

    public int getSkyboxStyle() {
        return this.f6045b.getSkyboxStyle();
    }

    public String getStreetRoadNearPointFromCenter(double d, double d2, int i) {
        return this.f6045b.getStreetRoadNearPointFromCenter(d, d2, i);
    }

    public float[] getViewMatrix() {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getViewMatrix(fArr);
        return fArr;
    }

    public boolean getVirtualPoiShowEnable() {
        return this.f6045b.getVirtualPoiShowEnable();
    }

    public boolean importMapTheme(int i) {
        return this.f6045b.importMapTheme(i);
    }

    public boolean initCustomStyle(String str, String str2) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.initCustomStyle(str, str2);
    }

    public void initHeatMapData(long j, Bundle bundle) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.initHeatMapData(j, bundle);
    }

    public boolean initWithOptions(Bundle bundle, boolean z) {
        return this.f6044a != 0 && this.f6045b.initWithOptions(bundle, z);
    }

    public void interruptDraw(boolean z) {
        this.f6045b.interruptDraw(z);
    }

    public boolean isAnimationRunning() {
        return this.f6045b.isAnimationRunning();
    }

    public boolean isBaseIndoorMapShow() {
        return this.f6044a != 0 && this.f6045b.isBaseIndoorMapShow();
    }

    public boolean isEnableIndoor3D() {
        return this.f6045b.isEnableIndoor3D();
    }

    public boolean isNaviMode() {
        return this.f6045b.isNaviMode();
    }

    public boolean isSupBackgroundDraw() {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.isSupBackgroundDraw();
    }

    public boolean moveLayerBelow(long j, String str) {
        return this.f6045b.moveLayerBelow(j, str);
    }

    public boolean moveLayerBelowTo(long j, int i) {
        return this.f6045b.moveLayerBelowTo(j, i);
    }

    public boolean performAction(String str) {
        return this.f6045b.performAction(str);
    }

    public boolean preLoad(int i, List<j> list) {
        return this.f6045b.preLoad(i, list);
    }

    public void preLoadParticleFile(String str) {
        this.f6045b.preLoadParticleFile(str);
    }

    public byte[] readMapResData(String str) {
        return this.f6045b.readMapResData(str);
    }

    public void recycleMemory(int i) {
        this.f6045b.recycleMemory(i);
    }

    public boolean releaseFromOfflineMap() {
        try {
            this.f6046c.writeLock().lock();
            if (this.f6044a == 0) {
                this.f6046c.writeLock().unlock();
                return false;
            }
            this.f6045b.dispose();
            this.f6044a = 0L;
            this.f6046c.writeLock().unlock();
            return true;
        } catch (Throwable th) {
            this.f6046c.writeLock().unlock();
            throw th;
        }
    }

    public void remove3DModelIDForFilterList(String str) {
        this.f6045b.remove3DModelIDForFilterList(str);
    }

    public void removeBmLayer(long j) {
        this.f6045b.removeBmLayer(j);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f6045b.removeOneOverlayItem(bundle);
    }

    public void removeOverlayItems(Bundle[] bundleArr) {
        this.f6045b.removeOneOverlayItems(bundleArr);
    }

    public void renderDone() {
        try {
            this.f6046c.readLock().lock();
            this.f6045b.renderDone();
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public void renderInit(int i, int i2, Surface surface, int i3) {
        try {
            this.f6046c.readLock().lock();
            this.f6045b.renderInit(i, i2, surface, i3);
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public int renderRender() {
        try {
            this.f6046c.readLock().lock();
            return this.f6045b.renderRender();
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public void renderResize(int i, int i2) {
        try {
            this.f6046c.readLock().lock();
            this.f6045b.renderResize(i, i2);
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public void resize(int i, int i2) {
        if (this.f6044a != 0) {
            this.f6045b.renderResize(i, i2);
        }
    }

    public void set3DModelEnable(boolean z) {
        this.f6045b.set3DModelEnable(z);
    }

    public void setAutoEnter3DByZoomIn(boolean z) {
        this.f6045b.setAutoEnter3DByZoomIn(z);
    }

    public void setBackgroundColor(int i) {
        this.f6045b.setBackgroundColor(i);
    }

    public void setCustomStyleEnable(boolean z) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setCustomStyleEnable(z);
    }

    public void setCustomTrafficColor(int i, int i2, int i3, int i4) {
        this.f6045b.setCustomTrafficColor(i, i2, i3, i4);
    }

    public void setCustomTrafficColorEnable(boolean z) {
        this.f6045b.setCustomTrafficColorEnable(z);
    }

    public void setDEMEnable(boolean z) {
        this.f6045b.setDEMEnable(z);
    }

    public void setDpiScale(float f) {
        this.f6045b.setDpiScale(f);
    }

    public void setDrawHouseHeightEnable(boolean z) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setDrawHouseHeightEnable(z);
    }

    public void setEnableIndoor3D(boolean z) {
        this.f6045b.setEnableIndoor3D(z);
    }

    public void setFeatureConfig(String str) throws JSONException {
        this.f6045b.setFeatureConfig(str);
    }

    public void setFontSizeLevel(int i) {
        this.f6045b.setFontSizeLevel(i);
    }

    public void setFullscreenMaskColor(int i) {
        this.f6045b.setFullscreenMaskColor(i);
    }

    public void setGlobalLightEnable(boolean z) {
        this.f6045b.setGlobalLightEnable(z);
    }

    public void setHeatMapFrameAnimationIndex(long j, int i) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setHeatMapFrameAnimationIndex(j, i);
    }

    public void setHouseSmoothLevel(int i) {
        this.f6045b.setHouseSmoothLevel(i);
    }

    public void setIndoorMapShowMode(String str, int i) {
        this.f6045b.setIndoorMapShowMode(str, i);
    }

    public void setLittle3DEnable(boolean z) {
        this.f6045b.setLittle3DEnable(z);
    }

    public void setMapBackgroundImage(Bundle bundle) {
        this.f6045b.setMapBackgroundImage(bundle);
    }

    public void setMapLanguage(int i, boolean z) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapLanguage(i, z);
    }

    public void setMapScene(int i) {
        this.f6045b.setMapScene(i);
    }

    public boolean setMapSceneAttr(int i) {
        return this.f6045b.setMapSceneAttr(i);
    }

    public void setMapStatusLimits(Bundle bundle) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapStatusLimits(bundle);
    }

    public boolean setMapStatusLimitsLevel(int i, int i2) {
        return this.f6045b.setMapStatusLimitsLevel(i, i2);
    }

    public boolean setMapTheme(int i, Bundle bundle) {
        return this.f6045b.setMapTheme(i, bundle);
    }

    public boolean setMapThemeScene(int i, int i2, Bundle bundle) {
        return this.f6045b.setMapThemeScene(i, i2, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMaxAndMinZoomLevel(bundle);
    }

    public void setPoiTagEnable(int i, boolean z) {
        this.f6045b.setPoiTagEnable(i, z);
    }

    public void setRecommendPOIScene(int i) {
        this.f6045b.setRecommendPOIScene(i);
    }

    public void setSkyboxStyle(int i) {
        this.f6045b.setSkyboxStyle(i);
    }

    public void setStreetLayerNewDesignFlag(boolean z) {
        this.f6045b.setStreetLayerNewDesignFlag(z);
    }

    public void setSupBackgroundDraw(boolean z) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setSupBackgroundDraw(z);
    }

    public boolean setTestSwitch(boolean z) {
        return this.f6045b.setTestSwitch(z);
    }

    public void setTrafficUGCData(String str) {
        this.f6045b.setTrafficUGCData(str);
    }

    public void setUniversalFilter(String str) {
        this.f6045b.setUniversalFilter(str);
    }

    public void setVirtualPoiShowEnable(boolean z) {
        this.f6045b.setVirtualPoiShowEnable(z);
    }

    public void showFootMarkGrid(boolean z, String str) {
        this.f6045b.showFootMarkGrid(z, str);
    }

    public void showOperatorDataByType(boolean z, int i) {
        this.f6045b.showOperatorDataByType(z, i);
    }

    public boolean showParticleEffect(int i) {
        return this.f6045b.showParticleEffect(i);
    }

    public boolean showParticleEffectByFileName(String str) {
        return this.f6045b.showParticleEffectByFileName(str);
    }

    public boolean showParticleEffectByFilenameAndPos(String str, float f, float f2, float f3) {
        return this.f6045b.showParticleEffectByFilenameAndPos(str, f, f2, f3);
    }

    public boolean showParticleEffectByName(String str, boolean z) {
        return this.f6045b.showParticleEffectByName(str, z);
    }

    public boolean showParticleEffectByType(int i) {
        return this.f6045b.showParticleEffectByType(i);
    }

    public boolean showParticleEffectByTypeAndPos(int i, float f, float f2, float f3) {
        return this.f6045b.showParticleEffectByTypeAndPos(i, f, f2, f3);
    }

    public boolean showParticleEffectByTypeAndStyleID(int i, int i2) {
        return this.f6045b.showParticleEffectByTypeAndStyleID(i, i2);
    }

    public void showStreetPopup(boolean z) {
        this.f6045b.showStreetPopup(z);
    }

    public void showTopicPOI(String str, boolean z, String str2, boolean z2) {
        this.f6045b.showTopicPOI(str, z, str2, z2);
    }

    public void showTrafficUGCMap(boolean z) {
        this.f6045b.showTrafficUGCMap(z);
    }

    public void showUniversalLayer(Bundle bundle) {
        this.f6045b.showUniversalLayer(bundle);
    }

    public void startHeatMapFrameAnimation(long j) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.startHeatMapFrameAnimation(j);
    }

    public void stopHeatMapFrameAnimation(long j) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.stopHeatMapFrameAnimation(j);
    }

    public void surfaceDestroyed(Surface surface) {
        try {
            this.f6046c.readLock().lock();
            this.f6045b.surfaceDestroyed(surface);
        } finally {
            this.f6046c.readLock().unlock();
        }
    }

    public void switchDayOrDarkTheme(int i, boolean z) {
        this.f6045b.switchDayOrDarkTheme(i, z);
    }

    public void unFocusTrafficUGCLabel() {
        this.f6045b.unFocusTrafficUGCLabel();
    }

    public void updateBaseLayers() {
        this.f6045b.updateBaseLayers();
    }

    public void updateDrawFPS() {
        this.f6045b.updateDrawFPS();
    }

    public void updateFootMarkGrid() {
        this.f6045b.updateFootMarkGrid();
    }

    public void updateHeatMapData(long j, Bundle bundle) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.updateHeatMapData(j, bundle);
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f6045b.updateOneOverlayItem(bundle);
    }

    public boolean updateSDKTile(Bundle bundle) {
        return this.f6045b.nativeUpdateSDKTile(this.f6044a, bundle);
    }

    public String worldPointToScreenPoint(float f, float f2, float f3) {
        return this.f6045b.worldPointToScreenPoint(f, f2, f3);
    }

    public void AddItemData(Bundle bundle, boolean z) {
        this.f6045b.addItemData(bundle, z);
    }

    public Bundle GetMapStatus() {
        return this.f6045b.getMapStatus(true);
    }

    public void ShowHotMap(boolean z, int i, String str) {
        this.f6045b.showHotMap(z, i, str);
    }

    public void setCustomTrafficColor(int i, int i2, int i3, int i4, boolean z) {
        NABaseMap nABaseMap = this.f6045b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setCustomTrafficColorEnable(z);
        this.f6045b.setCustomTrafficColor(i, i2, i3, i4);
    }
}
