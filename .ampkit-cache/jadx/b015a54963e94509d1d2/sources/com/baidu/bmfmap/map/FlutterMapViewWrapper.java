package com.baidu.bmfmap.map;

import com.baidu.bmfmap.interfaces.BMFMapViewInterface;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.TextureMapView;

/* JADX INFO: loaded from: classes.dex */
public abstract class FlutterMapViewWrapper implements BMFMapViewInterface {
    protected String mViewType;

    public abstract BaiduMap getBaiduMap();

    public MapView getMapView() {
        return null;
    }

    public TextureMapView getTextureMapView() {
        return null;
    }

    public String getViewType() {
        return this.mViewType;
    }
}
