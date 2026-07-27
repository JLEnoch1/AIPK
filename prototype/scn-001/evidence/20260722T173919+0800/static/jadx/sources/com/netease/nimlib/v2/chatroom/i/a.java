package com.netease.nimlib.v2.chatroom.i;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.b.c;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17043a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f17044b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17045c = 0;
    private long d = 0;
    private int e = 0;
    private String f = null;
    private int g = 0;

    public boolean a() {
        return this.f17043a;
    }

    public List<String> b() {
        return this.f17044b;
    }

    public long c() {
        return this.f17045c;
    }

    public long d() {
        return this.d;
    }

    public String e() {
        return this.f;
    }

    public int f() {
        return this.g;
    }

    public a g() {
        a aVar = new a();
        aVar.a(this.f17043a);
        aVar.a(this.f17044b);
        aVar.a(this.f17045c);
        aVar.b(this.d);
        aVar.a(this.f);
        aVar.a(this.e);
        aVar.b(this.g);
        return aVar;
    }

    public void a(boolean z) {
        this.f17043a = z;
    }

    public void b(long j) {
        this.d = j;
    }

    public void a(List<String> list) {
        this.f17044b = list;
    }

    public void b(int i) {
        this.g = i;
    }

    public void a(long j) {
        this.f17045c = j;
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(String str) {
        this.f = str;
    }

    public static a a(c cVar) {
        a aVar = new a();
        aVar.a(cVar.d(1) > 0);
        if (cVar.g(2)) {
            String strC = cVar.c(2);
            if (!TextUtils.isEmpty(strC)) {
                aVar.a(Arrays.asList(strC.split("\\|")));
            }
        }
        aVar.a(cVar.e(3));
        aVar.b(((long) cVar.d(4)) * 1000);
        aVar.a(cVar.d(5));
        aVar.a(cVar.c(6));
        aVar.b(cVar.d(7));
        return aVar;
    }
}
