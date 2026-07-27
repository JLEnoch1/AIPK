package br.com.keyboard_utils.manager;

import defpackage.c31;
import defpackage.jt1;
import defpackage.k34;
import io.flutter.plugin.common.EventChannel;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
final class KeyboardEventChannel$onListen$2 extends Lambda implements c31<k34> {
    final /* synthetic */ EventChannel.EventSink $events;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KeyboardEventChannel$onListen$2(EventChannel.EventSink eventSink) {
        super(0);
        this.$events = eventSink;
    }

    @Override // defpackage.c31
    public /* bridge */ /* synthetic */ k34 invoke() {
        invoke2();
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        jt1 jt1Var = new jt1(false, 0);
        EventChannel.EventSink eventSink = this.$events;
        if (eventSink != null) {
            eventSink.success(jt1Var.a());
        }
    }
}
