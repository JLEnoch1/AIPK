package com.baidu.location.c;

import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.h.i;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.File;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.lang.Thread;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class e implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f4197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4198b = 0;

    private e() {
    }

    public static e a() {
        if (f4197a == null) {
            f4197a = new e();
        }
        return f4197a;
    }

    private String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.close();
        return stringWriter.toString();
    }

    private void a(File file, String str, String str2) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(280L);
            randomAccessFile.writeInt(12346);
            randomAccessFile.seek(300L);
            randomAccessFile.writeLong(System.currentTimeMillis());
            byte[] bytes = str.getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.seek(600L);
            byte[] bytes2 = str2.getBytes();
            randomAccessFile.writeInt(bytes2.length);
            randomAccessFile.write(bytes2, 0, bytes2.length);
            if (!a(str, str2)) {
                randomAccessFile.seek(280L);
                randomAccessFile.writeInt(1326);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private boolean a(String str, String str2) {
        HttpsURLConnection httpsURLConnection;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !com.baidu.location.f.f.a().m()) {
            return false;
        }
        try {
            URL url = new URL(com.baidu.location.h.d.f4371a);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("e0");
            stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
            stringBuffer.append(str);
            stringBuffer.append("&");
            stringBuffer.append("e1");
            stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
            stringBuffer.append(str2);
            stringBuffer.append("&");
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            httpsURLConnection = (HttpsURLConnection) url.openConnection();
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setConnectTimeout(com.baidu.location.h.a.f4344a);
            httpsURLConnection.setReadTimeout(com.baidu.location.h.a.f4344a);
            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
            httpsURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(stringBuffer.toString().getBytes());
            outputStream.flush();
            outputStream.close();
        } catch (Exception unused) {
        }
        return httpsURLConnection.getResponseCode() == 200;
    }

    public void b() {
        String str;
        try {
            File file = new File((Environment.getExternalStorageDirectory().getPath() + "/traces") + "/error_fs2.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(280L);
                if (1326 == randomAccessFile.readInt()) {
                    randomAccessFile.seek(308L);
                    int i = randomAccessFile.readInt();
                    String str2 = null;
                    if (i <= 0 || i >= 2048) {
                        str = null;
                    } else {
                        byte[] bArr = new byte[i];
                        randomAccessFile.read(bArr, 0, i);
                        str = new String(bArr, 0, i);
                    }
                    randomAccessFile.seek(600L);
                    int i2 = randomAccessFile.readInt();
                    if (i2 > 0 && i2 < 2048) {
                        byte[] bArr2 = new byte[i2];
                        randomAccessFile.read(bArr2, 0, i2);
                        str2 = new String(bArr2, 0, i2);
                    }
                    if (a(str, str2)) {
                        randomAccessFile.seek(280L);
                        randomAccessFile.writeInt(12346);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void uncaughtException(Thread thread, Throwable th) {
        String strA;
        String str;
        String strEncode;
        boolean z = true;
        int i = this.f4198b + 1;
        this.f4198b = i;
        if (i <= 2) {
            if (System.currentTimeMillis() - com.baidu.location.g.a.b() < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT && 9.521f > com.baidu.location.f.getFrameVersion()) {
                if (System.currentTimeMillis() - com.baidu.location.h.e.a().b() < 40000) {
                    File file = new File(i.g() + File.separator + com.baidu.location.f.getJarFileName());
                    if (file.exists()) {
                        file.delete();
                    }
                } else {
                    com.baidu.location.h.e.a().a(System.currentTimeMillis());
                }
            }
            boolean z2 = false;
            File file2 = null;
            try {
                strA = a(th);
            } catch (Exception unused) {
                strA = null;
            }
            if (strA != null) {
                try {
                    if (!strA.contains("com.baidu.location")) {
                        z = false;
                    }
                    String str2 = com.baidu.location.h.b.a().a(false) + com.baidu.location.b.b.a().d();
                    strEncode = str2 != null ? Jni.encode(str2) : null;
                    z2 = z;
                    str = strA;
                } catch (Exception unused2) {
                    str = strA;
                    strEncode = null;
                }
                if (z2) {
                    try {
                        String str3 = Environment.getExternalStorageDirectory().getPath() + "/traces";
                        File file3 = new File(str3 + "/error_fs2.dat");
                        if (file3.exists()) {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
                            randomAccessFile.seek(300L);
                            if (System.currentTimeMillis() - randomAccessFile.readLong() > 86400000) {
                                a(file3, strEncode, str);
                            }
                            randomAccessFile.close();
                        } else {
                            File file4 = new File(str3);
                            if (!file4.exists()) {
                                file4.mkdirs();
                            }
                            if (file3.createNewFile()) {
                                file2 = file3;
                            }
                            a(file2, strEncode, str);
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        }
        Process.killProcess(Process.myPid());
    }
}
