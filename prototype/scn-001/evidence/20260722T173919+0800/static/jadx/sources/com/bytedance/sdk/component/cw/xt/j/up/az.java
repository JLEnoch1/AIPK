package com.bytedance.sdk.component.cw.xt.j.up;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class az extends IOException {
    public final xt j;

    public az(xt xtVar) {
        super("stream was reset: ".concat(String.valueOf(xtVar)));
        this.j = xtVar;
    }
}
