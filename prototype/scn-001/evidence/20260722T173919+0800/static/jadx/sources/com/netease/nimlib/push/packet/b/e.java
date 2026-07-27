package com.netease.nimlib.push.packet.b;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.c.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f16154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16155b;

    public e() {
        this.f16154a = new HashMap();
        this.f16155b = false;
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(com.netease.nimlib.push.packet.c.b bVar) {
        bVar.b(this.f16154a.size());
        Iterator<String> itB = b();
        while (itB.hasNext()) {
            String next = itB.next();
            String strA = a(next);
            if (this.f16155b || (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strA))) {
                bVar.a(next);
                bVar.a(strA);
            }
        }
    }

    public Iterator<String> b() {
        return this.f16154a.keySet().iterator();
    }

    public String toString() {
        return this.f16154a.toString();
    }

    public e(boolean z) {
        this.f16154a = new HashMap();
        this.f16155b = z;
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(f fVar) {
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            String strE = fVar.e();
            String strE2 = fVar.e();
            if (this.f16155b || (!TextUtils.isEmpty(strE) && !TextUtils.isEmpty(strE2))) {
                a(strE, strE2);
            }
        }
    }

    public Map<String, String> a() {
        return this.f16154a;
    }

    public String a(String str) {
        return this.f16154a.get(str);
    }

    public void a(String str, String str2) {
        this.f16154a.put(str, str2);
    }
}
