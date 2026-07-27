package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<l63> f20024c;
    public final List<rh0> d;
    public final List<rh0> e;
    public final List<rh0> f;

    public d5(int i, int i2, List<l63> list, List<rh0> list2, List<rh0> list3, List<rh0> list4) {
        this.f20022a = i;
        this.f20023b = i2;
        this.f20024c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = Collections.unmodifiableList(list3);
        this.f = Collections.unmodifiableList(list4);
    }
}
