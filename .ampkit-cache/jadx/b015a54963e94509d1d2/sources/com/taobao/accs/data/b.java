package com.taobao.accs.data;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
class b implements Comparator<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f17932a;

    b(a aVar) {
        this.f17932a = aVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Integer num, Integer num2) {
        return num.intValue() - num2.intValue();
    }
}
