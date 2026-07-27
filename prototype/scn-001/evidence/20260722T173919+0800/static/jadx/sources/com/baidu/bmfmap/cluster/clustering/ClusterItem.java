package com.baidu.bmfmap.cluster.clustering;

import android.os.Bundle;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public interface ClusterItem {
    BitmapDescriptor getBitmapDescriptor();

    Bundle getExtras();

    LatLng getPosition();
}
