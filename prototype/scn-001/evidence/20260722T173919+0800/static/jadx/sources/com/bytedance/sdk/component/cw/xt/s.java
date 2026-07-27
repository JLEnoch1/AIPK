package com.bytedance.sdk.component.cw.xt;

import com.bytedance.sdk.component.cw.xt.w;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class s {
    private volatile r ae;
    final w cw;
    final mi j;
    public l m;
    final a r;
    final Object up;
    final String xt;

    public static class j {
        w.j cw;
        mi j;
        l m;
        a r;
        Object up;
        String xt;

        public j() {
            this.xt = "GET";
            this.cw = new w.j();
        }

        public j delete(a aVar) {
            return j("DELETE", aVar);
        }

        public j j(mi miVar) {
            if (miVar == null) {
                throw new NullPointerException("url == null");
            }
            this.j = miVar;
            return this;
        }

        public j xt(String str, String str2) {
            this.cw.j(str, str2);
            return this;
        }

        public j delete() {
            return delete(com.bytedance.sdk.component.cw.xt.j.cw.r);
        }

        public j xt(String str) {
            this.cw.xt(str);
            return this;
        }

        public j j(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                mi miVarUp = mi.up(str);
                if (miVarUp != null) {
                    return j(miVarUp);
                }
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(str)));
            }
            throw new NullPointerException("url == null");
        }

        j(s sVar) {
            this.j = sVar.j;
            this.xt = sVar.xt;
            this.r = sVar.r;
            this.up = sVar.up;
            this.cw = sVar.cw.xt();
            this.m = sVar.m;
        }

        public j j(URL url) {
            if (url != null) {
                mi miVarJ = mi.j(url);
                if (miVarJ != null) {
                    return j(miVarJ);
                }
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(url)));
            }
            throw new NullPointerException("url == null");
        }

        public j j(String str, String str2) {
            this.cw.cw(str, str2);
            return this;
        }

        public j j(w wVar) {
            this.cw = wVar.xt();
            return this;
        }

        public j j(r rVar) {
            String string = rVar.toString();
            return string.isEmpty() ? xt("Cache-Control") : j("Cache-Control", string);
        }

        public j j(String str, a aVar) {
            if (str != null) {
                if (str.length() != 0) {
                    if (aVar != null && !com.bytedance.sdk.component.cw.xt.j.cw.m.cw(str)) {
                        throw new IllegalArgumentException("method " + str + " must not have a request body.");
                    }
                    if (aVar == null && com.bytedance.sdk.component.cw.xt.j.cw.m.xt(str)) {
                        throw new IllegalArgumentException("method " + str + " must have a request body.");
                    }
                    this.xt = str;
                    this.r = aVar;
                    return this;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }

        public j j(Object obj) {
            this.up = obj;
            return this;
        }

        public s j() {
            if (this.j != null) {
                return new s(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    s(j jVar) {
        this.j = jVar.j;
        this.xt = jVar.xt;
        this.cw = jVar.cw.j();
        this.r = jVar.r;
        Object obj = jVar.up;
        this.up = obj == null ? this : obj;
        l lVar = jVar.m;
        if (lVar != null) {
            this.m = lVar;
        } else {
            this.m = new l();
        }
    }

    public r ae() {
        r rVar = this.ae;
        if (rVar != null) {
            return rVar;
        }
        r rVarJ = r.j(this.cw);
        this.ae = rVarJ;
        return rVarJ;
    }

    public w cw() {
        return this.cw;
    }

    public mi j() {
        return this.j;
    }

    public j m() {
        return new j(this);
    }

    public a r() {
        return this.r;
    }

    public boolean tl() {
        return this.j.r();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.xt);
        sb.append(", url=");
        sb.append(this.j);
        sb.append(", tag=");
        Object obj = this.up;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }

    public Object up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public String j(String str) {
        return this.cw.j(str);
    }
}
