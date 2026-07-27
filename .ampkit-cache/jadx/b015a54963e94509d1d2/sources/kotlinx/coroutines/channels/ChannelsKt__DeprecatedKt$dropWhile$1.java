package kotlinx.coroutines.channels;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", f = "Deprecated.kt", l = {181, 182, 183, 187, 188}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$dropWhile$1 extends SuspendLambda implements s31 {
    final /* synthetic */ s31 $predicate;
    final /* synthetic */ ReceiveChannel $this_dropWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$dropWhile$1(ReceiveChannel receiveChannel, s31 s31Var, o40 o40Var) {
        super(2, o40Var);
        this.$this_dropWhile = receiveChannel;
        this.$predicate = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$dropWhile$1 channelsKt__DeprecatedKt$dropWhile$1 = new ChannelsKt__DeprecatedKt$dropWhile$1(this.$this_dropWhile, this.$predicate, o40Var);
        channelsKt__DeprecatedKt$dropWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$dropWhile$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$dropWhile$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b1 -> B:27:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0102 -> B:35:0x00d9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        g13 g13Var;
        ChannelsKt__DeprecatedKt$dropWhile$1 channelsKt__DeprecatedKt$dropWhile$1;
        g13 g13Var2;
        ChannelIterator channelIterator;
        Object obj2;
        ChannelsKt__DeprecatedKt$dropWhile$1 channelsKt__DeprecatedKt$dropWhile$12;
        g13 g13Var3;
        Object objA;
        ChannelIterator it2;
        ChannelIterator channelIterator2;
        Object objA2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var4 = (g13) this.L$0;
            it = this.$this_dropWhile.iterator();
            g13Var = g13Var4;
            channelsKt__DeprecatedKt$dropWhile$1 = this;
            channelsKt__DeprecatedKt$dropWhile$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$dropWhile$1.L$1 = it;
            channelsKt__DeprecatedKt$dropWhile$1.L$2 = null;
            channelsKt__DeprecatedKt$dropWhile$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$dropWhile$1);
            if (objA != objD) {
            }
        } else if (i == 1) {
            ChannelIterator channelIterator3 = (ChannelIterator) this.L$1;
            g13 g13Var5 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var5;
            channelIterator = channelIterator3;
            obj2 = objD;
            channelsKt__DeprecatedKt$dropWhile$12 = this;
            if (((Boolean) obj).booleanValue()) {
            }
            it2 = channelsKt__DeprecatedKt$dropWhile$12.$this_dropWhile.iterator();
            channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$dropWhile$12.L$1 = it2;
            channelsKt__DeprecatedKt$dropWhile$12.label = 4;
            objA2 = it2.a(channelsKt__DeprecatedKt$dropWhile$12);
            if (objA2 != obj2) {
            }
        } else if (i == 2) {
            Object obj3 = this.L$2;
            channelIterator = (ChannelIterator) this.L$1;
            g13 g13Var6 = (g13) this.L$0;
            p83.b(obj);
            g13Var3 = g13Var6;
            Object obj4 = obj3;
            obj2 = objD;
            channelsKt__DeprecatedKt$dropWhile$12 = this;
            if (((Boolean) obj).booleanValue()) {
                channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var3;
                channelsKt__DeprecatedKt$dropWhile$12.L$1 = null;
                channelsKt__DeprecatedKt$dropWhile$12.L$2 = null;
                channelsKt__DeprecatedKt$dropWhile$12.label = 3;
                if (g13Var3.m(obj4, channelsKt__DeprecatedKt$dropWhile$12) == obj2) {
                    return obj2;
                }
                g13Var2 = g13Var3;
                it2 = channelsKt__DeprecatedKt$dropWhile$12.$this_dropWhile.iterator();
                channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
                channelsKt__DeprecatedKt$dropWhile$12.L$1 = it2;
                channelsKt__DeprecatedKt$dropWhile$12.label = 4;
                objA2 = it2.a(channelsKt__DeprecatedKt$dropWhile$12);
                if (objA2 != obj2) {
                }
            } else {
                channelsKt__DeprecatedKt$dropWhile$1 = channelsKt__DeprecatedKt$dropWhile$12;
                objD = obj2;
                it = channelIterator;
                g13Var = g13Var3;
                channelsKt__DeprecatedKt$dropWhile$1.L$0 = g13Var;
                channelsKt__DeprecatedKt$dropWhile$1.L$1 = it;
                channelsKt__DeprecatedKt$dropWhile$1.L$2 = null;
                channelsKt__DeprecatedKt$dropWhile$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$dropWhile$1);
                if (objA != objD) {
                    return objD;
                }
                Object obj5 = objD;
                channelsKt__DeprecatedKt$dropWhile$12 = channelsKt__DeprecatedKt$dropWhile$1;
                obj = objA;
                g13Var2 = g13Var;
                channelIterator = it;
                obj2 = obj5;
                if (((Boolean) obj).booleanValue()) {
                    Object next = channelIterator.next();
                    s31 s31Var = channelsKt__DeprecatedKt$dropWhile$12.$predicate;
                    channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
                    channelsKt__DeprecatedKt$dropWhile$12.L$1 = channelIterator;
                    channelsKt__DeprecatedKt$dropWhile$12.L$2 = next;
                    channelsKt__DeprecatedKt$dropWhile$12.label = 2;
                    Object objInvoke = s31Var.invoke(next, channelsKt__DeprecatedKt$dropWhile$12);
                    if (objInvoke == obj2) {
                        return obj2;
                    }
                    g13 g13Var7 = g13Var2;
                    obj4 = next;
                    obj = objInvoke;
                    g13Var3 = g13Var7;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                it2 = channelsKt__DeprecatedKt$dropWhile$12.$this_dropWhile.iterator();
                channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
                channelsKt__DeprecatedKt$dropWhile$12.L$1 = it2;
                channelsKt__DeprecatedKt$dropWhile$12.label = 4;
                objA2 = it2.a(channelsKt__DeprecatedKt$dropWhile$12);
                if (objA2 != obj2) {
                }
            }
        } else if (i == 3) {
            g13 g13Var8 = (g13) this.L$0;
            p83.b(obj);
            g13Var3 = g13Var8;
            obj2 = objD;
            channelsKt__DeprecatedKt$dropWhile$12 = this;
            g13Var2 = g13Var3;
            it2 = channelsKt__DeprecatedKt$dropWhile$12.$this_dropWhile.iterator();
            channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$dropWhile$12.L$1 = it2;
            channelsKt__DeprecatedKt$dropWhile$12.label = 4;
            objA2 = it2.a(channelsKt__DeprecatedKt$dropWhile$12);
            if (objA2 != obj2) {
            }
        } else if (i == 4) {
            ChannelIterator channelIterator4 = (ChannelIterator) this.L$1;
            g13 g13Var9 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var9;
            channelIterator2 = channelIterator4;
            obj2 = objD;
            channelsKt__DeprecatedKt$dropWhile$12 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ChannelIterator channelIterator5 = (ChannelIterator) this.L$1;
            g13 g13Var10 = (g13) this.L$0;
            p83.b(obj);
            it2 = channelIterator5;
            g13Var2 = g13Var10;
            obj2 = objD;
            channelsKt__DeprecatedKt$dropWhile$12 = this;
            channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$dropWhile$12.L$1 = it2;
            channelsKt__DeprecatedKt$dropWhile$12.label = 4;
            objA2 = it2.a(channelsKt__DeprecatedKt$dropWhile$12);
            if (objA2 != obj2) {
                return obj2;
            }
            channelIterator2 = it2;
            obj = objA2;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next2 = channelIterator2.next();
            channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$dropWhile$12.L$1 = channelIterator2;
            channelsKt__DeprecatedKt$dropWhile$12.label = 5;
            if (g13Var2.m(next2, channelsKt__DeprecatedKt$dropWhile$12) == obj2) {
                return obj2;
            }
            it2 = channelIterator2;
            channelsKt__DeprecatedKt$dropWhile$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$dropWhile$12.L$1 = it2;
            channelsKt__DeprecatedKt$dropWhile$12.label = 4;
            objA2 = it2.a(channelsKt__DeprecatedKt$dropWhile$12);
            if (objA2 != obj2) {
            }
        }
    }
}
