package com.baidu.bmfmap.cluster.listener;

import com.baidu.mapapi.map.Marker;

/* JADX INFO: loaded from: classes.dex */
public interface ClusterMarkerDragListener {
    void onMarkerDrag(Marker marker);

    void onMarkerDragEnd(Marker marker);

    void onMarkerDragStart(Marker marker);
}
