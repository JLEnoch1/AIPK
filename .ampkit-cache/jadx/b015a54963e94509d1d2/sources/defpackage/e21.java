package defpackage;

import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class e21 implements s63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<s63> f20363a;

    public e21(Set<s63> set) {
        this.f20363a = new ArrayList(set.size());
        for (s63 s63Var : set) {
            if (s63Var != null) {
                this.f20363a.add(s63Var);
            }
        }
    }

    private void m(String str, Throwable th) {
        su0.h("ForwardingRequestListener", str, th);
    }

    @Override // defpackage.s63
    public void a(ImageRequest imageRequest, Object obj, String str, boolean z) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).a(imageRequest, obj, str, z);
            } catch (Exception e) {
                m("InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // defpackage.f13
    public void b(String str, String str2) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).b(str, str2);
            } catch (Exception e) {
                m("InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // defpackage.s63
    public void c(ImageRequest imageRequest, String str, boolean z) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).c(imageRequest, str, z);
            } catch (Exception e) {
                m("InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // defpackage.f13
    public boolean d(String str) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            if (this.f20363a.get(i).d(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f13
    public void e(String str, String str2, @Nullable Map<String, String> map) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).e(str, str2, map);
            } catch (Exception e) {
                m("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.f13
    public void f(String str, String str2, Throwable th, @Nullable Map<String, String> map) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).f(str, str2, th, map);
            } catch (Exception e) {
                m("InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // defpackage.f13
    public void g(String str, String str2, @Nullable Map<String, String> map) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).g(str, str2, map);
            } catch (Exception e) {
                m("InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // defpackage.f13
    public void h(String str, String str2, boolean z) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).h(str, str2, z);
            } catch (Exception e) {
                m("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.s63
    public void i(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).i(imageRequest, str, th, z);
            } catch (Exception e) {
                m("InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // defpackage.f13
    public void j(String str, String str2, String str3) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).j(str, str2, str3);
            } catch (Exception e) {
                m("InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // defpackage.s63
    public void k(String str) {
        int size = this.f20363a.size();
        for (int i = 0; i < size; i++) {
            try {
                this.f20363a.get(i).k(str);
            } catch (Exception e) {
                m("InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    public void l(s63 s63Var) {
        this.f20363a.add(s63Var);
    }

    public e21(s63... s63VarArr) {
        this.f20363a = new ArrayList(s63VarArr.length);
        for (s63 s63Var : s63VarArr) {
            if (s63Var != null) {
                this.f20363a.add(s63Var);
            }
        }
    }
}
