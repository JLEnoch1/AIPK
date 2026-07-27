package com.icinfo.bouncycastle.asn1.eac;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public class BidirectionalMap extends Hashtable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hashtable f12902a = new Hashtable();

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f12902a.put(obj2, obj);
        return super.put(obj, obj2);
    }
}
