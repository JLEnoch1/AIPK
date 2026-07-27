package com.bytedance.sdk.openadsdk.i.j.cw;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTCustomController;
import defpackage.xy4;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    public static final SparseArray<Object> j(final TTCustomController tTCustomController) {
        xy4 xy4VarA = xy4.a();
        xy4VarA.g(262101, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseLocation());
            }
        });
        xy4VarA.g(262102, new Supplier<SparseArray<Object>>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public SparseArray<Object> get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return cw.j(tTCustomController2 == null ? null : tTCustomController2.getTTLocation());
            }
        });
        xy4VarA.g(262103, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.alist());
            }
        });
        xy4VarA.g(262104, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.10
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUsePhoneState());
            }
        });
        xy4VarA.g(262105, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.11
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getDevImei();
            }
        });
        xy4VarA.g(262106, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.12
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseWifiState());
            }
        });
        xy4VarA.g(262107, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.13
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getMacAddress();
            }
        });
        xy4VarA.g(262108, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.14
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseWriteExternal());
            }
        });
        xy4VarA.g(262109, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.15
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getDevOaid();
            }
        });
        xy4VarA.g(262110, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseAndroidId());
            }
        });
        xy4VarA.g(262113, (tTCustomController == null || tTCustomController.getMediationPrivacyConfig() == null) ? null : com.bytedance.sdk.openadsdk.mediation.init.j.j.j.xt.j(tTCustomController.getMediationPrivacyConfig()));
        xy4VarA.g(262112, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.getAndroidId();
            }
        });
        xy4VarA.g(262111, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUsePermissionRecordAudio());
            }
        });
        xy4VarA.g(262119, new Supplier<Map>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Map get() {
                TTCustomController tTCustomController2 = tTCustomController;
                if (tTCustomController2 == null) {
                    return null;
                }
                return tTCustomController2.userPrivacyConfig();
            }
        });
        xy4VarA.g(262120, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                TTCustomController tTCustomController2 = tTCustomController;
                return Boolean.valueOf(tTCustomController2 == null || tTCustomController2.isCanUseMessage());
            }
        });
        xy4VarA.g(262121, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.r.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(tTCustomController == null);
            }
        });
        return xy4VarA.k().sparseArray();
    }
}
