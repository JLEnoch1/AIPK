package com.bytedance.sdk.component.cw.xt;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public enum x {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String up;

    x(String str) {
        this.up = str;
    }

    public static x j(String str) throws IOException {
        x xVar = HTTP_1_0;
        if (str.equals(xVar.up)) {
            return xVar;
        }
        x xVar2 = HTTP_1_1;
        if (str.equals(xVar2.up)) {
            return xVar2;
        }
        x xVar3 = HTTP_2;
        if (str.equals(xVar3.up)) {
            return xVar3;
        }
        x xVar4 = SPDY_3;
        if (str.equals(xVar4.up)) {
            return xVar4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.up;
    }
}
