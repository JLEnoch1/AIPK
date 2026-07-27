package com.baidu.b.b;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.b.a.e;
import com.baidu.b.b.a;
import com.baidu.b.h;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.baidu.b.b.a {
    private Context d;
    private f e;

    static final class a implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f3701a = {"read0", "read1", "read2", "read3", "access0", "access1", "access2", "access3", "sync0", "sync1", "sync2", "sync3", "open0", "open1", "open2", "open3"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3702b;

        private a(int i) {
            this.f3702b = i;
        }

        public static a a(byte b2, boolean z) {
            int i = b2 & 255;
            return a(z ? i >> 4 : i & 15);
        }

        public static a a(int i) {
            if (i >= 0 && i < 16) {
                return new a(i);
            }
            throw new IllegalArgumentException("invalid idx " + i);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f3702b - aVar.f3702b;
        }

        public String a() {
            return f3701a[this.f3702b];
        }

        public byte b() {
            return (byte) this.f3702b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && this.f3702b == ((a) obj).f3702b;
        }

        public int hashCode() {
            return this.f3702b;
        }
    }

    class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3704b = 33;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a[] f3705c = new a[33];
        private int d;

        public b() {
        }

        private void b(int i) {
            a[] aVarArr = this.f3705c;
            if (i - aVarArr.length > 0) {
                int length = aVarArr.length;
                int i2 = length + (length >> 1);
                if (i2 - i >= 0) {
                    i = i2;
                }
                this.f3705c = (a[]) Arrays.copyOf(aVarArr, i);
            }
        }

        public int a() {
            return this.d;
        }

        public a a(int i) {
            if (i < this.d) {
                return this.f3705c[i];
            }
            throw new IndexOutOfBoundsException("idx " + i + " size " + this.d);
        }

        public void a(a aVar) {
            b(this.d + 1);
            a[] aVarArr = this.f3705c;
            int i = this.d;
            this.d = i + 1;
            aVarArr[i] = aVar;
        }

        public byte[] b() {
            int i;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i2 = 0;
            while (true) {
                i = this.d;
                if (i2 >= i / 2) {
                    break;
                }
                int i3 = i2 * 2;
                byteArrayOutputStream.write((byte) (((a(i3 + 1).b() & 255) << 4) | (a(i3).b() & 255)));
                i2++;
            }
            if (i % 2 != 0) {
                byteArrayOutputStream.write((byte) (a(i - 1).b() & 255));
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f3706a = new ArrayList();

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f3707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private a f3708b;

            public a(a aVar) {
                this.f3708b = aVar;
            }

            public void a() {
                this.f3707a++;
            }
        }

        c() {
        }

        public List a() {
            ArrayList arrayList = new ArrayList(this.f3706a);
            Collections.sort(arrayList, new com.baidu.b.b.f(this));
            return arrayList;
        }

        public void a(a aVar) {
            this.f3706a.add(new a(aVar));
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte[] f3709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte f3710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte[] f3711c;

        public d(byte[] bArr, byte b2, byte[] bArr2) {
            this.f3709a = bArr;
            this.f3710b = b2;
            this.f3711c = bArr2;
        }

        public h.a a() {
            try {
                String strA = com.baidu.b.d.b.a(this.f3709a, "", true);
                String str = new String(new byte[]{this.f3710b}, "UTF-8");
                byte[] bArr = this.f3711c;
                return h.a(strA, str, bArr != null ? new String(bArr, "UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.b.b.e$e, reason: collision with other inner class name */
    static class C0057e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3714c = 16;

        C0057e() {
        }

        public String toString() {
            return "";
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f3715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f3716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f3717c;
        private Method d;
        private Method e;

        f() {
        }

        public int a(Context context, Uri uri, int i, int i2, int i3) throws e.a {
            try {
                return ((Integer) this.f3715a.invoke(context, uri, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3))).intValue();
            } catch (Exception e) {
                throw new e.a(e);
            }
        }

        void a() {
            try {
                String strA = com.baidu.b.a.e.a(com.baidu.b.a.d.d());
                Class cls = Integer.TYPE;
                this.f3715a = com.baidu.b.a.e.a(Context.class, strA, new Class[]{Uri.class, cls, cls, cls});
                this.f3716b = com.baidu.b.a.e.a(Context.class, com.baidu.b.a.e.a(com.baidu.b.a.d.e()), new Class[]{String.class, Uri.class, cls});
                this.f3717c = com.baidu.b.a.e.a(ContentResolver.class, com.baidu.b.a.e.a(com.baidu.b.a.d.f()), new Class[]{Uri.class, cls});
                this.d = com.baidu.b.a.e.a(Context.class, com.baidu.b.a.e.a(com.baidu.b.a.d.g()), new Class[]{Uri.class, cls});
                this.e = com.baidu.b.a.e.a(ContentResolver.class, com.baidu.b.a.e.a(com.baidu.b.a.d.h()), new Class[]{Uri.class, cls});
            } catch (Exception unused) {
            }
        }
    }

    public e() {
        super("upc", 9000000L);
        f fVar = new f();
        this.e = fVar;
        fVar.a();
    }

    private a a(String str, int i, List list, int i2, C0057e c0057e) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c.a aVar = (c.a) it.next();
            if (a(str, i, aVar.f3708b, i2, c0057e)) {
                aVar.a();
                return aVar.f3708b;
            }
        }
        return null;
    }

    private String a(String str) {
        return str + ".cesium";
    }

    private String a(String str, int i, a aVar) {
        return String.format("content://%s/dat/v1/i%d/%s", a(str), Integer.valueOf(i), aVar.a());
    }

    private String a(String str, a aVar) {
        return String.format("content://%s/dic/v1/%s", a(str), aVar.a());
    }

    private boolean a(String str, int i, a aVar, int i2, C0057e c0057e) {
        int iA;
        Uri uri = Uri.parse(a(str, i, aVar));
        int i3 = 0;
        while (true) {
            if (i3 >= 2) {
                iA = -1;
                break;
            }
            if (c0057e != null) {
                try {
                    c0057e.f3712a++;
                } catch (Throwable unused) {
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i3++;
                }
            }
            iA = this.e.a(this.d, uri, 0, i2, 1);
            break;
        }
        if (iA == 0) {
            return true;
        }
        if (c0057e != null) {
            c0057e.f3713b++;
        }
        return false;
    }

    private boolean a(String str, a aVar, int i) {
        int iA;
        Uri uri = Uri.parse(a(str, aVar));
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                iA = -1;
                break;
            }
            try {
                iA = this.e.a(this.d, uri, 0, i, 1);
                break;
            } catch (Throwable unused) {
                try {
                    Thread.sleep(5L);
                } catch (Exception unused2) {
                }
                i2++;
            }
        }
        return iA == 0;
    }

    @Override // com.baidu.b.b.a
    public a.e a(String str, a.d dVar) throws PackageManager.NameNotFoundException {
        int packageUid;
        byte[] bArrB;
        boolean z;
        Byte bValueOf;
        Byte bValueOf2;
        if (Build.VERSION.SDK_INT < 26) {
            return a.e.a();
        }
        try {
            packageUid = this.d.getPackageManager().getPackageUid(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageUid = -1;
        }
        if (packageUid < 0) {
            return a.e.a();
        }
        C0057e c0057e = new C0057e();
        b bVar = new b();
        c cVar = new c();
        c cVar2 = new c();
        for (int i = 0; i < 16; i++) {
            a aVarA = a.a(i);
            if (a(str, aVarA, packageUid)) {
                cVar.a(aVarA);
            } else {
                cVar2.a(aVarA);
            }
        }
        for (int i2 = 0; i2 < 32; i2++) {
            a aVarA2 = a(str, i2, cVar.a(), packageUid, c0057e);
            if (aVarA2 == null) {
                aVarA2 = a(str, i2, cVar2.a(), packageUid, c0057e);
            }
            if (aVarA2 == null) {
                return a.e.a();
            }
            bVar.a(aVarA2);
        }
        byte[] bArrB2 = bVar.b();
        int i3 = 3;
        byte[] bArr = {"0".getBytes()[0], "O".getBytes()[0], ExifInterface.GPS_MEASUREMENT_INTERRUPTED.getBytes()[0]};
        int i4 = 0;
        while (true) {
            bArrB = null;
            if (i4 >= i3) {
                z = true;
                bValueOf = null;
                break;
            }
            byte b2 = bArr[i4];
            a aVarA3 = a.a(b2, false);
            int i5 = i4;
            z = true;
            byte[] bArr2 = bArr;
            if (a(str, 32, aVarA3, packageUid, c0057e)) {
                a aVarA4 = a.a(b2, true);
                if (a(str, 33, aVarA4, packageUid, c0057e)) {
                    b bVar2 = new b();
                    bVar2.a(aVarA3);
                    bVar2.a(aVarA4);
                    bValueOf = Byte.valueOf(bVar2.b()[0]);
                    break;
                }
            }
            i4 = i5 + 1;
            bArr = bArr2;
            i3 = 3;
        }
        if (bValueOf == null) {
            b bVar3 = new b();
            int i6 = 32;
            for (int i7 = 34; i6 < i7; i7 = 34) {
                int i8 = i6;
                b bVar4 = bVar3;
                a aVarA5 = a(str, i6, cVar.a(), packageUid, c0057e);
                if (aVarA5 == null) {
                    aVarA5 = a(str, i8, cVar2.a(), packageUid, c0057e);
                }
                if (aVarA5 == null) {
                    return a.e.a();
                }
                bVar4.a(aVarA5);
                i6 = i8 + 1;
                bVar3 = bVar4;
            }
            bValueOf2 = Byte.valueOf(bVar3.b()[0]);
        } else {
            bValueOf2 = bValueOf;
            z = false;
        }
        if (z) {
            b bVar5 = new b();
            for (int i9 = 34; i9 < 94; i9++) {
                a aVarA6 = a(str, i9, cVar.a(), packageUid, c0057e);
                if (aVarA6 == null) {
                    aVarA6 = a(str, i9, cVar2.a(), packageUid, c0057e);
                }
                if (aVarA6 == null) {
                    break;
                }
                bVar5.a(aVarA6);
            }
            if (bVar5.a() > 0) {
                bArrB = bVar5.b();
            }
        }
        return a.e.a(new d(bArrB2, bValueOf2.byteValue(), bArrB).a());
    }

    @Override // com.baidu.b.b.a
    public void a(a.c cVar) {
        this.d = this.f3682b.f3684a;
    }
}
