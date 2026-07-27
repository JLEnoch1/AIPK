package com.builttoroam.flutter_device_calendar;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.CalendarContract;
import androidx.core.location.LocationRequestCompat;
import anetwork.channel.util.RequestConstant;
import com.builttoroam.flutter_device_calendar.CalendarDelegate;
import com.builttoroam.flutter_device_calendar.common.DayOfWeek;
import com.builttoroam.flutter_device_calendar.common.ErrorCodes;
import com.builttoroam.flutter_device_calendar.common.ErrorMessages;
import com.builttoroam.flutter_device_calendar.common.RecurrenceFrequency;
import com.builttoroam.flutter_device_calendar.models.Attendee;
import com.builttoroam.flutter_device_calendar.models.Availability;
import com.builttoroam.flutter_device_calendar.models.CalendarMethodsParametersCacheModel;
import com.builttoroam.flutter_device_calendar.models.Event;
import com.builttoroam.flutter_device_calendar.models.Reminder;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.ContainerUtils;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.a50;
import defpackage.e31;
import defpackage.e50;
import defpackage.j90;
import defpackage.jj0;
import defpackage.k34;
import defpackage.lq;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s14;
import defpackage.s31;
import defpackage.sb1;
import defpackage.tb1;
import defpackage.wa1;
import defpackage.wp1;
import defpackage.wx;
import defpackage.z80;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.p;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.o;
import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.recur.Freq;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes2.dex */
public final class CalendarDelegate implements PluginRegistry.RequestPermissionsResultListener {
    private final String BYMONTHDAY_PART;
    private final String BYMONTH_PART;
    private final String BYSETPOS_PART;
    private final int CREATE_OR_UPDATE_EVENT_REQUEST_CODE;
    private final int DELETE_CALENDAR_REQUEST_CODE;
    private final int DELETE_EVENT_REQUEST_CODE;
    private final String PART_TEMPLATE;
    private final int REQUEST_PERMISSIONS_REQUEST_CODE;
    private final int RETRIEVE_CALENDARS_REQUEST_CODE;
    private final int RETRIEVE_CALENDAR_REQUEST_CODE;
    private final int RETRIEVE_EVENTS_REQUEST_CODE;
    private ActivityPluginBinding _binding;
    private final Map<Integer, CalendarMethodsParametersCacheModel> _cachedParametersMap;
    private Context _context;
    private sb1 _gson;
    private final Handler uiThreadHandler;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Availability.values().length];
            try {
                iArr[Availability.BUSY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Availability.FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Availability.TENTATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Freq.values().length];
            try {
                iArr2[Freq.YEARLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Freq.MONTHLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Freq.WEEKLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Freq.DAILY.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RecurrenceFrequency.values().length];
            try {
                iArr3[RecurrenceFrequency.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[RecurrenceFrequency.WEEKLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[RecurrenceFrequency.MONTHLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[RecurrenceFrequency.YEARLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.builttoroam.flutter_device_calendar.CalendarDelegate$createOrUpdateEvent$1, reason: invalid class name */
    @j90(c = "com.builttoroam.flutter_device_calendar.CalendarDelegate$createOrUpdateEvent$1", f = "CalendarDelegate.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ ContentResolver $contentResolver;
        final /* synthetic */ Event $event;
        final /* synthetic */ Ref$ObjectRef<Long> $eventId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Event event, Ref$ObjectRef<Long> ref$ObjectRef, ContentResolver contentResolver, o40<? super AnonymousClass1> o40Var) {
            super(2, o40Var);
            this.$event = event;
            this.$eventId = ref$ObjectRef;
            this.$contentResolver = contentResolver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return CalendarDelegate.this.new AnonymousClass1(this.$event, this.$eventId, this.$contentResolver, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((AnonymousClass1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            CalendarDelegate.this.insertAttendees(this.$event.getAttendees(), this.$eventId.element, this.$contentResolver);
            CalendarDelegate.this.insertReminders(this.$event.getReminders(), this.$eventId.element, this.$contentResolver);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.builttoroam.flutter_device_calendar.CalendarDelegate$createOrUpdateEvent$2, reason: invalid class name */
    @j90(c = "com.builttoroam.flutter_device_calendar.CalendarDelegate$createOrUpdateEvent$2", f = "CalendarDelegate.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ ContentResolver $contentResolver;
        final /* synthetic */ Event $event;
        final /* synthetic */ Ref$ObjectRef<Long> $eventId;
        final /* synthetic */ ContentValues $values;
        int label;
        final /* synthetic */ CalendarDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ContentResolver contentResolver, Ref$ObjectRef<Long> ref$ObjectRef, ContentValues contentValues, CalendarDelegate calendarDelegate, Event event, o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
            this.$contentResolver = contentResolver;
            this.$eventId = ref$ObjectRef;
            this.$values = contentValues;
            this.this$0 = calendarDelegate;
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return new AnonymousClass2(this.$contentResolver, this.$eventId, this.$values, this.this$0, this.$event, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            List arrayList;
            boolean z;
            boolean z2;
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            ContentResolver contentResolver = this.$contentResolver;
            if (contentResolver != null) {
                rp.b(contentResolver.update(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, this.$eventId.element.longValue()), this.$values, null, null));
            }
            List listRetrieveAttendees = this.this$0.retrieveAttendees(this.$eventId.element.toString(), this.$contentResolver);
            if (!this.$event.getAttendees().isEmpty()) {
                Event event = this.$event;
                arrayList = new ArrayList();
                for (Object obj2 : listRetrieveAttendees) {
                    Attendee attendee = (Attendee) obj2;
                    List<Attendee> attendees = event.getAttendees();
                    if ((attendees instanceof Collection) && attendees.isEmpty()) {
                        z2 = true;
                    } else {
                        Iterator<T> it = attendees.iterator();
                        while (it.hasNext()) {
                            if (!(!pn1.a(((Attendee) it.next()).getEmailAddress(), attendee.getEmailAddress()))) {
                                z2 = false;
                                break;
                            }
                        }
                        z2 = true;
                    }
                    if (z2) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = listRetrieveAttendees;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.this$0.deleteAttendee(this.$eventId.element.longValue(), (Attendee) it2.next(), this.$contentResolver);
            }
            List<Attendee> attendees2 = this.$event.getAttendees();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : attendees2) {
                Attendee attendee2 = (Attendee) obj3;
                List list = listRetrieveAttendees;
                if ((list instanceof Collection) && list.isEmpty()) {
                    z = true;
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (!(!pn1.a(((Attendee) it3.next()).getEmailAddress(), attendee2.getEmailAddress()))) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                }
                if (z) {
                    arrayList2.add(obj3);
                }
            }
            this.this$0.insertAttendees(arrayList2, this.$eventId.element, this.$contentResolver);
            this.this$0.deleteExistingReminders(this.$contentResolver, this.$eventId.element.longValue());
            CalendarDelegate calendarDelegate = this.this$0;
            List<Reminder> reminders = this.$event.getReminders();
            Long l = this.$eventId.element;
            ContentResolver contentResolver2 = this.$contentResolver;
            pn1.c(contentResolver2);
            calendarDelegate.insertReminders(reminders, l, contentResolver2);
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.builttoroam.flutter_device_calendar.CalendarDelegate$createOrUpdateEvent$3, reason: invalid class name */
    static final class AnonymousClass3 extends Lambda implements e31<Throwable, k34> {
        final /* synthetic */ Ref$ObjectRef<Long> $eventId;
        final /* synthetic */ MethodChannel.Result $pendingChannelResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Ref$ObjectRef<Long> ref$ObjectRef, MethodChannel.Result result) {
            super(1);
            this.$eventId = ref$ObjectRef;
            this.$pendingChannelResult = result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void invoke$lambda$0(CalendarDelegate calendarDelegate, Ref$ObjectRef ref$ObjectRef, MethodChannel.Result result) {
            pn1.f(calendarDelegate, "this$0");
            pn1.f(ref$ObjectRef, "$eventId");
            pn1.f(result, "$pendingChannelResult");
            calendarDelegate.finishWithSuccess(((Long) ref$ObjectRef.element).toString(), result);
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
            invoke2(th);
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            if (th == null) {
                Handler handler = CalendarDelegate.this.uiThreadHandler;
                final CalendarDelegate calendarDelegate = CalendarDelegate.this;
                final Ref$ObjectRef<Long> ref$ObjectRef = this.$eventId;
                final MethodChannel.Result result = this.$pendingChannelResult;
                handler.post(new Runnable() { // from class: com.builttoroam.flutter_device_calendar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        CalendarDelegate.AnonymousClass3.invoke$lambda$0(calendarDelegate, ref$ObjectRef, result);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.builttoroam.flutter_device_calendar.CalendarDelegate$retrieveEvents$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "com.builttoroam.flutter_device_calendar.CalendarDelegate$retrieveEvents$1", f = "CalendarDelegate.kt", l = {}, m = "invokeSuspend")
    static final class C07561 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ String $calendarId;
        final /* synthetic */ ContentResolver $contentResolver;
        final /* synthetic */ List<Event> $events;
        final /* synthetic */ Cursor $eventsCursor;
        int label;
        final /* synthetic */ CalendarDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07561(Cursor cursor, CalendarDelegate calendarDelegate, String str, List<Event> list, ContentResolver contentResolver, o40<? super C07561> o40Var) {
            super(2, o40Var);
            this.$eventsCursor = cursor;
            this.this$0 = calendarDelegate;
            this.$calendarId = str;
            this.$events = list;
            this.$contentResolver = contentResolver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return new C07561(this.$eventsCursor, this.this$0, this.$calendarId, this.$events, this.$contentResolver, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((C07561) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object next;
            kotlin.coroutines.intrinsics.b.d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            while (true) {
                Cursor cursor = this.$eventsCursor;
                if (!(cursor != null && cursor.moveToNext())) {
                    break;
                }
                Event event = this.this$0.parseEvent(this.$calendarId, this.$eventsCursor);
                if (event != null) {
                    this.$events.add(event);
                }
            }
            for (Event event2 : this.$events) {
                CalendarDelegate calendarDelegate = this.this$0;
                String eventId = event2.getEventId();
                pn1.c(eventId);
                List<Attendee> listRetrieveAttendees = calendarDelegate.retrieveAttendees(eventId, this.$contentResolver);
                Iterator<T> it = listRetrieveAttendees.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Attendee attendee = (Attendee) next;
                    if (attendee.isOrganizer() != null && attendee.isOrganizer().booleanValue()) {
                        break;
                    }
                }
                event2.setOrganizer((Attendee) next);
                event2.setAttendees(listRetrieveAttendees);
                CalendarDelegate calendarDelegate2 = this.this$0;
                String eventId2 = event2.getEventId();
                pn1.c(eventId2);
                event2.setReminders(calendarDelegate2.retrieveReminders(eventId2, this.$contentResolver));
            }
            return k34.f23233a;
        }
    }

    /* JADX INFO: renamed from: com.builttoroam.flutter_device_calendar.CalendarDelegate$retrieveEvents$2, reason: invalid class name and case insensitive filesystem */
    static final class C07572 extends Lambda implements e31<Throwable, k34> {
        final /* synthetic */ List<Event> $events;
        final /* synthetic */ Cursor $eventsCursor;
        final /* synthetic */ MethodChannel.Result $pendingChannelResult;
        final /* synthetic */ CalendarDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07572(Cursor cursor, CalendarDelegate calendarDelegate, List<Event> list, MethodChannel.Result result) {
            super(1);
            this.$eventsCursor = cursor;
            this.this$0 = calendarDelegate;
            this.$events = list;
            this.$pendingChannelResult = result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(CalendarDelegate calendarDelegate, List list, MethodChannel.Result result) {
            pn1.f(calendarDelegate, "this$0");
            pn1.f(list, "$events");
            pn1.f(result, "$pendingChannelResult");
            sb1 sb1Var = calendarDelegate._gson;
            calendarDelegate.finishWithSuccess(sb1Var != null ? sb1Var.r(list) : null, result);
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
            invoke2(th);
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            Cursor cursor = this.$eventsCursor;
            if (cursor != null) {
                cursor.close();
            }
            if (th == null) {
                Handler handler = this.this$0.uiThreadHandler;
                final CalendarDelegate calendarDelegate = this.this$0;
                final List<Event> list = this.$events;
                final MethodChannel.Result result = this.$pendingChannelResult;
                handler.post(new Runnable() { // from class: com.builttoroam.flutter_device_calendar.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        CalendarDelegate.C07572.invoke$lambda$0(calendarDelegate, list, result);
                    }
                });
            }
        }
    }

    public CalendarDelegate(ActivityPluginBinding activityPluginBinding, Context context) {
        pn1.f(context, f.X);
        int i = this.RETRIEVE_CALENDARS_REQUEST_CODE + 1;
        this.RETRIEVE_EVENTS_REQUEST_CODE = i;
        int i2 = i + 1;
        this.RETRIEVE_CALENDAR_REQUEST_CODE = i2;
        int i3 = i2 + 1;
        this.CREATE_OR_UPDATE_EVENT_REQUEST_CODE = i3;
        int i4 = i3 + 1;
        this.DELETE_EVENT_REQUEST_CODE = i4;
        int i5 = i4 + 1;
        this.REQUEST_PERMISSIONS_REQUEST_CODE = i5;
        this.DELETE_CALENDAR_REQUEST_CODE = i5 + 1;
        this.PART_TEMPLATE = ";%s=";
        this.BYMONTHDAY_PART = "BYMONTHDAY";
        this.BYMONTH_PART = "BYMONTH";
        this.BYSETPOS_PART = "BYSETPOS";
        this._cachedParametersMap = new LinkedHashMap();
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        this._binding = activityPluginBinding;
        this._context = context;
        tb1 tb1Var = new tb1();
        tb1Var.d(RecurrenceFrequency.class, new RecurrenceFrequencySerializer());
        tb1Var.d(DayOfWeek.class, new DayOfWeekSerializer());
        tb1Var.d(Availability.class, new AvailabilitySerializer());
        this._gson = tb1Var.b();
    }

    private final String addPartWithValues(String str, String str2, Integer num) {
        if (num == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str3 = String.format(this.PART_TEMPLATE, Arrays.copyOf(new Object[]{str2}, 1));
        pn1.e(str3, "format(this, *args)");
        sb.append(str3);
        sb.append(num);
        return sb.toString();
    }

    private final boolean arePermissionsGranted() {
        if (!atLeastAPI(23)) {
            return true;
        }
        ActivityPluginBinding activityPluginBinding = this._binding;
        pn1.c(activityPluginBinding);
        boolean z = activityPluginBinding.getActivity().checkSelfPermission("android.permission.WRITE_CALENDAR") == 0;
        ActivityPluginBinding activityPluginBinding2 = this._binding;
        pn1.c(activityPluginBinding2);
        return z && (activityPluginBinding2.getActivity().checkSelfPermission("android.permission.READ_CALENDAR") == 0);
    }

    private final boolean atLeastAPI(int i) {
        return i <= Build.VERSION.SDK_INT;
    }

    private final List<RecurrenceRule.l> buildByDayPart(com.builttoroam.flutter_device_calendar.models.RecurrenceRule recurrenceRule) {
        Weekday weekday;
        List<DayOfWeek> daysOfWeek = recurrenceRule.getDaysOfWeek();
        ArrayList arrayList = null;
        if (daysOfWeek != null && daysOfWeek.isEmpty()) {
            return null;
        }
        List<DayOfWeek> daysOfWeek2 = recurrenceRule.getDaysOfWeek();
        if (daysOfWeek2 != null) {
            ArrayList<Weekday> arrayList2 = new ArrayList();
            for (DayOfWeek dayOfWeek : daysOfWeek2) {
                Weekday[] weekdayArrValues = Weekday.values();
                int length = weekdayArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        weekday = null;
                        break;
                    }
                    weekday = weekdayArrValues[i];
                    if (weekday.ordinal() == dayOfWeek.ordinal()) {
                        break;
                    }
                    i++;
                }
                if (weekday != null) {
                    arrayList2.add(weekday);
                }
            }
            arrayList = new ArrayList(p.s(arrayList2, 10));
            for (Weekday weekday2 : arrayList2) {
                Integer weekOfMonth = recurrenceRule.getWeekOfMonth();
                arrayList.add(new RecurrenceRule.l(weekOfMonth != null ? weekOfMonth.intValue() : 0, weekday2));
            }
        }
        return arrayList;
    }

    private final ContentValues buildEventContentValues(Event event, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("allDay", Boolean.valueOf(event.getAllDay()));
        if (event.getAllDay()) {
            Calendar calendar = Calendar.getInstance();
            Long start = event.getStart();
            pn1.c(start);
            calendar.setTimeInMillis(start.longValue());
            calendar.set(10, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            contentValues.put("dtstart", Long.valueOf(calendar.getTimeInMillis()));
            contentValues.put("dtend", Long.valueOf(calendar.getTimeInMillis()));
            contentValues.put("eventTimezone", getTimeZone(event.getStartTimeZone()).getID());
        } else {
            Long start2 = event.getStart();
            pn1.c(start2);
            contentValues.put("dtstart", start2);
            contentValues.put("eventTimezone", getTimeZone(event.getStartTimeZone()).getID());
            Long end = event.getEnd();
            pn1.c(end);
            contentValues.put("dtend", end);
            contentValues.put("eventEndTimezone", getTimeZone(event.getEndTimeZone()).getID());
        }
        contentValues.put("title", event.getTitle());
        contentValues.put("description", event.getDescription());
        contentValues.put("eventLocation", event.getLocation());
        contentValues.put("customAppUri", event.getUrl());
        contentValues.put("calendar_id", str);
        contentValues.put("duration", (String) null);
        contentValues.put("availability", getAvailability(event.getAvailability()));
        if (event.getRecurrenceRule() != null) {
            com.builttoroam.flutter_device_calendar.models.RecurrenceRule recurrenceRule = event.getRecurrenceRule();
            pn1.c(recurrenceRule);
            contentValues.put("rrule", buildRecurrenceRuleParams(recurrenceRule));
        }
        return contentValues;
    }

    private final String buildRecurrenceRuleParams(com.builttoroam.flutter_device_calendar.models.RecurrenceRule recurrenceRule) {
        Freq freq;
        int i = WhenMappings.$EnumSwitchMapping$2[recurrenceRule.getRecurrenceFrequency().ordinal()];
        if (i == 1) {
            freq = Freq.DAILY;
        } else if (i == 2) {
            freq = Freq.WEEKLY;
        } else if (i == 3) {
            freq = Freq.MONTHLY;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            freq = Freq.YEARLY;
        }
        RecurrenceRule recurrenceRule2 = new RecurrenceRule(freq);
        if (recurrenceRule.getInterval() != null) {
            Integer interval = recurrenceRule.getInterval();
            pn1.c(interval);
            recurrenceRule2.n(interval.intValue());
        }
        if (recurrenceRule.getRecurrenceFrequency() == RecurrenceFrequency.WEEKLY || (recurrenceRule.getWeekOfMonth() != null && (recurrenceRule.getRecurrenceFrequency() == RecurrenceFrequency.MONTHLY || recurrenceRule.getRecurrenceFrequency() == RecurrenceFrequency.YEARLY))) {
            recurrenceRule2.l(buildByDayPart(recurrenceRule));
        }
        if (recurrenceRule.getTotalOccurrences() != null) {
            Integer totalOccurrences = recurrenceRule.getTotalOccurrences();
            pn1.c(totalOccurrences);
            recurrenceRule2.m(totalOccurrences.intValue());
        } else if (recurrenceRule.getEndDate() != null) {
            Calendar calendar = Calendar.getInstance();
            Long endDate = recurrenceRule.getEndDate();
            pn1.c(endDate);
            calendar.setTimeInMillis(endDate.longValue());
            new SimpleDateFormat("yyyyMMdd").setTimeZone(calendar.getTimeZone());
            TimeZone timeZone = calendar.getTimeZone();
            Long endDate2 = recurrenceRule.getEndDate();
            pn1.c(endDate2);
            recurrenceRule2.o(new z80(timeZone, endDate2.longValue()));
        }
        String string = recurrenceRule2.toString();
        pn1.e(string, "rr.toString()");
        if (recurrenceRule.getMonthOfYear() != null && recurrenceRule.getRecurrenceFrequency() == RecurrenceFrequency.YEARLY) {
            string = addPartWithValues(string, this.BYMONTH_PART, recurrenceRule.getMonthOfYear());
        }
        return ((recurrenceRule.getRecurrenceFrequency() == RecurrenceFrequency.MONTHLY || recurrenceRule.getRecurrenceFrequency() == RecurrenceFrequency.YEARLY) && recurrenceRule.getWeekOfMonth() == null) ? addPartWithValues(string, this.BYMONTHDAY_PART, recurrenceRule.getDayOfMonth()) : string;
    }

    private final void clearCachedParameters(MethodChannel.Result result) {
        Collection<CalendarMethodsParametersCacheModel> collectionValues = this._cachedParametersMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (pn1.a(((CalendarMethodsParametersCacheModel) obj).getPendingChannelResult(), result)) {
                arrayList.add(obj);
            }
        }
        for (CalendarMethodsParametersCacheModel calendarMethodsParametersCacheModel : CollectionsKt___CollectionsKt.i0(arrayList)) {
            if (this._cachedParametersMap.containsKey(calendarMethodsParametersCacheModel.getOwnCacheKey())) {
                Map<Integer, CalendarMethodsParametersCacheModel> map = this._cachedParametersMap;
                s14.c(map).remove(calendarMethodsParametersCacheModel.getOwnCacheKey());
            }
        }
    }

    private final Integer convertCalendarPartToNumericValues(String str, String str2) {
        List listI0;
        String str3;
        List listI02;
        int iL = StringsKt__StringsKt.L(str, str2, 0, false, 6, null);
        if (iL == -1) {
            return null;
        }
        String strSubstring = str.substring(iL);
        pn1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        String str4 = (String) CollectionsKt___CollectionsKt.O(StringsKt__StringsKt.i0(strSubstring, new String[]{";"}, false, 0, 6, null));
        if (str4 == null || (listI0 = StringsKt__StringsKt.i0(str4, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, null)) == null || (str3 = (String) CollectionsKt___CollectionsKt.X(listI0)) == null || (listI02 = StringsKt__StringsKt.i0(str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, null)) == null) {
            return null;
        }
        List list = listI02;
        ArrayList arrayList = new ArrayList(p.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return (Integer) CollectionsKt___CollectionsKt.O(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void deleteAttendee(long j, Attendee attendee, ContentResolver contentResolver) {
        String[] strArr = {j + "", attendee.getEmailAddress()};
        if (contentResolver != null) {
            contentResolver.delete(CalendarContract.Attendees.CONTENT_URI, "(event_id = ?) AND (attendeeEmail = ?)", strArr);
        }
    }

    public static /* synthetic */ com.builttoroam.flutter_device_calendar.models.Calendar deleteCalendar$default(CalendarDelegate calendarDelegate, String str, MethodChannel.Result result, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return calendarDelegate.deleteCalendar(str, result, z);
    }

    public static /* synthetic */ void deleteEvent$default(CalendarDelegate calendarDelegate, String str, String str2, MethodChannel.Result result, Long l, Long l2, Boolean bool, int i, Object obj) {
        calendarDelegate.deleteEvent(str, str2, result, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteExistingReminders(ContentResolver contentResolver, long j) {
        Cursor cursorQuery = CalendarContract.Reminders.query(contentResolver, j, new String[]{bx.d});
        while (cursorQuery != null && cursorQuery.moveToNext()) {
            long j2 = cursorQuery.getLong(0);
            Uri uriWithAppendedId = j2 > 0 ? ContentUris.withAppendedId(CalendarContract.Reminders.CONTENT_URI, j2) : null;
            if (uriWithAppendedId != null && contentResolver != null) {
                contentResolver.delete(uriWithAppendedId, null, null);
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishWithError(String str, String str2, MethodChannel.Result result) {
        result.error(str, str2, null);
        clearCachedParameters(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void finishWithSuccess(T t, MethodChannel.Result result) {
        result.success(t);
        clearCachedParameters(result);
    }

    private final synchronized int generateUniqueRequestCodeAndCacheParameters(CalendarMethodsParametersCacheModel calendarMethodsParametersCacheModel) {
        int iIntValue;
        Integer num = (Integer) CollectionsKt___CollectionsKt.Y(this._cachedParametersMap.keySet());
        iIntValue = (num != null ? num.intValue() : 0) + 1;
        calendarMethodsParametersCacheModel.setOwnCacheKey(Integer.valueOf(iIntValue));
        this._cachedParametersMap.put(Integer.valueOf(iIntValue), calendarMethodsParametersCacheModel);
        return iIntValue;
    }

    private final Integer getAvailability(Availability availability) {
        int i = availability == null ? -1 : WhenMappings.$EnumSwitchMapping$0[availability.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? null : 2;
        }
        return 1;
    }

    private final TimeZone getTimeZone(String str) {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        pn1.e(timeZone, "getInstance().timeZone");
        TimeZone timeZone2 = TimeZone.getTimeZone(str == null ? timeZone.getID() : str);
        if (pn1.a(timeZone2.getID(), "GMT") && !pn1.a(str, "GMT")) {
            timeZone2 = TimeZone.getTimeZone(timeZone.getID());
        }
        pn1.e(timeZone2, "timeZone");
        return timeZone2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void insertAttendees(List<Attendee> list, Long l, ContentResolver contentResolver) {
        if (list.isEmpty()) {
            return;
        }
        List<Attendee> list2 = list;
        ArrayList arrayList = new ArrayList(p.s(list2, 10));
        for (Attendee attendee : list2) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("attendeeName", attendee.getName());
            contentValues.put("attendeeEmail", attendee.getEmailAddress());
            contentValues.put("attendeeRelationship", (Integer) 1);
            contentValues.put("attendeeType", Integer.valueOf(attendee.getRole()));
            contentValues.put("attendeeStatus", (Integer) 3);
            contentValues.put("event_id", l);
            arrayList.add(contentValues);
        }
        Object[] array = arrayList.toArray(new ContentValues[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        ContentValues[] contentValuesArr = (ContentValues[]) array;
        if (contentResolver != null) {
            contentResolver.bulkInsert(CalendarContract.Attendees.CONTENT_URI, contentValuesArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void insertReminders(List<Reminder> list, Long l, ContentResolver contentResolver) {
        if (list.isEmpty()) {
            return;
        }
        List<Reminder> list2 = list;
        ArrayList arrayList = new ArrayList(p.s(list2, 10));
        for (Reminder reminder : list2) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("event_id", l);
            contentValues.put("minutes", Integer.valueOf(reminder.getMinutes()));
            contentValues.put("method", (Integer) 1);
            arrayList.add(contentValues);
        }
        Object[] array = arrayList.toArray(new ContentValues[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        contentResolver.bulkInsert(CalendarContract.Reminders.CONTENT_URI, (ContentValues[]) array);
    }

    private final boolean isCalendarReadOnly(int i) {
        return (i == 500 || i == 600 || i == 700 || i == 800) ? false : true;
    }

    private final Attendee parseAttendeeRow(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        String string = cursor.getString(3);
        pn1.e(string, "cursor.getString(ATTENDEE_EMAIL_INDEX)");
        return new Attendee(string, cursor.getString(2), cursor.getInt(4), Integer.valueOf(cursor.getInt(6)), Boolean.valueOf(cursor.getInt(5) == 2));
    }

    private final Availability parseAvailability(int i) {
        if (i == 0) {
            return Availability.BUSY;
        }
        if (i == 1) {
            return Availability.FREE;
        }
        if (i != 2) {
            return null;
        }
        return Availability.TENTATIVE;
    }

    private final com.builttoroam.flutter_device_calendar.models.Calendar parseCalendarRow(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        long j = cursor.getLong(0);
        String string = cursor.getString(3);
        int i = cursor.getInt(5);
        int i2 = cursor.getInt(6);
        String string2 = cursor.getString(1);
        String string3 = cursor.getString(2);
        String strValueOf = String.valueOf(j);
        pn1.e(string, "displayName");
        pn1.e(string2, "accountName");
        pn1.e(string3, "accountType");
        com.builttoroam.flutter_device_calendar.models.Calendar calendar = new com.builttoroam.flutter_device_calendar.models.Calendar(strValueOf, string, i2, string2, string3);
        calendar.setReadOnly(isCalendarReadOnly(i));
        if (atLeastAPI(17)) {
            calendar.setDefault(pn1.a(cursor.getString(7), "1"));
        } else {
            calendar.setDefault(false);
        }
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Event parseEvent(String str, Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        long j = cursor.getLong(0);
        String string = cursor.getString(1);
        String string2 = cursor.getString(2);
        long j2 = cursor.getLong(3);
        long j3 = cursor.getLong(4);
        String string3 = cursor.getString(7);
        boolean z = cursor.getInt(8) > 0;
        String string4 = cursor.getString(9);
        String string5 = cursor.getString(10);
        String string6 = cursor.getString(11);
        String string7 = cursor.getString(12);
        Availability availability = parseAvailability(cursor.getInt(13));
        Event event = new Event();
        if (string == null) {
            string = "New Event";
        }
        event.setTitle(string);
        event.setEventId(String.valueOf(j));
        event.setCalendarId(str);
        event.setDescription(string2);
        event.setStart(Long.valueOf(j2));
        event.setEnd(Long.valueOf(j3));
        event.setAllDay(z);
        event.setLocation(string4);
        event.setUrl(string5);
        event.setRecurrenceRule(parseRecurrenceRuleString(string3));
        event.setStartTimeZone(string6);
        event.setEndTimeZone(string7);
        event.setAvailability(availability);
        return event;
    }

    private final com.builttoroam.flutter_device_calendar.models.RecurrenceRule parseRecurrenceRuleString(String str) {
        DayOfWeek dayOfWeek;
        List<DayOfWeek> listK0 = null;
        if (str == null) {
            return null;
        }
        RecurrenceRule recurrenceRule = new RecurrenceRule(str);
        Freq freqF = recurrenceRule.f();
        int i = freqF == null ? -1 : WhenMappings.$EnumSwitchMapping$1[freqF.ordinal()];
        RecurrenceFrequency recurrenceFrequency = i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : RecurrenceFrequency.DAILY : RecurrenceFrequency.WEEKLY : RecurrenceFrequency.MONTHLY : RecurrenceFrequency.YEARLY;
        pn1.c(recurrenceFrequency);
        com.builttoroam.flutter_device_calendar.models.RecurrenceRule recurrenceRule2 = new com.builttoroam.flutter_device_calendar.models.RecurrenceRule(recurrenceFrequency);
        if (recurrenceRule.e() != null) {
            recurrenceRule2.setTotalOccurrences(recurrenceRule.e());
        }
        recurrenceRule2.setInterval(Integer.valueOf(recurrenceRule.g()));
        if (recurrenceRule.i() != null) {
            recurrenceRule2.setEndDate(Long.valueOf(recurrenceRule.i().d()));
        }
        Freq freqF2 = recurrenceRule.f();
        int i2 = freqF2 != null ? WhenMappings.$EnumSwitchMapping$1[freqF2.ordinal()] : -1;
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            List<RecurrenceRule.l> listC = recurrenceRule.c();
            if (listC != null) {
                ArrayList arrayList = new ArrayList();
                for (RecurrenceRule.l lVar : listC) {
                    DayOfWeek[] dayOfWeekArrValues = DayOfWeek.values();
                    int length = dayOfWeekArrValues.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            dayOfWeek = null;
                            break;
                        }
                        dayOfWeek = dayOfWeekArrValues[i3];
                        if (dayOfWeek.ordinal() == lVar.f24988b.ordinal()) {
                            break;
                        }
                        i3++;
                    }
                    if (dayOfWeek != null) {
                        arrayList.add(dayOfWeek);
                    }
                }
                listK0 = CollectionsKt___CollectionsKt.k0(arrayList);
            }
            recurrenceRule2.setDaysOfWeek(listK0);
        }
        String string = recurrenceRule.toString();
        pn1.e(string, "rfcRecurrenceRule.toString()");
        if (recurrenceRule.f() == Freq.MONTHLY || recurrenceRule.f() == Freq.YEARLY) {
            recurrenceRule2.setWeekOfMonth(convertCalendarPartToNumericValues(string, this.BYSETPOS_PART));
            if (recurrenceRule2.getWeekOfMonth() == null && recurrenceRule.c() != null) {
                List<RecurrenceRule.l> listC2 = recurrenceRule.c();
                pn1.e(listC2, "rfcRecurrenceRule.byDayPart");
                recurrenceRule2.setWeekOfMonth(Integer.valueOf(((RecurrenceRule.l) CollectionsKt___CollectionsKt.M(listC2)).f24987a));
            }
            recurrenceRule2.setDayOfMonth(convertCalendarPartToNumericValues(string, this.BYMONTHDAY_PART));
            if (recurrenceRule.f() == Freq.YEARLY) {
                recurrenceRule2.setMonthOfYear(convertCalendarPartToNumericValues(string, this.BYMONTH_PART));
            }
        }
        return recurrenceRule2;
    }

    private final Reminder parseReminderRow(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        return new Reminder(cursor.getInt(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final List<Attendee> retrieveAttendees(String str, ContentResolver contentResolver) throws IOException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = contentResolver != null ? contentResolver.query(CalendarContract.Attendees.CONTENT_URI, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getATTENDEE_PROJECTION(), "(event_id = " + str + ')', null, null) : null;
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            boolean z = false;
            if (cursor2 != null && cursor2.moveToFirst()) {
                z = true;
            }
            if (z) {
                do {
                    Attendee attendeeRow = parseAttendeeRow(cursorQuery);
                    if (attendeeRow != null) {
                        arrayList.add(attendeeRow);
                    }
                } while (cursor2.moveToNext());
            }
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return arrayList;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093 A[Catch: all -> 0x008d, Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:27:0x0084, B:35:0x0093, B:40:0x009f, B:42:0x00a3, B:44:0x00a9, B:46:0x00af), top: B:57:0x0084, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final com.builttoroam.flutter_device_calendar.models.Calendar retrieveCalendar(String str, MethodChannel.Result result, boolean z) {
        Cursor cursorQuery;
        Cursor cursor;
        if (z || arePermissionsGranted()) {
            Long lK = o.k(str);
            if (lK == null) {
                if (!z) {
                    finishWithError(ErrorCodes.INVALID_ARGUMENT, ErrorMessages.CALENDAR_ID_INVALID_ARGUMENT_NOT_A_NUMBER_MESSAGE, result);
                }
                return null;
            }
            Context context = this._context;
            ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
            Uri uri = CalendarContract.Calendars.CONTENT_URI;
            pn1.e(uri, "CONTENT_URI");
            if (atLeastAPI(17)) {
                if (contentResolver != null) {
                    cursorQuery = contentResolver.query(ContentUris.withAppendedId(uri, lK.longValue()), com.builttoroam.flutter_device_calendar.common.Constants.Companion.getCALENDAR_PROJECTION(), null, null, null);
                    cursor = cursorQuery;
                }
                cursor = null;
            } else {
                if (contentResolver != null) {
                    cursorQuery = contentResolver.query(ContentUris.withAppendedId(uri, lK.longValue()), com.builttoroam.flutter_device_calendar.common.Constants.Companion.getCALENDAR_PROJECTION_OLDER_API(), null, null, null);
                    cursor = cursorQuery;
                }
                cursor = null;
            }
            boolean z2 = false;
            try {
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            z2 = true;
                        }
                        if (!z2) {
                            com.builttoroam.flutter_device_calendar.models.Calendar calendarRow = parseCalendarRow(cursor);
                            if (z) {
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return calendarRow;
                            }
                            sb1 sb1Var = this._gson;
                            finishWithSuccess(sb1Var != null ? sb1Var.r(calendarRow) : null, result);
                        } else if (!z) {
                            finishWithError(ErrorCodes.NOT_FOUND, "The calendar with the ID " + str + " could not be found", result);
                        }
                    } catch (Exception e) {
                        finishWithError(ErrorCodes.GENERIC_ERROR, e.getMessage(), result);
                        if (cursor != null) {
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } else {
                    if (!z2) {
                    }
                    if (cursor != null) {
                    }
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } else {
            requestPermissions(new CalendarMethodsParametersCacheModel(result, this.RETRIEVE_CALENDAR_REQUEST_CODE, str, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, null));
        }
        return null;
    }

    static /* synthetic */ com.builttoroam.flutter_device_calendar.models.Calendar retrieveCalendar$default(CalendarDelegate calendarDelegate, String str, MethodChannel.Result result, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return calendarDelegate.retrieveCalendar(str, result, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final List<Reminder> retrieveReminders(String str, ContentResolver contentResolver) throws IOException {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = contentResolver != null ? contentResolver.query(CalendarContract.Reminders.CONTENT_URI, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getREMINDER_PROJECTION(), "(event_id = " + str + ')', null, null) : null;
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            boolean z = false;
            if (cursor2 != null && cursor2.moveToFirst()) {
                z = true;
            }
            if (z) {
                do {
                    Reminder reminderRow = parseReminderRow(cursorQuery);
                    if (reminderRow != null) {
                        arrayList.add(reminderRow);
                    }
                } while (cursor2.moveToNext());
            }
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return arrayList;
        } finally {
        }
    }

    public final void createCalendar(String str, String str2, String str3, MethodChannel.Result result) {
        pn1.f(str, "calendarName");
        pn1.f(str3, "localAccountName");
        pn1.f(result, "pendingChannelResult");
        Context context = this._context;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        Uri uriBuild = CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", RequestConstant.TRUE).appendQueryParameter("account_name", str3).appendQueryParameter("account_type", "LOCAL").build();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", str);
        contentValues.put("calendar_displayName", str);
        contentValues.put("account_name", str3);
        contentValues.put("account_type", "LOCAL");
        contentValues.put("calendar_access_level", (Integer) 700);
        contentValues.put("calendar_color", Integer.valueOf(Color.parseColor(kotlin.text.p.v(str2 == null ? "0xFFFF0000" : str2, "0x", "#", false, 4, null))));
        contentValues.put("ownerAccount", str3);
        contentValues.put("calendar_timezone", Calendar.getInstance().getTimeZone().getID());
        Uri uriInsert = contentResolver != null ? contentResolver.insert(uriBuild, contentValues) : null;
        String lastPathSegment = uriInsert != null ? uriInsert.getLastPathSegment() : null;
        pn1.c(lastPathSegment);
        finishWithSuccess(String.valueOf(Long.parseLong(lastPathSegment)), result);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Long] */
    public final void createOrUpdateEvent(String str, Event event, MethodChannel.Result result) {
        wp1 wp1VarB;
        pn1.f(str, "calendarId");
        pn1.f(result, "pendingChannelResult");
        if (!arePermissionsGranted()) {
            CalendarMethodsParametersCacheModel calendarMethodsParametersCacheModel = new CalendarMethodsParametersCacheModel(result, this.CREATE_OR_UPDATE_EVENT_REQUEST_CODE, str, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, null);
            calendarMethodsParametersCacheModel.setEvent(event);
            requestPermissions(calendarMethodsParametersCacheModel);
            return;
        }
        if (event == null) {
            finishWithError(ErrorCodes.GENERIC_ERROR, ErrorMessages.CREATE_EVENT_ARGUMENTS_NOT_VALID_MESSAGE, result);
            return;
        }
        if (retrieveCalendar(str, result, true) == null) {
            finishWithError(ErrorCodes.NOT_FOUND, "Couldn't retrieve the Calendar with ID " + str, result);
            return;
        }
        Context context = this._context;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        ContentValues contentValuesBuildEventContentValues = buildEventContentValues(event, str);
        CalendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1 calendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1 = new CalendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1(a50.c0, this, result);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String eventId = event.getEventId();
        T tK = eventId != null ? o.k(eventId) : 0;
        ref$ObjectRef.element = tK;
        if (tK == 0) {
            Uri uriInsert = contentResolver != null ? contentResolver.insert(CalendarContract.Events.CONTENT_URI, contentValuesBuildEventContentValues) : null;
            String lastPathSegment = uriInsert != null ? uriInsert.getLastPathSegment() : null;
            pn1.c(lastPathSegment);
            ref$ObjectRef.element = Long.valueOf(Long.parseLong(lastPathSegment));
            wp1VarB = lq.b(wa1.f27337a, jj0.b().plus(calendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1), null, new AnonymousClass1(event, ref$ObjectRef, contentResolver, null), 2, null);
        } else {
            wp1VarB = lq.b(wa1.f27337a, jj0.b().plus(calendarDelegate$createOrUpdateEvent$$inlined$CoroutineExceptionHandler$1), null, new AnonymousClass2(contentResolver, ref$ObjectRef, contentValuesBuildEventContentValues, this, event, null), 2, null);
        }
        wp1VarB.D(new AnonymousClass3(ref$ObjectRef, result));
    }

    public final com.builttoroam.flutter_device_calendar.models.Calendar deleteCalendar(String str, MethodChannel.Result result, boolean z) {
        pn1.f(str, "calendarId");
        pn1.f(result, "pendingChannelResult");
        if (z || arePermissionsGranted()) {
            Long lK = o.k(str);
            if (lK == null) {
                if (!z) {
                    finishWithError(ErrorCodes.INVALID_ARGUMENT, ErrorMessages.CALENDAR_ID_INVALID_ARGUMENT_NOT_A_NUMBER_MESSAGE, result);
                }
                return null;
            }
            Context context = this._context;
            ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
            if (retrieveCalendar(str, result, true) != null) {
                Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Calendars.CONTENT_URI, lK.longValue());
                pn1.e(uriWithAppendedId, "withAppendedId(CalendarC…NT_URI, calendarIdNumber)");
                finishWithSuccess(Boolean.valueOf((contentResolver != null ? contentResolver.delete(uriWithAppendedId, null, null) : 0) > 0), result);
            } else if (!z) {
                finishWithError(ErrorCodes.NOT_FOUND, "The calendar with the ID " + str + " could not be found", result);
            }
        } else {
            requestPermissions(new CalendarMethodsParametersCacheModel(result, this.DELETE_CALENDAR_REQUEST_CODE, str, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, null));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deleteEvent(String str, String str2, MethodChannel.Result result, Long l, Long l2, Boolean bool) {
        Cursor cursor;
        RecurrenceRule recurrenceRule;
        pn1.f(str, "calendarId");
        pn1.f(str2, "eventId");
        pn1.f(result, "pendingChannelResult");
        if (!arePermissionsGranted()) {
            CalendarMethodsParametersCacheModel calendarMethodsParametersCacheModel = new CalendarMethodsParametersCacheModel(result, this.DELETE_EVENT_REQUEST_CODE, str, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, null);
            calendarMethodsParametersCacheModel.setEventId(str2);
            requestPermissions(calendarMethodsParametersCacheModel);
            return;
        }
        int i = 1;
        com.builttoroam.flutter_device_calendar.models.Calendar calendarRetrieveCalendar = retrieveCalendar(str, result, true);
        if (calendarRetrieveCalendar == null) {
            finishWithError(ErrorCodes.NOT_FOUND, "The calendar with the ID " + str + " could not be found", result);
            return;
        }
        if (calendarRetrieveCalendar.isReadOnly()) {
            finishWithError(ErrorCodes.NOT_ALLOWED, "Calendar with ID " + str + " is read-only", result);
            return;
        }
        Long lK = o.k(str2);
        if (lK == null) {
            finishWithError(ErrorCodes.INVALID_ARGUMENT, ErrorMessages.EVENT_ID_CANNOT_BE_NULL_ON_DELETION_MESSAGE, result);
            return;
        }
        Context context = this._context;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        if (l == null && l2 == null && bool == null) {
            Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, lK.longValue());
            pn1.e(uriWithAppendedId, "withAppendedId(Events.CONTENT_URI, eventIdNumber)");
            finishWithSuccess(Boolean.valueOf((contentResolver != null ? contentResolver.delete(uriWithAppendedId, null, null) : 0) > 0), result);
            return;
        }
        pn1.c(bool);
        if (!bool.booleanValue()) {
            Uri uriWithAppendedId2 = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_EXCEPTION_URI, lK.longValue());
            pn1.e(uriWithAppendedId2, "withAppendedId(Events.CO…PTION_URI, eventIdNumber)");
            ContentValues contentValues = new ContentValues();
            String[] event_instance_deletion = com.builttoroam.flutter_device_calendar.common.Constants.Companion.getEVENT_INSTANCE_DELETION();
            pn1.c(l);
            long jLongValue = l.longValue();
            pn1.c(l2);
            Cursor cursorQuery = CalendarContract.Instances.query(contentResolver, event_instance_deletion, jLongValue, l2.longValue());
            while (cursorQuery.moveToNext()) {
                if (lK.longValue() == cursorQuery.getLong(0)) {
                    contentValues.put("originalInstanceTime", Long.valueOf(cursorQuery.getLong(3)));
                    contentValues.put("eventStatus", (Integer) 2);
                }
            }
            Uri uriInsert = contentResolver != null ? contentResolver.insert(uriWithAppendedId2, contentValues) : null;
            cursorQuery.close();
            finishWithSuccess(Boolean.valueOf(uriInsert != null), result);
            return;
        }
        Uri uriWithAppendedId3 = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, lK.longValue());
        pn1.e(uriWithAppendedId3, "withAppendedId(Events.CONTENT_URI, eventIdNumber)");
        ContentValues contentValues2 = new ContentValues();
        String[] event_instance_deletion2 = com.builttoroam.flutter_device_calendar.common.Constants.Companion.getEVENT_INSTANCE_DELETION();
        pn1.c(l);
        long jLongValue2 = l.longValue();
        pn1.c(l2);
        Cursor cursorQuery2 = CalendarContract.Instances.query(contentResolver, event_instance_deletion2, jLongValue2, l2.longValue());
        while (cursorQuery2.moveToNext()) {
            if (lK.longValue() == cursorQuery2.getLong(0)) {
                RecurrenceRule recurrenceRule2 = new RecurrenceRule(cursorQuery2.getString(i));
                long j = cursorQuery2.getLong(2);
                if (j <= 0 || recurrenceRule2.e() == null) {
                    cursor = cursorQuery2;
                    recurrenceRule = recurrenceRule2;
                    Cursor cursorQuery3 = CalendarContract.Instances.query(contentResolver, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getEVENT_INSTANCE_DELETION(), l.longValue() - 31449600000L, l.longValue() - 1);
                    Long lValueOf = null;
                    while (cursorQuery3.moveToNext()) {
                        if (lK.longValue() == cursorQuery3.getLong(0)) {
                            lValueOf = Long.valueOf(cursorQuery3.getLong(4));
                        }
                    }
                    if (lValueOf != null) {
                        recurrenceRule.o(new z80(lValueOf.longValue()));
                    } else {
                        recurrenceRule.o(new z80(l.longValue() - 1));
                    }
                    cursorQuery3.close();
                    contentValues2.put("rrule", recurrenceRule.toString());
                    if (contentResolver != null) {
                        contentResolver.update(uriWithAppendedId3, contentValues2, null, null);
                    }
                    finishWithSuccess(Boolean.TRUE, result);
                    cursorQuery2 = cursor;
                    i = 1;
                } else {
                    Integer numE = recurrenceRule2.e();
                    pn1.e(numE, "newRule.count");
                    if (numE.intValue() > 0) {
                        cursor = cursorQuery2;
                        Cursor cursorQuery4 = CalendarContract.Instances.query(contentResolver, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getEVENT_INSTANCE_DELETION(), l.longValue(), j);
                        while (cursorQuery4.moveToNext()) {
                            if (lK.longValue() == cursorQuery4.getLong(0)) {
                                recurrenceRule2.m(recurrenceRule2.e().intValue() - 1);
                            }
                        }
                        cursorQuery4.close();
                        recurrenceRule = recurrenceRule2;
                    }
                    contentValues2.put("rrule", recurrenceRule.toString());
                    if (contentResolver != null) {
                    }
                    finishWithSuccess(Boolean.TRUE, result);
                    cursorQuery2 = cursor;
                    i = 1;
                }
            }
        }
        cursorQuery2.close();
    }

    public final void hasPermissions(MethodChannel.Result result) {
        pn1.f(result, "pendingChannelResult");
        finishWithSuccess(Boolean.valueOf(arePermissionsGranted()), result);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        CalendarMethodsParametersCacheModel calendarMethodsParametersCacheModel;
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        boolean z = ((iArr.length == 0) ^ true) && iArr[0] == 0;
        if (!this._cachedParametersMap.containsKey(Integer.valueOf(i)) || (calendarMethodsParametersCacheModel = this._cachedParametersMap.get(Integer.valueOf(i))) == null) {
            return false;
        }
        try {
            if (!z) {
                finishWithError(ErrorCodes.NOT_AUTHORIZED, ErrorMessages.NOT_AUTHORIZED_MESSAGE, calendarMethodsParametersCacheModel.getPendingChannelResult());
                return false;
            }
            int calendarDelegateMethodCode = calendarMethodsParametersCacheModel.getCalendarDelegateMethodCode();
            if (calendarDelegateMethodCode == this.RETRIEVE_CALENDARS_REQUEST_CODE) {
                retrieveCalendars(calendarMethodsParametersCacheModel.getPendingChannelResult());
            } else if (calendarDelegateMethodCode == this.RETRIEVE_EVENTS_REQUEST_CODE) {
                retrieveEvents(calendarMethodsParametersCacheModel.getCalendarId(), calendarMethodsParametersCacheModel.getCalendarEventsStartDate(), calendarMethodsParametersCacheModel.getCalendarEventsEndDate(), calendarMethodsParametersCacheModel.getCalendarEventsIds(), calendarMethodsParametersCacheModel.getPendingChannelResult());
            } else if (calendarDelegateMethodCode == this.RETRIEVE_CALENDAR_REQUEST_CODE) {
                retrieveCalendar$default(this, calendarMethodsParametersCacheModel.getCalendarId(), calendarMethodsParametersCacheModel.getPendingChannelResult(), false, 4, null);
            } else if (calendarDelegateMethodCode == this.CREATE_OR_UPDATE_EVENT_REQUEST_CODE) {
                createOrUpdateEvent(calendarMethodsParametersCacheModel.getCalendarId(), calendarMethodsParametersCacheModel.getEvent(), calendarMethodsParametersCacheModel.getPendingChannelResult());
            } else if (calendarDelegateMethodCode == this.DELETE_EVENT_REQUEST_CODE) {
                deleteEvent$default(this, calendarMethodsParametersCacheModel.getCalendarId(), calendarMethodsParametersCacheModel.getEventId(), calendarMethodsParametersCacheModel.getPendingChannelResult(), null, null, null, 56, null);
            } else if (calendarDelegateMethodCode == this.REQUEST_PERMISSIONS_REQUEST_CODE) {
                finishWithSuccess(Boolean.valueOf(z), calendarMethodsParametersCacheModel.getPendingChannelResult());
            } else if (calendarDelegateMethodCode == this.DELETE_CALENDAR_REQUEST_CODE) {
                deleteCalendar$default(this, calendarMethodsParametersCacheModel.getCalendarId(), calendarMethodsParametersCacheModel.getPendingChannelResult(), false, 4, null);
            }
            return true;
        } finally {
            this._cachedParametersMap.remove(Integer.valueOf(calendarMethodsParametersCacheModel.getCalendarDelegateMethodCode()));
        }
    }

    public final void requestPermissions(MethodChannel.Result result) {
        pn1.f(result, "pendingChannelResult");
        if (arePermissionsGranted()) {
            finishWithSuccess(Boolean.TRUE, result);
        } else {
            requestPermissions(new CalendarMethodsParametersCacheModel(result, this.REQUEST_PERMISSIONS_REQUEST_CODE, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    @SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void retrieveCalendars(MethodChannel.Result result) {
        Cursor cursorQuery;
        pn1.f(result, "pendingChannelResult");
        if (!arePermissionsGranted()) {
            requestPermissions(new CalendarMethodsParametersCacheModel(result, this.RETRIEVE_CALENDARS_REQUEST_CODE, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, null));
            return;
        }
        Context context = this._context;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        Uri uri = CalendarContract.Calendars.CONTENT_URI;
        pn1.e(uri, "CONTENT_URI");
        if (atLeastAPI(17)) {
            cursorQuery = contentResolver != null ? contentResolver.query(uri, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getCALENDAR_PROJECTION(), null, null, null) : null;
        } else if (contentResolver != null) {
            cursorQuery = contentResolver.query(uri, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getCALENDAR_PROJECTION_OLDER_API(), null, null, null);
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean z = false;
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToNext()) {
                            z = true;
                        }
                    } catch (Exception e) {
                        finishWithError(ErrorCodes.GENERIC_ERROR, e.getMessage(), result);
                        if (cursorQuery == null) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (!z) {
                break;
            }
            com.builttoroam.flutter_device_calendar.models.Calendar calendarRow = parseCalendarRow(cursorQuery);
            if (calendarRow != null) {
                arrayList.add(calendarRow);
            }
        }
        sb1 sb1Var = this._gson;
        finishWithSuccess(sb1Var != null ? sb1Var.r(arrayList) : null, result);
        if (cursorQuery == null) {
            return;
        }
        cursorQuery.close();
    }

    public final void retrieveEvents(String str, Long l, Long l2, List<String> list, MethodChannel.Result result) {
        String str2;
        pn1.f(str, "calendarId");
        pn1.f(list, "eventIds");
        pn1.f(result, "pendingChannelResult");
        if (l == null && l2 == null && list.isEmpty()) {
            finishWithError(ErrorCodes.INVALID_ARGUMENT, ErrorMessages.RETRIEVE_EVENTS_ARGUMENTS_NOT_VALID_MESSAGE, result);
            return;
        }
        if (!arePermissionsGranted()) {
            requestPermissions(new CalendarMethodsParametersCacheModel(result, this.RETRIEVE_EVENTS_REQUEST_CODE, str, l, l2, null, null, null, 224, null));
            return;
        }
        if (retrieveCalendar(str, result, true) == null) {
            finishWithError(ErrorCodes.NOT_FOUND, "Couldn't retrieve the Calendar with ID " + str, result);
            return;
        }
        Context context = this._context;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        Uri.Builder builderBuildUpon = CalendarContract.Instances.CONTENT_URI.buildUpon();
        ContentUris.appendId(builderBuildUpon, l != null ? l.longValue() : new Date(0L).getTime());
        ContentUris.appendId(builderBuildUpon, l2 != null ? l2.longValue() : new Date(LocationRequestCompat.PASSIVE_INTERVAL).getTime());
        Uri uriBuild = builderBuildUpon.build();
        String str3 = "(event_id IN (" + CollectionsKt___CollectionsKt.U(list, null, null, null, 0, null, null, 63, null) + "))";
        String str4 = ("(calendar_id = " + str + ')') + " AND (deleted != 1)";
        if (!list.isEmpty()) {
            str2 = str4 + " AND (" + str3 + ')';
        } else {
            str2 = str4;
        }
        Cursor cursorQuery = contentResolver != null ? contentResolver.query(uriBuild, com.builttoroam.flutter_device_calendar.common.Constants.Companion.getEVENT_PROJECTION(), str2, null, "dtstart DESC") : null;
        ArrayList arrayList = new ArrayList();
        lq.b(wa1.f27337a, jj0.b().plus(new CalendarDelegate$retrieveEvents$$inlined$CoroutineExceptionHandler$1(a50.c0, this, result)), null, new C07561(cursorQuery, this, str, arrayList, contentResolver, null), 2, null).D(new C07572(cursorQuery, this, arrayList, result));
    }

    private final void requestPermissions(CalendarMethodsParametersCacheModel calendarMethodsParametersCacheModel) {
        requestPermissions(generateUniqueRequestCodeAndCacheParameters(calendarMethodsParametersCacheModel));
    }

    private final void requestPermissions(int i) {
        if (atLeastAPI(23)) {
            ActivityPluginBinding activityPluginBinding = this._binding;
            pn1.c(activityPluginBinding);
            activityPluginBinding.getActivity().requestPermissions(new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}, i);
        }
    }
}
