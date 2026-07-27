package com.bytedance.msdk.api.r;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class ws {
    public static ws j(final com.bytedance.msdk.j.cw.cw cwVar) {
        return new ws() { // from class: com.bytedance.msdk.api.r.ws.1
            @Override // com.bytedance.msdk.api.r.ws
            public boolean cw() {
                com.bytedance.msdk.j.cw.cw cwVar2 = cwVar;
                return cwVar2 != null ? cwVar2.tl() : super.cw();
            }

            @Override // com.bytedance.msdk.api.r.ws
            public boolean j() {
                com.bytedance.msdk.j.cw.cw cwVar2 = cwVar;
                return cwVar2 != null ? cwVar2.g() : super.j();
            }

            @Override // com.bytedance.msdk.api.r.ws
            public g xt() {
                com.bytedance.msdk.j.cw.r rVarAz;
                com.bytedance.msdk.j.cw.cw cwVar2 = cwVar;
                return (cwVar2 == null || (rVarAz = cwVar2.az()) == null || rVarAz.j() == 0.0d || rVarAz.xt() == 0.0d) ? super.xt() : new g(rVarAz.j(), rVarAz.xt());
            }
        };
    }

    public boolean cw() {
        return true;
    }

    public boolean j() {
        return true;
    }

    @Nullable
    public g xt() {
        return null;
    }
}
