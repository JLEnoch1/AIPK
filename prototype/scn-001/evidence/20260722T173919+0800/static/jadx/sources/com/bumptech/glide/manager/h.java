package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.manager.i;
import defpackage.mu1;
import defpackage.o54;
import defpackage.u63;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<Lifecycle, com.bumptech.glide.g> f7911a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final i.b f7912b;

    class a implements mu1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f7913a;

        a(Lifecycle lifecycle) {
            this.f7913a = lifecycle;
        }

        @Override // defpackage.mu1
        public void onDestroy() {
            h.this.f7911a.remove(this.f7913a);
        }

        @Override // defpackage.mu1
        public void onStart() {
        }

        @Override // defpackage.mu1
        public void onStop() {
        }
    }

    private final class b implements u63 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FragmentManager f7915a;

        b(FragmentManager fragmentManager) {
            this.f7915a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set<com.bumptech.glide.g> set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.g gVarA = h.this.a(fragment.getLifecycle());
                if (gVarA != null) {
                    set.add(gVarA);
                }
            }
        }

        @Override // defpackage.u63
        @NonNull
        public Set<com.bumptech.glide.g> a() {
            HashSet hashSet = new HashSet();
            b(this.f7915a, hashSet);
            return hashSet;
        }
    }

    h(@NonNull i.b bVar) {
        this.f7912b = bVar;
    }

    com.bumptech.glide.g a(Lifecycle lifecycle) {
        o54.b();
        return this.f7911a.get(lifecycle);
    }

    com.bumptech.glide.g b(Context context, com.bumptech.glide.a aVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        o54.b();
        com.bumptech.glide.g gVarA = a(lifecycle);
        if (gVarA != null) {
            return gVarA;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        com.bumptech.glide.g gVarA2 = this.f7912b.a(aVar, lifecycleLifecycle, new b(fragmentManager), context);
        this.f7911a.put(lifecycle, gVarA2);
        lifecycleLifecycle.a(new a(lifecycle));
        if (z) {
            gVarA2.onStart();
        }
        return gVarA2;
    }
}
