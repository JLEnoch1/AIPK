package com.bytedance.sdk.component.cw.xt.j.up;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface jy {
    public static final jy j = new jy() { // from class: com.bytedance.sdk.component.cw.xt.j.up.jy.1
        @Override // com.bytedance.sdk.component.cw.xt.j.up.jy
        public boolean j(int i, com.bytedance.sdk.component.cw.j.up upVar, int i2, boolean z) throws IOException {
            upVar.tl(i2);
            return true;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.jy
        public boolean j(int i, List<cw> list) {
            return true;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.jy
        public boolean j(int i, List<cw> list, boolean z) {
            return true;
        }
    };

    boolean j(int i, com.bytedance.sdk.component.cw.j.up upVar, int i2, boolean z) throws IOException;

    boolean j(int i, List<cw> list);

    boolean j(int i, List<cw> list, boolean z);
}
