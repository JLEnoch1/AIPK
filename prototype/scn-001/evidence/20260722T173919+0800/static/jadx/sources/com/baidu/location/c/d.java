package com.baidu.location.c;

import android.content.SharedPreferences;
import com.baidu.location.Jni;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.h;
import com.baidu.location.h.i;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static d i;
    private static final String l = h.f4406a + "/conlts.dat";
    private static int m = -1;
    private static int n = -1;
    private static int o = 0;
    private a j = null;
    private long k = 604800;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4190a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4191b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4192c = false;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public boolean h = false;

    class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4194a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f4195b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f4196c = false;

        public a() {
            this.dB = new HashMap();
        }

        public void a(String str, boolean z) {
            if (this.f4196c) {
                return;
            }
            this.f4196c = true;
            this.f4194a = str;
            this.f4195b = z;
            ExecutorService executorServiceC = w.a().c();
            if (z) {
                a(executorServiceC, true, "loc.map.baidu.com");
            } else if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.h.d.d);
            } else {
                e(com.baidu.location.h.d.d);
            }
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            String str;
            if (!z || (str = this.dA) == null) {
                d.this.b((String) null);
            } else if (this.f4195b) {
                d.this.a(this.dD);
            } else {
                d.this.b(str);
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            this.f4196c = false;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            Map<String, Object> map;
            String str;
            this.dz = 2;
            String strEncode = Jni.encode(this.f4194a);
            this.f4194a = null;
            if (this.f4195b) {
                map = this.dB;
                str = "grid";
            } else {
                map = this.dB;
                str = "conf";
            }
            map.put("qt", str);
            this.dB.put(HiAnalyticsConstant.Direction.REQUEST, strEncode);
        }
    }

    private d() {
    }

    public static d a() {
        if (i == null) {
            i = new d();
        }
        return i;
    }

    private void a(int i2) {
        this.f4190a = (i2 & 1) == 1;
        this.f4191b = (i2 & 2) == 2;
        this.f4192c = (i2 & 4) == 4;
        this.d = (i2 & 8) == 8;
        this.f = (i2 & 65536) == 65536;
        this.g = (i2 & 131072) == 131072;
        if ((i2 & 16) == 16) {
            this.e = false;
        }
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z = (jSONObject.has("ipen") && jSONObject.getInt("ipen") == 0) ? false : true;
            int i2 = jSONObject.has("ipvt") ? jSONObject.getInt("ipvt") : 14400000;
            int i3 = jSONObject.has("ipvn") ? jSONObject.getInt("ipvn") : 10;
            SharedPreferences.Editor editorEdit = com.baidu.location.f.getServiceContext().getSharedPreferences("MapCoreServicePre", 0).edit();
            editorEdit.putBoolean("ipLocInfoUpload", z);
            editorEdit.putInt("ipValidTime", i2);
            editorEdit.putInt("ipLocInfoUploadTimesPerDay", i3);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        int i2 = 0;
        if (bArr != null) {
            try {
                if (bArr.length < 640) {
                    i.w = false;
                    i.t = i.r + 0.025d;
                    i.s = i.q - 0.025d;
                } else {
                    i.w = true;
                    i.s = Double.longBitsToDouble(((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (((long) bArr[0]) & 255));
                    i.t = Double.longBitsToDouble(((((long) bArr[15]) & 255) << 56) | ((((long) bArr[14]) & 255) << 48) | ((((long) bArr[13]) & 255) << 40) | ((((long) bArr[12]) & 255) << 32) | ((((long) bArr[11]) & 255) << 24) | ((((long) bArr[10]) & 255) << 16) | ((((long) bArr[9]) & 255) << 8) | (255 & ((long) bArr[8])));
                    i.v = new byte[MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME];
                    while (i2 < 625) {
                        i.v[i2] = bArr[i2 + 16];
                        i2++;
                    }
                }
                i2 = 1;
            } catch (Exception unused) {
                return;
            }
        }
        if (i2 != 0) {
            g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x03af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.c.d.a(java.lang.String):boolean");
    }

    private void b(int i2) {
        File file = new File(l);
        if (!file.exists()) {
            i();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            int i3 = randomAccessFile.readInt();
            int i4 = randomAccessFile.readInt();
            randomAccessFile.seek((i3 * o) + 128);
            byte[] bytes = (com.baidu.location.h.b.e + (char) 0).getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.writeInt(i2);
            if (i4 == o) {
                randomAccessFile.seek(8L);
                randomAccessFile.writeInt(i4 + 1);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        n = -1;
        if (str != null) {
            try {
                if (a(str)) {
                    f();
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ctr")) {
                    n = Integer.parseInt(jSONObject.getString("ctr"));
                }
            } catch (Exception unused2) {
            }
            try {
                j();
                int i2 = n;
                if (i2 != -1) {
                    b(i2);
                } else {
                    i2 = m;
                    if (i2 == -1) {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    a(i2);
                }
            } catch (Exception unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        String str = "&ver=" + i.x + "&usr=" + com.baidu.location.h.b.a().c() + "&app=" + com.baidu.location.h.b.e + "&prod=" + com.baidu.location.h.b.f;
        if (this.j == null) {
            this.j = new a();
        }
        if (i.b()) {
            return;
        }
        this.j.a(str, false);
    }

    private void f() {
        String str = h.f4406a + "/config.dat";
        byte[] bytes = String.format(Locale.CHINA, "{\"ver\":\"%d\",\"gps\":\"%.1f|%.1f|%.1f|%.1f|%d|%d|%d|%d|%d|%d|%d\",\"up\":\"%.1f|%.1f|%.1f|%.1f\",\"wf\":\"%d|%.1f|%d|%.1f\",\"ab\":\"%.2f|%.2f|%d|%d\",\"gpc\":\"%d|%d|%d|%d|%d|%d\",\"zxd\":\"%.1f|%.1f|%d|%d|%d\",\"shak\":\"%d|%d|%.1f\",\"dmx\":%d}", Integer.valueOf(i.x), Float.valueOf(i.y), Float.valueOf(i.z), Float.valueOf(i.A), Float.valueOf(i.B), Integer.valueOf(i.C), Integer.valueOf(i.D), Integer.valueOf(i.E), Integer.valueOf(i.F), Integer.valueOf(i.G), Integer.valueOf(i.H), Integer.valueOf(i.I), Float.valueOf(i.J), Float.valueOf(i.K), Float.valueOf(i.L), Float.valueOf(i.M), Integer.valueOf(i.N), Float.valueOf(i.P), Integer.valueOf(i.Q), Float.valueOf(i.R), Float.valueOf(i.S), Float.valueOf(i.T), Integer.valueOf(i.U), Integer.valueOf(i.V), Integer.valueOf(i.aa ? 1 : 0), Integer.valueOf(i.ab ? 1 : 0), Integer.valueOf(i.ac), Integer.valueOf(i.ae), Long.valueOf(i.ak), Integer.valueOf(i.an), Float.valueOf(i.ar), Float.valueOf(i.as), Integer.valueOf(i.at), Integer.valueOf(i.au), Integer.valueOf(i.av), Integer.valueOf(i.ao), Integer.valueOf(i.ap), Float.valueOf(i.aq), Integer.valueOf(i.am)).getBytes();
        try {
            File file = new File(str);
            if (!file.exists()) {
                File file2 = new File(h.f4406a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(0L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(2L);
            randomAccessFile2.writeInt(bytes.length);
            randomAccessFile2.write(bytes);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void g() {
        byte[] bArr;
        try {
            File file = new File(h.f4406a + "/config.dat");
            if (!file.exists()) {
                File file2 = new File(h.f4406a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(1L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(1024L);
            randomAccessFile2.writeDouble(i.s);
            randomAccessFile2.writeDouble(i.t);
            randomAccessFile2.writeBoolean(i.w);
            if (i.w && (bArr = i.v) != null) {
                randomAccessFile2.write(bArr);
            }
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void h() {
        try {
            File file = new File(h.f4406a + "/config.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(2L);
                    int i2 = randomAccessFile.readInt();
                    byte[] bArr = new byte[i2];
                    randomAccessFile.read(bArr, 0, i2);
                    a(new String(bArr));
                }
                randomAccessFile.seek(1L);
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(1024L);
                    i.s = randomAccessFile.readDouble();
                    i.t = randomAccessFile.readDouble();
                    boolean z = randomAccessFile.readBoolean();
                    i.w = z;
                    if (z) {
                        byte[] bArr2 = new byte[MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME];
                        i.v = bArr2;
                        randomAccessFile.read(bArr2, 0, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
        if (i.o) {
            String str = com.baidu.location.f.replaceFileName;
        }
    }

    private void i() {
        try {
            File file = new File(l);
            if (file.exists()) {
                return;
            }
            File file2 = new File(h.f4406a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(128);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private void j() {
        try {
            File file = new File(l);
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                int i2 = randomAccessFile.readInt();
                if (i2 > 3000) {
                    randomAccessFile.close();
                    o = 0;
                    i();
                    return;
                }
                int i3 = randomAccessFile.readInt();
                randomAccessFile.seek(128L);
                byte[] bArr = new byte[i2];
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        break;
                    }
                    randomAccessFile.seek((i2 * i4) + 128);
                    int i5 = randomAccessFile.readInt();
                    if (i5 > 0 && i5 < i2) {
                        randomAccessFile.read(bArr, 0, i5);
                        int i6 = i5 - 1;
                        if (bArr[i6] == 0) {
                            String str = new String(bArr, 0, i6);
                            com.baidu.location.h.b.a();
                            if (str.equals(com.baidu.location.h.b.e)) {
                                m = randomAccessFile.readInt();
                                o = i4;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i4++;
                }
                if (i4 == i3) {
                    o = i3;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
        h();
    }

    public void c() {
    }

    public void d() {
        if (System.currentTimeMillis() - com.baidu.location.h.e.a().c() > this.k * 1000) {
            com.baidu.location.h.e.a().b(System.currentTimeMillis());
            com.baidu.location.g.a.a().postDelayed(new Runnable() { // from class: com.baidu.location.c.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.e();
                }
            }, 1000L);
        }
    }
}
