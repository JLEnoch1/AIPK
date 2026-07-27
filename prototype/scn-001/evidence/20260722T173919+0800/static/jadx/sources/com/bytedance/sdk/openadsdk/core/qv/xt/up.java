package com.bytedance.sdk.openadsdk.core.qv.xt;

import com.bytedance.sdk.openadsdk.core.qv.xt.xt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class up implements j {
    private final ConcurrentHashMap<Integer, j> j = new ConcurrentHashMap<>();

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
    public void cw(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, j> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new xt.j().j(next.getValue()).j("onDownloadFailed").j(j).xt(j2).xt(str).cw(str2).j();
            }
        }
    }

    public void j(j jVar) {
        if (jVar != null) {
            this.j.put(Integer.valueOf(jVar.hashCode()), jVar);
        }
    }

    public void xt() {
        if (this.j.isEmpty()) {
            return;
        }
        this.j.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
    public void j() {
        Iterator<Map.Entry<Integer, j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, j> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new xt.j().j(next.getValue()).j("onIdle").j();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
    public void xt(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, j> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new xt.j().j(next.getValue()).j("onDownloadPaused").j(j).xt(j2).xt(str).cw(str2).j();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
    public void j(long j, long j2, String str, String str2) {
        Iterator<Map.Entry<Integer, j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, j> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new xt.j().j(next.getValue()).j("onDownloadActive").j(j).xt(j2).xt(str).cw(str2).j();
            }
        }
    }

    public boolean cw() {
        return this.j.size() > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
    public void j(String str, String str2) {
        Iterator<Map.Entry<Integer, j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, j> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                next.getValue().j(str, str2);
                new xt.j().j(next.getValue()).j("onInstalled").xt(str).cw(str2).j();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
    public void j(long j, String str, String str2) {
        Iterator<Map.Entry<Integer, j>> it = this.j.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, j> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                new xt.j().j(next.getValue()).j("onDownloadFinished").j(j).xt(str).cw(str2).j();
            }
        }
    }
}
