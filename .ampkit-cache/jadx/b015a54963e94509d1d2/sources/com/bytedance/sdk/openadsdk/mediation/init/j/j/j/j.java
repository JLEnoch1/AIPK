package com.bytedance.sdk.openadsdk.mediation.init.j.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;
import defpackage.xy4;
import java.util.Map;
import java.util.function.Supplier;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static final SparseArray<Object> j(final IMediationConfig iMediationConfig) {
        xy4 xy4VarA = xy4.a();
        if (iMediationConfig == null) {
            return null;
        }
        xy4VarA.g(264101, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return iMediationConfig.getPublisherDid();
            }
        });
        xy4VarA.g(264102, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isOpenAdnTest());
            }
        });
        xy4VarA.g(264103, iMediationConfig.getMediationConfigUserInfoForSegment() != null ? cw.j(iMediationConfig.getMediationConfigUserInfoForSegment()) : null);
        xy4VarA.g(264104, new Supplier<Map<String, Object>>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return iMediationConfig.getLocalExtra();
            }
        });
        xy4VarA.g(264105, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.getHttps());
            }
        });
        xy4VarA.g(264106, new Supplier<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public JSONObject get() {
                return iMediationConfig.getCustomLocalConfig();
            }
        });
        xy4VarA.g(264107, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return iMediationConfig.getOpensdkVer();
            }
        });
        xy4VarA.g(264108, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isWxInstalled());
            }
        });
        xy4VarA.g(264109, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isSupportH265());
            }
        });
        xy4VarA.g(264110, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.10
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationConfig.isSupportSplashZoomout());
            }
        });
        xy4VarA.g(264111, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return iMediationConfig.wxAppId();
            }
        });
        return xy4VarA.k().sparseArray();
    }
}
