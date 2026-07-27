package kotlinx.coroutines.channels;

import defpackage.bw;
import defpackage.he3;
import defpackage.o40;
import defpackage.p83;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public interface ReceiveChannel<E> {

    public static final class DefaultImpls {
        public static /* synthetic */ void a(ReceiveChannel receiveChannel, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            receiveChannel.b(cancellationException);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static <E> Object b(ReceiveChannel<? extends E> receiveChannel, o40<? super E> o40Var) {
            ReceiveChannel$receiveOrNull$1 receiveChannel$receiveOrNull$1;
            Object objT;
            if (o40Var instanceof ReceiveChannel$receiveOrNull$1) {
                receiveChannel$receiveOrNull$1 = (ReceiveChannel$receiveOrNull$1) o40Var;
                int i = receiveChannel$receiveOrNull$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    receiveChannel$receiveOrNull$1.label = i - Integer.MIN_VALUE;
                } else {
                    receiveChannel$receiveOrNull$1 = new ReceiveChannel$receiveOrNull$1(o40Var);
                }
            }
            Object obj = receiveChannel$receiveOrNull$1.result;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i2 = receiveChannel$receiveOrNull$1.label;
            if (i2 == 0) {
                p83.b(obj);
                receiveChannel$receiveOrNull$1.label = 1;
                objT = receiveChannel.t(receiveChannel$receiveOrNull$1);
                if (objT == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
                objT = ((bw) obj).k();
            }
            return bw.f(objT);
        }
    }

    void b(CancellationException cancellationException);

    he3<E> i();

    ChannelIterator<E> iterator();

    he3<bw<E>> j();

    Object k();

    Object t(o40<? super bw<? extends E>> o40Var);
}
