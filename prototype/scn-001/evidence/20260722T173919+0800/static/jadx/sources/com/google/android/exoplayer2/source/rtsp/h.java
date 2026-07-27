package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableMap;
import defpackage.lf;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v0 f9908c;
    public final ImmutableMap<String, String> d;

    public h(v0 v0Var, int i, int i2, Map<String, String> map) {
        this.f9906a = i;
        this.f9907b = i2;
        this.f9908c = v0Var;
        this.d = ImmutableMap.copyOf((Map) map);
    }

    public static String a(String str) {
        String strG = lf.g(str);
        strG.hashCode();
        switch (strG) {
            case "MPEG4-GENERIC":
                return "audio/mp4a-latm";
            case "AC3":
                return "audio/ac3";
            case "H264":
                return "video/avc";
            default:
                throw new IllegalArgumentException(str);
        }
    }

    public static boolean b(a aVar) {
        String strG = lf.g(aVar.j.f9871b);
        strG.hashCode();
        switch (strG) {
            case "MPEG4-GENERIC":
            case "AC3":
            case "H264":
                return true;
            default:
                return false;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f9906a == hVar.f9906a && this.f9907b == hVar.f9907b && this.f9908c.equals(hVar.f9908c) && this.d.equals(hVar.d);
    }

    public int hashCode() {
        return ((((((217 + this.f9906a) * 31) + this.f9907b) * 31) + this.f9908c.hashCode()) * 31) + this.d.hashCode();
    }
}
