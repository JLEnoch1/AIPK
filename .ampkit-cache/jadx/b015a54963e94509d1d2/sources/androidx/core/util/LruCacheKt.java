package androidx.core.util;

import android.util.LruCache;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import defpackage.u31;

/* JADX INFO: loaded from: classes.dex */
public final class LruCacheKt {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$4, reason: invalid class name */
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        final /* synthetic */ e31<K, V> $create;
        final /* synthetic */ u31<Boolean, K, V, V, k34> $onEntryRemoved;
        final /* synthetic */ s31<K, V, Integer> $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(int i, s31<? super K, ? super V, Integer> s31Var, e31<? super K, ? extends V> e31Var, u31<? super Boolean, ? super K, ? super V, ? super V, k34> u31Var) {
            super(i);
            this.$sizeOf = s31Var;
            this.$create = e31Var;
            this.$onEntryRemoved = u31Var;
        }

        @Override // android.util.LruCache
        protected V create(K k) {
            pn1.f(k, "key");
            return this.$create.invoke(k);
        }

        @Override // android.util.LruCache
        protected void entryRemoved(boolean z, K k, V v, V v2) {
            pn1.f(k, "key");
            pn1.f(v, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(z), k, v, v2);
        }

        @Override // android.util.LruCache
        protected int sizeOf(K k, V v) {
            pn1.f(k, "key");
            pn1.f(v, "value");
            return this.$sizeOf.invoke(k, v).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i, s31<? super K, ? super V, Integer> s31Var, e31<? super K, ? extends V> e31Var, u31<? super Boolean, ? super K, ? super V, ? super V, k34> u31Var) {
        pn1.f(s31Var, "sizeOf");
        pn1.f(e31Var, "create");
        pn1.f(u31Var, "onEntryRemoved");
        return new AnonymousClass4(i, s31Var, e31Var, u31Var);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, s31 s31Var, e31 e31Var, u31 u31Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            s31Var = new s31() { // from class: androidx.core.util.LruCacheKt.lruCache.1
                @Override // defpackage.s31
                public final Integer invoke(Object obj2, Object obj3) {
                    pn1.f(obj2, "<anonymous parameter 0>");
                    pn1.f(obj3, "<anonymous parameter 1>");
                    return 1;
                }
            };
        }
        if ((i2 & 4) != 0) {
            e31Var = new e31() { // from class: androidx.core.util.LruCacheKt.lruCache.2
                @Override // defpackage.e31
                public final Object invoke(Object obj2) {
                    pn1.f(obj2, "it");
                    return null;
                }
            };
        }
        if ((i2 & 8) != 0) {
            u31Var = new u31() { // from class: androidx.core.util.LruCacheKt.lruCache.3
                @Override // defpackage.u31
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke(((Boolean) obj2).booleanValue(), obj3, obj4, obj5);
                    return k34.f23233a;
                }

                public final void invoke(boolean z, Object obj2, Object obj3, Object obj4) {
                    pn1.f(obj2, "<anonymous parameter 1>");
                    pn1.f(obj3, "<anonymous parameter 2>");
                }
            };
        }
        pn1.f(s31Var, "sizeOf");
        pn1.f(e31Var, "create");
        pn1.f(u31Var, "onEntryRemoved");
        return new AnonymousClass4(i, s31Var, e31Var, u31Var);
    }
}
