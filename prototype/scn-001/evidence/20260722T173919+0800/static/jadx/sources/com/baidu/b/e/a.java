package com.baidu.b.e;

import android.content.Context;
import com.baidu.b.c.b.c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0058a f3755b;

    /* JADX INFO: renamed from: com.baidu.b.e.a$a, reason: collision with other inner class name */
    public final class C0058a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f3757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3758c;
        private C0058a d;
        private boolean e = true;

        C0058a(File file) {
            this.f3757b = file;
            this.f3758c = file.getName();
        }

        C0058a(String str, C0058a c0058a) {
            this.f3758c = str;
            this.d = c0058a;
        }

        public C0058a a(File file) {
            if (this.e) {
                throw new IllegalStateException("isolate session is not support");
            }
            ArrayList arrayList = new ArrayList();
            C0058a c0058aD = this;
            do {
                arrayList.add(c0058aD.c());
                c0058aD = c0058aD.d();
            } while (c0058aD != null);
            int size = arrayList.size() - 1;
            while (size >= 0) {
                File file2 = new File(file, (String) arrayList.get(size));
                size--;
                file = file2;
            }
            return a.this.new C0058a(file);
        }

        public C0058a a(String str) {
            return a.this.new C0058a(str, this);
        }

        public String a(String str, boolean z) {
            return a.a(b(), str, "UTF-8", z);
        }

        public void a() {
            b().mkdirs();
        }

        public boolean a(String str, String str2, boolean z) {
            return a.a(b(), str, str2, "UTF-8", z);
        }

        public File b() {
            File file = this.f3757b;
            if (file != null) {
                return file;
            }
            File file2 = this.d == null ? new File(a.this.a(), this.f3758c) : new File(this.d.b(), this.f3758c);
            this.f3757b = file2;
            return file2;
        }

        public String c() {
            return this.f3758c;
        }

        public C0058a d() {
            return this.d;
        }
    }

    public a(Context context) {
        this.f3754a = context;
        c().mkdirs();
    }

    public static String a(File file, String str, String str2, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        a(file);
        File file2 = new File(file, str);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
            } catch (Exception unused) {
                fileInputStream = null;
            } catch (Throwable th) {
                fileInputStream = null;
                byteArrayOutputStream = byteArrayOutputStream2;
                th = th;
            }
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i);
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (z) {
                    byteArray = new c().b(byteArray);
                }
                String str3 = new String(byteArray, str2);
                com.baidu.b.f.c.a(fileInputStream);
                com.baidu.b.f.c.a(byteArrayOutputStream2);
                return str3;
            } catch (Exception unused2) {
                byteArrayOutputStream = byteArrayOutputStream2;
                com.baidu.b.f.c.a(fileInputStream);
                com.baidu.b.f.c.a(byteArrayOutputStream);
                return "";
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                com.baidu.b.f.c.a(fileInputStream);
                com.baidu.b.f.c.a(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static void a(File file) {
        file.mkdirs();
    }

    public static boolean a(File file, String str, String str2, String str3, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        a(file);
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (z) {
                fileOutputStream.write(new c().a(str2.getBytes()));
            } else {
                fileOutputStream.write(str2.getBytes(str3));
            }
            com.baidu.b.f.c.a(fileOutputStream);
            return true;
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            com.baidu.b.f.c.a(fileOutputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            com.baidu.b.f.c.a(fileOutputStream2);
            throw th;
        }
    }

    private File c() {
        return new File(a(), ".cesium");
    }

    public File a() {
        return new File(this.f3754a.getApplicationInfo().dataDir);
    }

    public synchronized C0058a b() {
        if (this.f3755b == null) {
            this.f3755b = new C0058a(".cesium", null);
        }
        return this.f3755b;
    }
}
