package com.bytedance.j.xt;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private Map<cw, List<j>> j = new HashMap();
    private Map<String, String> xt = new HashMap();
    private final List<Object> cw = new CopyOnWriteArrayList();
    private final List<Object> r = new CopyOnWriteArrayList();
    private final List<Object> up = new CopyOnWriteArrayList();
    private final List<Object> m = new CopyOnWriteArrayList();
    private m ae = null;

    @NonNull
    public List<Object> cw() {
        return this.m;
    }

    @Nullable
    public List<j> j(cw cwVar) {
        return this.j.get(cwVar);
    }

    @Nullable
    public m r() {
        return this.ae;
    }

    @NonNull
    public List<Object> xt() {
        return this.r;
    }

    void j(Map<? extends String, ? extends String> map) {
        this.xt.putAll(map);
    }

    public Map<String, String> j() {
        return this.xt;
    }

    void j(m mVar) {
        this.ae = mVar;
    }
}
