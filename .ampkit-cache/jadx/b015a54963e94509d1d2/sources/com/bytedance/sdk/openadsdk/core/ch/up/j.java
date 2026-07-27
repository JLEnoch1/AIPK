package com.bytedance.sdk.openadsdk.core.ch.up;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ats.cw;
import com.bytedance.sdk.openadsdk.core.ch.xt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public class j implements xt {
    private static volatile j j;

    public static j xt() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j() {
        return "ugen_render";
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j(String str) {
        int iXt = cw.xt(j()).xt(str, 0);
        return (iXt == 0 && (str.equals("h5_render_success") || str.equals("h5_render_fail") || str.equals("native_render_success") || str.equals("native_render_fail"))) ? "0" : String.valueOf(iXt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public void j(String str, String str2) {
        com.bytedance.sdk.component.r.j.xt xtVarXt = cw.xt(j());
        synchronized (xtVarXt) {
            if (str.equals("h5_render_success") || str.equals("h5_render_fail")) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(xtVarXt.xt("key_h5_render_result_list", new HashSet()));
                if (linkedHashSet.size() >= 100) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        if (TextUtils.isEmpty(str3)) {
                            it.remove();
                        } else {
                            if ((System.currentTimeMillis() - Long.parseLong(str3.substring(0, str3.length() - 1))) / 3600000.0d <= 168.0d && linkedHashSet.size() < 100) {
                                break;
                            }
                            it.remove();
                            if (str3.endsWith("0")) {
                                xtVarXt.j("h5_render_success", xtVarXt.xt("h5_render_success", 0) - 1);
                            } else if (str3.endsWith("1")) {
                                xtVarXt.j("h5_render_fail", xtVarXt.xt("h5_render_fail", 0) - 1);
                            }
                        }
                    }
                }
                if (str.equals("h5_render_success")) {
                    xtVarXt.j("h5_render_success", xtVarXt.xt("h5_render_success", 0) + 1);
                } else {
                    xtVarXt.j("h5_render_fail", xtVarXt.xt("h5_render_fail", 0) + 1);
                }
                linkedHashSet.add(str2);
                xtVarXt.j("key_h5_render_result_list", new HashSet(new ArrayList(linkedHashSet)));
            }
            if (str.equals("native_render_success") || str.equals("native_render_fail")) {
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(xtVarXt.xt("native_key_render_result_list", new HashSet()));
                if (linkedHashSet2.size() >= 100) {
                    Iterator it2 = linkedHashSet2.iterator();
                    while (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        if (TextUtils.isEmpty(str4)) {
                            it2.remove();
                        } else {
                            if ((System.currentTimeMillis() - Long.parseLong(str4.substring(0, str4.length() - 1))) / 3600000.0d <= 168.0d && linkedHashSet2.size() < 100) {
                                break;
                            }
                            it2.remove();
                            if (str4.endsWith("0")) {
                                xtVarXt.j("native_render_success", xtVarXt.xt("native_render_success", 0) - 1);
                            } else if (str4.endsWith("1")) {
                                xtVarXt.j("native_render_fail", xtVarXt.xt("native_render_fail", 0) - 1);
                            }
                        }
                    }
                }
                if (str.equals("native_render_success")) {
                    xtVarXt.j("native_render_success", xtVarXt.xt("native_render_success", 0) + 1);
                } else {
                    xtVarXt.j("native_render_fail", xtVarXt.xt("native_render_fail", 0) + 1);
                }
                linkedHashSet2.add(str2);
                xtVarXt.j("native_key_render_result_list", new HashSet(new ArrayList(linkedHashSet2)));
            }
        }
    }
}
