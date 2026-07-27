package com.secret.prettyhezi.View;

import com.secret.prettyhezi.MainApplication;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static r0.a f8116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static s f8117g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f8118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f8119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f8120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f8121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f8122e;

    class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f8123c;

        public a(long j6) {
            super();
            this.f8127a = 1;
            this.f8123c = j6;
        }

        @Override // com.secret.prettyhezi.View.s.c
        public long a() {
            return (System.currentTimeMillis() / 1000) + this.f8123c;
        }
    }

    class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f8125c;

        public b(long j6) {
            super();
            this.f8127a = 2;
            this.f8125c = j6;
        }

        @Override // com.secret.prettyhezi.View.s.c
        public long a() {
            long jCurrentTimeMillis = ((System.currentTimeMillis() / 1000) + 86400) - 1;
            long j6 = this.f8125c;
            return (((jCurrentTimeMillis - j6) / 86400) * 86400) + j6;
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8127a;

        c() {
        }

        public abstract long a();
    }

    public s() {
        this.f8118a = null;
        this.f8119b = null;
        this.f8120c = null;
        this.f8121d = null;
        f8117g = this;
        this.f8122e = h();
        File file = new File(this.f8122e);
        if (!file.exists()) {
            file.mkdir();
        }
        f8116f = new r0.a();
        this.f8121d = new b(28800L);
        this.f8118a = new a(600L);
        this.f8119b = new a(3600L);
        this.f8120c = new a(864000L);
    }

    public static void c() {
        g4.c.a(h(), false);
    }

    public static String h() {
        return g4.h.j().getFilesDir().getAbsolutePath() + File.separator + "itemListCache4";
    }

    static long i(String str, String str2) {
        long j6;
        long j7 = Integer.parseInt(str);
        if (str2.equals("h")) {
            j6 = 3600;
        } else {
            if (!str2.equals("m")) {
                return j7;
            }
            j6 = 60;
        }
        return j7 * j6;
    }

    protected static String[] m(String str) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '1' || cCharAt > '9') {
            arrayList.add(str.substring(0, 1));
            i6 = 1;
        }
        int i7 = i6;
        int i8 = i7;
        while (i7 < str.length()) {
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i8 = i7;
            }
            i7++;
        }
        int i9 = i8 + 1;
        arrayList.add(str.substring(i6, i9));
        if (str.length() > i8) {
            arrayList.add(str.substring(i9));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void a(String str, long j6) {
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.split(",")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    String[] strArrM = m(strArrSplit[1]);
                    if (str3.equals("alltop") && strArrM.length == 3 && strArrM[0].equals("a")) {
                        this.f8121d = new b(i(strArrM[1], strArrM[2]));
                    } else if (str3.equals("latest") && strArrM.length == 2) {
                        this.f8118a = new a(i(strArrM[0], strArrM[1]));
                    } else if (str3.equals("default") && strArrM.length == 2) {
                        this.f8119b = new a(i(strArrM[0], strArrM[1]));
                    }
                }
            }
        }
        d();
    }

    public c b(String str) {
        if (str.startsWith("photo/top/json?page=999&by=1") || str.startsWith("video/top/json?page=999&by=1") || str.startsWith("film/top/json?page=999&by=1") || str.startsWith("book/top/json?page=999&by=1") || str.startsWith("box/top/json?page=999&by=1")) {
            return this.f8118a;
        }
        if (str.startsWith("photo/top/json?") || str.startsWith("video/top/json?") || str.startsWith("film/top/json?") || str.startsWith("book/top/json?") || str.startsWith("box/top/json?")) {
            return this.f8121d;
        }
        if (str.startsWith("user/explore/json?")) {
            return this.f8119b;
        }
        if (str.startsWith("photo/json?") || str.startsWith("gallery/json?") || str.startsWith("audio/json?") || str.startsWith("video/json?") || str.startsWith("film/json?") || str.startsWith("book/json?") || str.startsWith("box/json?") || str.startsWith("rrvideo/json?") || str.startsWith("photo/explore/json?") || str.startsWith("video/explore/json?")) {
            return this.f8118a;
        }
        if (str.startsWith("gallery/myunlock/json?") || str.startsWith("audio/myunlock/json?") || str.startsWith("rrvideo/myunlock/json?") || str.startsWith("user/follows/json?id=")) {
            return this.f8120c;
        }
        if (str.startsWith("film/node/json?id=") || str.startsWith("film/tag/json?id=") || str.startsWith("film/person/json?id=") || str.startsWith("film/location/json?id=")) {
            return this.f8121d;
        }
        return null;
    }

    public void d() {
        int[] iArr = {5, 6, 7};
        for (int i6 = 0; i6 < 3; i6++) {
            f(iArr[i6]);
        }
    }

    public void e() {
        long jF = MainApplication.f();
        if (jF <= 0) {
            return;
        }
        g(new String[]{com.secret.prettyhezi.Server.v.f(jF, 999)});
    }

    public void f(int i6) {
        g(new String[]{com.secret.prettyhezi.g.b(i6) + "/myunlock/json?page=999"});
    }

    public void g(String[] strArr) {
        for (String str : strArr) {
            String str2 = this.f8122e + File.separator + j(str);
            File file = new File(str2 + "_info.json");
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(str2 + "_items.json");
            if (file2.exists()) {
                file2.delete();
            }
        }
    }

    String j(String str) {
        return f8116f.a(str);
    }

    public boolean k(String str, t tVar) {
        String absolutePath;
        String str2 = this.f8122e + File.separator + j(str);
        File file = new File(str2 + "_info.json");
        if (!file.exists()) {
            return false;
        }
        r rVar = (r) com.secret.prettyhezi.f.d(g4.c.g(file.getAbsolutePath()), r.class);
        if (rVar == null || rVar.expire <= System.currentTimeMillis() / 1000) {
            absolutePath = file.getAbsolutePath();
        } else {
            if (rVar.itemCount == 0) {
                tVar.x(rVar.totalPage, rVar.nextPage, rVar.expire, rVar.total, new ArrayList());
                return true;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(str2 + "_items.json");
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                ArrayList arrayList = (ArrayList) objectInputStream.readObject();
                objectInputStream.close();
                fileInputStream.close();
                if (arrayList.size() == rVar.itemCount) {
                    if (rVar.total == 0) {
                        rVar.total = rVar.totalPage * 60;
                    }
                    tVar.x(rVar.totalPage, rVar.nextPage, rVar.expire, rVar.total, arrayList);
                    return true;
                }
                g4.c.c(file.getAbsolutePath());
                g4.c.c(str2 + "_items.json");
                return false;
            } catch (Exception unused) {
                g4.c.c(file.getAbsolutePath());
                absolutePath = str2 + "_items.json";
            }
        }
        g4.c.c(absolutePath);
        return false;
    }

    public void l() {
        g(new String[]{"user/explore/json?page=999", "gallery/myunlock/json?page=999", "audio/myunlock/json?page=999", "rrvideo/myunlock/json?page=999"});
    }

    public void n(String str, int i6, int i7, long j6, long j7, ArrayList arrayList) {
        r rVar = new r(i6, i7, arrayList.size(), j6, j7);
        String str2 = this.f8122e + File.separator + j(str);
        g4.c.k(str2 + "_info.json", com.secret.prettyhezi.f.e(rVar));
        if (arrayList.size() > 0) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str2 + "_items.json");
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(arrayList);
                objectOutputStream.close();
                fileOutputStream.close();
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }
}
