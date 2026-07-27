package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class e70 implements yw0<e70> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20400c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    @Nullable
    public final g54 i;

    @Nullable
    public final sh3 j;

    @Nullable
    public final Uri k;

    @Nullable
    public final r13 l;
    private final List<ur2> m;

    public e70(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @Nullable r13 r13Var, @Nullable g54 g54Var, @Nullable sh3 sh3Var, @Nullable Uri uri, List<ur2> list) {
        this.f20398a = j;
        this.f20399b = j2;
        this.f20400c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = r13Var;
        this.i = g54Var;
        this.k = uri;
        this.j = sh3Var;
        this.m = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList<d5> c(List<d5> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i = streamKeyPoll.f9658a;
        ArrayList<d5> arrayList = new ArrayList<>();
        do {
            int i2 = streamKeyPoll.f9659b;
            d5 d5Var = list.get(i2);
            List<l63> list2 = d5Var.f20024c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.f9660c));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.f9658a != i) {
                    break;
                }
            } while (streamKeyPoll.f9659b == i2);
            arrayList.add(new d5(d5Var.f20022a, d5Var.f20023b, arrayList2, d5Var.d, d5Var.e, d5Var.f));
        } while (streamKeyPoll.f9658a == i);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    @Override // defpackage.yw0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e70 a(List<StreamKey> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        while (true) {
            if (i >= e()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f9658a != i) {
                long jF = f(i);
                if (jF != -9223372036854775807L) {
                    j += jF;
                }
            } else {
                ur2 ur2VarD = d(i);
                arrayList.add(new ur2(ur2VarD.f26876a, ur2VarD.f26877b - j, c(ur2VarD.f26878c, linkedList), ur2VarD.d));
            }
            i++;
        }
        long j2 = this.f20399b;
        return new e70(this.f20398a, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, this.f20400c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList);
    }

    public final ur2 d(int i) {
        return this.m.get(i);
    }

    public final int e() {
        return this.m.size();
    }

    public final long f(int i) {
        long j;
        long j2;
        if (i == this.m.size() - 1) {
            j = this.f20399b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = this.m.get(i).f26877b;
        } else {
            j = this.m.get(i + 1).f26877b;
            j2 = this.m.get(i).f26877b;
        }
        return j - j2;
    }

    public final long g(int i) {
        return p54.E0(f(i));
    }
}
