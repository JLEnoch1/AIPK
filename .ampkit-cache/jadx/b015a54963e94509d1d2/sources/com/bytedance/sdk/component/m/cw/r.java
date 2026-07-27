package com.bytedance.sdk.component.m.cw;

import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class r<T> implements qv {
    private Map<String, String> ae;
    private T cw;
    private boolean g;
    private String j;
    private int m;
    private com.bytedance.sdk.component.m.ae oq;
    private int qv;
    private T r;
    private boolean tl;
    private int up;
    private String xt;

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(8)
    public Map<String, String> ae() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(3)
    public T cw() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(10)
    public boolean g() {
        return this.g;
    }

    public r j(cw cwVar, T t) {
        this.cw = t;
        this.j = cwVar.ae();
        this.xt = cwVar.xt();
        this.up = cwVar.cw();
        this.m = cwVar.r();
        this.g = cwVar.av();
        this.oq = cwVar.i();
        this.qv = cwVar.w();
        return this;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(7)
    public int m() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(11)
    public com.bytedance.sdk.component.m.ae oq() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(12)
    public int qv() {
        return this.qv;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(4)
    public T r() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(5)
    public void setResult(Object obj) {
        this.r = this.cw;
        this.cw = obj;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(9)
    public boolean tl() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(6)
    public int up() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(2)
    public String xt() {
        return this.xt;
    }

    public r j(cw cwVar, T t, Map<String, String> map, boolean z) {
        this.ae = map;
        this.tl = z;
        return j(cwVar, t);
    }

    @Override // com.bytedance.sdk.component.m.qv
    @ATSMethod(1)
    public String j() {
        return this.j;
    }
}
