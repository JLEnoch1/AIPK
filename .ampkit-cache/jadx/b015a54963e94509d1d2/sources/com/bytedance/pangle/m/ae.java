package com.bytedance.pangle.m;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class ae {

    private static class j extends File {
        public j(File file, String str) {
            super(file, str);
        }
    }

    public static void j(File file, String str, int i) throws Throwable {
        String str2 = ".dex";
        String str3 = "classes";
        if (!file.exists() || str == null) {
            throw new IOException("Could not check apk info " + file.getAbsolutePath());
        }
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ArrayList arrayList = new ArrayList();
                File file2 = new File(com.bytedance.pangle.up.cw.g(str, i));
                j(file2);
                int i2 = 1;
                int i3 = 1;
                while (true) {
                    StringBuilder sb = new StringBuilder(str3);
                    Object objValueOf = "";
                    sb.append(i3 == i2 ? "" : Integer.valueOf(i3));
                    sb.append(str2);
                    ZipEntry entry = zipFile2.getEntry(sb.toString());
                    if (entry == null) {
                        j(str, i, file.getName(), arrayList);
                        com.bytedance.pangle.util.ae.j(zipFile2);
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str3);
                    if (i3 != i2) {
                        objValueOf = Integer.valueOf(i3);
                    }
                    sb2.append(objValueOf);
                    sb2.append(str2);
                    j jVar = new j(file2, sb2.toString());
                    int i4 = 0;
                    boolean z = false;
                    while (i4 < 3 && !z) {
                        try {
                            j(zipFile2, entry, jVar, str3);
                            z = true;
                        } catch (IOException e) {
                            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to extract entry from " + jVar.getAbsolutePath(), e);
                        }
                        i4++;
                        StringBuilder sb3 = new StringBuilder("Plugin-MultiDex Extraction ");
                        sb3.append(z ? "succeeded" : "failed");
                        sb3.append(" '");
                        sb3.append(jVar.getAbsolutePath());
                        sb3.append("': length ");
                        String str4 = str2;
                        String str5 = str3;
                        sb3.append(jVar.length());
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, sb3.toString());
                        if (!z) {
                            jVar.delete();
                            if (jVar.exists()) {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to delete corrupted secondary dex '" + jVar.getPath() + "'");
                            }
                        }
                        str2 = str4;
                        str3 = str5;
                    }
                    String str6 = str2;
                    String str7 = str3;
                    if (!z) {
                        throw new IOException("Could not create zip file " + jVar.getAbsolutePath() + " for secondary dex (" + i3 + ")");
                    }
                    arrayList.add(jVar);
                    i3++;
                    str2 = str6;
                    str3 = str7;
                    i2 = 1;
                }
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                com.bytedance.pangle.util.ae.j(zipFile);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static int xt(String str, int i) {
        return j((str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i) + ".dex.number");
    }

    public static String j(String str, int i) {
        int iXt = xt(str, i);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 1; i2 <= iXt; i2++) {
            sb.append(new j(new File(com.bytedance.pangle.up.cw.g(str, i)), i2 == 1 ? "classes.dex" : "classes" + i2 + ".dex").getAbsolutePath());
            sb.append(Constants.COLON_SEPARATOR);
        }
        if (sb.length() != 0) {
            sb.delete(sb.length() - 1, sb.length());
        }
        return sb.toString();
    }

    private static void j(ZipFile zipFile, ZipEntry zipEntry, j jVar, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-".concat(String.valueOf(str)), ".dex", jVar.getParentFile());
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile));
            try {
                byte[] bArr = new byte[1048576];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (fileCreateTempFile.setReadOnly()) {
                    if (fileCreateTempFile.renameTo(jVar)) {
                        return;
                    }
                    throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + jVar.getAbsolutePath() + "\"");
                }
                throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + jVar.getAbsolutePath() + "\")");
            } catch (Throwable th) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                throw th;
            }
        } finally {
            j(inputStream);
            fileCreateTempFile.delete();
        }
    }

    private static void j(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to close resource", e);
        }
    }

    private static void j(File file) {
        File[] fileArrListFiles;
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Trying to delete old file " + file2.getPath() + " of size " + file2.length());
            if (!file2.delete()) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to delete old file " + file2.getPath());
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private static void j(String str, int i, String str2, List<j> list) {
        String str3 = str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i;
        SharedPreferences.Editor editorEdit = j().edit();
        editorEdit.putInt(str3 + ".dex.number", list.size());
        editorEdit.commit();
    }

    private static SharedPreferences j() {
        return Zeus.getAppApplication().getSharedPreferences("plugin-multidex.version", 0);
    }

    private static int j(String str) {
        return j().getInt(str, 0);
    }
}
