package com.bytedance.sdk.component.cw.xt;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class av {
    public static final av j = new av() { // from class: com.bytedance.sdk.component.cw.xt.av.1
    };

    public interface j {
        av j(up upVar);
    }

    static j j(av avVar) {
        return new j() { // from class: com.bytedance.sdk.component.cw.xt.av.2
            @Override // com.bytedance.sdk.component.cw.xt.av.j
            public av j(up upVar) {
                return av.this;
            }
        };
    }

    public void j(up upVar, IOException iOException) {
    }

    public void j(up upVar, InetSocketAddress inetSocketAddress, Proxy proxy, x xVar, IOException iOException) {
    }
}
