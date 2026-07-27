package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class e1 extends c1<d1, d1> {
    e1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public d1 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(d1 d1Var) {
        return d1Var.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(d1 d1Var) {
        return d1Var.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public d1 k(d1 d1Var, d1 d1Var2) {
        return d1Var2.equals(d1.e()) ? d1Var : d1.k(d1Var, d1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public d1 n() {
        return d1.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, d1 d1Var) {
        p(obj, d1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, d1 d1Var) {
        ((GeneratedMessageLite) obj).unknownFields = d1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public d1 r(d1 d1Var) {
        d1Var.j();
        return d1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(d1 d1Var, Writer writer) throws IOException {
        d1Var.o(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(d1 d1Var, Writer writer) throws IOException {
        d1Var.q(writer);
    }

    @Override // com.google.protobuf.c1
    void j(Object obj) {
        g(obj).j();
    }

    @Override // com.google.protobuf.c1
    boolean q(v0 v0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(d1 d1Var, int i, int i2) {
        d1Var.n(WireFormat.c(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(d1 d1Var, int i, long j) {
        d1Var.n(WireFormat.c(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(d1 d1Var, int i, d1 d1Var2) {
        d1Var.n(WireFormat.c(i, 3), d1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(d1 d1Var, int i, ByteString byteString) {
        d1Var.n(WireFormat.c(i, 2), byteString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(d1 d1Var, int i, long j) {
        d1Var.n(WireFormat.c(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.c1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public d1 f(Object obj) {
        d1 d1VarG = g(obj);
        if (d1VarG != d1.e()) {
            return d1VarG;
        }
        d1 d1VarL = d1.l();
        p(obj, d1VarL);
        return d1VarL;
    }
}
