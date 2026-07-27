package a2;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f48d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f49e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f50f;

    public a(int i6, int i7, List list, List list2, List list3, List list4) {
        this.f45a = i6;
        this.f46b = i7;
        this.f47c = Collections.unmodifiableList(list);
        this.f48d = Collections.unmodifiableList(list2);
        this.f49e = Collections.unmodifiableList(list3);
        this.f50f = Collections.unmodifiableList(list4);
    }
}
