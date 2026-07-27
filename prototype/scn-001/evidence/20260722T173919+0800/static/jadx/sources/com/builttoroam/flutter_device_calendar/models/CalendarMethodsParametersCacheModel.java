package com.builttoroam.flutter_device_calendar.models;

import defpackage.ce0;
import defpackage.pn1;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes2.dex */
public final class CalendarMethodsParametersCacheModel {
    private final int calendarDelegateMethodCode;
    private Long calendarEventsEndDate;
    private List<String> calendarEventsIds;
    private Long calendarEventsStartDate;
    private String calendarId;
    private Event event;
    private String eventId;
    private Integer ownCacheKey;
    private final MethodChannel.Result pendingChannelResult;

    public CalendarMethodsParametersCacheModel(MethodChannel.Result result, int i, String str, Long l, Long l2, List<String> list, String str2, Event event) {
        pn1.f(result, "pendingChannelResult");
        pn1.f(str, "calendarId");
        pn1.f(list, "calendarEventsIds");
        pn1.f(str2, "eventId");
        this.pendingChannelResult = result;
        this.calendarDelegateMethodCode = i;
        this.calendarId = str;
        this.calendarEventsStartDate = l;
        this.calendarEventsEndDate = l2;
        this.calendarEventsIds = list;
        this.eventId = str2;
        this.event = event;
    }

    public final int getCalendarDelegateMethodCode() {
        return this.calendarDelegateMethodCode;
    }

    public final Long getCalendarEventsEndDate() {
        return this.calendarEventsEndDate;
    }

    public final List<String> getCalendarEventsIds() {
        return this.calendarEventsIds;
    }

    public final Long getCalendarEventsStartDate() {
        return this.calendarEventsStartDate;
    }

    public final String getCalendarId() {
        return this.calendarId;
    }

    public final Event getEvent() {
        return this.event;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final Integer getOwnCacheKey() {
        return this.ownCacheKey;
    }

    public final MethodChannel.Result getPendingChannelResult() {
        return this.pendingChannelResult;
    }

    public final void setCalendarEventsEndDate(Long l) {
        this.calendarEventsEndDate = l;
    }

    public final void setCalendarEventsIds(List<String> list) {
        pn1.f(list, "<set-?>");
        this.calendarEventsIds = list;
    }

    public final void setCalendarEventsStartDate(Long l) {
        this.calendarEventsStartDate = l;
    }

    public final void setCalendarId(String str) {
        pn1.f(str, "<set-?>");
        this.calendarId = str;
    }

    public final void setEvent(Event event) {
        this.event = event;
    }

    public final void setEventId(String str) {
        pn1.f(str, "<set-?>");
        this.eventId = str;
    }

    public final void setOwnCacheKey(Integer num) {
        this.ownCacheKey = num;
    }

    public /* synthetic */ CalendarMethodsParametersCacheModel(MethodChannel.Result result, int i, String str, Long l, Long l2, List list, String str2, Event event, int i2, ce0 ce0Var) {
        this(result, i, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : l, (i2 & 16) != 0 ? null : l2, (i2 & 32) != 0 ? o.j() : list, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? null : event);
    }
}
