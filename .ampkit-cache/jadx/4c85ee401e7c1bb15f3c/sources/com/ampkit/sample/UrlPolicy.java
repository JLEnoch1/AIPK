package com.ampkit.sample;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class UrlPolicy {
    private static final String ALLOWED_HOST = "trusted.example";
    private static final String ALLOWED_SCHEME = "https";

    private UrlPolicy() {
    }

    public static boolean isAllowed(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        if (ALLOWED_SCHEME.equalsIgnoreCase(scheme) && ALLOWED_HOST.equalsIgnoreCase(host)) {
            return (port == -1 || port == 443) && uri.getUserInfo() == null;
        }
        return false;
    }
}
