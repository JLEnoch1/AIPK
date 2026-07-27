package defpackage;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ur2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f26876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<d5> f26878c;
    public final List<fq0> d;

    @Nullable
    public final rh0 e;

    public ur2(@Nullable String str, long j, List<d5> list, List<fq0> list2) {
        this(str, j, list, list2, null);
    }

    public int a(int i) {
        int size = this.f26878c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f26878c.get(i2).f20023b == i) {
                return i2;
            }
        }
        return -1;
    }

    public ur2(@Nullable String str, long j, List<d5> list, List<fq0> list2, @Nullable rh0 rh0Var) {
        this.f26876a = str;
        this.f26877b = j;
        this.f26878c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = rh0Var;
    }
}
