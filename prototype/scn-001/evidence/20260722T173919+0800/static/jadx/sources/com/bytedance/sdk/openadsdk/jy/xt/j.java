package com.bytedance.sdk.openadsdk.jy.xt;

import com.bytedance.sdk.component.utils.vl;
import com.umeng.analytics.pro.ei;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    private static final byte[] j = {71, 73, 70, 56, 55, 97};
    private static final byte[] xt = {71, 73, 70, 56, 57, 97};
    private static final byte[] cw = {-1, -40, -1};
    private static final byte[] r = {-119, 80, 78, 71, ei.k, 10, 26, 10};

    public static byte[] j(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            return j(new FileInputStream(file));
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static void xt(String str) throws Exception {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    xt(fileArrListFiles[i].getAbsolutePath());
                } else {
                    fileArrListFiles[i].delete();
                }
            }
            file.delete();
        }
    }

    public static boolean j(InputStream inputStream, String str, String str2, long j2) throws Throwable {
        File file;
        File file2;
        if (inputStream == null) {
            return false;
        }
        long j3 = j2 != -2147483648L ? j2 * 1048576 : 1099511627776L;
        FileOutputStream fileOutputStream = null;
        long j4 = 0;
        try {
            File file3 = new File(str);
            if (!file3.exists() && !file3.mkdirs()) {
                try {
                    inputStream.close();
                } catch (Exception e) {
                    vl.j(e);
                }
                return false;
            }
            file2 = new File(file3, str2);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                        j4 += (long) i;
                    }
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    inputStream.close();
                    try {
                        inputStream.close();
                        if (j2 == -2147483648L || j4 <= j3) {
                            return true;
                        }
                        file2.delete();
                        return false;
                    } catch (Exception e2) {
                        vl.j(e2);
                        return true;
                    }
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th) {
                    file = file2;
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            vl.j(e3);
                        }
                    }
                    try {
                        inputStream.close();
                        if (j2 != -2147483648L && j4 > j3 && file != null) {
                            file.delete();
                            return false;
                        }
                        throw th;
                    } catch (Exception e4) {
                        vl.j(e4);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                file = file2;
                th = th2;
            }
        } catch (Exception unused3) {
            file2 = null;
        } catch (Throwable th3) {
            th = th3;
            file = null;
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception e5) {
                vl.j(e5);
            }
        }
        try {
            inputStream.close();
            if (j2 != -2147483648L && j4 > j3 && file2 != null) {
                file2.delete();
                return false;
            }
        } catch (Exception e6) {
            vl.j(e6);
        }
        return false;
    }

    public static byte[] j(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                j(bufferedInputStream, byteArrayOutputStream, 2048);
                return byteArrayOutputStream.toByteArray();
            } finally {
                try {
                    bufferedInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (IOException e) {
            vl.j(e);
            try {
                bufferedInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused2) {
            }
            return new byte[0];
        }
    }

    private static long j(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j2 = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j2 += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j2;
    }
}
