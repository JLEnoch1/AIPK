package com.secret.prettyhezi.Upload;

import android.util.Log;
import c.abc;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.CacheControl;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f7621a = "curItem2";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f7622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f7623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f7624d = g4.h.j().getFilesDir().getAbsolutePath() + File.separator + "upload";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f7625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static boolean f7626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static boolean f7627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static k f7628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static OkHttpClient f7629i;

    class a extends j.e {
        a() {
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            Log.e("deleteCurItem", str);
        }
    }

    static class b implements Serializable {
        public int code;

        b() {
        }
    }

    public static class c implements Serializable {
        public long box_id;
        public String content;
        public int duration;
        public long fid;
        public long filesize;
        public String host;
        public String name;
        public String pmd5;

        public c(g gVar) {
            this.fid = gVar.fid;
            this.box_id = gVar.boxId;
            this.name = gVar.title;
            this.content = gVar.content;
            this.host = gVar.host;
            f fVar = gVar.audio;
            this.pmd5 = fVar.md5;
            this.duration = gVar.duration;
            this.filesize = fVar.size;
        }
    }

    public static class d implements Serializable {
        public int code;
        public String data;
        public String err;
    }

    public static class e implements Serializable {
        public long box_id;
        public String content;
        public int duration;
        public long fid;
        public long filesize;
        public String host;
        public String name;
        public int ph;
        public String pmd5;
        public int pw;
        public int vh;
        public String vmd5;
        public int vw;

        public e(g gVar) {
            this.fid = gVar.fid;
            this.box_id = gVar.boxId;
            this.name = gVar.title;
            this.content = gVar.content;
            this.host = gVar.host;
            this.vmd5 = gVar.vMd5;
            this.pmd5 = gVar.pMd5;
            this.pw = gVar.thumbWidth;
            this.ph = gVar.thumbHeight;
            this.vw = gVar.width;
            this.vh = gVar.height;
            this.filesize = gVar.zip.size;
            this.duration = gVar.duration;
        }
    }

    public static class f implements Serializable {
        public String encryptedMd5;
        public String encryptedPath;
        public String md5;
        public long offset;
        public String path;
        public long size = 0;
        public long encryptedSize = 0;
        public int status = 0;
        public boolean canceled = false;
    }

    public static class g implements Serializable {
        public String ID;
        f audio;
        public long boxId;
        public String content;
        public boolean deleted;
        public String err;
        public long fid;
        public String host;
        public String pMd5;
        public String thumbPath;
        public String title;
        public String vMd5;
        public String videoPath;
        public long videoSize;
        public f zip;
        public int thumbHeight = 0;
        public int thumbWidth = 0;
        public int duration = 0;
        public int height = 0;
        public int width = 0;
        public int status = 0;

        public boolean isShortVideo() {
            return this.fid == 1000;
        }
    }

    static class h implements Serializable {
        public int code;
        public i data;

        h() {
        }
    }

    static class i implements Serializable {
        public long offset;

        i() {
        }
    }

    public static class j implements Serializable {
        static final int AUDIO = 7;
        static final int LONG_VIDEO = 5;
        static final int NOVEL = 3;
        static final int PHOTO = 1;
        static final int PHOTO_SET = 6;
        static final int SHORT_VIDEO = 2;
        public String host;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f7630t;
    }

    static class k implements Serializable {
        public com.secret.prettyhezi.Upload.l[] gns;
        public j[] hosts;
        public com.secret.prettyhezi.Upload.l[] mns;
        public com.secret.prettyhezi.Upload.l[] rns;
        public m user;

        k() {
        }
    }

    static class l extends Thread {
        l() {
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x020d  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x021b  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01d1  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            g gVar;
            g gVar2;
            String str;
            f fVar;
            int iV;
            g gVar3;
            String str2;
            super.run();
            r.f7627g = true;
            g gVar4 = r.f7622b;
            if (gVar4 == null) {
                r.f7627g = false;
                return;
            }
            f fVar2 = gVar4.zip;
            if (fVar2 == null || fVar2.size != 0) {
                gVar = r.f7622b;
                f[] fVarArr = {gVar.zip, gVar.audio};
                if (gVar.ID == null) {
                    gVar.status = 1;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= 2) {
                            g gVar5 = r.f7622b;
                            if (gVar5.host == null) {
                                gVar5.host = r.i(gVar5);
                                if (!r.e()) {
                                    r.f7627g = false;
                                    return;
                                }
                            }
                            String strF = r.f(r.f7622b);
                            if (strF != null) {
                                d dVar = (d) com.secret.prettyhezi.f.d(strF, d.class);
                                if (dVar.code == 200) {
                                    r.f7622b.ID = dVar.data;
                                    if (!r.e()) {
                                        r.f7627g = false;
                                        return;
                                    } else if (r.f7622b.status == 304) {
                                        r.f7627g = false;
                                        return;
                                    }
                                } else {
                                    gVar3 = r.f7622b;
                                    str2 = dVar.err;
                                }
                            } else {
                                r.f7622b.status = 304;
                            }
                        } else {
                            f fVar3 = fVarArr[i6];
                            if (fVar3 != null) {
                                if (fVar3 != r.f7622b.zip && fVar3.md5 == null) {
                                    fVar3.md5 = g4.h.J(fVar3.path);
                                    if (!r.e()) {
                                        r.f7627g = false;
                                        return;
                                    }
                                }
                                String str3 = fVar3.encryptedPath;
                                if (str3 == null || str3.isEmpty()) {
                                    fVar3.encryptedPath = r.f7625e + File.separator + "encrypted_" + i6 + System.currentTimeMillis();
                                }
                                if (fVar3.encryptedSize == 0) {
                                    String strH = r.h(fVar3.path, fVar3.encryptedPath);
                                    if (strH != null) {
                                        r.f7622b.err = strH;
                                        break;
                                    }
                                    fVar3.encryptedSize = new File(fVar3.encryptedPath).length();
                                    if (!r.e()) {
                                        r.f7627g = false;
                                        return;
                                    }
                                }
                                if (fVar3.encryptedMd5 == null) {
                                    fVar3.encryptedMd5 = g4.h.J(fVar3.encryptedPath);
                                    if (!r.e()) {
                                        r.f7627g = false;
                                        return;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i6++;
                        }
                    }
                }
                gVar2 = r.f7622b;
                gVar2.status = 206;
                str = gVar2.host;
                fVar = gVar2.audio;
                if (fVar == null) {
                    fVar = gVar2.zip;
                }
                iV = fVar.status;
                if (iV != 208 && iV != 210) {
                    String str4 = String.format("%s/upload?id=%s", str, gVar2.ID);
                    String str5 = String.format("%s/check?id=%s&md5=%s&size=%d", str, r.f7622b.ID, fVar.encryptedMd5, Long.valueOf(fVar.encryptedSize));
                    if (fVar.status == 0) {
                        fVar.status = 206;
                    }
                    iV = r.v(r.f7622b, fVar, str4, str5);
                }
                if (r.e()) {
                    r.f7627g = false;
                    return;
                }
                if (iV == 208 || iV == 405) {
                    r.g();
                } else {
                    r.f7622b.status = iV;
                }
                r.f7627g = false;
                return;
            }
            gVar4.status = 1;
            String str6 = gVar4.pMd5;
            if (str6 == null || str6.isEmpty()) {
                g gVar6 = r.f7622b;
                gVar6.pMd5 = g4.h.J(gVar6.thumbPath);
                if (!r.e()) {
                    r.f7627g = false;
                    return;
                }
            }
            String str7 = r.f7622b.vMd5;
            if (str7 == null || str7.isEmpty()) {
                g gVar7 = r.f7622b;
                gVar7.vMd5 = g4.h.J(gVar7.videoPath);
                if (!r.e()) {
                    r.f7627g = false;
                    return;
                }
            }
            if (r.f7622b.zip.size == 0) {
                String str8 = r.f7625e + File.separator + "video_thumb.zip";
                File file = new File(str8);
                if (file.exists()) {
                    file.delete();
                }
                g4.i iVar = new g4.i(str8);
                iVar.a("thumb", r.f7622b.thumbPath);
                iVar.a("video", r.f7622b.videoPath);
                iVar.b();
                if (iVar.f10722b) {
                    File file2 = new File(str8);
                    f fVar4 = r.f7622b.zip;
                    fVar4.path = str8;
                    fVar4.size = file2.length();
                    if (!r.e()) {
                        r.f7627g = false;
                        return;
                    }
                    gVar = r.f7622b;
                    f[] fVarArr2 = {gVar.zip, gVar.audio};
                    if (gVar.ID == null) {
                    }
                    gVar2 = r.f7622b;
                    gVar2.status = 206;
                    str = gVar2.host;
                    fVar = gVar2.audio;
                    if (fVar == null) {
                    }
                    iV = fVar.status;
                    if (iV != 208) {
                        String str42 = String.format("%s/upload?id=%s", str, gVar2.ID);
                        String str52 = String.format("%s/check?id=%s&md5=%s&size=%d", str, r.f7622b.ID, fVar.encryptedMd5, Long.valueOf(fVar.encryptedSize));
                        if (fVar.status == 0) {
                        }
                        iV = r.v(r.f7622b, fVar, str42, str52);
                    }
                    if (r.e()) {
                    }
                } else {
                    gVar3 = r.f7622b;
                    str2 = "Zip出错";
                    gVar3.err = str2;
                }
            }
            r.q();
        }
    }

    static class m implements Serializable {
        public int amount;
        public String token;

        public m(String str, int i6) {
            this.token = str;
            this.amount = i6;
        }
    }

    static {
        File file = new File(f7624d);
        if (!file.exists()) {
            file.mkdir();
        }
        f7626f = false;
        f7627g = false;
        f7628h = null;
        f7629i = com.secret.prettyhezi.j.k(3000, 20000);
    }

    public static void a(g gVar) {
        if (gVar.audio == null && !gVar.isShortVideo()) {
            m mVar = f7628h.user;
            mVar.amount--;
        }
        if (f7622b == null) {
            f7622b = gVar;
            gVar.status = 0;
            f7626f = false;
            p();
            if (f7623c != null) {
                u();
            }
        }
    }

    public static String b() {
        return f7625e;
    }

    public static void c() {
        g gVar = f7622b;
        if (gVar == null || gVar.deleted) {
            return;
        }
        gVar.deleted = true;
        f7626f = true;
        if (f7627g) {
            p();
        } else {
            g();
        }
    }

    public static boolean d() {
        return f7622b != null;
    }

    static boolean e() {
        if (!f7626f) {
            p();
            return true;
        }
        g gVar = f7622b;
        if (gVar == null) {
            return false;
        }
        if (gVar.deleted) {
            g();
            return false;
        }
        p();
        return false;
    }

    static String f(g gVar) {
        Object eVar;
        StringBuilder sb;
        String str = gVar.audio != null ? "audio/new/json" : gVar.isShortVideo() ? "video/new/json" : "rrvideo/new/json";
        if (gVar.audio != null) {
            eVar = new c(f7622b);
            sb = new StringBuilder();
        } else {
            eVar = new e(f7622b);
            sb = new StringBuilder();
        }
        sb.append(v.f7323a);
        sb.append(str);
        return o(sb.toString(), com.secret.prettyhezi.f.e(eVar));
    }

    static void g() {
        String str;
        g gVar = f7622b;
        if (gVar.deleted && (str = gVar.ID) != null && str.length() > 0) {
            g gVar2 = f7622b;
            com.secret.prettyhezi.j.m(v.f7323a + (gVar2.audio != null ? "audio/destory/json?id=" : gVar2.isShortVideo() ? "video/destory/json?id=" : "rrvideo/destory/json?id=") + f7622b.ID, new a());
        }
        g4.c.a(f7625e, false);
        f7622b = null;
    }

    public static String h(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            return "文件不存在";
        }
        File file2 = new File(str2);
        if (file2.exists()) {
            file2.delete();
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(j().getBytes("US-ASCII"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(j().getBytes("US-ASCII"), 0, 16));
            CipherOutputStream cipherOutputStream = new CipherOutputStream(fileOutputStream, cipher);
            byte[] bArr = new byte[_BufferKt.SEGMENTING_THRESHOLD];
            while (true) {
                int i6 = fileInputStream.read(bArr);
                if (i6 == -1) {
                    cipherOutputStream.close();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return null;
                }
                cipherOutputStream.write(bArr, 0, i6);
            }
        } catch (Exception e6) {
            e6.printStackTrace();
            return e6.getMessage();
        }
    }

    public static String i(g gVar) {
        int i6 = gVar.audio != null ? 7 : gVar.isShortVideo() ? 2 : 5;
        k kVar = f7628h;
        if (kVar == null) {
            return null;
        }
        for (j jVar : kVar.hosts) {
            if (jVar.f7630t == i6) {
                return jVar.host;
            }
        }
        return null;
    }

    public static String j() {
        return abc.c(4);
    }

    static String k(String str) {
        Request.Builder builderCacheControl = new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK);
        String str2 = f7623c;
        if (str2 != null && str2.length() > 0) {
            builderCacheControl = builderCacheControl.addHeader("Authorization", "Bearer " + f7623c);
        }
        try {
            Response responseExecute = f7629i.newCall(builderCacheControl.build()).execute();
            String strString = responseExecute.body().string();
            responseExecute.close();
            return strString;
        } catch (Exception unused) {
            return null;
        }
    }

    static void l() {
        try {
            String strG = g4.c.g(b() + File.separator + f7621a);
            if (strG != null && strG.length() > 0) {
                g gVar = (g) com.secret.prettyhezi.f.d(com.secret.prettyhezi.Server.e.b(strG), g.class);
                f7622b = gVar;
                if (gVar.zip == null && gVar.audio == null) {
                    g();
                }
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        g gVar2 = f7622b;
        if (gVar2 == null || !gVar2.deleted) {
            return;
        }
        g();
    }

    public static void m() {
        if (f7622b != null) {
            f7622b = null;
            f7626f = true;
        }
        f7625e = null;
        f7623c = null;
        f7628h = null;
    }

    static int n(String str, long j6, int i6, byte[] bArr, f fVar) {
        try {
            Response responseExecute = f7629i.newCall(new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK).post(RequestBody.create(com.secret.prettyhezi.j.f8646d, bArr, 0, i6)).addHeader("Content-Type", "application/json").addHeader("Authorization", "Bearer " + f7623c).addHeader("offset", HttpUrl.FRAGMENT_ENCODE_SET + j6).addHeader("chunksize", HttpUrl.FRAGMENT_ENCODE_SET + i6).build()).execute();
            if (responseExecute.code() != 200) {
                responseExecute.close();
                return 300;
            }
            h hVar = (h) com.secret.prettyhezi.f.d(responseExecute.body().string(), h.class);
            int i7 = hVar.code;
            if (i7 != 200 && i7 != 405) {
                if (i7 != 206) {
                    return 300;
                }
                fVar.offset = hVar.data.offset;
                responseExecute.close();
                return 206;
            }
            fVar.status = i7;
            fVar.offset = fVar.encryptedSize;
            responseExecute.close();
            return hVar.code;
        } catch (Exception unused) {
            return 304;
        }
    }

    public static String o(String str, String str2) {
        Request.Builder builderPost = new Request.Builder().url(str).cacheControl(CacheControl.FORCE_NETWORK).post(RequestBody.create(com.secret.prettyhezi.j.f8646d, com.secret.prettyhezi.Server.e.c(str2, 1)));
        String str3 = f7623c;
        if (str3 != null && str3.length() > 0) {
            builderPost = builderPost.addHeader("Authorization", "Bearer " + f7623c);
        }
        try {
            Response responseExecute = f7629i.newCall(builderPost.build()).execute();
            if (responseExecute.code() != 200) {
                responseExecute.close();
                return null;
            }
            String strA = com.secret.prettyhezi.Server.e.a(responseExecute.body().bytes(), 1);
            responseExecute.close();
            return strA;
        } catch (Exception e6) {
            e6.printStackTrace();
            return null;
        }
    }

    static void p() {
        g gVar = f7622b;
        if (gVar != null) {
            try {
                g4.c.k(b() + File.separator + f7621a, com.secret.prettyhezi.Server.e.d(com.secret.prettyhezi.f.e(gVar)));
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    static void q() {
        f7627g = false;
        p();
    }

    public static void r(int i6, String str, com.secret.prettyhezi.Upload.l[] lVarArr, com.secret.prettyhezi.Upload.l[] lVarArr2, com.secret.prettyhezi.Upload.l[] lVarArr3, j[] jVarArr) {
        if (f7628h != null) {
            Log.e("setupSignInInfo", "user already exist!");
        }
        k kVar = new k();
        f7628h = kVar;
        kVar.hosts = jVarArr;
        kVar.rns = lVarArr;
        kVar.gns = lVarArr2;
        kVar.mns = lVarArr3;
        kVar.user = new m(str, i6);
        f7623c = str;
    }

    public static void s(a0 a0Var) {
        if (a0Var.upload) {
            r(a0Var.amount, a0Var.token.token, a0Var.rns, a0Var.gns, a0Var.mns, a0Var.hosts);
        }
    }

    public static void t() {
        if (MainApplication.f6868r.r() == null) {
            if (f7623c != null) {
                m();
                return;
            }
            return;
        }
        f7625e = f7624d + File.separator + MainApplication.f();
        File file = new File(f7625e);
        if (!file.exists()) {
            file.mkdir();
        }
        l();
        if (f7622b != null) {
            u();
        }
    }

    static void u() {
        new l().start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int v(g gVar, f fVar, String str, String str2) {
        int i6;
        int i7;
        int i8;
        if (!e()) {
            return 206;
        }
        byte[] bArr = new byte[1024000];
        int iN = 0;
        int i9 = 0;
        while (fVar.status == 206 && i9 < 3) {
            gVar.status = 206;
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(fVar.encryptedPath, "r");
                while (true) {
                    randomAccessFile.seek(fVar.offset);
                    long j6 = 1024000;
                    long j7 = fVar.offset;
                    long j8 = j6 + j7;
                    i6 = i9;
                    try {
                        long j9 = fVar.encryptedSize;
                        i7 = j8 >= j9 ? (int) (j9 - j7) : 1024000;
                        int i10 = 0;
                        while (true) {
                            if (i10 < i7) {
                                int i11 = randomAccessFile.read(bArr, i10, i7 - i10);
                                if (i11 <= 0) {
                                    randomAccessFile.close();
                                    i8 = 305;
                                    break;
                                }
                                i10 += i11;
                            } else {
                                i8 = iN;
                                break;
                            }
                        }
                    } catch (Exception e6) {
                        e = e6;
                    }
                    try {
                        iN = n(str, fVar.offset, i7, bArr, fVar);
                        if (iN == 200 || iN == 405 || iN != 206) {
                            break;
                        }
                        if (f7626f) {
                            randomAccessFile.close();
                        }
                        if (!e()) {
                            return 206;
                        }
                        i9 = i6;
                    } catch (Exception e7) {
                        e = e7;
                        iN = i8;
                        e.printStackTrace();
                        i9 = i6 + 1;
                    }
                }
            } catch (Exception e8) {
                e = e8;
                i6 = i9;
            }
        }
        if (iN == 200) {
            String strK = k(str2);
            fVar.status = strK != null ? ((b) com.secret.prettyhezi.f.d(strK, b.class)).code == 200 ? 208 : 210 : 304;
        }
        return fVar.status;
    }
}
