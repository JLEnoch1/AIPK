package com.baidu.bmfmap.cluster.clustering;

import com.baidu.bmfmap.cluster.clustering.ClusterItem;
import com.baidu.mapapi.model.LatLng;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface Cluster<T extends ClusterItem> {
    Collection<T> getItems();

    LatLng getPosition();

    int getSize();
}
