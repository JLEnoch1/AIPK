package com.bytedance.msdk.api.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.r;
import com.bytedance.msdk.api.r.tl;
import com.bytedance.msdk.api.r.vl;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private tl ae;
    private boolean av;
    private PluginValueSet az;
    private boolean cw;
    private m g;
    private String j;
    private JSONObject jy;
    private vl m;
    private Map<String, Object> oq;
    private boolean qv;
    private String r;
    private r tl;
    private boolean up;
    private boolean vl;
    private Map<String, Object> ws;
    private String xt;

    /* JADX INFO: renamed from: com.bytedance.msdk.api.r.j$j, reason: collision with other inner class name */
    public static class C0224j {
        private tl ae;
        private boolean av;
        private PluginValueSet az;
        private m g;
        private String j;
        private JSONObject jy;
        private vl m;
        private Map<String, Object> oq;
        private r tl;
        private Map<String, Object> ws;
        private String xt;
        private boolean cw = false;
        private String r = "";
        private boolean up = false;
        private boolean qv = false;
        private boolean vl = false;

        public C0224j cw(@NonNull String str) {
            this.r = str;
            return this;
        }

        public C0224j j(String str) {
            this.j = str;
            return this;
        }

        public C0224j r(boolean z) {
            this.av = z;
            return this;
        }

        public C0224j xt(String str) {
            this.xt = str;
            return this;
        }

        public C0224j cw(boolean z) {
            this.qv = z;
            return this;
        }

        public C0224j j(boolean z) {
            this.cw = z;
            return this;
        }

        public C0224j xt(boolean z) {
            this.up = z;
            return this;
        }

        public C0224j j(@NonNull vl vlVar) {
            this.m = vlVar;
            return this;
        }

        public C0224j j(@NonNull tl tlVar) {
            this.ae = tlVar;
            return this;
        }

        public C0224j j(@NonNull m mVar) {
            this.g = mVar;
            return this;
        }

        public C0224j j(Map<String, Object> map) {
            if (map != null && !map.isEmpty()) {
                if (this.oq == null) {
                    this.oq = new HashMap();
                }
                this.oq.putAll(map);
            }
            return this;
        }

        public C0224j j(JSONObject jSONObject) {
            this.jy = jSONObject;
            return this;
        }

        public C0224j j(PluginValueSet pluginValueSet) {
            this.az = pluginValueSet;
            return this;
        }

        public j j() {
            return new j(this);
        }
    }

    @NonNull
    public tl ae() {
        return this.ae;
    }

    public boolean av() {
        return this.av;
    }

    public PluginValueSet az() {
        return this.az;
    }

    public boolean cw() {
        return this.cw;
    }

    @NonNull
    public m g() {
        return this.g;
    }

    @Nullable
    public String j() {
        return this.j;
    }

    @Nullable
    public JSONObject jy() {
        return this.jy;
    }

    @NonNull
    public vl m() {
        return this.m;
    }

    @Nullable
    public Map<String, Object> oq() {
        return this.oq;
    }

    public boolean qv() {
        return this.qv;
    }

    @Nullable
    public String r() {
        return this.r;
    }

    @Nullable
    public r tl() {
        return this.tl;
    }

    public boolean up() {
        return this.up;
    }

    public boolean vl() {
        return this.vl;
    }

    @Nullable
    public Map<String, Object> ws() {
        return this.ws;
    }

    @Nullable
    public String xt() {
        return this.xt;
    }

    private j(C0224j c0224j) {
        this.j = c0224j.j;
        this.xt = c0224j.xt;
        this.cw = c0224j.cw;
        this.r = c0224j.r;
        this.up = c0224j.up;
        if (c0224j.m != null) {
            this.m = c0224j.m;
        } else {
            this.m = new vl.j().j();
        }
        if (c0224j.ae != null) {
            this.ae = c0224j.ae;
        } else {
            this.ae = new tl.j().j();
        }
        if (c0224j.tl != null) {
            this.tl = c0224j.tl;
        } else {
            this.tl = new r.j().j();
        }
        if (c0224j.g != null) {
            this.g = c0224j.g;
        } else {
            this.g = new m();
        }
        this.oq = c0224j.oq;
        this.qv = c0224j.qv;
        this.vl = c0224j.vl;
        this.jy = c0224j.jy;
        this.ws = c0224j.ws;
        this.az = c0224j.az;
        this.av = c0224j.av;
    }
}
