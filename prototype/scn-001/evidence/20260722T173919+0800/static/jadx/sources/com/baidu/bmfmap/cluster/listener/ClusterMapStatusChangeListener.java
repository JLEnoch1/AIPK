package com.baidu.bmfmap.cluster.listener;

import com.baidu.mapapi.map.MapStatus;

/* JADX INFO: loaded from: classes.dex */
public interface ClusterMapStatusChangeListener {
    void onMapStatusChange(MapStatus mapStatus);

    void onMapStatusChangeFinish(MapStatus mapStatus);

    void onMapStatusChangeStart(MapStatus mapStatus);

    void onMapStatusChangeStart(MapStatus mapStatus, int i);
}
