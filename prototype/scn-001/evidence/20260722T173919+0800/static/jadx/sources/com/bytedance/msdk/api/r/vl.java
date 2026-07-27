package com.bytedance.msdk.api.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vl {
    private String ae;
    private boolean cw;
    private String g;
    private boolean j;
    private String[] m;
    private boolean r;
    private Map<String, String> tl;
    private int[] up;
    private int xt;

    public static class j {
        private boolean j = false;
        private int xt = 0;
        private boolean cw = true;
        private boolean r = false;
        private int[] up = {4, 3, 5};
        private String[] m = new String[0];
        private String ae = "";
        private final Map<String, String> tl = new HashMap();
        private String g = "";

        public j j(boolean z) {
            this.j = z;
            return this;
        }

        public j xt(boolean z) {
            this.cw = z;
            return this;
        }

        public j j(int i) {
            this.xt = i;
            return this;
        }

        public j xt(@NonNull String str) {
            this.g = str;
            return this;
        }

        public j j(@NonNull int... iArr) {
            this.up = iArr;
            return this;
        }

        public j j(@NonNull String str) {
            this.ae = str;
            return this;
        }

        public j j(@NonNull Map<String, String> map) {
            this.tl.putAll(map);
            return this;
        }

        public vl j() {
            return new vl(this);
        }
    }

    @Nullable
    public String ae() {
        return this.ae;
    }

    public boolean cw() {
        return this.cw;
    }

    @Nullable
    public String g() {
        return this.g;
    }

    public boolean j() {
        return this.j;
    }

    @Nullable
    public String[] m() {
        return this.m;
    }

    public boolean r() {
        return this.r;
    }

    @NonNull
    public Map<String, String> tl() {
        return this.tl;
    }

    public int[] up() {
        return this.up;
    }

    public int xt() {
        return this.xt;
    }

    private vl(j jVar) {
        this.j = jVar.j;
        this.xt = jVar.xt;
        this.cw = jVar.cw;
        this.r = jVar.r;
        this.up = jVar.up;
        this.m = jVar.m;
        this.ae = jVar.ae;
        this.tl = jVar.tl;
        this.g = jVar.g;
    }
}
