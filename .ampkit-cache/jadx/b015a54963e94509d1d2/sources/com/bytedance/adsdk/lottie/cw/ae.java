package com.bytedance.adsdk.lottie.cw;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ae {
    private final up j;

    public ae(up upVar) {
        this.j = upVar;
    }

    private File xt(String str) throws FileNotFoundException {
        File file = new File(j(), j(str, cw.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(j(), j(str, cw.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    @WorkerThread
    Pair<cw, InputStream> j(String str) {
        try {
            File fileXt = xt(str);
            if (fileXt == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileXt);
            cw cwVar = fileXt.getAbsolutePath().endsWith(".zip") ? cw.ZIP : cw.JSON;
            com.bytedance.adsdk.lottie.up.up.j("Cache hit for " + str + " at " + fileXt.getAbsolutePath());
            return new Pair<>(cwVar, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    File j(String str, InputStream inputStream, cw cwVar) throws IOException {
        File file = new File(j(), j(str, cwVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        return file;
                    }
                }
            } finally {
                fileOutputStream.close();
            }
        } finally {
            inputStream.close();
        }
    }

    void j(String str, cw cwVar) {
        File file = new File(j(), j(str, cwVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        com.bytedance.adsdk.lottie.up.up.j("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        com.bytedance.adsdk.lottie.up.up.xt("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    private File j() {
        File fileJ = this.j.j();
        if (fileJ.isFile()) {
            fileJ.delete();
        }
        if (!fileJ.exists()) {
            fileJ.mkdirs();
        }
        return fileJ;
    }

    private static String j(String str, cw cwVar, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? cwVar.j() : cwVar.cw);
        return sb.toString();
    }
}
