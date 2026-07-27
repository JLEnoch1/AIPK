package com.builttoroam.flutter_device_calendar;

import android.os.Handler;
import com.builttoroam.flutter_device_calendar.common.ErrorCodes;
import defpackage.a50;
import defpackage.t;
import io.flutter.plugin.common.MethodChannel;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public final class CalendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1 extends t implements a50 {
    final /* synthetic */ MethodChannel.Result $pendingChannelResult$inlined;
    final /* synthetic */ CalendarDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1(a50.a aVar, CalendarDelegate calendarDelegate, MethodChannel.Result result) {
        super(aVar);
        this.this$0 = calendarDelegate;
        this.$pendingChannelResult$inlined = result;
    }

    @Override // defpackage.a50
    public void handleException(CoroutineContext coroutineContext, final Throwable th) {
        Handler handler = this.this$0.uiThreadHandler;
        final CalendarDelegate calendarDelegate = this.this$0;
        final MethodChannel.Result result = this.$pendingChannelResult$inlined;
        handler.post(new Runnable() { // from class: com.builttoroam.flutter_device_calendar.CalendarDelegate$createOrUpdateEvent$exceptionHandler$1$1
            @Override // java.lang.Runnable
            public final void run() {
                calendarDelegate.finishWithError(ErrorCodes.GENERIC_ERROR, th.getMessage(), result);
            }
        });
    }
}
