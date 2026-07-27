package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import defpackage.mf;
import defpackage.p54;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f9873c = new a0(0, -9223372036854775807L);
    private static final Pattern d = Pattern.compile("npt=([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9875b;

    private a0(long j, long j2) {
        this.f9874a = j;
        this.f9875b = j2;
    }

    public static String b(long j) {
        return p54.C("npt=%.3f-", Double.valueOf(j / 1000.0d));
    }

    public static a0 d(String str) throws ParserException {
        long j;
        Matcher matcher = d.matcher(str);
        mf.a(matcher.matches());
        String str2 = (String) mf.e(matcher.group(1));
        long j2 = str2.equals("now") ? 0L : (long) (Float.parseFloat(str2) * 1000.0f);
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j = (long) (Float.parseFloat(strGroup) * 1000.0f);
                mf.a(j > j2);
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(strGroup, e);
            }
        } else {
            j = -9223372036854775807L;
        }
        return new a0(j2, j);
    }

    public long a() {
        return this.f9875b - this.f9874a;
    }

    public boolean c() {
        return this.f9875b == -9223372036854775807L;
    }
}
