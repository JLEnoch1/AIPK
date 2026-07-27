package ms.bz.bd.c.Pgl;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.plugin.xt;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public final class pblm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24362a;

    static {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c20335", new byte[]{73, 108, 2, 25, Framer.STDOUT_FRAME_PREFIX});
        f24362a = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fdcd86", new byte[]{99, 114, 47, 30, 3});
    }

    public static synchronized String a(Context context) {
        String strC;
        String str;
        String string;
        String strC2;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(xt.j(context).getAbsolutePath());
            sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a92395", new byte[]{63}));
            str = f24362a;
            sb.append(str);
            string = sb.toString();
        } catch (Throwable unused) {
            strC = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f7511c", new byte[]{39, ei.l, 26, 4, 80, 73, 64, 46, 71, 68, 71, 1, 111, 106, 32, 79, 57, 87, 58, 92});
        }
        if (new File(string).exists() && (strC2 = c(string)) != null && strC2.length() > 0) {
            return strC2;
        }
        InputStream inputStreamOpen = context.getResources().getAssets().open(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStreamOpen.read(bArr, 0, 4096);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(string);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.close();
        c(((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "11bcdb", new byte[]{35, 59, 28, 24, Framer.STDIN_REQUEST_FRAME_PREFIX, 53, 101, 71, 100, 115})) + string);
        strC = c(string);
        if (strC != null && strC.length() != 0) {
            if (strC != null) {
            }
            strC = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "64e5b8", new byte[]{119, ei.k, 74, 0, 3, 18, 16, 39, 6, 74, 21, ei.k, 74, 0, 3, 18});
            return strC;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(string, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "929bda", new byte[]{58, 39}));
        randomAccessFile.seek(16L);
        randomAccessFile.write(new byte[]{2});
        randomAccessFile.close();
        strC = c(string);
        if (strC != null || strC.length() == 0) {
            strC = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "64e5b8", new byte[]{119, ei.k, 74, 0, 3, 18, 16, 39, 6, 74, 21, ei.k, 74, 0, 3, 18});
        }
        return strC;
    }

    private static String b(BufferedInputStream bufferedInputStream) {
        int i;
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception unused) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "89a04e", new byte[]{44, Framer.STDERR_FRAME_PREFIX, 17});
            }
        } while (i >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String c(String str) throws Throwable {
        Process processExec;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream2 = null;
        str = null;
        String str2 = null;
        try {
            processExec = Runtime.getRuntime().exec((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "131454", new byte[]{51, 57}));
            try {
                bufferedOutputStream = new BufferedOutputStream(processExec.getOutputStream());
                try {
                    bufferedInputStream = new BufferedInputStream(processExec.getInputStream());
                } catch (Exception unused) {
                    bufferedInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    if (bufferedOutputStream != null) {
                    }
                    if (bufferedInputStream2 != null) {
                    }
                    if (processExec != null) {
                    }
                }
                try {
                    bufferedOutputStream.write(str.getBytes());
                    bufferedOutputStream.write(10);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    processExec.waitFor();
                    String strB = b(bufferedInputStream);
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused2) {
                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e14ed4", new byte[]{113, 58, 68, 46, 94});
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused3) {
                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0de9c8", new byte[]{36, 111, 21, 114, 89});
                    }
                    str2 = strB;
                } catch (Exception unused4) {
                    try {
                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e4c833", new byte[]{113, 63, 19, 115, 9});
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused5) {
                                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9365a9", new byte[]{Framer.STDIN_FRAME_PREFIX, 56, 70, 126, 91});
                            }
                        }
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused6) {
                                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "87fad2", new byte[]{44, 60, 22, 42, 94});
                            }
                        }
                        if (processExec != null) {
                        }
                        return str2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        bufferedOutputStream = bufferedOutputStream2;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused7) {
                                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ec068a", new byte[]{113, 104, 64, 125, 2});
                            }
                        }
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException unused8) {
                                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d97117", new byte[]{112, Framer.STDERR_FRAME_PREFIX, 71, 122, 11});
                            }
                        }
                        if (processExec != null) {
                            throw th;
                        }
                        processExec.destroy();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream2 = bufferedInputStream;
                    if (bufferedOutputStream != null) {
                    }
                    if (bufferedInputStream2 != null) {
                    }
                    if (processExec != null) {
                    }
                }
            } catch (Exception unused9) {
                bufferedOutputStream = null;
                bufferedInputStream = null;
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e4c833", new byte[]{113, 63, 19, 115, 9});
                if (bufferedOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (processExec != null) {
                    processExec.destroy();
                }
                return str2;
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
                bufferedOutputStream = bufferedOutputStream2;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedOutputStream != null) {
                }
                if (bufferedInputStream2 != null) {
                }
                if (processExec != null) {
                }
            }
        } catch (Exception unused10) {
            processExec = null;
        } catch (Throwable th5) {
            th = th5;
            processExec = null;
            bufferedInputStream = null;
        }
        processExec.destroy();
        return str2;
    }
}
