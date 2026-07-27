package com.netease.mobsec.grow;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
public class t implements v {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ZipFile f14154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ZipEntry f14155b;

        public a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f14154a = zipFile;
            this.f14155b = zipEntry;
        }
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 188) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 68) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public final a a(Context context, String[] strArr, String str, y yVar) {
        String[] strArrA = a(context);
        int length = strArrA.length;
        char c2 = 0;
        int i = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i >= length) {
                return null;
            }
            String str2 = strArrA[i];
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i2 = i3;
                }
            }
            if (zipFile != null) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i4 < 5) {
                        int length2 = strArr.length;
                        int i6 = 0;
                        while (i6 < length2) {
                            String str3 = a(new char[]{11, 220, 194}, "˧͓̫ʰ˭̔") + File.separatorChar + strArr[i6] + File.separatorChar + str;
                            String strA = a(new char[]{'O', 24, 207, 234, 239, 'y', 'X', 254, 148, 'S', 'v', 175, 16, 'h', 'U', 138, 30, 207, 'e', 180, 'R', 189, '}', 153, 's', '@', 'g'}, "ˡͫʞʁɚ˱");
                            Object[] objArr = new Object[2];
                            objArr[c2] = str3;
                            objArr[1] = str2;
                            yVar.getClass();
                            String.format(Locale.US, strA, objArr);
                            ZipEntry entry = zipFile.getEntry(str3);
                            if (entry != null) {
                                return new a(zipFile, entry);
                            }
                            i6++;
                            c2 = 0;
                        }
                        i4 = i5;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i++;
            c2 = 0;
        }
    }

    public final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public final String[] a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public final String[] a(Context context, String str) {
        Pattern patternCompile = Pattern.compile(a(new char[]{'|', 'g', 133}, "͋˧˝͵ɩʬ") + File.separatorChar + a(new char[]{14, ',', '-', ')'}, "ʛ˿ʢˀɸʇ") + File.separatorChar + a(new char[]{154, 21, 249}, "͕ˑ̪̓ʇ́") + File.separatorChar + str);
        HashSet hashSet = new HashSet();
        for (String str2 : a(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public void a(Context context, String[] strArr, String str, File file, y yVar) throws Throwable {
        a aVar;
        String[] strArrA;
        InputStream inputStream;
        Closeable closeable;
        Closeable closeable2;
        FileOutputStream fileOutputStream;
        try {
            a aVarA = a(context, strArr, str, yVar);
            try {
                if (aVarA == null) {
                    try {
                        strArrA = a(context, str);
                    } catch (Exception e) {
                        strArrA = new String[]{e.toString()};
                    }
                    throw new u(str, strArr, strArrA);
                }
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (i >= 5) {
                        a(new char[]{24, 140, 218, 228, 170, 187, 221, '2', 159, 'g', 150, '\n', 238, 175, 166, 240, 157, 'r', 'V', 233, '-', 'X', 'g', 'S', '>', ')', 148, 240, 'N', 180, 'e', 217, 252, 'F', 21, 163, '\f', 24, 167, 215, 197, 20, '6', 6, 228, '\\', '\n', 240, 4}, "͂˶͞˻ͅʐ");
                        try {
                            ZipFile zipFile = aVarA.f14154a;
                            if (zipFile != null) {
                                zipFile.close();
                                return;
                            }
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    String.format(Locale.US, a(new char[]{200, 183, 195, 159, 200, 7, 236, '\'', 24, '9', 212, 30, 254, 230, '@', 'A', 218, '@', 199, 'x', 202, 135, 'c'}, "˟;̤̾;̬"), str);
                    try {
                        if (file.exists() || file.createNewFile()) {
                            try {
                                inputStream = aVarA.f14154a.getInputStream(aVarA.f14155b);
                                try {
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        try {
                                            byte[] bArr = new byte[4096];
                                            long j = 0;
                                            while (true) {
                                                int i3 = inputStream.read(bArr);
                                                if (i3 == -1) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i3);
                                                j += (long) i3;
                                            }
                                            fileOutputStream.flush();
                                            fileOutputStream.getFD().sync();
                                            if (j == file.length()) {
                                                a(inputStream);
                                                a(fileOutputStream);
                                                file.setReadable(true, false);
                                                file.setExecutable(true, false);
                                                file.setWritable(true);
                                                try {
                                                    ZipFile zipFile2 = aVarA.f14154a;
                                                    if (zipFile2 != null) {
                                                        zipFile2.close();
                                                        return;
                                                    }
                                                    return;
                                                } catch (IOException unused2) {
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            closeable = inputStream;
                                            closeable2 = fileOutputStream;
                                            a(closeable);
                                            a(closeable2);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException | IOException unused3) {
                                    }
                                } catch (FileNotFoundException | IOException unused4) {
                                    fileOutputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    closeable = inputStream;
                                    closeable2 = null;
                                    a(closeable);
                                    a(closeable2);
                                    throw th;
                                }
                            } catch (FileNotFoundException | IOException unused5) {
                                inputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                            a(inputStream);
                            a(fileOutputStream);
                        }
                    } catch (IOException unused6) {
                    }
                    i = i2;
                }
            } catch (Throwable th4) {
                th = th4;
                aVar = aVarA;
                if (aVar != null) {
                    try {
                        ZipFile zipFile3 = aVar.f14154a;
                        if (zipFile3 != null) {
                            zipFile3.close();
                        }
                    } catch (IOException unused7) {
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            aVar = null;
        }
    }
}
