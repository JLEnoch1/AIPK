package ms.bz.bd.c.Pgl;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.plugin.xt;
import com.facebook.stetho.dumpapp.Framer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class pblf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24354a = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "1f8836", new byte[]{46, 101, 5, 79, 22, Framer.STDIN_FRAME_PREFIX});

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066 A[Catch: all -> 0x0095, LOOP:0: B:12:0x005f->B:14:0x0066, LOOP_END, TryCatch #5 {all -> 0x0095, blocks: (B:11:0x005d, B:12:0x005f, B:14:0x0066, B:15:0x006a, B:18:0x0080), top: B:60:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080 A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #5 {all -> 0x0095, blocks: (B:11:0x005d, B:12:0x005f, B:14:0x0066, B:15:0x006a, B:18:0x0080), top: B:60:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006a A[EDGE_INSN: B:72:0x006a->B:15:0x006a BREAK  A[LOOP:0: B:12:0x005f->B:14:0x0066], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context) {
        InputStream inputStreamOpen;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i;
        int i2 = 3;
        int i3 = 255;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(xt.j(context).getAbsolutePath());
            sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "661864", new byte[]{104}));
            String str = f24354a;
            sb.append(str);
            String string = sb.toString();
            File file = new File(string);
            if (!file.exists()) {
                inputStreamOpen = context.getResources().getAssets().open(str);
                byteArrayOutputStream = new ByteArrayOutputStream();
                bArr = new byte[4096];
                while (true) {
                    i = inputStreamOpen.read(bArr, 0, 4096);
                    if (i != -1) {
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                FileOutputStream fileOutputStream = new FileOutputStream(string);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.close();
                if (byteArrayOutputStream.size() <= 0) {
                }
                inputStreamOpen.close();
                byteArrayOutputStream.close();
                return i2;
            }
            try {
                file.delete();
                i3 = 2;
                inputStreamOpen = context.getResources().getAssets().open(str);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bArr = new byte[4096];
                        while (true) {
                            i = inputStreamOpen.read(bArr, 0, 4096);
                            if (i != -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(string);
                        fileOutputStream2.write(byteArrayOutputStream.toByteArray());
                        fileOutputStream2.close();
                        if (byteArrayOutputStream.size() <= 0) {
                            i2 = new File(string).exists() ? 0 : i3;
                        }
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            byteArrayOutputStream.close();
                            return i2;
                        } catch (Throwable unused2) {
                            return i2;
                        }
                    } catch (Throwable unused3) {
                        byteArrayOutputStream2 = byteArrayOutputStream;
                    }
                } catch (Throwable unused4) {
                }
            } catch (Throwable unused5) {
                inputStreamOpen = null;
                i3 = 2;
            }
        } catch (Throwable unused6) {
            inputStreamOpen = null;
        }
        try {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "db1183", new byte[]{116, 99, 125, 66});
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable unused7) {
                }
            }
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (Throwable unused8) {
                }
            }
            return i3;
        } finally {
        }
    }
}
