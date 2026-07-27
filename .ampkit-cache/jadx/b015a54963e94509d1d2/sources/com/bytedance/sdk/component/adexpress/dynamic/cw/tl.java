package com.bytedance.sdk.component.adexpress.dynamic.cw;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private float ae;
    private float cw;
    private up g;
    private String j;
    private String jy;
    private float m;
    private List<tl> oq;
    private tl qv;
    private float r;
    private float tl;
    private float up;
    private List<List<tl>> vl;
    private boolean ws;
    private float xt;
    private Map<String, String> az = new HashMap();
    private Map<Integer, String> av = new HashMap();

    public float ae() {
        return this.cw;
    }

    public float av() {
        m mVarUp = this.g.up();
        return ws() + mVarUp.i() + mVarUp.ws() + (mVarUp.vl() * 2.0f);
    }

    public float az() {
        m mVarUp = this.g.up();
        return jy() + mVarUp.az() + mVarUp.av() + (mVarUp.vl() * 2.0f);
    }

    public String cw() {
        return this.j;
    }

    public boolean f() {
        return TextUtils.equals(this.g.up().l(), "flex");
    }

    public float g() {
        return this.ae;
    }

    public List<List<tl>> i() {
        return this.vl;
    }

    public String j() {
        return this.jy;
    }

    public int jy() {
        m mVarUp = this.g.up();
        return mVarUp.hl() + mVarUp.b();
    }

    public Map<String, String> kt() {
        return this.az;
    }

    public float m() {
        return this.xt;
    }

    public boolean mi() {
        return this.ws;
    }

    public up oq() {
        return this.g;
    }

    public List<tl> qv() {
        return this.oq;
    }

    public float r() {
        return this.r;
    }

    public void tj() {
        List<List<tl>> list = this.vl;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<tl> list2 : this.vl) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.vl = arrayList;
    }

    public float tl() {
        return this.m;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.j + "', x=" + this.xt + ", y=" + this.cw + ", width=" + this.m + ", height=" + this.ae + ", remainWidth=" + this.tl + ", rootBrick=" + this.g + ", childrenBrickUnits=" + this.oq + '}';
    }

    public float up() {
        return this.up;
    }

    public String v() {
        return this.g.up().v();
    }

    public tl vl() {
        return this.qv;
    }

    public boolean w() {
        List<tl> list = this.oq;
        return list == null || list.size() <= 0;
    }

    public int ws() {
        m mVarUp = this.g.up();
        return mVarUp.hh() + mVarUp.z();
    }

    public boolean x() {
        return this.g.up().im() < 0 || this.g.up().y() < 0 || this.g.up().ln() < 0 || this.g.up().xp() < 0;
    }

    public Map<Integer, String> xt() {
        return this.av;
    }

    public void ae(float f) {
        this.tl = f;
    }

    public void cw(float f) {
        this.xt = f;
    }

    public void j(String str) {
        this.jy = str;
    }

    public void m(float f) {
        this.ae = f;
    }

    public void r(float f) {
        this.cw = f;
    }

    public void up(float f) {
        this.m = f;
    }

    public void xt(String str) {
        this.j = str;
    }

    public void cw(String str) {
        this.g.up().m(str);
    }

    public void j(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    this.av.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void xt(float f) {
        this.up = f;
    }

    public void xt(List<List<tl>> list) {
        this.vl = list;
    }

    public void j(float f) {
        this.r = f;
    }

    public void j(up upVar) {
        this.g = upVar;
    }

    public void j(List<tl> list) {
        this.oq = list;
    }

    public void j(tl tlVar) {
        this.qv = tlVar;
    }

    public void j(boolean z) {
        this.ws = z;
    }

    public void j(String str, String str2) {
        this.az.put(str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String j(int i) {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.g.getType());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.j);
        if (this.g.up() != null) {
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.g.up().xw());
        }
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        if (this.g.up() != null) {
            sb.append(Constants.COLON_SEPARATOR);
            String strEd = this.g.up().ed();
            strEd.hashCode();
            switch (strEd) {
                case "9":
                case "16":
                case "29":
                    i2 = 1;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            String strEd2 = this.g.up().ed();
            strEd2.hashCode();
            if (strEd2.equals("17") || strEd2.equals("18")) {
                i2 = (i2 * 10) + 2;
            }
            String strEd3 = this.g.up().ed();
            strEd3.hashCode();
            switch (strEd3) {
                case "0":
                case "5":
                case "10":
                case "12":
                case "13":
                case "20":
                case "22":
                case "24":
                case "29":
                    i2 = (i2 * 10) + 3;
                    break;
            }
            sb.append(i2);
        }
        return sb.toString();
    }
}
