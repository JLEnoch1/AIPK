package com.google.protobuf;

import com.google.protobuf.WireFormat;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class e0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f11706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f11707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f11708c;

    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f11709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f11710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f11711c;
        public final V d;

        public a(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
            this.f11709a = fieldType;
            this.f11710b = k;
            this.f11711c = fieldType2;
            this.d = v;
        }
    }

    private e0(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        this.f11706a = new a<>(fieldType, k, fieldType2, v);
        this.f11707b = k;
        this.f11708c = v;
    }

    static <K, V> int b(a<K, V> aVar, K k, V v) {
        return t.d(aVar.f11709a, 1, k) + t.d(aVar.f11711c, 2, v);
    }

    public static <K, V> e0<K, V> d(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        return new e0<>(fieldType, k, fieldType2, v);
    }

    static <K, V> void e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k, V v) throws IOException {
        t.z(codedOutputStream, aVar.f11709a, 1, k);
        t.z(codedOutputStream, aVar.f11711c, 2, v);
    }

    public int a(int i, K k, V v) {
        return CodedOutputStream.V(i) + CodedOutputStream.D(b(this.f11706a, k, v));
    }

    a<K, V> c() {
        return this.f11706a;
    }
}
