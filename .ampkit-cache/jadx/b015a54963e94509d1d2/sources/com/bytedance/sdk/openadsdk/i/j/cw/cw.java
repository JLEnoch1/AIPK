package com.bytedance.sdk.openadsdk.i.j.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.LocationProvider;
import defpackage.xy4;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements LocationProvider {
    private ValueSet j;

    public cw(ValueSet valueSet) {
        this.j = valueSet == null ? xy4.f27907c : valueSet;
    }

    public static SparseArray<Object> j(LocationProvider locationProvider) {
        if (locationProvider == null) {
            return null;
        }
        xy4 xy4VarA = xy4.a();
        xy4VarA.c(262001, locationProvider.getLatitude());
        xy4VarA.c(262002, locationProvider.getLongitude());
        return xy4VarA.k().sparseArray();
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.j.doubleValue(262001);
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.j.doubleValue(262002);
    }
}
