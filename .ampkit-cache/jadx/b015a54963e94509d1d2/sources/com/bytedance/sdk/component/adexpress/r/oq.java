package com.bytedance.sdk.component.adexpress.r;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class oq {

    public enum j {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");

        private String up;

        j(String str) {
            this.up = str;
        }

        public String getType() {
            return this.up;
        }
    }

    public static j j(String str) {
        j jVar = j.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        jVar = j.CSS;
                    } else if (path.endsWith(".js")) {
                        jVar = j.JS;
                    } else if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        jVar = j.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return jVar;
    }

    public static boolean xt(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }
}
