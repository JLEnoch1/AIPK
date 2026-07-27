package com.netease.nimlib.o;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.litepal_n.crud.LitePalSupport;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static String a(String str) {
        if (str == null || str.trim().length() < 1) {
            return null;
        }
        try {
            return a(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static String b(String str) {
        BufferedInputStream bufferedInputStream;
        MessageDigest messageDigest;
        byte[] bArr = new byte[4096];
        String strA = null;
        try {
            try {
                messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
                bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            th = th;
            bufferedInputStream = null;
        }
        while (true) {
            try {
                int i = bufferedInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.netease.nimlib.n.e.a(com.netease.nimlib.n.b.i.kRead, str, "MD5#getStreamMD5 failed,exception = " + th);
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    return strA;
                } catch (Throwable th3) {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
            return strA;
        }
        bufferedInputStream.close();
        strA = k.a(messageDigest.digest());
        bufferedInputStream.close();
        return strA;
    }

    public static String a(byte[] bArr) {
        try {
            return k.a(MessageDigest.getInstance(LitePalSupport.MD5).digest(bArr));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static String a(Context context, Uri uri) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        byte[] bArr = new byte[4096];
        String strA = null;
        try {
            try {
                messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
                parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            } catch (Throwable th) {
                th = th;
                parcelFileDescriptorOpenFileDescriptor = null;
                fileInputStream = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return "";
        }
        try {
            fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            } catch (Throwable th3) {
                th = th3;
                try {
                    com.netease.nimlib.log.c.b.a.d(LitePalSupport.MD5, "getUriMD5 is error", th);
                    com.netease.nimlib.n.e.a(com.netease.nimlib.n.b.i.kRead, uri != null ? uri.toString() : "uri is null", "MD5#getUriMD5 failed,exception = " + th);
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                } catch (Throwable th4) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            throw th4;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    throw th4;
                }
            }
            return strA;
        }
        fileInputStream.close();
        strA = k.a(messageDigest.digest());
        fileInputStream.close();
        parcelFileDescriptorOpenFileDescriptor.close();
        return strA;
    }
}
