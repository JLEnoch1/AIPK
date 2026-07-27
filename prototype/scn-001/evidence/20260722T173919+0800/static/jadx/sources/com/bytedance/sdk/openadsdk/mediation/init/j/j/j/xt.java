package com.bytedance.sdk.openadsdk.mediation.init.j.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.init.IMediationPrivacyConfig;
import defpackage.xy4;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    public static final SparseArray<Object> j(final IMediationPrivacyConfig iMediationPrivacyConfig) {
        xy4 xy4VarA = xy4.a();
        if (iMediationPrivacyConfig == null) {
            return null;
        }
        xy4VarA.g(262114, new Supplier<List<String>>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.xt.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public List<String> get() {
                return iMediationPrivacyConfig.getCustomAppList();
            }
        });
        xy4VarA.g(262115, new Supplier<List<String>>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.xt.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public List<String> get() {
                return iMediationPrivacyConfig.getCustomDevImeis();
            }
        });
        xy4VarA.g(262116, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.xt.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationPrivacyConfig.isCanUseOaid());
            }
        });
        xy4VarA.g(262117, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.xt.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationPrivacyConfig.isLimitPersonalAds());
            }
        });
        xy4VarA.g(262118, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.init.j.j.j.xt.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(iMediationPrivacyConfig.isProgrammaticRecommend());
            }
        });
        return xy4VarA.k().sparseArray();
    }
}
