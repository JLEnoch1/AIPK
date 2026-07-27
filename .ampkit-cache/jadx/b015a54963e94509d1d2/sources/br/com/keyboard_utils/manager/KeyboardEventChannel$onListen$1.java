package br.com.keyboard_utils.manager;

import defpackage.e31;
import defpackage.jt1;
import defpackage.k34;
import io.flutter.plugin.common.EventChannel;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
final class KeyboardEventChannel$onListen$1 extends Lambda implements e31<Integer, k34> {
    final /* synthetic */ EventChannel.EventSink $events;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KeyboardEventChannel$onListen$1(EventChannel.EventSink eventSink) {
        super(1);
        this.$events = eventSink;
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Integer num) {
        invoke(num.intValue());
        return k34.f23233a;
    }

    public final void invoke(int i) {
        jt1 jt1Var = new jt1(true, i);
        EventChannel.EventSink eventSink = this.$events;
        if (eventSink != null) {
            eventSink.success(jt1Var.a());
        }
    }
}
