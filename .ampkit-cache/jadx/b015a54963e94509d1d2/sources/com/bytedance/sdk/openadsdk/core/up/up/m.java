package com.bytedance.sdk.openadsdk.core.up.up;

import com.bytedance.sdk.openadsdk.l.ae;

/* JADX INFO: loaded from: classes3.dex */
public class m implements up {
    private up j;

    public m(up upVar) {
        this.j = upVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.up
    public void xt(final Object obj) {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.up.up.m.2
            @Override // java.lang.Runnable
            public void run() {
                if (m.this.j != null) {
                    m.this.j.xt(obj);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.up
    public void j(final Object obj) {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.up.up.m.1
            @Override // java.lang.Runnable
            public void run() {
                if (m.this.j != null) {
                    m.this.j.j(obj);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.up
    public void j(final int i, final String str) {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.up.up.m.3
            @Override // java.lang.Runnable
            public void run() {
                if (m.this.j != null) {
                    m.this.j.j(i, str);
                }
            }
        });
    }
}
