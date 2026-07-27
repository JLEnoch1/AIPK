package com.baidu.b.a;

import com.baidu.b.a.e;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class h extends g {
    private a f;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Class f3672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f3673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f3674c;

        private a() {
            a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long a(Object obj) throws e.a {
            try {
                return ((Long) this.f3674c.invoke(obj, new Object[0])).longValue();
            } catch (Exception unused) {
                throw new e.a("");
            }
        }

        private void a() {
            try {
                this.f3672a = Class.forName(e.a(d.a()), true, Object.class.getClassLoader());
                String strA = e.a(d.b());
                Class cls = this.f3672a;
                Class cls2 = Integer.TYPE;
                this.f3673b = e.a(cls, strA, new Class[]{byte[].class, cls2, cls2});
                this.f3674c = e.a(this.f3672a, e.a(d.c()), null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Object obj, byte[] bArr, int i, int i2) throws e.a {
            try {
                this.f3673b.invoke(obj, bArr, Integer.valueOf(i), Integer.valueOf(i2));
            } catch (Exception unused) {
                throw new e.a("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object b() throws Exception {
            return this.f3672a.newInstance();
        }
    }

    public h(int i, int i2) {
        this.f3669a = 1099511627775L;
        this.f3670b = 4;
        this.f3671c = 32;
        this.d = i;
        this.e = i2;
        this.f = new a();
    }

    @Override // com.baidu.b.a.g
    public b a(byte[] bArr, int i, int i2) {
        long jA;
        try {
            Object objB = this.f.b();
            this.f.a(objB, bArr, i, i2);
            jA = this.f.a(objB);
        } catch (Exception unused) {
            jA = KeyboardMap.kValueMask;
        }
        return b.a(new long[]{jA});
    }
}
