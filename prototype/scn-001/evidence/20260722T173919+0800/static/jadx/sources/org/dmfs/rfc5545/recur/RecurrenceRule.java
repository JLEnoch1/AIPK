package org.dmfs.rfc5545.recur;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.ContainerUtils;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.i34;
import defpackage.z80;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.calendarmetrics.a;
import org.dmfs.rfc5545.recur.ByExpander;

/* JADX INFO: loaded from: classes4.dex */
public final class RecurrenceRule {
    private static final Set<Part> e;
    private static final Map<Set<Part>, Set<Part>> f;
    private static final Integer g;
    private static final String h;
    private static final org.dmfs.rfc5545.calendarmetrics.a i;
    private static final Skip j;
    private static final j<Void> k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RfcMode f24977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumMap<Part, Object> f24978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f24979c;
    private org.dmfs.rfc5545.calendarmetrics.a d;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FREQ' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class Part {
        private static final /* synthetic */ Part[] $VALUES;
        public static final Part BYDAY;
        public static final Part BYHOUR;
        public static final Part BYMINUTE;
        public static final Part BYMONTH;
        public static final Part BYMONTHDAY;
        public static final Part BYSECOND;
        public static final Part BYSETPOS;
        public static final Part BYWEEKNO;
        public static final Part BYYEARDAY;
        public static final Part COUNT;
        public static final Part FREQ;
        public static final Part INTERVAL;
        public static final Part RSCALE;
        public static final Part SKIP;
        public static final Part UNTIL;
        public static final Part WKST;
        public static final Part _BYDAY_FILTER;
        public static final Part _BYMONTHDAYSKIP;
        public static final Part _BYMONTHDAY_FILTER;
        public static final Part _BYMONTHSKIP;
        public static final Part _BYMONTH_FILTER;
        public static final Part _BYWEEKNO_FILTER;
        public static final Part _BYYEARDAY_FILTER;
        public static final Part _SANITY_FILTER;
        final j<?> converter;

