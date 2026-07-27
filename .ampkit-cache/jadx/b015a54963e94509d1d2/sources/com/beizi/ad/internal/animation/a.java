package com.beizi.ad.internal.animation;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.beizi.ad.internal.animation.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6422a;

        static {
            int[] iArr = new int[h.values().length];
            f6422a = iArr;
            try {
                iArr[h.FADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6422a[h.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6422a[h.MOVEIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6422a[h.REVEAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static f a(h hVar, long j, g gVar) {
        h hVar2 = h.RANDOM;
        if (hVar == hVar2) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, h.values());
            arrayList.remove(h.NONE);
            arrayList.remove(hVar2);
            Collections.shuffle(arrayList);
            hVar = (h) arrayList.get(0);
        }
        int i = AnonymousClass1.f6422a[hVar.ordinal()];
        if (i == 1) {
            return new b(j);
        }
        if (i == 2) {
            return new d(j, gVar);
        }
        if (i == 3) {
            return new c(j, gVar);
        }
        if (i != 4) {
            return null;
        }
        return new e(j, gVar);
    }
}
