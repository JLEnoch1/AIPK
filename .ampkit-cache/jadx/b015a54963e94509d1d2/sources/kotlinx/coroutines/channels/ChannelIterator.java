package kotlinx.coroutines.channels;

import defpackage.o40;
import defpackage.p83;

/* JADX INFO: loaded from: classes5.dex */
public interface ChannelIterator<E> {

    public static final class DefaultImpls {
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ Object a(ChannelIterator channelIterator, o40 o40Var) {
            ChannelIterator$next0$1 channelIterator$next0$1;
            if (o40Var instanceof ChannelIterator$next0$1) {
                channelIterator$next0$1 = (ChannelIterator$next0$1) o40Var;
                int i = channelIterator$next0$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    channelIterator$next0$1.label = i - Integer.MIN_VALUE;
                } else {
                    channelIterator$next0$1 = new ChannelIterator$next0$1(o40Var);
                }
            }
            Object objA = channelIterator$next0$1.result;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i2 = channelIterator$next0$1.label;
            if (i2 == 0) {
                p83.b(objA);
                channelIterator$next0$1.L$0 = channelIterator;
                channelIterator$next0$1.label = 1;
                objA = channelIterator.a(channelIterator$next0$1);
                if (objA == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                channelIterator = (ChannelIterator) channelIterator$next0$1.L$0;
                p83.b(objA);
            }
            if (((Boolean) objA).booleanValue()) {
                return channelIterator.next();
            }
            throw new ClosedReceiveChannelException("Channel was closed");
        }
    }

    Object a(o40<? super Boolean> o40Var);

    E next();
}
