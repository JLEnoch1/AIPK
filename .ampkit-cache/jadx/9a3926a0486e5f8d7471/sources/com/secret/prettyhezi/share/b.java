package com.secret.prettyhezi.share;

import android.graphics.Bitmap;
import com.secret.prettyhezi.Yclh4J3zF;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static String a(Bitmap bitmap) throws Throwable {
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        File file = new File(g4.h.j().getFilesDir() + File.separator + "tmpUploadFile" + System.currentTimeMillis() + ".jpg");
        String strT = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream)) {
                fileOutputStream.flush();
                fileOutputStream.close();
                strT = g4.h.t(file);
            }
        } catch (Exception e6) {
            yclh4J3zFJ.q("未知错误: " + e6.getMessage());
        }
        file.delete();
        return strT;
    }
}
