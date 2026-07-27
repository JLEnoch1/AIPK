package com.netease.share.media;

import android.text.TextUtils;
import com.uc.crashsdk.export.LogType;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002e -> B:40:0x004f). Please report as a decompilation issue!!! */
    public static boolean a(String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            BufferedInputStream bufferedInputStream2 = null;
            try {
                try {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            try {
                byte[] bArr = new byte[2];
                bufferedInputStream.read(bArr, 0, 2);
                if ((bArr[0] & 255) == 255) {
                    if ((bArr[1] & 246) == 240) {
                        z = true;
                    }
                }
                bufferedInputStream.close();
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream2 = bufferedInputStream;
                e.printStackTrace();
                if (bufferedInputStream2 != null) {
                    bufferedInputStream2.close();
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0054 -> B:48:0x0075). Please report as a decompilation issue!!! */
    public static int b(String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        int i = -1;
        if (a(str)) {
            BufferedInputStream bufferedInputStream2 = null;
            try {
                try {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            try {
                byte[] bArr = new byte[3];
                bufferedInputStream.read(bArr, 0, 3);
                switch ((bArr[2] >> 2) & 15) {
                    case 0:
                        i = 96000;
                        break;
                    case 1:
                        i = 88200;
                        break;
                    case 2:
                        i = 64000;
                        break;
                    case 3:
                        i = 48000;
                        break;
                    case 4:
                        i = 44100;
                        break;
                    case 5:
                        i = LogType.UNEXP_KNOWN_REASON;
                        break;
                    case 6:
                        i = 24000;
                        break;
                    case 7:
                        i = 22050;
                        break;
                    case 8:
                        i = 16000;
                        break;
                    case 9:
                        i = 12000;
                        break;
                    case 10:
                        i = 11025;
                        break;
                    case 11:
                        i = 8000;
                        break;
                    case 12:
                        i = 7350;
                        break;
                }
                bufferedInputStream.close();
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream2 = bufferedInputStream;
                e.printStackTrace();
                if (bufferedInputStream2 != null) {
                    bufferedInputStream2.close();
                }
                return i;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
        return i;
    }
}
