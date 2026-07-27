package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sd1 implements yw0<sd1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f26155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26156c;

    protected sd1(String str, List<String> list, boolean z) {
        this.f26154a = str;
        this.f26155b = Collections.unmodifiableList(list);
        this.f26156c = z;
    }
}
