package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import defpackage.ds;
import defpackage.mf;
import defpackage.p54;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class i extends ds {
    private static final Pattern g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private i(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    @Nullable
    public static i f(File file, long j, long j2, f fVar) {
        File file2;
        String strK;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File fileK = k(file, fVar);
            if (fileK == null) {
                return null;
            }
            file2 = fileK;
            name = fileK.getName();
        }
        Matcher matcher = i.matcher(name);
        if (!matcher.matches() || (strK = fVar.k(Integer.parseInt((String) mf.e(matcher.group(1))))) == null) {
            return null;
        }
        long length = j == -1 ? file2.length() : j;
        if (length == 0) {
            return null;
        }
        return new i(strK, Long.parseLong((String) mf.e(matcher.group(2))), length, j2 == -9223372036854775807L ? Long.parseLong((String) mf.e(matcher.group(3))) : j2, file2);
    }

    @Nullable
    public static i g(File file, long j, f fVar) {
        return f(file, j, -9223372036854775807L, fVar);
    }

    public static i h(String str, long j, long j2) {
        return new i(str, j, j2, -9223372036854775807L, null);
    }

    public static i i(String str, long j) {
        return new i(str, j, -1L, -9223372036854775807L, null);
    }

    public static File j(File file, int i2, long j, long j2) {
        return new File(file, i2 + "." + j + "." + j2 + ".v3.exo");
    }

    @Nullable
    private static File k(File file, f fVar) {
        String strH1;
        String name = file.getName();
        Matcher matcher = h.matcher(name);
        if (matcher.matches()) {
            strH1 = p54.h1((String) mf.e(matcher.group(1)));
        } else {
            matcher = g.matcher(name);
            strH1 = matcher.matches() ? (String) mf.e(matcher.group(1)) : null;
        }
        if (strH1 == null) {
            return null;
        }
        File fileJ = j((File) mf.i(file.getParentFile()), fVar.f(strH1), Long.parseLong((String) mf.e(matcher.group(2))), Long.parseLong((String) mf.e(matcher.group(3))));
        if (file.renameTo(fileJ)) {
            return fileJ;
        }
        return null;
    }

    public i e(File file, long j) {
        mf.g(this.d);
        return new i(this.f20260a, this.f20261b, this.f20262c, j, file);
    }
}
