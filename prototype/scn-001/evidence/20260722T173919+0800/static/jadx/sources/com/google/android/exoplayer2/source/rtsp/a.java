package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableMap;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.mf;
import defpackage.p54;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9866c;
    public final int d;
    public final int e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;
    public final ImmutableMap<String, String> i;
    public final c j;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f9869c;
        private final int d;
        private final HashMap<String, String> e = new HashMap<>();
        private int f = -1;

        @Nullable
        private String g;

        @Nullable
        private String h;

        @Nullable
        private String i;

        public b(String str, int i, String str2, int i2) {
            this.f9867a = str;
            this.f9868b = i;
            this.f9869c = str2;
            this.d = i2;
        }

        public b i(String str, String str2) {
            this.e.put(str, str2);
            return this;
        }

        public a j() {
            try {
                mf.g(this.e.containsKey("rtpmap"));
                return new a(this, ImmutableMap.copyOf((Map) this.e), c.a((String) p54.j(this.e.get("rtpmap"))));
            } catch (ParserException e) {
                throw new IllegalStateException(e);
            }
        }

        public b k(int i) {
            this.f = i;
            return this;
        }

        public b l(String str) {
            this.h = str;
            return this;
        }

        public b m(String str) {
            this.i = str;
            return this;
        }

        public b n(String str) {
            this.g = str;
            return this;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9872c;
        public final int d;

        private c(int i, String str, int i2, int i3) {
            this.f9870a = i;
            this.f9871b = str;
            this.f9872c = i2;
            this.d = i3;
        }

        public static c a(String str) throws ParserException {
            String[] strArrX0 = p54.X0(str, " ");
            mf.a(strArrX0.length == 2);
            int iG = v.g(strArrX0[0]);
            String[] strArrW0 = p54.W0(strArrX0[1].trim(), HXBridgeUtil.SPLIT_MARK);
            mf.a(strArrW0.length >= 2);
            return new c(iG, strArrW0[0], v.g(strArrW0[1]), strArrW0.length == 3 ? v.g(strArrW0[2]) : -1);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f9870a == cVar.f9870a && this.f9871b.equals(cVar.f9871b) && this.f9872c == cVar.f9872c && this.d == cVar.d;
        }

        public int hashCode() {
            return ((((((217 + this.f9870a) * 31) + this.f9871b.hashCode()) * 31) + this.f9872c) * 31) + this.d;
        }
    }

    public ImmutableMap<String, String> a() {
        String str = this.i.get("fmtp");
        if (str == null) {
            return ImmutableMap.of();
        }
        String[] strArrX0 = p54.X0(str, " ");
        mf.b(strArrX0.length == 2, str);
        String[] strArrSplit = strArrX0[1].split(";\\s?", 0);
        ImmutableMap.b bVar = new ImmutableMap.b();
        for (String str2 : strArrSplit) {
            String[] strArrX02 = p54.X0(str2, ContainerUtils.KEY_VALUE_DELIMITER);
            bVar.d(strArrX02[0], strArrX02[1]);
        }
        return bVar.b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9864a.equals(aVar.f9864a) && this.f9865b == aVar.f9865b && this.f9866c.equals(aVar.f9866c) && this.d == aVar.d && this.e == aVar.e && this.i.equals(aVar.i) && this.j.equals(aVar.j) && p54.c(this.f, aVar.f) && p54.c(this.g, aVar.g) && p54.c(this.h, aVar.h);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((217 + this.f9864a.hashCode()) * 31) + this.f9865b) * 31) + this.f9866c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    private a(b bVar, ImmutableMap<String, String> immutableMap, c cVar) {
        this.f9864a = bVar.f9867a;
        this.f9865b = bVar.f9868b;
        this.f9866c = bVar.f9869c;
        this.d = bVar.d;
        this.f = bVar.g;
        this.g = bVar.h;
        this.e = bVar.f;
        this.h = bVar.i;
        this.i = immutableMap;
        this.j = cVar;
    }
}
