package kotlinx.coroutines.flow;

import defpackage.fp3;
import defpackage.ly0;

/* JADX INFO: loaded from: classes5.dex */
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23638a = a.f23639a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f23639a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final p f23640b = new q();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final p f23641c = new StartedLazily();

        private a() {
        }

        public final p a() {
            return f23640b;
        }

        public final p b() {
            return f23641c;
        }
    }

    ly0<SharingCommand> a(fp3<Integer> fp3Var);
}
