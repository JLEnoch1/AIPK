package com.bytedance.sdk.component.g;

import com.bytedance.sdk.component.xt.j.qv;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    qv ae;
    final Map<String, String> cw;
    private final boolean g;
    final int j;
    final long m;
    final String r;
    final long up;
    final String xt;
    private File tl = null;
    private byte[] oq = null;

    public xt(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.g = z;
        this.j = i;
        this.xt = str;
        this.cw = map;
        this.r = str2;
        this.up = j;
        this.m = j2;
    }

    public File ae() {
        return this.tl;
    }

    public Map<String, String> cw() {
        return this.cw;
    }

    public long g() {
        return this.up - this.m;
    }

    public int j() {
        return this.j;
    }

    public long m() {
        return this.m;
    }

    public byte[] oq() {
        return this.oq;
    }

    public qv qv() {
        return this.ae;
    }

    public String r() {
        return this.r;
    }

    public boolean tl() {
        return this.g;
    }

    public long up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public void j(File file) {
        this.tl = file;
    }

    public void j(byte[] bArr) {
        this.oq = bArr;
    }

    public void j(qv qvVar) {
        this.ae = qvVar;
    }
}
