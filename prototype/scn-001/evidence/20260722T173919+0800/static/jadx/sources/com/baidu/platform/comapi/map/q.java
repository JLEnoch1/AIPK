package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements com.baidu.platform.comjni.map.basemap.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f5983a = "com.baidu.platform.comapi.map.q";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map<Long, InnerOverlay> f5984b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AppBaseMap f5985c;

    public q(AppBaseMap appBaseMap) {
        this.f5985c = appBaseMap;
    }

    public void a(InnerOverlay innerOverlay) {
        this.f5984b.put(Long.valueOf(innerOverlay.mLayerID), innerOverlay);
        innerOverlay.SetMapParam(innerOverlay.mLayerID, this.f5985c);
    }

    @Override // com.baidu.platform.comjni.map.basemap.a
    public boolean hasLayer(long j) {
        return this.f5984b.containsKey(Long.valueOf(j));
    }

    @Override // com.baidu.platform.comjni.map.basemap.a
    public int mapLayerDataReq(Bundle bundle, long j, int i) {
        long jCurrentTimeMillis = l.f5981a ? System.currentTimeMillis() : 0L;
        InnerOverlay innerOverlay = this.f5984b.get(Long.valueOf(j));
        if (innerOverlay != null && (innerOverlay instanceof com.baidu.mapsdkplatform.comapi.map.z.a)) {
            com.baidu.mapsdkplatform.comapi.map.z.a aVar = (com.baidu.mapsdkplatform.comapi.map.z.a) innerOverlay;
            if (aVar.c()) {
                bundle.putString("statusupdate", innerOverlay.getData());
                if (!aVar.b()) {
                    aVar.c(false);
                }
                return aVar.getType();
            }
        }
        if (innerOverlay == null) {
            return 0;
        }
        String data = innerOverlay.getData();
        if (this.f5985c.LayersIsShow(j)) {
            bundle.putString("jsondata", data);
            Bundle param = innerOverlay.getParam();
            if (param != null) {
                bundle.putBundle(RemoteMessageConst.MessageBody.PARAM, param);
            }
        } else {
            bundle.putString("jsondata", null);
        }
        if (l.f5981a) {
            l.a(f5983a, "MapLayerDataReq:" + j + " tag:" + innerOverlay.getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms] LayerData:" + data);
        }
        return innerOverlay.getType();
    }

    public void a(Overlay overlay) {
        this.f5984b.remove(Long.valueOf(overlay.mLayerID));
    }

    public void a() {
        if (this.f5985c != null) {
            for (Long l : this.f5984b.keySet()) {
                if (l.longValue() > 0) {
                    this.f5985c.ClearLayer(l.longValue());
                    this.f5985c.RemoveLayer(l.longValue());
                }
            }
        }
        this.f5984b.clear();
    }
}
