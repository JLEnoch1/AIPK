package com.netease.nimlib.biz;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static void a(long j) {
        a("k_abtest_re_pull_time", j);
    }

    public static boolean b() {
        return a("k_abtest_interval_flag", false);
    }

    public static boolean c() {
        return a("k_grow_device_enable", false);
    }

    public static String d() {
        return c("k_global_grow_device_token");
    }

    public static boolean e() {
        return a("K_RECEIVE_MESSAGE_DOWN_TIME_RELIABLE_ENABLED", false);
    }

    public static long f() {
        return b("K_RECEIVE_MESSAGE_DOWN_TIME_RELIABLE_RELIABLE_RTT_MULTIPLE", 0L);
    }

    public static boolean g() {
        return a("K_RECEIVE_MESSAGE_DOWN_TIME_RELIABLE_UPLOAD_QS", false);
    }

    public static long h() {
        return b("K_EXCEPTION_CONTEXT_DISK_INFO_FREQUENCY_CONTROL", 0L);
    }

    public static boolean i() {
        return a("K_EXCEPTION_CONTEXT_DISK_INFO_ENABLED", false);
    }

    public static boolean j() {
        return a("K_DATABASE_FUNCTION_TRANSFORMATION_ENABLE", false);
    }

    public static boolean k() {
        return a("K_DATABASE_MESSAGE_PARAMETERIZED_ENABLE", false);
    }

    public static boolean l() {
        return a("K_EXCEPTION_DATABASE_TRANSFORM_STRING_ERROR20231225", false);
    }

    public static SharedPreferences m() {
        return com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_GLOBAL_CONFIG", 4);
    }

    public static long a() {
        return b("k_abtest_re_pull_time");
    }

    public static void b(boolean z) {
        b("k_grow_device_enable", z);
    }

    public static void c(boolean z) {
        b("K_RECEIVE_MESSAGE_DOWN_TIME_RELIABLE_ENABLED", z);
    }

    public static void d(boolean z) {
        b("K_RECEIVE_MESSAGE_DOWN_TIME_RELIABLE_UPLOAD_QS", z);
    }

    public static void e(boolean z) {
        b("K_EXCEPTION_CONTEXT_DISK_INFO_ENABLED", z);
    }

    public static void f(boolean z) {
        b("K_DATABASE_FUNCTION_TRANSFORMATION_ENABLE", z);
    }

    public static void g(boolean z) {
        b("K_DATABASE_MESSAGE_PARAMETERIZED_ENABLE", z);
    }

    public static void h(boolean z) {
        b("K_EXCEPTION_DATABASE_TRANSFORM_STRING_ERROR20231225", z);
    }

    public static void a(boolean z) {
        b("k_abtest_interval_flag", z);
    }

    public static void b(long j) {
        a("K_RECEIVE_MESSAGE_DOWN_TIME_RELIABLE_RELIABLE_RTT_MULTIPLE", j);
    }

    public static void c(long j) {
        a("K_EXCEPTION_CONTEXT_DISK_INFO_FREQUENCY_CONTROL", j);
    }

    public static void a(String str) {
        a("k_global_grow_device_token", str);
    }

    private static void b(String str, boolean z) {
        SharedPreferences.Editor editorEdit = m().edit();
        editorEdit.putBoolean(str, z);
        editorEdit.commit();
    }

    private static String c(String str) {
        return m().getString(str, null);
    }

    private static boolean a(String str, boolean z) {
        return m().getBoolean(str, z);
    }

    private static void a(String str, long j) {
        SharedPreferences.Editor editorEdit = m().edit();
        editorEdit.putLong(str, j);
        editorEdit.commit();
    }

    private static long b(String str) {
        return m().getLong(str, 0L);
    }

    private static long b(String str, long j) {
        return m().getLong(str, j);
    }

    private static void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = m().edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
