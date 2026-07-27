package com.secret.prettyhezi.Cache;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static d f6132j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f6133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f6134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f6135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f6136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f6137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f6138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f6139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f6140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f6141i;

    public d() {
        f6132j = this;
        StringBuilder sb = new StringBuilder();
        sb.append(g4.h.j().getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("VideoDownload");
        this.f6133a = sb.toString();
        File file = new File(this.f6133a);
        if (!file.exists()) {
            file.mkdir();
        }
        this.f6133a += str;
        this.f6134b = this.f6133a + "all";
        this.f6136d = this.f6133a + "completed";
        this.f6135c = this.f6133a + "m3u8all";
        this.f6137e = this.f6133a + "m3u8completed";
        b();
    }

    public ArrayList a(String str) {
        try {
            return new ArrayList(Arrays.asList((h[]) com.secret.prettyhezi.f.b(g4.c.g(str), h[].class)));
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void b() {
        this.f6138f = a(this.f6134b);
        this.f6139g = a(this.f6136d);
        this.f6140h = c(this.f6135c);
        this.f6141i = c(this.f6137e);
    }

    public ArrayList c(String str) {
        try {
            return new ArrayList(Arrays.asList((e[]) com.secret.prettyhezi.f.b(g4.c.g(str), e[].class)));
        } catch (Exception unused) {
            return new ArrayList();
        }
    }
}
