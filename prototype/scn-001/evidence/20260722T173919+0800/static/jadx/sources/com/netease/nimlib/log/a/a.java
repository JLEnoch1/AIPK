package com.netease.nimlib.log.a;

import android.text.TextUtils;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.agoo.a.a.b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RandomAccessFile f15376c;
    private MappedByteBuffer d;
    private File e;
    private File f;
    private int g;

    public a() {
        this(0, 0);
    }

    private void c() {
        if (!g()) {
            b("SimpleMappedByteBuffer is invalid when do flush");
            return;
        }
        if (this.f == null) {
            b("dest file is null when do flush");
            return;
        }
        try {
            this.d.position(0);
            int iE = this.d.getInt();
            if (iE < 4 || iE >= this.d.limit()) {
                iE = e();
            }
            if (iE <= 4) {
                c("no need to flush, offset=" + iE);
                return;
            }
            byte[] bArr = new byte[iE - 4];
            this.d.position(4);
            this.d.get(bArr);
            com.netease.nimlib.log.c.a.a.a(bArr, this.f.getAbsolutePath());
            this.d.position(0);
            int iE2 = e();
            this.d.force();
            this.d.position(iE2);
            c("flush file success, new offset=" + iE2);
        } catch (Exception e) {
            c("flush file failed, exception = " + e);
        }
    }

    private int d() {
        this.d.position(0);
        int i = this.d.getInt();
        if (i < 4 || i >= this.d.limit()) {
            this.d.position(0);
            return e();
        }
        this.d.position(i);
        return i;
    }

    private int e() {
        int iPosition = this.d.position();
        if (iPosition < 4) {
            iPosition = 4;
        }
        this.d.position(0);
        this.d.putInt(iPosition);
        this.d.position(iPosition);
        return iPosition;
    }

    private void f() {
        int i = this.g + 1;
        this.g = i;
        if (i < 100 || !g()) {
            return;
        }
        this.d.force();
        this.g = 0;
        c("flush to mapped file");
    }

    private boolean g() {
        return (this.f15376c == null || this.d == null) ? false : true;
    }

    public boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (g()) {
            a();
        }
        try {
            File fileA = com.netease.nimlib.log.c.a.a.a(str2);
            this.f = fileA;
            if (fileA == null) {
                b("dest file path invalid, path=" + str2);
                return false;
            }
            File fileA2 = com.netease.nimlib.log.c.a.a.a(str);
            this.e = fileA2;
            if (fileA2 == null) {
                b("mapped file path invalid, path=" + str);
                return false;
            }
            c("try to open mapped file, path=" + this.e.getCanonicalPath());
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.e, "rw");
            this.f15376c = randomAccessFile;
            if (randomAccessFile.length() <= 0) {
                this.f15376c.setLength(this.f15374a);
            }
            this.d = this.f15376c.getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, this.f15374a);
            this.d.position(d());
            c();
            c("open file success, path=" + this.e.getCanonicalPath() + ", offset=" + this.d.position() + ", file length=" + this.e.length());
            return true;
        } catch (IOException e) {
            b("open file error, e=" + e.getMessage());
            return true;
        }
    }

    public void b() {
        if (g()) {
            c("force flush to dest file");
            c();
        }
    }

    public a(int i, int i2) {
        this.g = 0;
        this.f15374a = (i <= 0 || i <= i2) ? 131072 : i;
        this.f15375b = (i2 <= 0 || i2 >= i) ? 65536 : i2;
    }

    private void b(String str) {
        Log.e("SimpleMMapWriter", str);
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!g()) {
            b("SimpleMappedByteBuffer is invalid when do write");
            return;
        }
        if (this.e == null) {
            b("mapped file is null, write failed!");
            return;
        }
        if (this.f == null) {
            b("dest file is null, write failed!");
            return;
        }
        try {
            byte[] bytes = str.getBytes("UTF8");
            for (int i = 0; i < bytes.length; i++) {
                if (bytes[i] == 0) {
                    bytes[i] = 32;
                }
            }
            if (bytes.length >= this.d.remaining()) {
                b("write content is more larger than mapped buffer's remaining size, append to dest file directly, content size=" + bytes.length + ", buffer remaining=" + this.d.remaining() + ", buffer limit=" + this.d.limit() + ", content=" + str);
                a(bytes);
                return;
            }
            int iPosition = this.d.position();
            try {
                this.d.put(bytes);
                e();
                f();
                StringBuilder sb = new StringBuilder();
                sb.append("write position from ");
                sb.append(iPosition);
                sb.append(" to ");
                sb.append(this.d.position() - 1);
                sb.append(HXBridgeUtil.SPLIT_MARK);
                sb.append(this.d.limit());
                sb.append(", add ");
                sb.append(bytes.length);
                c(sb.toString());
                if (this.d.position() >= this.f15375b) {
                    c("mapped buffer should flush to dest file, position=" + this.d.position() + HXBridgeUtil.SPLIT_MARK + this.d.limit());
                    c();
                }
            } catch (Exception e) {
                b("write MappedByteBuffer error, e=" + e.getMessage());
            }
        } catch (UnsupportedEncodingException e2) {
            b("content get bytes error! give up to write, e=" + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void c(String str) {
        Log.i("SimpleMMapWriter", str);
    }

    public void a() {
        if (this.d != null) {
            b();
            this.d.clear();
            this.d = null;
        }
        com.netease.nimlib.log.c.a.a.a(this.f15376c);
        c("file close success");
    }

    private void a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        c();
        File file = this.f;
        if (file == null) {
            b("dest file is null when do directly append");
            return;
        }
        boolean zA = com.netease.nimlib.log.c.a.a.a(bArr, file.getAbsolutePath());
        StringBuilder sb = new StringBuilder();
        sb.append("append to dest file directly ");
        sb.append(zA ? b.JSON_SUCCESS : "failed");
        c(sb.toString());
    }
}
