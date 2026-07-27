package com.bytedance.sdk.component.m.xt;

import com.bytedance.sdk.component.m.ae;
import com.bytedance.sdk.component.m.m;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class r<T> implements m {
    private T cw;
    Map<String, String> j;
    private String r;
    private ae up;
    private int xt;

    public r(int i, T t, String str) {
        this.xt = i;
        this.cw = t;
        this.r = str;
    }

    @Override // com.bytedance.sdk.component.m.m
    public T cw() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.m
    public ae j() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.m.m
    public String r() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.m.m
    public Map<String, String> up() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.m.m
    public int xt() {
        return this.xt;
    }

    public void j(ae aeVar) {
        this.up = aeVar;
    }

    public r(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.j = map;
    }
}
