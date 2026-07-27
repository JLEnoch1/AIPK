package defpackage;

import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
public interface vv<E> extends qe3<E>, ReceiveChannel<E> {
    public static final a a0 = a.f27225a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f27225a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f27226b = bs3.b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        private a() {
        }

        public final int a() {
            return f27226b;
        }
    }
}
