package com.baidu.mapauto.auth.net;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.baidu.mapauto.auth.net.base.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5195b = "a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ boolean f5196c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f5197a;

    public a() {
    }

    public a(c cVar) {
        this.f5197a = cVar;
    }

    public static String a(InputStream inputStream) {
        BufferedReader bufferedReader;
        StringWriter stringWriter;
        char[] cArr;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                stringWriter = new StringWriter();
                cArr = new char[8192];
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
        while (true) {
            int i = bufferedReader.read(cArr);
            if (i < 0) {
                String string = stringWriter.toString();
                bufferedReader.close();
                return string;
            }
            stringWriter.write(cArr, 0, i);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.baidu.mapauto.auth.net.b a(java.lang.String r12, java.util.HashMap r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.net.a.a(java.lang.String, java.util.HashMap):com.baidu.mapauto.auth.net.b");
    }
}
