package b2;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements u1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3115c;

    protected g(String str, List list, boolean z5) {
        this.f3113a = str;
        this.f3114b = Collections.unmodifiableList(list);
        this.f3115c = z5;
    }
}
