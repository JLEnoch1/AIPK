package com.builttoroam.flutter_device_calendar;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.builttoroam.flutter_device_calendar.common.Constants;
import com.builttoroam.flutter_device_calendar.common.DayOfWeek;
import com.builttoroam.flutter_device_calendar.common.RecurrenceFrequency;
import com.builttoroam.flutter_device_calendar.models.Attendee;
import com.builttoroam.flutter_device_calendar.models.Availability;
import com.builttoroam.flutter_device_calendar.models.Event;
import com.builttoroam.flutter_device_calendar.models.RecurrenceRule;
import com.builttoroam.flutter_device_calendar.models.Reminder;
import defpackage.pn1;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.o;
import kotlin.collections.p;

/* JADX INFO: loaded from: classes2.dex */
public final class FlutterDeviceCalendarPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private CalendarDelegate _calendarDelegate;
    private Activity activity;
    private MethodChannel channel;
    private Context context;
    private final String REQUEST_PERMISSIONS_METHOD = "requestPermissions";
    private final String HAS_PERMISSIONS_METHOD = "hasPermissions";
    private final String RETRIEVE_CALENDARS_METHOD = "retrieveCalendars";
    private final String RETRIEVE_EVENTS_METHOD = "retrieveEvents";
    private final String DELETE_EVENT_METHOD = "deleteEvent";
    private final String DELETE_EVENT_INSTANCE_METHOD = "deleteEventInstance";
    private final String CREATE_OR_UPDATE_EVENT_METHOD = "createOrUpdateEvent";
    private final String CREATE_CALENDAR_METHOD = "createCalendar";
    private final String DELETE_CALENDAR_METHOD = "deleteCalendar";
    private final String CALENDAR_ID_ARGUMENT = "calendarId";
    private final String CALENDAR_NAME_ARGUMENT = "calendarName";
    private final String START_DATE_ARGUMENT = "startDate";
    private final String END_DATE_ARGUMENT = "endDate";
    private final String EVENT_IDS_ARGUMENT = "eventIds";
    private final String EVENT_ID_ARGUMENT = "eventId";
    private final String EVENT_TITLE_ARGUMENT = "eventTitle";
    private final String EVENT_LOCATION_ARGUMENT = "eventLocation";
    private final String EVENT_URL_ARGUMENT = "eventURL";
    private final String EVENT_DESCRIPTION_ARGUMENT = "eventDescription";
    private final String EVENT_ALL_DAY_ARGUMENT = "eventAllDay";
    private final String EVENT_START_DATE_ARGUMENT = "eventStartDate";
    private final String EVENT_END_DATE_ARGUMENT = "eventEndDate";
    private final String EVENT_START_TIMEZONE_ARGUMENT = "eventStartTimeZone";
    private final String EVENT_END_TIMEZONE_ARGUMENT = "eventEndTimeZone";
    private final String RECURRENCE_RULE_ARGUMENT = "recurrenceRule";
    private final String RECURRENCE_FREQUENCY_ARGUMENT = "recurrenceFrequency";
    private final String TOTAL_OCCURRENCES_ARGUMENT = "totalOccurrences";
    private final String INTERVAL_ARGUMENT = "interval";
    private final String DAYS_OF_WEEK_ARGUMENT = "daysOfWeek";
    private final String DAY_OF_MONTH_ARGUMENT = "dayOfMonth";
    private final String MONTH_OF_YEAR_ARGUMENT = "monthOfYear";
    private final String WEEK_OF_MONTH_ARGUMENT = "weekOfMonth";
    private final String ATTENDEES_ARGUMENT = "attendees";
    private final String EMAIL_ADDRESS_ARGUMENT = "emailAddress";
    private final String NAME_ARGUMENT = "name";
    private final String ROLE_ARGUMENT = "role";
    private final String REMINDERS_ARGUMENT = "reminders";
    private final String MINUTES_ARGUMENT = "minutes";
    private final String FOLLOWING_INSTANCES = "followingInstances";
    private final String CALENDAR_COLOR_ARGUMENT = "calendarColor";
    private final String LOCAL_ACCOUNT_NAME_ARGUMENT = "localAccountName";
    private final String EVENT_AVAILABILITY_ARGUMENT = "availability";

    private final Availability parseAvailability(String str) {
        if (str == null || pn1.a(str, Constants.AVAILABILITY_UNAVAILABLE)) {
            return null;
        }
        return Availability.valueOf(str);
    }

    private final Event parseEventArgs(MethodCall methodCall, String str) {
        Event event = new Event();
        event.setTitle((String) methodCall.argument(this.EVENT_TITLE_ARGUMENT));
        event.setCalendarId(str);
        event.setEventId((String) methodCall.argument(this.EVENT_ID_ARGUMENT));
        event.setDescription((String) methodCall.argument(this.EVENT_DESCRIPTION_ARGUMENT));
        Boolean bool = (Boolean) methodCall.argument(this.EVENT_ALL_DAY_ARGUMENT);
        event.setAllDay(bool == null ? false : bool.booleanValue());
        Object objArgument = methodCall.argument(this.EVENT_START_DATE_ARGUMENT);
        pn1.c(objArgument);
        event.setStart((Long) objArgument);
        Object objArgument2 = methodCall.argument(this.EVENT_END_DATE_ARGUMENT);
        pn1.c(objArgument2);
        event.setEnd((Long) objArgument2);
        event.setStartTimeZone((String) methodCall.argument(this.EVENT_START_TIMEZONE_ARGUMENT));
        event.setEndTimeZone((String) methodCall.argument(this.EVENT_END_TIMEZONE_ARGUMENT));
        event.setLocation((String) methodCall.argument(this.EVENT_LOCATION_ARGUMENT));
        event.setUrl((String) methodCall.argument(this.EVENT_URL_ARGUMENT));
        event.setAvailability(parseAvailability((String) methodCall.argument(this.EVENT_AVAILABILITY_ARGUMENT)));
        if (methodCall.hasArgument(this.RECURRENCE_RULE_ARGUMENT) && methodCall.argument(this.RECURRENCE_RULE_ARGUMENT) != null) {
            event.setRecurrenceRule(parseRecurrenceRuleArgs(methodCall));
        }
        if (methodCall.hasArgument(this.ATTENDEES_ARGUMENT) && methodCall.argument(this.ATTENDEES_ARGUMENT) != null) {
            event.setAttendees(new ArrayList());
            Object objArgument3 = methodCall.argument(this.ATTENDEES_ARGUMENT);
            pn1.c(objArgument3);
            for (Map map : (List) objArgument3) {
                List<Attendee> attendees = event.getAttendees();
                Object obj = map.get(this.EMAIL_ADDRESS_ARGUMENT);
                pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) map.get(this.NAME_ARGUMENT);
                Object obj2 = map.get(this.ROLE_ARGUMENT);
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                attendees.add(new Attendee((String) obj, str2, ((Integer) obj2).intValue(), null, null));
            }
        }
        if (methodCall.hasArgument(this.REMINDERS_ARGUMENT) && methodCall.argument(this.REMINDERS_ARGUMENT) != null) {
            event.setReminders(new ArrayList());
            Object objArgument4 = methodCall.argument(this.REMINDERS_ARGUMENT);
            pn1.c(objArgument4);
            for (Map map2 : (List) objArgument4) {
                List<Reminder> reminders = event.getReminders();
                Object obj3 = map2.get(this.MINUTES_ARGUMENT);
                pn1.d(obj3, "null cannot be cast to non-null type kotlin.Int");
                reminders.add(new Reminder(((Integer) obj3).intValue()));
            }
        }
        return event;
    }

    private final RecurrenceRule parseRecurrenceRuleArgs(MethodCall methodCall) {
        List listI0;
        Object objArgument = methodCall.argument(this.RECURRENCE_RULE_ARGUMENT);
        pn1.c(objArgument);
        Map map = (Map) objArgument;
        Object obj = map.get(this.RECURRENCE_FREQUENCY_ARGUMENT);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Int");
        RecurrenceRule recurrenceRule = new RecurrenceRule(RecurrenceFrequency.values()[((Integer) obj).intValue()]);
        if (map.containsKey(this.TOTAL_OCCURRENCES_ARGUMENT)) {
            Object obj2 = map.get(this.TOTAL_OCCURRENCES_ARGUMENT);
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Int");
            recurrenceRule.setTotalOccurrences((Integer) obj2);
        }
        if (map.containsKey(this.INTERVAL_ARGUMENT)) {
            Object obj3 = map.get(this.INTERVAL_ARGUMENT);
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.Int");
            recurrenceRule.setInterval((Integer) obj3);
        }
        if (map.containsKey(this.END_DATE_ARGUMENT)) {
            Object obj4 = map.get(this.END_DATE_ARGUMENT);
            pn1.d(obj4, "null cannot be cast to non-null type kotlin.Long");
            recurrenceRule.setEndDate((Long) obj4);
        }
        if (map.containsKey(this.DAYS_OF_WEEK_ARGUMENT)) {
            List list = (List) map.get(this.DAYS_OF_WEEK_ARGUMENT);
            List<DayOfWeek> listK0 = null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : list) {
                    if (obj5 instanceof Integer) {
                        arrayList.add(obj5);
                    }
                }
                listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
            } else {
                listI0 = null;
            }
            if (listI0 != null) {
                List list2 = listI0;
                ArrayList arrayList2 = new ArrayList(p.s(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(DayOfWeek.values()[((Number) it.next()).intValue()]);
                }
                listK0 = CollectionsKt___CollectionsKt.k0(arrayList2);
            }
            recurrenceRule.setDaysOfWeek(listK0);
        }
        if (map.containsKey(this.DAY_OF_MONTH_ARGUMENT)) {
            Object obj6 = map.get(this.DAY_OF_MONTH_ARGUMENT);
            pn1.d(obj6, "null cannot be cast to non-null type kotlin.Int");
            recurrenceRule.setDayOfMonth((Integer) obj6);
        }
        if (map.containsKey(this.MONTH_OF_YEAR_ARGUMENT)) {
            Object obj7 = map.get(this.MONTH_OF_YEAR_ARGUMENT);
            pn1.d(obj7, "null cannot be cast to non-null type kotlin.Int");
            recurrenceRule.setMonthOfYear((Integer) obj7);
        }
        if (map.containsKey(this.WEEK_OF_MONTH_ARGUMENT)) {
            Object obj8 = map.get(this.WEEK_OF_MONTH_ARGUMENT);
            pn1.d(obj8, "null cannot be cast to non-null type kotlin.Int");
            recurrenceRule.setWeekOfMonth((Integer) obj8);
        }
        return recurrenceRule;
    }

    private final /* synthetic */ <T> List<T> toListOf(Object obj) {
        List list = (List) obj;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            pn1.l(3, ExifInterface.GPS_DIRECTION_TRUE);
            if (t instanceof Object) {
                arrayList.add(t);
            }
        }
        return CollectionsKt___CollectionsKt.i0(arrayList);
    }

    private final /* synthetic */ <T> List<T> toMutableListOf(Object obj) {
        if (obj != null) {
            ArrayList arrayList = new ArrayList();
            for (T t : (List) obj) {
                pn1.l(3, ExifInterface.GPS_DIRECTION_TRUE);
                if (t instanceof Object) {
                    arrayList.add(t);
                }
            }
            List listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
            if (listI0 != null) {
                return CollectionsKt___CollectionsKt.k0(listI0);
            }
        }
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.activity = activityPluginBinding.getActivity();
        Context context = this.context;
        pn1.c(context);
        CalendarDelegate calendarDelegate = new CalendarDelegate(activityPluginBinding, context);
        this._calendarDelegate = calendarDelegate;
        activityPluginBinding.addRequestPermissionsResultListener(calendarDelegate);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        this.context = flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), FlutterDeviceCalendarPluginKt.CHANNEL_NAME);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.activity = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        CalendarDelegate calendarDelegate;
        CalendarDelegate calendarDelegate2;
        CalendarDelegate calendarDelegate3;
        CalendarDelegate calendarDelegate4;
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        String str = methodCall.method;
        CalendarDelegate calendarDelegate5 = null;
        if (pn1.a(str, this.REQUEST_PERMISSIONS_METHOD)) {
            CalendarDelegate calendarDelegate6 = this._calendarDelegate;
            if (calendarDelegate6 == null) {
                pn1.x("_calendarDelegate");
            } else {
                calendarDelegate5 = calendarDelegate6;
            }
            calendarDelegate5.requestPermissions(result);
            return;
        }
        if (pn1.a(str, this.HAS_PERMISSIONS_METHOD)) {
            CalendarDelegate calendarDelegate7 = this._calendarDelegate;
            if (calendarDelegate7 == null) {
                pn1.x("_calendarDelegate");
            } else {
                calendarDelegate5 = calendarDelegate7;
            }
            calendarDelegate5.hasPermissions(result);
            return;
        }
        if (pn1.a(str, this.RETRIEVE_CALENDARS_METHOD)) {
            CalendarDelegate calendarDelegate8 = this._calendarDelegate;
            if (calendarDelegate8 == null) {
                pn1.x("_calendarDelegate");
            } else {
                calendarDelegate5 = calendarDelegate8;
            }
            calendarDelegate5.retrieveCalendars(result);
            return;
        }
        if (pn1.a(str, this.RETRIEVE_EVENTS_METHOD)) {
            String str2 = (String) methodCall.argument(this.CALENDAR_ID_ARGUMENT);
            Long l = (Long) methodCall.argument(this.START_DATE_ARGUMENT);
            Long l2 = (Long) methodCall.argument(this.END_DATE_ARGUMENT);
            List<String> listJ = (List) methodCall.argument(this.EVENT_IDS_ARGUMENT);
            if (listJ == null) {
                listJ = o.j();
            }
            List<String> list = listJ;
            CalendarDelegate calendarDelegate9 = this._calendarDelegate;
            if (calendarDelegate9 == null) {
                pn1.x("_calendarDelegate");
                calendarDelegate4 = null;
            } else {
                calendarDelegate4 = calendarDelegate9;
            }
            pn1.c(str2);
            calendarDelegate4.retrieveEvents(str2, l, l2, list, result);
            return;
        }
        if (pn1.a(str, this.CREATE_OR_UPDATE_EVENT_METHOD)) {
            String str3 = (String) methodCall.argument(this.CALENDAR_ID_ARGUMENT);
            Event eventArgs = parseEventArgs(methodCall, str3);
            CalendarDelegate calendarDelegate10 = this._calendarDelegate;
            if (calendarDelegate10 == null) {
                pn1.x("_calendarDelegate");
            } else {
                calendarDelegate5 = calendarDelegate10;
            }
            pn1.c(str3);
            calendarDelegate5.createOrUpdateEvent(str3, eventArgs, result);
            return;
        }
        if (pn1.a(str, this.DELETE_EVENT_METHOD)) {
            String str4 = (String) methodCall.argument(this.CALENDAR_ID_ARGUMENT);
            String str5 = (String) methodCall.argument(this.EVENT_ID_ARGUMENT);
            CalendarDelegate calendarDelegate11 = this._calendarDelegate;
            if (calendarDelegate11 == null) {
                pn1.x("_calendarDelegate");
                calendarDelegate3 = null;
            } else {
                calendarDelegate3 = calendarDelegate11;
            }
            pn1.c(str4);
            pn1.c(str5);
            CalendarDelegate.deleteEvent$default(calendarDelegate3, str4, str5, result, null, null, null, 56, null);
            return;
        }
        if (pn1.a(str, this.DELETE_EVENT_INSTANCE_METHOD)) {
            String str6 = (String) methodCall.argument(this.CALENDAR_ID_ARGUMENT);
            String str7 = (String) methodCall.argument(this.EVENT_ID_ARGUMENT);
            Long l3 = (Long) methodCall.argument(this.EVENT_START_DATE_ARGUMENT);
            Long l4 = (Long) methodCall.argument(this.EVENT_END_DATE_ARGUMENT);
            Boolean bool = (Boolean) methodCall.argument(this.FOLLOWING_INSTANCES);
            CalendarDelegate calendarDelegate12 = this._calendarDelegate;
            if (calendarDelegate12 == null) {
                pn1.x("_calendarDelegate");
                calendarDelegate2 = null;
            } else {
                calendarDelegate2 = calendarDelegate12;
            }
            pn1.c(str6);
            pn1.c(str7);
            calendarDelegate2.deleteEvent(str6, str7, result, l3, l4, bool);
            return;
        }
        if (pn1.a(str, this.CREATE_CALENDAR_METHOD)) {
            String str8 = (String) methodCall.argument(this.CALENDAR_NAME_ARGUMENT);
            String str9 = (String) methodCall.argument(this.CALENDAR_COLOR_ARGUMENT);
            String str10 = (String) methodCall.argument(this.LOCAL_ACCOUNT_NAME_ARGUMENT);
            CalendarDelegate calendarDelegate13 = this._calendarDelegate;
            if (calendarDelegate13 == null) {
                pn1.x("_calendarDelegate");
            } else {
                calendarDelegate5 = calendarDelegate13;
            }
            pn1.c(str8);
            pn1.c(str10);
            calendarDelegate5.createCalendar(str8, str9, str10, result);
            return;
        }
        if (!pn1.a(str, this.DELETE_CALENDAR_METHOD)) {
            result.notImplemented();
            return;
        }
        String str11 = (String) methodCall.argument(this.CALENDAR_ID_ARGUMENT);
        CalendarDelegate calendarDelegate14 = this._calendarDelegate;
        if (calendarDelegate14 == null) {
            pn1.x("_calendarDelegate");
            calendarDelegate = null;
        } else {
            calendarDelegate = calendarDelegate14;
        }
        pn1.c(str11);
        CalendarDelegate.deleteCalendar$default(calendarDelegate, str11, result, false, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.activity = activityPluginBinding.getActivity();
        Context context = this.context;
        pn1.c(context);
        CalendarDelegate calendarDelegate = new CalendarDelegate(activityPluginBinding, context);
        this._calendarDelegate = calendarDelegate;
        activityPluginBinding.addRequestPermissionsResultListener(calendarDelegate);
    }
}
