package com.luck.picture.lib.widget.longimage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import anet.channel.util.HttpConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f13179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap f13180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f13181c;
    private boolean d;
    private int e;
    private int f;
    private Rect g;
    private boolean h;

    private a(Bitmap bitmap, boolean z) {
        this.f13180b = bitmap;
        this.f13179a = null;
        this.f13181c = null;
        this.d = false;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.h = z;
    }

    public static a a(String str) {
        if (str == null) {
            throw new NullPointerException("Asset name must not be null");
        }
        return o("file:///android_asset/" + str);
    }

    public static a b(Bitmap bitmap) {
        if (bitmap != null) {
            return new a(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    public static a k(int i) {
        return new a(i);
    }

    public static a n(Uri uri) {
        if (uri != null) {
            return new a(uri);
        }
        throw new NullPointerException("Uri must not be null");
    }

    public static a o(String str) {
        if (str == null) {
            throw new NullPointerException("Uri must not be null");
        }
        if (!str.contains(HttpConstant.SCHEME_SPLIT)) {
            if (str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                str = str.substring(1);
            }
            str = "file:///" + str;
        }
        return new a(Uri.parse(str));
    }

    protected final Bitmap c() {
        return this.f13180b;
    }

    protected final Integer d() {
        return this.f13181c;
    }

    protected final int e() {
        return this.f;
    }

    protected final Rect f() {
        return this.g;
    }

    protected final int g() {
        return this.e;
    }

    protected final boolean h() {
        return this.d;
    }

    protected final Uri i() {
        return this.f13179a;
    }

    protected final boolean j() {
        return this.h;
    }

    public a l(boolean z) {
        this.d = z;
        return this;
    }

    public a m() {
        return l(true);
    }

    private a(Uri uri) {
        String string = uri.toString();
        if (string.startsWith("file:///") && !new File(string.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(string, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f13180b = null;
        this.f13179a = uri;
        this.f13181c = null;
        this.d = true;
    }

    private a(int i) {
        this.f13180b = null;
        this.f13179a = null;
        this.f13181c = Integer.valueOf(i);
        this.d = true;
    }
}
