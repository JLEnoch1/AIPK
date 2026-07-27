package com.bytedance.sdk.openadsdk.tools;

import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.wq.j.cw;
import com.bytedance.sdk.openadsdk.l.ae;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements cw.j {
    private final cw.j j;
    private xt xt = new xt();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tools.j$j, reason: collision with other inner class name */
    private interface InterfaceC0381j {
        void j(String str, String str2);
    }

    public j(cw.j jVar) {
        this.j = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void cw(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.j.cw(str, str2);
        } else {
            j(str, str2, new InterfaceC0381j() { // from class: com.bytedance.sdk.openadsdk.tools.j.3
                @Override // com.bytedance.sdk.openadsdk.tools.j.InterfaceC0381j
                public void j(String str3, String str4) {
                    j.this.j.cw(str3, str4);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void r(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.j.r(str, str2);
        } else {
            j(str, str2, new InterfaceC0381j() { // from class: com.bytedance.sdk.openadsdk.tools.j.4
                @Override // com.bytedance.sdk.openadsdk.tools.j.InterfaceC0381j
                public void j(String str3, String str4) {
                    j.this.j.r(str3, str4);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void up(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.j.up(str, str2);
        } else {
            j(str, str2, new InterfaceC0381j() { // from class: com.bytedance.sdk.openadsdk.tools.j.5
                @Override // com.bytedance.sdk.openadsdk.tools.j.InterfaceC0381j
                public void j(String str3, String str4) {
                    j.this.j.up(str3, str4);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void j(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.j.j(str, str2);
        } else {
            j(str, str2, new InterfaceC0381j() { // from class: com.bytedance.sdk.openadsdk.tools.j.1
                @Override // com.bytedance.sdk.openadsdk.tools.j.InterfaceC0381j
                public void j(String str3, String str4) {
                    j.this.j.j(str3, str4);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void xt(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.j.xt(str, str2);
        } else {
            j(str, str2, new InterfaceC0381j() { // from class: com.bytedance.sdk.openadsdk.tools.j.2
                @Override // com.bytedance.sdk.openadsdk.tools.j.InterfaceC0381j
                public void j(String str3, String str4) {
                    j.this.j.xt(str3, str4);
                }
            });
        }
    }

    private class xt {
        private xt() {
        }

        void j(String str, String str2, InterfaceC0381j interfaceC0381j) {
            String hexString = Integer.toHexString(str2.hashCode());
            int i = 0;
            while (i < str2.length()) {
                int iMin = Math.min(i + 4096, str2.length());
                interfaceC0381j.j(j(str, hexString, i, iMin), str2.substring(i, iMin));
                i = iMin;
            }
        }

        private String j(String str, String str2, int i, int i2) {
            return str + HXBridgeUtil.UNDERLINE_STR + i + HXBridgeUtil.UNDERLINE_STR + i2 + HXBridgeUtil.UNDERLINE_STR + str2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void j(String str, String str2, Throwable th) {
        this.j.j(str, str2, th);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void xt(String str, String str2, Throwable th) {
        this.j.xt(str, str2, th);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void j(String str, Throwable th) {
        this.j.j(str, th);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
    public void j() {
        this.j.j();
    }

    private void j(final String str, final String str2, final InterfaceC0381j interfaceC0381j) {
        try {
            if (ae.j()) {
                ae.xt(new g("log-big-str") { // from class: com.bytedance.sdk.openadsdk.tools.j.6
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.xt.j(str, str2, interfaceC0381j);
                    }
                });
            } else {
                this.xt.j(str, str2, interfaceC0381j);
            }
        } catch (Throwable th) {
            vl.xt("", "print big Str failed!", th);
        }
    }
}
