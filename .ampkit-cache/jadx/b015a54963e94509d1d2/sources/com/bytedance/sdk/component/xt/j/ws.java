package com.bytedance.sdk.component.xt.j;

import com.bytedance.sdk.component.xt.j.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ws {
    public vl j;

    public static class j {
        m.j ae;
        ae cw;
        com.bytedance.sdk.component.xt.j.j j;
        az m;
        String r;
        Object up;
        public Map<String, List<String>> xt;

        public j() {
            this.xt = new HashMap();
            this.ae = new m.j();
        }

        public j j(com.bytedance.sdk.component.xt.j.j jVar) {
            this.j = jVar;
            return this;
        }

        public j xt(String str, String str2) {
            if (!this.xt.containsKey(str)) {
                this.xt.put(str, new ArrayList());
            }
            this.xt.get(str).add(str2);
            return this;
        }

        public j j(Object obj) {
            this.up = obj;
            return this;
        }

        public j j(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                ae aeVarCw = ae.cw(str);
                if (aeVarCw != null) {
                    return j(aeVarCw);
                }
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(str)));
            }
            throw new NullPointerException("url == null");
        }

        j(ws wsVar) {
            this.cw = wsVar.xt();
            this.r = wsVar.cw();
            this.xt = wsVar.r();
            this.up = wsVar.j();
            this.m = wsVar.m();
            this.j = wsVar.up();
        }

        public ws xt() {
            return new ws() { // from class: com.bytedance.sdk.component.xt.j.ws.j.1
                @Override // com.bytedance.sdk.component.xt.j.ws
                public String cw() {
                    return j.this.r;
                }

                @Override // com.bytedance.sdk.component.xt.j.ws
                public Object j() {
                    return j.this.up;
                }

                @Override // com.bytedance.sdk.component.xt.j.ws
                public az m() {
                    return j.this.m;
                }

                @Override // com.bytedance.sdk.component.xt.j.ws
                public Map r() {
                    return j.this.xt;
                }

                public String toString() {
                    return "";
                }

                @Override // com.bytedance.sdk.component.xt.j.ws
                public com.bytedance.sdk.component.xt.j.j up() {
                    return j.this.j;
                }

                @Override // com.bytedance.sdk.component.xt.j.ws
                public ae xt() {
                    return j.this.cw;
                }
            };
        }

        public j j(ae aeVar) {
            this.cw = aeVar;
            return this;
        }

        public j j(String str, String str2) {
            return xt(str, str2);
        }

        public j j(m mVar) {
            if (mVar != null) {
                this.xt = mVar.xt();
            }
            return this;
        }

        public j j() {
            return j("GET", (az) null);
        }

        public j j(String str, az azVar) {
            this.r = str;
            this.m = azVar;
            return this;
        }

        public j j(az azVar) {
            return j("POST", azVar);
        }
    }

    public j ae() {
        return new j(this);
    }

    public abstract String cw();

    public abstract Object j();

    public void j(vl vlVar) {
        this.j = vlVar;
    }

    public az m() {
        return null;
    }

    public abstract Map<String, List<String>> r();

    public abstract com.bytedance.sdk.component.xt.j.j up();

    public abstract ae xt();
}
