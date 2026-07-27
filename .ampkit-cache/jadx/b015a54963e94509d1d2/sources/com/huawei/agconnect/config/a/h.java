package com.huawei.agconnect.config.a;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes4.dex */
class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11990b;

    h(Context context, String str) {
        this.f11989a = context;
        this.f11990b = str;
    }

    private static String a(String str) {
        try {
            return "agc_" + e.a(a(str.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    private static byte[] a(byte[] bArr) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }

    @Override // com.huawei.agconnect.config.a.d
    public String a(String str, String str2) {
        int identifier;
        String strA = a(str);
        if (TextUtils.isEmpty(strA) || (identifier = this.f11989a.getResources().getIdentifier(strA, ResIdentify.RES_TYPE_STRING, this.f11990b)) == 0) {
            return str2;
        }
        try {
            return this.f11989a.getResources().getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return str2;
        }
    }
}
