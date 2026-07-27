package com.beizi.ad.internal.h;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteArrayOutputStream f6597c;
    private Map<String, List<String>> d;
    private h e;
    private int f;
    private String g;

    public boolean a() {
        return this.f6595a;
    }

    public h b() {
        return this.e;
    }

    public String c() {
        return this.f6596b;
    }

    public ByteArrayOutputStream d() {
        return this.f6597c;
    }

    public Map<String, List<String>> e() {
        return this.d;
    }

    public int f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    public void a(boolean z) {
        this.f6595a = z;
    }

    public void b(String str) {
        this.g = str;
    }

    public void a(h hVar) {
        this.e = hVar;
    }

    public void a(String str) {
        this.f6596b = str;
    }

    public void a(ByteArrayOutputStream byteArrayOutputStream) {
        this.f6597c = byteArrayOutputStream;
    }

    public void a(Map<String, List<String>> map) {
        this.d = map;
    }

    public void a(int i) {
        this.f = i;
    }
}
