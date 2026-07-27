package com.netease.nimlib.push.packet.b;

import android.util.SparseArray;
import com.netease.nimlib.push.packet.c.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<String> f16151a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray<byte[]> f16152b = new SparseArray<>(1);

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(com.netease.nimlib.push.packet.c.b bVar) {
        bVar.b(this.f16151a.size());
        for (int i = 0; i < this.f16151a.size(); i++) {
            int iKeyAt = this.f16151a.keyAt(i);
            bVar.b(iKeyAt);
            if (this.f16152b.indexOfKey(iKeyAt) >= 0) {
                bVar.b(this.f16152b.get(iKeyAt));
            } else {
                bVar.a(this.f16151a.valueAt(i));
            }
        }
    }

    public String b(int i) {
        return this.f16151a.valueAt(i);
    }

    public String c(int i) {
        return this.f16151a.get(i);
    }

    public int d(int i) {
        String str = this.f16151a.get(i);
        if (str != null && !str.equals("")) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public long e(int i) {
        String str = this.f16151a.get(i);
        if (str == null || str.equals("")) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public double f(int i) {
        String str = this.f16151a.get(i);
        if (str == null || str.equals("")) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public boolean g(int i) {
        return this.f16151a.indexOfKey(i) >= 0;
    }

    public String toString() {
        return this.f16151a.toString();
    }

    public String b() {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.f16151a.size(); i++) {
            try {
                jSONObject.put(this.f16151a.keyAt(i) + "", this.f16151a.valueAt(i));
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("Property", "toJson error", th);
            }
        }
        return jSONObject.toString();
    }

    @Override // com.netease.nimlib.push.packet.b.b
    public void a(f fVar) {
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            a(fVar.g(), fVar.e());
        }
    }

    public int a(int i) {
        return this.f16151a.keyAt(i);
    }

    public void a(int i, String str) {
        if (str != null) {
            this.f16151a.put(i, str);
        }
    }

    public void a(Integer num, byte[] bArr) {
        this.f16152b.put(num.intValue(), bArr);
        this.f16151a.put(num.intValue(), "");
    }

    public void a(int i, int i2) {
        this.f16151a.put(i, "" + i2);
    }

    public void a(int i, long j) {
        this.f16151a.put(i, "" + j);
    }

    public void a(int i, double d) {
        this.f16151a.put(i, "" + d);
    }

    public int a() {
        return this.f16151a.size();
    }
}
