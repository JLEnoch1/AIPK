package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.v0;
import defpackage.mf;
import defpackage.p54;
import defpackage.q44;
import defpackage.uy3;
import defpackage.yw0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class a implements yw0<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10001c;
    public final boolean d;

    @Nullable
    public final C0435a e;
    public final b[] f;
    public final long g;
    public final long h;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a, reason: collision with other inner class name */
    public static class C0435a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f10002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f10003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final uy3[] f10004c;

        public C0435a(UUID uuid, byte[] bArr, uy3[] uy3VarArr) {
            this.f10002a = uuid;
            this.f10003b = bArr;
            this.f10004c = uy3VarArr;
        }
    }

    public a(int i, int i2, long j, long j2, long j3, int i3, boolean z, @Nullable C0435a c0435a, b[] bVarArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : p54.R0(j2, C.MICROS_PER_SECOND, j), j3 != 0 ? p54.R0(j3, C.MICROS_PER_SECOND, j) : -9223372036854775807L, i3, z, c0435a, bVarArr);
    }

    @Override // defpackage.yw0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            b bVar2 = this.f[streamKey.f9659b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((v0[]) arrayList3.toArray(new v0[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.j[streamKey.f9660c]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((v0[]) arrayList3.toArray(new v0[0])));
        }
        return new a(this.f9999a, this.f10000b, this.g, this.h, this.f10001c, this.d, this.e, (b[]) arrayList2.toArray(new b[0]));
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f10006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10007c;
        public final String d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;

        @Nullable
        public final String i;
        public final v0[] j;
        public final int k;
        private final String l;
        private final String m;
        private final List<Long> n;
        private final long[] o;
        private final long p;

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, @Nullable String str5, v0[] v0VarArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, v0VarArr, list, p54.S0(list, C.MICROS_PER_SECOND, j), p54.R0(j2, C.MICROS_PER_SECOND, j));
        }

        public Uri a(int i, int i2) {
            mf.g(this.j != null);
            mf.g(this.n != null);
            mf.g(i2 < this.n.size());
            String string = Integer.toString(this.j[i].h);
            String string2 = this.n.get(i2).toString();
            return q44.e(this.l, this.m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(v0[] v0VarArr) {
            return new b(this.l, this.m, this.f10005a, this.f10006b, this.f10007c, this.d, this.e, this.f, this.g, this.h, this.i, v0VarArr, this.n, this.o, this.p);
        }

        public long c(int i) {
            if (i == this.k - 1) {
                return this.p;
            }
            long[] jArr = this.o;
            return jArr[i + 1] - jArr[i];
        }

        public int d(long j) {
            return p54.i(this.o, j, true, true);
        }

        public long e(int i) {
            return this.o[i];
        }

        private b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, @Nullable String str5, v0[] v0VarArr, List<Long> list, long[] jArr, long j2) {
            this.l = str;
            this.m = str2;
            this.f10005a = i;
            this.f10006b = str3;
            this.f10007c = j;
            this.d = str4;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = str5;
            this.j = v0VarArr;
            this.n = list;
            this.o = jArr;
            this.p = j2;
            this.k = list.size();
        }
    }

    private a(int i, int i2, long j, long j2, int i3, boolean z, @Nullable C0435a c0435a, b[] bVarArr) {
        this.f9999a = i;
        this.f10000b = i2;
        this.g = j;
        this.h = j2;
        this.f10001c = i3;
        this.d = z;
        this.e = c0435a;
        this.f = bVarArr;
    }
}
