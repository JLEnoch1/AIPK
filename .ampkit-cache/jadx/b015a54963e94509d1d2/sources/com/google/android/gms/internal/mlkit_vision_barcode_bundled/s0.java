package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import defpackage.gx5;

/* JADX INFO: loaded from: classes3.dex */
public class s0<MessageType extends x0<MessageType, BuilderType>, BuilderType extends s0<MessageType, BuilderType>> extends gx5<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0 f10851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected x0 f10852b;

    protected s0(MessageType messagetype) {
        this.f10851a = messagetype;
        if (messagetype.C()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f10852b = messagetype.o();
    }

    private static void h(Object obj, Object obj2) {
        t1.a().b(obj.getClass()).K(obj, obj2);
    }

    @Override // defpackage.s26
    public final boolean e() {
        return x0.B(this.f10852b, false);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final s0 clone() {
        s0 s0Var = (s0) this.f10851a.F(5, null, null);
        s0Var.f10852b = V();
        return s0Var;
    }

    public final s0 j(x0 x0Var) {
        if (!this.f10851a.equals(x0Var)) {
            if (!this.f10852b.C()) {
                o();
            }
            h(this.f10852b, x0Var);
        }
        return this;
    }

    @Override // defpackage.m26
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final MessageType U() {
        MessageType messagetype = (MessageType) V();
        if (x0.B(messagetype, true)) {
            return messagetype;
        }
        throw new zzgr(messagetype);
    }

    @Override // defpackage.m26
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageType V() {
        if (!this.f10852b.C()) {
            return (MessageType) this.f10852b;
        }
        this.f10852b.x();
        return (MessageType) this.f10852b;
    }

    protected final void n() {
        if (this.f10852b.C()) {
            return;
        }
        o();
    }

    protected void o() {
        x0 x0VarO = this.f10851a.o();
        h(x0VarO, this.f10852b);
        this.f10852b = x0VarO;
    }
}
