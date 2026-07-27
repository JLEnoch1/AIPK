package com.secret.prettyhezi;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class m extends com.secret.prettyhezi.Server.w {
    public a data;

    public static class a implements Serializable {
        public boolean st;
        public com.secret.prettyhezi.Server.t vv;
    }

    m() {
    }

    public com.secret.prettyhezi.Server.t detail() {
        a aVar = this.data;
        if (aVar != null) {
            return aVar.vv;
        }
        return null;
    }
}
