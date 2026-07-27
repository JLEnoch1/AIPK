package com.bytedance.sdk.openadsdk.i.cw.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    public final PluginValueSet j;

    public static class j {
        private final o95 j;

        public j() {
            this.j = o95.a();
        }

        public j ae(String str) {
            this.j.g(260019, str);
            return this;
        }

        public j cw(String str) {
            this.j.g(260003, str);
            return this;
        }

        public j g(String str) {
            this.j.g(260022, str);
            return this;
        }

        public j j(String str) {
            this.j.g(260001, str);
            return this;
        }

        public j m(String str) {
            this.j.g(260014, str);
            return this;
        }

        public j oq(String str) {
            this.j.g(260024, str);
            return this;
        }

        public j r(String str) {
            this.j.g(260004, str);
            return this;
        }

        public j tl(String str) {
            this.j.g(260021, str);
            return this;
        }

        public j up(String str) {
            this.j.g(260013, str);
            return this;
        }

        public j xt(String str) {
            this.j.g(260002, str);
            return this;
        }

        public j ae(int i) {
            this.j.e(260020, i);
            return this;
        }

        public j cw(boolean z) {
            this.j.h(260011, z);
            return this;
        }

        public j j(boolean z) {
            this.j.h(260005, z);
            return this;
        }

        public j m(int i) {
            this.j.e(260018, i);
            return this;
        }

        public j r(int i) {
            this.j.e(260015, i);
            return this;
        }

        public j tl(int i) {
            this.j.e(260025, i);
            return this;
        }

        public j up(int i) {
            this.j.e(260016, i);
            return this;
        }

        public j xt(int i) {
            this.j.e(260007, i);
            return this;
        }

        public j(xt xtVar) {
            this.j = o95.j(xtVar.j);
        }

        public j cw(int i) {
            this.j.e(2600012, i);
            return this;
        }

        public j j(int i) {
            this.j.e(260006, i);
            return this;
        }

        public j r(boolean z) {
            this.j.h(260026, z);
            return this;
        }

        public j xt(float f) {
            this.j.d(260009, f);
            return this;
        }

        public j j(float f) {
            this.j.d(260008, f);
            return this;
        }

        public j xt(boolean z) {
            this.j.h(260010, z);
            return this;
        }

        public j j(int[] iArr) {
            this.j.f(260017, iArr);
            return this;
        }

        public j j(Object obj) {
            this.j.f(260023, obj);
            return this;
        }

        public xt j() {
            return new xt(this.j.k().sparseArray());
        }
    }

    public xt(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
    }

    public int ae() {
        return this.j.intValue(260007);
    }

    public int av() {
        return this.j.intValue(260016);
    }

    public int az() {
        return this.j.intValue(260015);
    }

    public int ch() {
        return this.j.intValue(260025);
    }

    public String cw() {
        return (String) this.j.objectValue(260003, String.class);
    }

    public String f() {
        return (String) this.j.objectValue(260022, String.class);
    }

    public float g() {
        return this.j.floatValue(260009);
    }

    public int[] i() {
        return (int[]) this.j.objectValue(260017, int[].class);
    }

    public String j() {
        return (String) this.j.objectValue(260001, String.class);
    }

    public String jy() {
        return (String) this.j.objectValue(260013, String.class);
    }

    public int kt() {
        return this.j.intValue(260020);
    }

    public int m() {
        return this.j.intValue(260006);
    }

    public String mi() {
        return (String) this.j.objectValue(260019, String.class);
    }

    public boolean oq() {
        return this.j.booleanValue(260010);
    }

    public boolean qv() {
        return this.j.booleanValue(260011);
    }

    public String r() {
        return (String) this.j.objectValue(260004, String.class);
    }

    public boolean s() {
        return this.j.booleanValue(260026);
    }

    public String tj() {
        return (String) this.j.objectValue(260021, String.class);
    }

    public float tl() {
        return this.j.floatValue(260008);
    }

    public boolean up() {
        return this.j.booleanValue(260005);
    }

    public Object v() {
        return this.j.objectValue(260023, Object.class);
    }

    public int vl() {
        return this.j.intValue(2600012);
    }

    public int w() {
        return this.j.intValue(260018);
    }

    public String ws() {
        return (String) this.j.objectValue(260014, String.class);
    }

    public String x() {
        return (String) this.j.objectValue(260024, String.class);
    }

    public String xt() {
        return (String) this.j.objectValue(260002, String.class);
    }
}
