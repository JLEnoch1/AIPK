package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f2003b;

    public interface a {
        m a(Class cls);
    }

    public n(o oVar, a aVar) {
        this.f2002a = aVar;
        this.f2003b = oVar;
    }

    public m a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public m b(String str, Class cls) {
        m mVarB = this.f2003b.b(str);
        if (cls.isInstance(mVarB)) {
            return mVarB;
        }
        m mVarA = this.f2002a.a(cls);
        this.f2003b.c(str, mVarA);
        return mVarA;
    }
}
