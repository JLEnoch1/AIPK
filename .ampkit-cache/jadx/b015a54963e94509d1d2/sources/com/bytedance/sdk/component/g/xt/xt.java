package com.bytedance.sdk.component.g.xt;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.m;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends r {
    public File j;
    public File xt;

    public xt(vl vlVar) {
        super(vlVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long ae(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get(Headers.KEY_CONTENT_RANGE);
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean tl(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        try {
            this.j.delete();
        } catch (Throwable unused) {
        }
        try {
            this.xt.delete();
        } catch (Throwable unused2) {
        }
    }

    public void j(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.j = new File(str, str2);
        this.xt = new File(str, str2 + ".temp");
    }

    public void j(final com.bytedance.sdk.component.g.j.j jVar) {
        File file = this.j;
        if (file == null || this.xt == null) {
            if (jVar != null) {
                jVar.j(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.j.length() != 0 && jVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.g.xt xtVar = new com.bytedance.sdk.component.g.xt(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            xtVar.j(this.j);
            jVar.j(this, xtVar);
            return;
        }
        long length = this.xt.length();
        final long j = length >= 0 ? length : 0L;
        ws.j jVar2 = new ws.j();
        jVar2.j((Object) xt());
        xt(Headers.KEY_RANGE, "bytes=" + j + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (TextUtils.isEmpty(this.m)) {
            jVar.j(this, new IOException("Url is Empty"));
            return;
        }
        try {
            jVar2.j(this.m);
            j(jVar2);
            this.cw.j(jVar2.j().xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bytedance.sdk.component.g.xt.xt.1
                @Override // com.bytedance.sdk.component.xt.j.cw
                public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar2, IOException iOException) {
                    com.bytedance.sdk.component.g.j.j jVar3 = jVar;
                    if (jVar3 != null) {
                        jVar3.j(xt.this, iOException);
                    }
                    xt.this.up();
                }

                /* JADX WARN: Removed duplicated region for block: B:125:0x0183 A[EDGE_INSN: B:125:0x0183->B:63:0x0183 BREAK  A[LOOP:1: B:51:0x014e->B:62:0x017f], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:53:0x0158 A[Catch: all -> 0x0204, TryCatch #4 {all -> 0x0204, blocks: (B:45:0x012f, B:47:0x013d, B:49:0x0141, B:50:0x0147, B:51:0x014e, B:53:0x0158, B:55:0x0166, B:60:0x0173, B:65:0x0188, B:68:0x0194, B:70:0x019e, B:72:0x01aa, B:74:0x01b6, B:75:0x01c5, B:76:0x01d4, B:80:0x01f0), top: B:114:0x012f }] */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0188 A[Catch: all -> 0x0204, TryCatch #4 {all -> 0x0204, blocks: (B:45:0x012f, B:47:0x013d, B:49:0x0141, B:50:0x0147, B:51:0x014e, B:53:0x0158, B:55:0x0166, B:60:0x0173, B:65:0x0188, B:68:0x0194, B:70:0x019e, B:72:0x01aa, B:74:0x01b6, B:75:0x01c5, B:76:0x01d4, B:80:0x01f0), top: B:114:0x012f }] */
                /* JADX WARN: Removed duplicated region for block: B:76:0x01d4 A[Catch: all -> 0x0204, TryCatch #4 {all -> 0x0204, blocks: (B:45:0x012f, B:47:0x013d, B:49:0x0141, B:50:0x0147, B:51:0x014e, B:53:0x0158, B:55:0x0166, B:60:0x0173, B:65:0x0188, B:68:0x0194, B:70:0x019e, B:72:0x01aa, B:74:0x01b6, B:75:0x01c5, B:76:0x01d4, B:80:0x01f0), top: B:114:0x012f }] */
                /* JADX WARN: Removed duplicated region for block: B:78:0x01ed  */
                /* JADX WARN: Removed duplicated region for block: B:79:0x01ef  */
                @Override // com.bytedance.sdk.component.xt.j.cw
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(com.bytedance.sdk.component.xt.j.xt xtVar2, av avVar) throws IOException {
                    RandomAccessFile randomAccessFile;
                    long j2;
                    InputStream inputStreamCw;
                    byte[] bArr;
                    int i;
                    int i2;
                    if (jVar == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    if (avVar == null) {
                        return;
                    }
                    m mVarAe = avVar.ae();
                    if (mVarAe != null) {
                        for (int i3 = 0; i3 < mVarAe.j(); i3++) {
                            map.put(mVarAe.j(i3), mVarAe.xt(i3));
                        }
                    }
                    com.bytedance.sdk.component.g.xt xtVar3 = new com.bytedance.sdk.component.g.xt(avVar.r(), avVar.cw(), avVar.up(), map, null, avVar.xt(), avVar.j());
                    if (!avVar.r()) {
                        jVar.j(xt.this, xtVar3);
                        return;
                    }
                    long j3 = avVar.m().j();
                    if (j3 <= 0) {
                        j3 = xt.ae(map);
                    }
                    boolean zM = xt.m(map);
                    int i4 = -1;
                    if (zM) {
                        j3 += j;
                        String str = (String) map.get(Headers.KEY_CONTENT_RANGE);
                        if (!TextUtils.isEmpty(str)) {
                            String str2 = "bytes " + j + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (j3 - 1);
                            if (TextUtils.indexOf(str, str2) == -1) {
                                xt.this.up();
                                jVar.j(xt.this, new IOException("The Content-Range Header is invalid Assume[" + str2 + "] vs Real[" + str + "], please remove the temporary file [" + xt.this.xt + "]."));
                                return;
                            }
                        }
                    }
                    String str3 = "Rename fail";
                    if (j3 > 0 && xt.this.xt.exists() && xt.this.xt.length() == j3) {
                        xt xtVar4 = xt.this;
                        if (!xtVar4.xt.renameTo(xtVar4.j)) {
                            jVar.j(xt.this, new IOException("Rename fail"));
                            return;
                        } else {
                            xtVar3.j(xt.this.j);
                            jVar.j(xt.this, xtVar3);
                            return;
                        }
                    }
                    InputStream inputStream = null;
                    try {
                        randomAccessFile = new RandomAccessFile(xt.this.xt, "rw");
                    } catch (Throwable unused) {
                        randomAccessFile = null;
                    }
                    if (!zM) {
                        randomAccessFile.setLength(0L);
                        j2 = 0;
                        inputStreamCw = avVar.m().cw();
                        if (xt.tl(map)) {
                            inputStreamCw = new GZIPInputStream(inputStreamCw);
                        }
                        bArr = new byte[16384];
                        long j4 = 0;
                        i = 0;
                        while (true) {
                            i2 = inputStreamCw.read(bArr, i, 16384 - i);
                            boolean z = true;
                            if (i2 != i4) {
                            }
                            str3 = str;
                            i4 = -1;
                        }
                        String str4 = str3;
                        if (!zM) {
                        }
                        if (j3 <= 0) {
                            com.bytedance.sdk.component.g.j.j jVar3 = jVar;
                            xt xtVar5 = xt.this;
                            StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                            sb.append(xt.this.xt.length() != j3);
                            jVar3.j(xtVar5, new IOException(sb.toString()));
                        }
                        inputStreamCw.close();
                        randomAccessFile.close();
                    }
                    randomAccessFile.seek(j);
                    j2 = j;
                    try {
                        inputStreamCw = avVar.m().cw();
                        if (xt.tl(map) && !(inputStreamCw instanceof GZIPInputStream)) {
                            inputStreamCw = new GZIPInputStream(inputStreamCw);
                        }
                        bArr = new byte[16384];
                        long j42 = 0;
                        i = 0;
                        while (true) {
                            i2 = inputStreamCw.read(bArr, i, 16384 - i);
                            boolean z2 = true;
                            if (i2 != i4) {
                                break;
                            }
                            i += i2;
                            String str5 = str3;
                            j42 += (long) i2;
                            if (j42 % PlaybackStateCompat.ACTION_PREPARE != 0 && j42 != j3 - j) {
                                z2 = false;
                            }
                            if (z2) {
                                randomAccessFile.seek(j2);
                                randomAccessFile.write(bArr, 0, i);
                                j2 += (long) i;
                                i = 0;
                            }
                            str3 = str5;
                            i4 = -1;
                        }
                        String str42 = str3;
                        if (!zM) {
                            j3 = xt.this.xt.length();
                        }
                        if (j3 <= 0 && xt.this.xt.exists() && xt.this.xt.length() == j3) {
                            xt xtVar6 = xt.this;
                            if (xtVar6.xt.renameTo(xtVar6.j)) {
                                xtVar3.j(xt.this.j);
                                jVar.j(xt.this, xtVar3);
                            } else {
                                jVar.j(xt.this, new IOException(str42));
                            }
                        } else {
                            com.bytedance.sdk.component.g.j.j jVar32 = jVar;
                            xt xtVar52 = xt.this;
                            StringBuilder sb2 = new StringBuilder(" tempFile.length() == fileSize is");
                            sb2.append(xt.this.xt.length() != j3);
                            jVar32.j(xtVar52, new IOException(sb2.toString()));
                        }
                        try {
                            inputStreamCw.close();
                        } catch (Throwable unused2) {
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Throwable unused3) {
                        }
                    } catch (Throwable th) {
                        try {
                            com.bytedance.sdk.component.utils.vl.j(th);
                            jVar.j(xt.this, new IOException(th.getMessage()));
                            if (!zM) {
                                xt.this.up();
                            }
                            if (0 != 0) {
                                try {
                                    inputStream.close();
                                } catch (Throwable unused4) {
                                }
                            }
                            try {
                                randomAccessFile.close();
                            } catch (Throwable unused5) {
                            }
                        } finally {
                        }
                    }
                }
            });
        } catch (IllegalArgumentException unused) {
            jVar.j(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0218 A[EDGE_INSN: B:201:0x0218->B:88:0x0218 BREAK  A[LOOP:1: B:72:0x01d9->B:85:0x020e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021d A[Catch: all -> 0x0215, TryCatch #11 {all -> 0x0215, blocks: (B:76:0x01ef, B:78:0x01f7, B:83:0x0202, B:90:0x021d, B:98:0x0235, B:100:0x023d, B:102:0x0247, B:104:0x0251, B:108:0x025d, B:112:0x0274, B:116:0x0288, B:95:0x022b), top: B:187:0x01ef }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022b A[Catch: all -> 0x0215, TryCatch #11 {all -> 0x0215, blocks: (B:76:0x01ef, B:78:0x01f7, B:83:0x0202, B:90:0x021d, B:98:0x0235, B:100:0x023d, B:102:0x0247, B:104:0x0251, B:108:0x025d, B:112:0x0274, B:116:0x0288, B:95:0x022b), top: B:187:0x01ef }] */
    @Override // com.bytedance.sdk.component.g.xt.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.sdk.component.g.xt j() {
        RandomAccessFile randomAccessFile;
        long j;
        InputStream inputStream;
        InputStream inputStreamCw;
        InputStream inputStream2;
        byte[] bArr;
        int i;
        String str;
        int i2;
        long j2;
        File file = this.j;
        if (file == null || this.xt == null) {
            return null;
        }
        long j3 = 0;
        if (file.exists() && this.j.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.g.xt xtVar = new com.bytedance.sdk.component.g.xt(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            xtVar.j(this.j);
            return xtVar;
        }
        long length = this.xt.length();
        if (length < 0) {
            length = 0;
        }
        ws.j jVar = new ws.j();
        jVar.j((Object) xt());
        xt(Headers.KEY_RANGE, "bytes=" + length + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        String str2 = "DownloadExecutor";
        if (TextUtils.isEmpty(this.m)) {
            com.bytedance.sdk.component.utils.vl.r("DownloadExecutor", "execute: Url is Empty");
            return null;
        }
        try {
            jVar.j(this.m);
            j(jVar);
            try {
                av avVarJ = this.cw.j(jVar.j().xt()).j();
                if (avVarJ != null && avVarJ.r()) {
                    HashMap map = new HashMap();
                    m mVarAe = avVarJ.ae();
                    if (mVarAe != null) {
                        for (int i3 = 0; i3 < mVarAe.j(); i3++) {
                            map.put(mVarAe.j(i3), mVarAe.xt(i3));
                        }
                    }
                    com.bytedance.sdk.component.g.xt xtVar2 = new com.bytedance.sdk.component.g.xt(avVarJ.r(), avVarJ.cw(), avVarJ.up(), map, null, avVarJ.xt(), avVarJ.j());
                    long j4 = avVarJ.m().j();
                    if (j4 <= 0) {
                        j4 = ae(map);
                    }
                    long length2 = this.xt.length();
                    boolean zM = m(map);
                    if (zM) {
                        j4 += length2;
                        String str3 = (String) map.get(Headers.KEY_CONTENT_RANGE);
                        if (!TextUtils.isEmpty(str3)) {
                            String str4 = "bytes " + length2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (j4 - 1);
                            if (TextUtils.indexOf(str3, str4) == -1) {
                                com.bytedance.sdk.component.g.r.up.j("DownloadExecutor", "execute: The Content-Range Header is invalid Assume[" + str4 + "] vs Real[" + str3 + "], please remove the temporary file [" + this.xt + "].");
                                up();
                                return new com.bytedance.sdk.component.g.xt(false, -7, "realRangeValue failed", null, null, 0L, 0L);
                            }
                        }
                        j3 = 0;
                    }
                    if (j4 > j3 && this.xt.exists() && this.xt.length() == j4) {
                        if (this.xt.renameTo(this.j)) {
                            xtVar2.j(this.j);
                            return xtVar2;
                        }
                        com.bytedance.sdk.component.g.r.up.j("DownloadExecutor", "Rename fail");
                        return new com.bytedance.sdk.component.g.xt(false, -6, "rename failed", null, null, 0L, 0L);
                    }
                    try {
                        randomAccessFile = new RandomAccessFile(this.xt, "rw");
                    } catch (Throwable unused) {
                        randomAccessFile = null;
                    }
                    if (zM) {
                        randomAccessFile.seek(length);
                        j = length;
                        try {
                            inputStreamCw = avVarJ.m().cw();
                            try {
                                if (tl(map) && !(inputStreamCw instanceof GZIPInputStream)) {
                                    inputStreamCw = new GZIPInputStream(inputStreamCw);
                                }
                                try {
                                    bArr = new byte[16384];
                                    long j5 = 0;
                                    i = 0;
                                    while (true) {
                                        str = str2;
                                        i2 = inputStreamCw.read(bArr, i, 16384 - i);
                                        boolean z = true;
                                        inputStream2 = inputStreamCw;
                                        if (i2 != -1) {
                                            break;
                                        }
                                        i += i2;
                                        j2 = length;
                                        j5 += (long) i2;
                                        try {
                                            if (j5 % PlaybackStateCompat.ACTION_PREPARE != 0 && j5 != j4 - j2) {
                                                z = false;
                                            }
                                            if (z) {
                                                randomAccessFile.seek(j);
                                                randomAccessFile.write(bArr, 0, i);
                                                j += (long) i;
                                                i = 0;
                                            }
                                            str2 = str;
                                            inputStreamCw = inputStream2;
                                            length = j2;
                                        } catch (Throwable th) {
                                            th = th;
                                            inputStream = inputStream2;
                                            try {
                                                com.bytedance.sdk.component.utils.vl.j(th);
                                                if (!zM) {
                                                    up();
                                                }
                                                com.bytedance.sdk.component.g.xt xtVar3 = new com.bytedance.sdk.component.g.xt(false, -3, "Error occured when FileRequest.parseHttpResponse", null, null, 0L, 0L);
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                try {
                                                    randomAccessFile.close();
                                                } catch (Throwable unused3) {
                                                }
                                                return xtVar3;
                                            } finally {
                                            }
                                        }
                                    }
                                    long j6 = length;
                                    if (i2 != 0) {
                                        randomAccessFile.seek(j);
                                        randomAccessFile.write(bArr, 0, i);
                                    }
                                    if (zM || j6 == 0) {
                                        j4 = this.xt.length();
                                    }
                                    if (j4 <= 0 && this.xt.exists() && this.xt.length() == j4) {
                                        if (this.xt.renameTo(this.j)) {
                                            xtVar2.j(this.j);
                                            try {
                                                inputStream2.close();
                                            } catch (Throwable unused4) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                            } catch (Throwable unused5) {
                                            }
                                            return xtVar2;
                                        }
                                        com.bytedance.sdk.component.g.xt xtVar4 = new com.bytedance.sdk.component.g.xt(false, -5, "rename failed", null, null, 0L, 0L);
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable unused6) {
                                        }
                                        try {
                                            randomAccessFile.close();
                                        } catch (Throwable unused7) {
                                        }
                                        return xtVar4;
                                    }
                                    StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                                    sb.append(this.xt.length() != j4);
                                    String string = sb.toString();
                                    com.bytedance.sdk.component.g.r.up.j(str, string);
                                    com.bytedance.sdk.component.g.xt xtVar5 = new com.bytedance.sdk.component.g.xt(false, -4, string, null, null, 0L, 0L);
                                    try {
                                        inputStream2.close();
                                    } catch (Throwable unused8) {
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused9) {
                                    }
                                    return xtVar5;
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream2 = inputStreamCw;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = inputStreamCw;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                    } else {
                        randomAccessFile.setLength(0L);
                        j = 0;
                        inputStreamCw = avVarJ.m().cw();
                        if (tl(map)) {
                            inputStreamCw = new GZIPInputStream(inputStreamCw);
                        }
                        bArr = new byte[16384];
                        long j52 = 0;
                        i = 0;
                        while (true) {
                            str = str2;
                            i2 = inputStreamCw.read(bArr, i, 16384 - i);
                            boolean z2 = true;
                            inputStream2 = inputStreamCw;
                            if (i2 != -1) {
                            }
                            str2 = str;
                            inputStreamCw = inputStream2;
                            length = j2;
                        }
                        long j62 = length;
                        if (i2 != 0) {
                        }
                        if (zM) {
                            j4 = this.xt.length();
                        }
                        if (j4 <= 0) {
                        }
                        StringBuilder sb2 = new StringBuilder(" tempFile.length() == fileSize is");
                        sb2.append(this.xt.length() != j4);
                        String string2 = sb2.toString();
                        com.bytedance.sdk.component.g.r.up.j(str, string2);
                        com.bytedance.sdk.component.g.xt xtVar52 = new com.bytedance.sdk.component.g.xt(false, -4, string2, null, null, 0L, 0L);
                        inputStream2.close();
                        randomAccessFile.close();
                        return xtVar52;
                    }
                } else {
                    return new com.bytedance.sdk.component.g.xt(false, avVarJ == null ? -2 : avVarJ.cw(), avVarJ == null ? "ok response is null" : avVarJ.up(), null, null, 0L, 0L);
                }
            } catch (IOException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                up();
                return new com.bytedance.sdk.component.g.xt(false, -1, e.getMessage(), null, null, 0L, 0L);
            }
        } catch (IllegalArgumentException unused10) {
            com.bytedance.sdk.component.utils.vl.r("DownloadExecutor", "Url is not a valid HTTP or HTTPS URL");
            return new com.bytedance.sdk.component.g.xt(false, -8, "Url is not a valid HTTP or HTTPS URL", null, null, 0L, 0L);
        }
    }
}
