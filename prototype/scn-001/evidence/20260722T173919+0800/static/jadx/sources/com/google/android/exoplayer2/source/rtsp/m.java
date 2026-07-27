package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import anet.channel.util.HttpConstant;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import defpackage.lf;
import defpackage.p54;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes3.dex */
final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f9930b = new b().e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableListMultimap<String, String> f9931a;

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str) {
        return lf.a(str, "Accept") ? "Accept" : lf.a(str, "Allow") ? "Allow" : lf.a(str, HttpConstant.AUTHORIZATION) ? HttpConstant.AUTHORIZATION : lf.a(str, "Bandwidth") ? "Bandwidth" : lf.a(str, "Blocksize") ? "Blocksize" : lf.a(str, "Cache-Control") ? "Cache-Control" : lf.a(str, "Connection") ? "Connection" : lf.a(str, "Content-Base") ? "Content-Base" : lf.a(str, "Content-Encoding") ? "Content-Encoding" : lf.a(str, "Content-Language") ? "Content-Language" : lf.a(str, "Content-Length") ? "Content-Length" : lf.a(str, "Content-Location") ? "Content-Location" : lf.a(str, "Content-Type") ? "Content-Type" : lf.a(str, "CSeq") ? "CSeq" : lf.a(str, Headers.KEY_DATE) ? Headers.KEY_DATE : lf.a(str, Headers.KEY_EXPIRES) ? Headers.KEY_EXPIRES : lf.a(str, "Location") ? "Location" : lf.a(str, "Proxy-Authenticate") ? "Proxy-Authenticate" : lf.a(str, "Proxy-Require") ? "Proxy-Require" : lf.a(str, "Public") ? "Public" : lf.a(str, Headers.KEY_RANGE) ? Headers.KEY_RANGE : lf.a(str, "RTP-Info") ? "RTP-Info" : lf.a(str, "RTCP-Interval") ? "RTCP-Interval" : lf.a(str, "Scale") ? "Scale" : lf.a(str, "Session") ? "Session" : lf.a(str, "Speed") ? "Speed" : lf.a(str, "Supported") ? "Supported" : lf.a(str, "Timestamp") ? "Timestamp" : lf.a(str, "Transport") ? "Transport" : lf.a(str, "User-Agent") ? "User-Agent" : lf.a(str, "Via") ? "Via" : lf.a(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public ImmutableListMultimap<String, String> b() {
        return this.f9931a;
    }

    @Nullable
    public String d(String str) {
        ImmutableList<String> immutableListE = e(str);
        if (immutableListE.isEmpty()) {
            return null;
        }
        return (String) com.google.common.collect.b0.g(immutableListE);
    }

    public ImmutableList<String> e(String str) {
        return this.f9931a.get(c(str));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return this.f9931a.equals(((m) obj).f9931a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9931a.hashCode();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableListMultimap.a<String, String> f9932a;

        public b() {
            this.f9932a = new ImmutableListMultimap.a<>();
        }

        public b b(String str, String str2) {
            this.f9932a.c(m.c(str.trim()), str2.trim());
            return this;
        }

        public b c(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] strArrX0 = p54.X0(list.get(i), ":\\s?");
                if (strArrX0.length == 2) {
                    b(strArrX0[0], strArrX0[1]);
                }
            }
            return this;
        }

        public b d(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public m e() {
            return new m(this);
        }

        public b(String str, @Nullable String str2, int i) {
            this();
            b("User-Agent", str);
            b("CSeq", String.valueOf(i));
            if (str2 != null) {
                b("Session", str2);
            }
        }
    }

    private m(b bVar) {
        this.f9931a = bVar.f9932a.f();
    }
}
