package t4;

import java.util.Iterator;
import p4.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f13664a;

        public a(p pVar) {
            this.f13664a = pVar;
        }

        @Override // t4.d
        public Iterator iterator() {
            return h.a(this.f13664a);
        }
    }

    public static final Iterator a(p pVar) {
        kotlin.jvm.internal.l.d(pVar, "block");
        e eVar = new e();
        eVar.d(kotlin.coroutines.intrinsics.c.a(pVar, eVar, eVar));
        return eVar;
    }

    public static d b(p pVar) {
        kotlin.jvm.internal.l.d(pVar, "block");
        return new a(pVar);
    }
}
