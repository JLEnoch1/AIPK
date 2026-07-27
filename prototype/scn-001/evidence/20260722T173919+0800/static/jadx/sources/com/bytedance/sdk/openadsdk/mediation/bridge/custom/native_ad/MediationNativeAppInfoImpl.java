package com.bytedance.sdk.openadsdk.mediation.bridge.custom.native_ad;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationNativeAdAppInfo;
import com.bytedance.sdk.openadsdk.mediation.j.j;

/* JADX INFO: loaded from: classes3.dex */
public class MediationNativeAppInfoImpl extends j {
    private MediationNativeAdAppInfo j;
    private SparseArray<Object> xt = new SparseArray<>();

    public MediationNativeAppInfoImpl(MediationNativeAdAppInfo mediationNativeAdAppInfo) {
        this.j = mediationNativeAdAppInfo;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.j.j
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) values();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.j.j
    public SparseArray<Object> get() {
        SparseArray<Object> sparseArrayValues = values();
        if (sparseArrayValues != null) {
            return sparseArrayValues;
        }
        return null;
    }

    public SparseArray<Object> values() {
        MediationNativeAdAppInfo mediationNativeAdAppInfo = this.j;
        if (mediationNativeAdAppInfo != null) {
            this.xt.put(8505, mediationNativeAdAppInfo.getAppName());
            this.xt.put(8506, this.j.getAuthorName());
            this.xt.put(8507, Long.valueOf(this.j.getPackageSizeBytes()));
            this.xt.put(8508, this.j.getPermissionsUrl());
            this.xt.put(8509, this.j.getPermissionsMap());
            this.xt.put(8510, this.j.getPrivacyAgreement());
            this.xt.put(8511, this.j.getVersionName());
            this.xt.put(8512, this.j.getAppInfoExtra());
        }
        return this.xt;
    }
}