        static {
            a aVar = null;
            Part part = new Part("FREQ", 0, new d(aVar)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.1
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new c0(recurrenceRule, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("FREQ doesn't have a filter.");
                }
            };
            FREQ = part;
            Part part2 = new Part("INTERVAL", 1, new e(1, Integer.MAX_VALUE)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.2
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    throw new UnsupportedOperationException("INTERVAL doesn't support expansion nor filtering");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new UnsupportedOperationException("INTERVAL doesn't have an iterator.");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("INTERVAL doesn't have a filter.");
                }
            };
            INTERVAL = part2;
            Part part3 = new Part("RSCALE", 2, new h(aVar)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.3
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    throw new UnsupportedOperationException("RSCALE doesn't support expansion nor filtering");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("RSCALE doesn't have an expander.");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("RSCALE doesn't have a filter.");
                }
            };
            RSCALE = part3;
            Part part4 = new Part("WKST", 3, new k(aVar)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.4
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    throw new UnsupportedOperationException("WKST doesn't support expansion nor filtering.");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new UnsupportedOperationException("WKST doesn't have an iterator.");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("WKST doesn't have a filter.");
                }
            };
            WKST = part4;
            Part part5 = new Part("BYMONTH", 4, new f(new g(aVar))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.5
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return recurrenceRule.f() == Freq.YEARLY;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new p(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return (recurrenceRule.f() == Freq.WEEKLY && (recurrenceRule.j(Part.BYDAY) || recurrenceRule.j(Part.BYMONTHDAY) || recurrenceRule.j(Part.BYYEARDAY))) ? new q(recurrenceRule, aVar2) : new i0(recurrenceRule);
                }
            };
            BYMONTH = part5;
            Part part6 = new Part("_BYMONTHSKIP", 5, RecurrenceRule.k) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.6
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) throws UnsupportedOperationException {
                    return new r(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("_BYMONTHSKIP doesn't support  filtering");
                }
            };
            _BYMONTHSKIP = part6;
            Part part7 = new Part("BYWEEKNO", 6, new f(new e(-53, 53).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.7
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    ByExpander.Scope scope = recurrenceRule.j(Part.BYMONTH) ? ByExpander.Scope.MONTHLY : ByExpander.Scope.YEARLY;
                    boolean z = scope == ByExpander.Scope.MONTHLY && (recurrenceRule.j(Part.BYDAY) || recurrenceRule.j(Part.BYMONTHDAY) || recurrenceRule.j(Part.BYYEARDAY));
                    int i = b.f24980a[scope.ordinal()];
                    if (i == 1) {
                        return z ? new x(recurrenceRule, f0Var, aVar2, j) : new w(recurrenceRule, f0Var, aVar2, j);
                    }
                    if (i == 2) {
                        return new y(recurrenceRule, f0Var, aVar2, j);
                    }
                    throw new Error("Illegal scope");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return null;
                }
            };
            BYWEEKNO = part7;
            Part part8 = new Part("BYYEARDAY", 7, new f(new e(-366, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.8
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    Freq freqF = recurrenceRule.f();
                    return freqF == Freq.YEARLY || freqF == Freq.MONTHLY || freqF == Freq.WEEKLY;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new a0(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new z(recurrenceRule, aVar2);
                }
            };
            BYYEARDAY = part8;
            Part part9 = new Part("BYMONTHDAY", 8, new f(new e(-31, 31).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.9
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    Freq freqF = recurrenceRule.f();
                    return (freqF == Freq.YEARLY || freqF == Freq.MONTHLY || freqF == Freq.WEEKLY) && !recurrenceRule.j(Part.BYYEARDAY);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    int i = b.f24980a[((recurrenceRule.j(Part.BYWEEKNO) || recurrenceRule.f() == Freq.WEEKLY) ? (recurrenceRule.j(Part.BYMONTH) || recurrenceRule.f() == Freq.MONTHLY) ? ByExpander.Scope.WEEKLY_AND_MONTHLY : ByExpander.Scope.WEEKLY : ByExpander.Scope.MONTHLY).ordinal()];
                    if (i == 1) {
                        return new org.dmfs.rfc5545.recur.l(recurrenceRule, f0Var, aVar2, j);
                    }
                    if (i == 3) {
                        return new o(recurrenceRule, f0Var, aVar2, j);
                    }
                    if (i == 4) {
                        return new n(recurrenceRule, f0Var, aVar2, j);
                    }
                    throw new Error("Illegal Scope");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.k(recurrenceRule, aVar2);
                }
            };
            BYMONTHDAY = part9;
            Part part10 = new Part("_BYMONTHDAYSKIP", 9, RecurrenceRule.k) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.10
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.m(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("_BYMONTHDAYSKIP doesn't support filtering");
                }
            };
            _BYMONTHDAYSKIP = part10;
            Part part11 = new Part("BYDAY", 10, new f(new m(aVar))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.11
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    Freq freqF = recurrenceRule.f();
                    return !((freqF != Freq.YEARLY && freqF != Freq.MONTHLY) || recurrenceRule.j(Part.BYYEARDAY) || recurrenceRule.j(Part.BYMONTHDAY)) || freqF == Freq.WEEKLY;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    boolean zJ = recurrenceRule.j(Part.BYMONTH);
                    Freq freqF = recurrenceRule.f();
                    int i = b.f24980a[((recurrenceRule.j(Part.BYWEEKNO) || freqF == Freq.WEEKLY) ? (zJ || freqF == Freq.MONTHLY) ? ByExpander.Scope.WEEKLY_AND_MONTHLY : ByExpander.Scope.WEEKLY : (zJ || freqF == Freq.MONTHLY) ? ByExpander.Scope.MONTHLY : ByExpander.Scope.YEARLY).ordinal()];
                    if (i == 1) {
                        return new org.dmfs.rfc5545.recur.b(recurrenceRule, f0Var, aVar2, j);
                    }
                    if (i == 2) {
                        return new org.dmfs.rfc5545.recur.e(recurrenceRule, f0Var, aVar2, j);
                    }
                    if (i == 3) {
                        return new org.dmfs.rfc5545.recur.d(recurrenceRule, f0Var, aVar2, j);
                    }
                    if (i == 4) {
                        return new org.dmfs.rfc5545.recur.c(recurrenceRule, f0Var, aVar2, j);
                    }
                    throw new Error("Illegal scope");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.a(recurrenceRule, aVar2);
                }
            };
            BYDAY = part11;
            Part part12 = new Part("_BYMONTH_FILTER", 11, new f(new g(aVar))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.12
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return false;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new Error("Unexpected expander request");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new i0(recurrenceRule);
                }
            };
            _BYMONTH_FILTER = part12;
            Part part13 = new Part("_BYWEEKNO_FILTER", 12, new f(new e(-53, 53).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.13
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return false;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new Error("Unexpected Expansion request");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new v(recurrenceRule, aVar2);
                }
            };
            _BYWEEKNO_FILTER = part13;
            Part part14 = new Part("_BYYEARDAY_FILTER", 13, new f(new e(-366, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.14
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return false;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new Error("Unexpected expander request");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new z(recurrenceRule, aVar2);
                }
            };
            _BYYEARDAY_FILTER = part14;
            Part part15 = new Part("_BYMONTHDAY_FILTER", 14, new f(new e(-31, 31).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.15
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return false;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new Error("This filter does not expand.");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.k(recurrenceRule, aVar2);
                }
            };
            _BYMONTHDAY_FILTER = part15;
            Part part16 = new Part("_BYDAY_FILTER", 15, new f(new m(null))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.16
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return false;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    throw new Error("Unexpected expansion request");
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.a(recurrenceRule, aVar2);
                }
            };
            _BYDAY_FILTER = part16;
            Part part17 = new Part("BYHOUR", 16, new f(new e(0, 23))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.17
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    Freq freqF = recurrenceRule.f();
                    return (freqF == Freq.SECONDLY || freqF == Freq.MINUTELY || freqF == Freq.HOURLY) ? false : true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new org.dmfs.rfc5545.recur.g(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.h(recurrenceRule);
                }
            };
            BYHOUR = part17;
            Part part18 = new Part("BYMINUTE", 17, new f(new e(0, 59))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.18
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    Freq freqF = recurrenceRule.f();
                    return (freqF == Freq.SECONDLY || freqF == Freq.MINUTELY) ? false : true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new org.dmfs.rfc5545.recur.i(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new org.dmfs.rfc5545.recur.j(recurrenceRule);
                }
            };
            BYMINUTE = part18;
            Part part19 = new Part("BYSECOND", 18, new f(new e(0, 60))) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.19
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return recurrenceRule.f() != Freq.SECONDLY;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new s(recurrenceRule, f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    return new t(recurrenceRule);
                }
            };
            BYSECOND = part19;
            Part part20 = new Part("SKIP", 19, new i(null)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.20
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    if (recurrenceRule.f() == Freq.YEARLY && recurrenceRule.h() == Skip.FORWARD) {
                        return new h0(recurrenceRule, f0Var, aVar2);
                    }
                    return null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("SKIP doesn't support  filtering");
                }
            };
            SKIP = part20;
            Part part21 = new Part("_SANITY_FILTER", 20, RecurrenceRule.k) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.21
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) throws UnsupportedOperationException {
                    return new g0(f0Var, aVar2, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("_SANITY doesn't support filtering");
                }
            };
            _SANITY_FILTER = part21;
            Part part22 = new Part("BYSETPOS", 21, new f(new e(-500, 500).c())) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.22
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new u(recurrenceRule, f0Var, j);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("BYSETPOS doesn't support  filtering");
                }
            };
            BYSETPOS = part22;
            Part part23 = new Part("UNTIL", 22, new c(null)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.23
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new j0(recurrenceRule, f0Var, aVar2, timeZone);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("UNTIL doesn't support filtering");
                }
            };
            UNTIL = part23;
            Part part24 = new Part("COUNT", 23, new e(1, Integer.MAX_VALUE)) { // from class: org.dmfs.rfc5545.recur.RecurrenceRule.Part.24
                {
                    a aVar2 = null;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                boolean expands(RecurrenceRule recurrenceRule) {
                    return true;
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar2, long j, TimeZone timeZone) {
                    return new b0(recurrenceRule, f0Var);
                }

                @Override // org.dmfs.rfc5545.recur.RecurrenceRule.Part
                org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar2) throws UnsupportedOperationException {
                    throw new UnsupportedOperationException("COUNT doesn't support  filtering");
                }
            };
            COUNT = part24;
            $VALUES = new Part[]{part, part2, part3, part4, part5, part6, part7, part8, part9, part10, part11, part12, part13, part14, part15, part16, part17, part18, part19, part20, part21, part22, part23, part24};
        }

        /* synthetic */ Part(String str, int i, j jVar, a aVar) {
            this(str, i, jVar);
        }

        public static Part valueOf(String str) {
            return (Part) Enum.valueOf(Part.class, str);
        }

        public static Part[] values() {
            return (Part[]) $VALUES.clone();
        }

        abstract boolean expands(RecurrenceRule recurrenceRule);

        abstract f0 getExpander(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j, TimeZone timeZone) throws UnsupportedOperationException;

        abstract org.dmfs.rfc5545.recur.f getFilter(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar) throws UnsupportedOperationException;

        private Part(String str, int i, j jVar) {
            this.converter = jVar;
        }
    }

    public enum RfcMode {
        RFC2445_STRICT,
        RFC2445_LAX,
        RFC5545_STRICT,
        RFC5545_LAX
    }

    public enum Skip {
        OMIT,
        BACKWARD,
        FORWARD
    }

    static class a extends j<Void> {
        a() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            throw new InvalidRecurrenceRuleException("part not allowed in an RRULE");
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f24981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f24982c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[Part.values().length];
            d = iArr;
            try {
                iArr[Part.BYSECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[Part.BYMINUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[Part.BYHOUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[Part.BYMONTHDAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[Part.BYYEARDAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[Part.BYWEEKNO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                d[Part.BYMONTH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                d[Part.BYSETPOS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[Freq.values().length];
            f24982c = iArr2;
            try {
                iArr2[Freq.YEARLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24982c[Freq.MONTHLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr3 = new int[RfcMode.values().length];
            f24981b = iArr3;
            try {
                iArr3[RfcMode.RFC2445_LAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24981b[RfcMode.RFC2445_STRICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f24981b[RfcMode.RFC5545_LAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f24981b[RfcMode.RFC5545_STRICT.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr4 = new int[ByExpander.Scope.values().length];
            f24980a = iArr4;
            try {
                iArr4[ByExpander.Scope.MONTHLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f24980a[ByExpander.Scope.YEARLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f24980a[ByExpander.Scope.WEEKLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f24980a[ByExpander.Scope.WEEKLY_AND_MONTHLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private static class c extends j<z80> {
        private c() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public z80 a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            try {
                z80 z80VarF = z80.f(aVar, null, str);
                return aVar.q(aVar2) ? z80VarF : new z80(aVar2, z80VarF);
            } catch (Exception e) {
                if (z && str != null && str.endsWith("ZZ")) {
                    try {
                        z80 z80VarF2 = z80.f(aVar, null, str.substring(0, str.length() - 1));
                        return aVar.q(aVar2) ? z80VarF2 : new z80(aVar2, z80VarF2);
                    } catch (Exception unused) {
                        throw new InvalidRecurrenceRuleException("Invalid UNTIL date: " + str, e);
                    }
                }
                throw new InvalidRecurrenceRuleException("Invalid UNTIL date: " + str, e);
            }
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private static class d extends j<Freq> {
        private d() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Freq a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            try {
                return Freq.valueOf(str);
            } catch (IllegalArgumentException unused) {
                throw new InvalidRecurrenceRuleException("Unknown FREQ value " + str);
            }
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static class e extends j<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24985c;

        public e(int i, int i2) {
            super(null);
            this.f24985c = false;
            this.f24984b = i2;
            this.f24983a = i;
        }

        public e c() {
            this.f24985c = true;
            return this;
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Integer a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            try {
                int i = Integer.parseInt(str);
                if (i >= this.f24983a && i <= this.f24984b && (!this.f24985c || i != 0)) {
                    return Integer.valueOf(i);
                }
                throw new InvalidRecurrenceRuleException("int value out of range: " + i);
            } catch (NumberFormatException unused) {
                throw new InvalidRecurrenceRuleException("illegal int value: " + str);
            }
        }
    }

    private static class f<T> extends j<Collection<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j<T> f24986a;

        public f(j<T> jVar) {
            super(null);
            this.f24986a = jVar;
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        public void b(StringBuilder sb, Object obj, org.dmfs.rfc5545.calendarmetrics.a aVar) {
            boolean z = true;
            for (Object obj2 : (Collection) obj) {
                if (z) {
                    z = false;
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                this.f24986a.b(sb, obj2, aVar);
            }
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection<T> a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            ArrayList arrayList = new ArrayList(32);
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                try {
                    arrayList.add(this.f24986a.a(str2, aVar, aVar2, z));
                } catch (InvalidRecurrenceRuleException e) {
                    if (!z) {
                        throw e;
                    }
                } catch (Exception e2) {
                    if (!z) {
                        throw new InvalidRecurrenceRuleException("could not parse list '" + str + "'", e2);
                    }
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
            throw new InvalidRecurrenceRuleException("empty lists are not allowed");
        }
    }

    private static class g extends j<Integer> {
        private g() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        public void b(StringBuilder sb, Object obj, org.dmfs.rfc5545.calendarmetrics.a aVar) {
            sb.append(aVar.p(((Integer) obj).intValue()));
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            return Integer.valueOf(aVar2.o(str));
        }

        /* synthetic */ g(a aVar) {
            this();
        }
    }

    private static class h extends j<org.dmfs.rfc5545.calendarmetrics.a> {
        private h() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public org.dmfs.rfc5545.calendarmetrics.a a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            a.AbstractC0711a abstractC0711aA = i34.a(str);
            if (abstractC0711aA != null) {
                return abstractC0711aA.a(aVar.f24972a);
            }
            throw new InvalidRecurrenceRuleException("unknown calendar scale '" + str + "'");
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    private static class i extends j<Skip> {
        private i() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Skip a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            try {
                return Skip.valueOf(str);
            } catch (IllegalArgumentException unused) {
                throw new InvalidRecurrenceRuleException("Unknown SKIP value " + str);
            }
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    private static abstract class j<T> {
        private j() {
        }

        /* synthetic */ j(a aVar) {
            this();
        }

        public abstract T a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException;

        public void b(StringBuilder sb, Object obj, org.dmfs.rfc5545.calendarmetrics.a aVar) {
            sb.append(obj.toString());
        }
    }

    private static class k extends j<Weekday> {
        private k() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Weekday a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            try {
                return Weekday.valueOf(str);
            } catch (IllegalArgumentException unused) {
                throw new InvalidRecurrenceRuleException("illegal weekday: " + str);
            }
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Weekday f24988b;

        public l(int i, Weekday weekday) {
            if (i >= -53 && i <= 53) {
                this.f24987a = i;
                this.f24988b = weekday;
            } else {
                throw new IllegalArgumentException("position " + i + " of week day out of range");
            }
        }

        public static l a(String str, boolean z) throws InvalidRecurrenceRuleException {
            try {
                int length = str.length();
                if (length <= 2) {
                    return new l(0, Weekday.valueOf(str));
                }
                int i = length - 2;
                int i2 = Integer.parseInt(str.substring(str.charAt(0) == '+' ? 1 : 0, i));
                if (!z && (i2 == 0 || i2 < -53 || i2 > 53)) {
                    throw new InvalidRecurrenceRuleException("invalid weeknum: '" + str + "'");
                }
                return new l(i2, Weekday.valueOf(str.substring(i)));
            } catch (Exception e) {
                throw new InvalidRecurrenceRuleException("invalid weeknum: '" + str + "'", e);
            }
        }

        public String toString() {
            if (this.f24987a == 0) {
                return this.f24988b.name();
            }
            return Integer.valueOf(this.f24987a) + this.f24988b.name();
        }
    }

    private static class m extends j<l> {
        private m() {
            super(null);
        }

        @Override // org.dmfs.rfc5545.recur.RecurrenceRule.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public l a(String str, org.dmfs.rfc5545.calendarmetrics.a aVar, org.dmfs.rfc5545.calendarmetrics.a aVar2, boolean z) throws InvalidRecurrenceRuleException {
            return l.a(str, z);
        }

        /* synthetic */ m(a aVar) {
            this();
        }
    }

    static {
        Part part = Part.BYMONTH;
        Part part2 = Part.BYWEEKNO;
        Part part3 = Part.BYYEARDAY;
        Part part4 = Part.BYMONTHDAY;
        Part part5 = Part.BYDAY;
        e = EnumSet.of(part, part2, part3, part4, part5);
        HashMap map = new HashMap(32);
        f = map;
        EnumSet enumSetOf = EnumSet.of(part3, part4);
        Part part6 = Part._BYMONTHDAY_FILTER;
        map.put(enumSetOf, EnumSet.of(part3, part6));
        EnumSet enumSetOf2 = EnumSet.of(part3, part4, part5);
        Part part7 = Part._BYDAY_FILTER;
        map.put(enumSetOf2, EnumSet.of(part3, part6, part7));
        EnumSet enumSetOf3 = EnumSet.of(part2, part3);
        Part part8 = Part._BYWEEKNO_FILTER;
        map.put(enumSetOf3, EnumSet.of(part3, part8));
        map.put(EnumSet.of(part2, part3, part5), EnumSet.of(part3, part8, part7));
        map.put(EnumSet.of(part2, part3, part4), EnumSet.of(part3, part8, part6));
        map.put(EnumSet.of(part2, part3, part4, part5), EnumSet.of(part3, part8, part6, part7));
        EnumSet enumSetOf4 = EnumSet.of(part, part3);
        Part part9 = Part._BYMONTH_FILTER;
        map.put(enumSetOf4, EnumSet.of(part3, part9));
        map.put(EnumSet.of(part, part3, part5), EnumSet.of(part3, part9, part7));
        map.put(EnumSet.of(part, part3, part4), EnumSet.of(part3, part9, part6));
        map.put(EnumSet.of(part, part3, part4, part5), EnumSet.of(part3, part9, part6, part7));
        map.put(EnumSet.of(part, part2, part3), EnumSet.of(part3, part9, part8));
        map.put(EnumSet.of(part, part2, part3, part5), EnumSet.of(part3, part9, part8, part7));
        map.put(EnumSet.of(part, part2, part3, part4), EnumSet.of(part3, part9, part8, part6));
        map.put(EnumSet.of(part, part2, part3, part4, part5), EnumSet.of(part3, part9, part8, part6, part7));
        g = 1;
        h = Part.FREQ.name() + ContainerUtils.KEY_VALUE_DELIMITER;
        i = new org.dmfs.rfc5545.calendarmetrics.b(Weekday.MO, 4);
        j = Skip.OMIT;
        k = new a();
    }

    public RecurrenceRule(String str) throws InvalidRecurrenceRuleException {
        this(str, RfcMode.RFC5545_LAX);
    }

    private void b(Freq freq) throws InvalidRecurrenceRuleException {
        EnumMap<Part, Object> enumMap = this.f24978b;
        Part part = Part.BYDAY;
        if (enumMap.containsKey(part)) {
            Iterator it = ((ArrayList) enumMap.get(part)).iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f24987a != 0) {
                    Freq freq2 = Freq.YEARLY;
                    if (freq == freq2 || freq == Freq.MONTHLY) {
                        if (freq == freq2 && enumMap.containsKey(Part.BYWEEKNO)) {
                            if (this.f24977a == RfcMode.RFC5545_STRICT) {
                                throw new InvalidRecurrenceRuleException("The BYDAY rule part must not be specified with a numeric value with the FREQ rule part set to YEARLY when BYWEEKNO is set");
                            }
                            enumMap.remove(Part.BYDAY);
                        }
                    } else {
                        if (this.f24977a == RfcMode.RFC5545_STRICT) {
                            throw new InvalidRecurrenceRuleException("The BYDAY rule part must not be specified with a numeric value when the FREQ rule part is not set to MONTHLY or YEARLY.");
                        }
                        enumMap.remove(Part.BYDAY);
                    }
                }
            }
        }
    }

    private void k(String str) throws InvalidRecurrenceRuleException {
        org.dmfs.rfc5545.calendarmetrics.a aVar;
        Object obj;
        org.dmfs.rfc5545.calendarmetrics.a aVar2;
        String[] strArr;
        org.dmfs.rfc5545.calendarmetrics.a aVar3;
        org.dmfs.rfc5545.calendarmetrics.a aVar4;
        int i2;
        if (str == null) {
            throw new IllegalArgumentException("recur must not be null");
        }
        RfcMode rfcMode = this.f24977a;
        int i3 = 0;
        boolean z = rfcMode == RfcMode.RFC2445_LAX || rfcMode == RfcMode.RFC5545_LAX;
        String upperCase = (z ? str.trim() : str).toUpperCase(Locale.ENGLISH);
        String[] strArrSplit = upperCase.split(";");
        if (this.f24977a == RfcMode.RFC2445_STRICT && !strArrSplit[0].startsWith(h)) {
            throw new InvalidRecurrenceRuleException("RFC 2445 requires FREQ to be the first part of the rule: " + upperCase);
        }
        org.dmfs.rfc5545.calendarmetrics.a aVar5 = this.d;
        org.dmfs.rfc5545.calendarmetrics.a aVar6 = i;
        EnumMap<Part, Object> enumMap = this.f24978b;
        String strName = Part.RSCALE.name();
        int length = strArrSplit.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                aVar = aVar6;
                break;
            }
            String str2 = strArrSplit[i4];
            if (str2.startsWith(strName)) {
                aVar4 = aVar6;
                int iIndexOf = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                if (iIndexOf > 0) {
                    i2 = length;
                    if (str2.substring(0, iIndexOf).equals(strName)) {
                        String strSubstring = str2.substring(iIndexOf + 1);
                        Part part = Part.RSCALE;
                        org.dmfs.rfc5545.calendarmetrics.a aVar7 = (org.dmfs.rfc5545.calendarmetrics.a) part.converter.a(strSubstring, aVar5, null, z);
                        enumMap.put(part, aVar7);
                        aVar = aVar7;
                        break;
                    }
                } else {
                    i2 = length;
                    if (!z) {
                        throw new InvalidRecurrenceRuleException("Missing '=' in part '" + str2 + "'");
                    }
                }
            } else {
                aVar4 = aVar6;
                i2 = length;
            }
            i4++;
            aVar6 = aVar4;
            length = i2;
        }
        int length2 = strArrSplit.length;
        int i5 = 0;
        while (i5 < length2) {
            String str3 = strArrSplit[i5];
            int iIndexOf2 = str3.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
            if (iIndexOf2 > 0) {
                strArr = strArrSplit;
                String strSubstring2 = str3.substring(i3, iIndexOf2);
                String strSubstring3 = str3.substring(iIndexOf2 + 1);
                try {
                    Part partValueOf = Part.valueOf(strSubstring2);
                    if (partValueOf != Part.RSCALE) {
                        if (!z && enumMap.containsKey(partValueOf)) {
                            throw new InvalidRecurrenceRuleException("duplicate part " + partValueOf + " in " + upperCase);
                        }
                        try {
                            Object objA = partValueOf.converter.a(strSubstring3, aVar5, aVar, z);
                            if (objA != null && (partValueOf != Part.INTERVAL || !g.equals(objA))) {
                                enumMap.put(partValueOf, objA);
                            }
                        } catch (InvalidRecurrenceRuleException e2) {
                            if (!z) {
                                throw e2;
                            }
                        }
                    }
                    aVar2 = aVar;
                    aVar3 = aVar5;
                } catch (IllegalArgumentException unused) {
                    aVar2 = aVar;
                    aVar3 = aVar5;
                    if (strSubstring2.length() > 2 && strSubstring2.charAt(i3) == 'X' && strSubstring2.charAt(1) == '-') {
                        int i6 = b.f24981b[this.f24977a.ordinal()];
                        if (i6 == 1 || i6 == 2) {
                            p(strSubstring2, strSubstring3);
                        } else if (i6 == 3) {
                            continue;
                        } else if (i6 == 4) {
                            throw new InvalidRecurrenceRuleException("invalid part " + strSubstring2 + " in " + upperCase);
                        }
                    } else if (!z) {
                        throw new InvalidRecurrenceRuleException("invalid part " + strSubstring2 + " in " + upperCase);
                    }
                }
            } else {
                aVar2 = aVar;
                strArr = strArrSplit;
                aVar3 = aVar5;
                if (!z) {
                    throw new InvalidRecurrenceRuleException("Missing '=' in part '" + str3 + "'");
                }
            }
            i5++;
            strArrSplit = strArr;
            aVar = aVar2;
            aVar5 = aVar3;
            i3 = 0;
        }
        if (enumMap.containsKey(Part.RSCALE)) {
            Part part2 = Part.SKIP;
            if (!enumMap.containsKey(part2)) {
                enumMap.put(part2, j);
            }
        }
        if (h() != Skip.OMIT) {
            int i7 = b.f24982c[f().ordinal()];
            if (i7 != 1) {
                obj = i7 == 2 ? null : null;
            } else {
                this.f24978b.put(Part._BYMONTHSKIP, (Object) null);
            }
            this.f24978b.put(Part._BYMONTHDAYSKIP, obj);
        }
        q();
    }

    private void q() throws InvalidRecurrenceRuleException {
        EnumMap<Part, Object> enumMap = this.f24978b;
        Part part = Part.FREQ;
        Freq freq = (Freq) enumMap.get(part);
        if (freq == null) {
            throw new InvalidRecurrenceRuleException("FREQ part is missing");
        }
        RfcMode rfcMode = this.f24977a;
        boolean z = rfcMode == RfcMode.RFC2445_STRICT || rfcMode == RfcMode.RFC5545_STRICT;
        if (enumMap.containsKey(Part.UNTIL) && enumMap.containsKey(Part.COUNT)) {
            throw new InvalidRecurrenceRuleException("UNTIL and COUNT must not occur in the same rule.");
        }
        if (g() <= 0) {
            if (z) {
                throw new InvalidRecurrenceRuleException("INTERVAL must not be <= 0");
            }
            enumMap.remove(Part.INTERVAL);
        }
        Freq freq2 = Freq.YEARLY;
        if (freq != freq2 && enumMap.containsKey(Part.BYWEEKNO)) {
            if (z) {
                throw new InvalidRecurrenceRuleException("BYWEEKNO is allowed in YEARLY rules only");
            }
            enumMap.put(part, freq2);
        }
        if (this.f24977a == RfcMode.RFC5545_STRICT) {
            if ((freq == Freq.DAILY || freq == Freq.WEEKLY || freq == Freq.MONTHLY) && enumMap.containsKey(Part.BYYEARDAY)) {
                throw new InvalidRecurrenceRuleException("In RFC 5545, BYYEARDAY is not allowed in DAILY, WEEKLY or MONTHLY rules");
            }
            if (freq == Freq.WEEKLY && enumMap.containsKey(Part.BYMONTHDAY)) {
                throw new InvalidRecurrenceRuleException("In RFC 5545, BYMONTHDAY is not allowed in WEEKLY rules");
            }
        }
        Part part2 = Part.BYSETPOS;
        if (enumMap.containsKey(part2) && !enumMap.containsKey(Part.BYDAY) && !enumMap.containsKey(Part.BYMONTHDAY) && !enumMap.containsKey(Part.BYMONTH) && !enumMap.containsKey(Part.BYHOUR) && !enumMap.containsKey(Part.BYMINUTE) && !enumMap.containsKey(Part.BYSECOND) && !enumMap.containsKey(Part.BYWEEKNO) && !enumMap.containsKey(Part.BYYEARDAY)) {
            if (z) {
                throw new InvalidRecurrenceRuleException("BYSETPOS must only be used in conjunction with another BYxxx rule.");
            }
            enumMap.remove(part2);
        }
        b(freq);
    }

    public List<l> c() {
        return (List) this.f24978b.get(Part.BYDAY);
    }

    public List<Integer> d(Part part) {
        switch (b.d[part.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return (List) this.f24978b.get(part);
            default:
                throw new IllegalArgumentException(part.name() + " is not a list type");
        }
    }

    public Integer e() {
        return (Integer) this.f24978b.get(Part.COUNT);
    }

    public Freq f() {
        return (Freq) this.f24978b.get(Part.FREQ);
    }

    public int g() {
        Integer num = (Integer) this.f24978b.get(Part.INTERVAL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public Skip h() {
        Skip skip = (Skip) this.f24978b.get(Part.SKIP);
        return skip == null ? Skip.OMIT : skip;
    }

    public z80 i() {
        return (z80) this.f24978b.get(Part.UNTIL);
    }

    public boolean j(Part part) {
        return this.f24978b.containsKey(part);
    }

    public void l(List<l> list) {
        if (list == null || list.size() == 0) {
            this.f24978b.remove(Part.BYDAY);
        }
        this.f24978b.put(Part.BYDAY, list);
    }

    public void m(int i2) {
        this.f24978b.put(Part.COUNT, Integer.valueOf(i2));
        this.f24978b.remove(Part.UNTIL);
    }

    public void n(int i2) {
        if (i2 > 1) {
            this.f24978b.put(Part.INTERVAL, Integer.valueOf(i2));
        } else {
            if (i2 <= 0) {
                throw new IllegalArgumentException("Interval must be a positive integer value");
            }
            this.f24978b.remove(Part.INTERVAL);
        }
    }

    public void o(z80 z80Var) {
        if (z80Var == null) {
            this.f24978b.remove(Part.UNTIL);
            this.f24978b.remove(Part.COUNT);
            return;
        }
        if ((z80Var.e() || z80.i.equals(z80Var.c())) && this.d.equals(z80Var.a())) {
            this.f24978b.put(Part.UNTIL, z80Var);
        } else {
            this.f24978b.put(Part.UNTIL, new z80(this.d, z80.i, z80Var.d()));
        }
        this.f24978b.remove(Part.COUNT);
    }

    public void p(String str, String str2) {
        RfcMode rfcMode = this.f24977a;
        if (rfcMode == RfcMode.RFC5545_STRICT) {
            throw new UnsupportedOperationException("x-parts are not supported by RFC5545.");
        }
        if ((str2 == null && this.f24979c == null) || str == null || rfcMode == RfcMode.RFC5545_LAX) {
            return;
        }
        if (str2 == null) {
            if (this.f24979c.remove(str) == null) {
                this.f24979c.remove(str.toUpperCase(Locale.ENGLISH));
            }
        } else if (str.length() > 2 && ((str.charAt(0) == 'X' || str.charAt(0) == 'x') && str.charAt(1) == '-')) {
            if (this.f24979c == null) {
                this.f24979c = new HashMap(8);
            }
            this.f24979c.put(str.toUpperCase(Locale.ENGLISH), str2);
        } else {
            throw new IllegalArgumentException("invalid x-name: '" + str + "'");
        }
    }

    public String toString() {
        Map<String, String> map;
        Object obj;
        StringBuilder sb = new StringBuilder(160);
        org.dmfs.rfc5545.calendarmetrics.a aVar = (org.dmfs.rfc5545.calendarmetrics.a) this.f24978b.get(Part.RSCALE);
        if (aVar == null) {
            aVar = i;
        }
        boolean z = true;
        for (Part part : Part.values()) {
            if (part != Part._BYMONTHDAYSKIP && part != Part._BYMONTHSKIP && part != Part._SANITY_FILTER && (obj = this.f24978b.get(part)) != null) {
                if (z) {
                    z = false;
                } else {
                    sb.append(";");
                }
                sb.append(part.name());
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                part.converter.b(sb, obj, aVar);
            }
        }
        RfcMode rfcMode = this.f24977a;
        if ((rfcMode == RfcMode.RFC2445_LAX || rfcMode == RfcMode.RFC2445_STRICT) && (map = this.f24979c) != null && map.size() != 0) {
            for (Map.Entry<String, String> entry : this.f24979c.entrySet()) {
                sb.append(";");
                sb.append(entry.getKey());
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }

    public RecurrenceRule(String str, RfcMode rfcMode) throws InvalidRecurrenceRuleException {
        this.f24978b = new EnumMap<>(Part.class);
        this.f24979c = null;
        this.d = i;
        this.f24977a = rfcMode;
        k(str);
    }

    public RecurrenceRule(Freq freq) {
        this(freq, RfcMode.RFC5545_STRICT);
    }

    public RecurrenceRule(Freq freq, RfcMode rfcMode) {
        EnumMap<Part, Object> enumMap = new EnumMap<>(Part.class);
        this.f24978b = enumMap;
        this.f24979c = null;
        this.d = i;
        this.f24977a = rfcMode;
        enumMap.put(Part.FREQ, freq);
    }
}
