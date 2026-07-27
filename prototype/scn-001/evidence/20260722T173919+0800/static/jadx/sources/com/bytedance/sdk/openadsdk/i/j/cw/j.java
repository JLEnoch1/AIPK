package com.bytedance.sdk.openadsdk.i.j.cw;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.AdConfig;
import defpackage.xy4;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static SparseArray<Object> j(final AdConfig adConfig) {
        if (adConfig == null) {
            return new SparseArray<>();
        }
        xy4 xy4VarA = xy4.a();
        xy4VarA.h(261001, adConfig.getAppId());
        xy4VarA.h(261002, adConfig.getAppName());
        xy4VarA.i(261003, adConfig.isPaid());
        xy4VarA.h(261004, adConfig.getKeywords());
        xy4VarA.h(261005, adConfig.getData());
        xy4VarA.e(261006, adConfig.getTitleBarTheme());
        xy4VarA.i(261007, adConfig.isAllowShowNotify());
        xy4VarA.i(261008, adConfig.isDebug());
        xy4VarA.g(261009, adConfig.getDirectDownloadNetworkType());
        xy4VarA.i(261011, adConfig.isSupportMultiProcess());
        xy4VarA.g(261012, r.j(adConfig.getCustomController()));
        xy4VarA.g(261013, new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.j.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adConfig.getPluginUpdateConfig());
            }
        });
        xy4VarA.g(261014, new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.j.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adConfig.getAgeGroup());
            }
        });
        xy4VarA.g(261015, new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.j.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adConfig.getThemeStatus());
            }
        });
        xy4VarA.g(261016, adConfig.getMediationConfig() != null ? com.bytedance.sdk.openadsdk.mediation.init.j.j.j.j.j(adConfig.getMediationConfig()) : null);
        xy4VarA.i(261017, adConfig.isUseMediation());
        xy4VarA.g(261018, new Supplier<Map<String, Object>>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.j.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return adConfig.getInitExtra();
            }
        });
        return xy4VarA.k().sparseArray();
    }
}
