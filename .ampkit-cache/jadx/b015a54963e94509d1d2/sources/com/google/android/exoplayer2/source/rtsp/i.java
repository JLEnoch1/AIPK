package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.v;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.p54;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9913c;
    public final String d;

    public i(int i, String str, String str2, String str3) {
        this.f9911a = i;
        this.f9912b = str;
        this.f9913c = str2;
        this.d = str3;
    }

    private String b(v.a aVar) {
        String str = aVar.f9969a;
        String str2 = aVar.f9970b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        return Base64.encodeToString(v.c(sb.toString()), 0);
    }

    private String c(v.a aVar, Uri uri, int i) throws ParserException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            String strS = v.s(i);
            String str = aVar.f9969a;
            String str2 = this.f9912b;
            String str3 = aVar.f9970b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length() + String.valueOf(str3).length());
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str3);
            String strD1 = p54.d1(messageDigest.digest(v.c(sb.toString())));
            String strValueOf = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strS).length() + 1 + strValueOf.length());
            sb2.append(strS);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(strValueOf);
            String strD12 = p54.d1(messageDigest.digest(v.c(sb2.toString())));
            String str4 = this.f9913c;
            StringBuilder sb3 = new StringBuilder(String.valueOf(strD1).length() + 2 + String.valueOf(str4).length() + String.valueOf(strD12).length());
            sb3.append(strD1);
            sb3.append(Constants.COLON_SEPARATOR);
            sb3.append(str4);
            sb3.append(Constants.COLON_SEPARATOR);
            sb3.append(strD12);
            String strD13 = p54.d1(messageDigest.digest(v.c(sb3.toString())));
            return this.d.isEmpty() ? p54.C("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", aVar.f9969a, this.f9912b, this.f9913c, uri, strD13) : p54.C("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", aVar.f9969a, this.f9912b, this.f9913c, uri, strD13, this.d);
        } catch (NoSuchAlgorithmException e) {
            throw ParserException.createForManifestWithUnsupportedFeature(null, e);
        }
    }

    public String a(v.a aVar, Uri uri, int i) throws ParserException {
        int i2 = this.f9911a;
        if (i2 == 1) {
            return b(aVar);
        }
        if (i2 == 2) {
            return c(aVar, uri, i);
        }
        throw ParserException.createForManifestWithUnsupportedFeature(null, new UnsupportedOperationException());
    }
}
