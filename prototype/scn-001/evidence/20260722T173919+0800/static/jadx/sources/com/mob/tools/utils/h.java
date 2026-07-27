package com.mob.tools.utils;

import android.os.Parcelable;
import com.mob.MobSDK;
import com.mob.commons.m;
import com.mob.tools.utils.MobPersistence;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f14095a = m.a("006[bdbiddbfba4f");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile h f14096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharePrefrenceHelper f14097c;

    private h() {
        if (this.f14097c == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
            this.f14097c = sharePrefrenceHelper;
            sharePrefrenceHelper.open(f14095a, 1, m.a("016b*dd^aFbacdKd3dffhfbgifffdfchdfjfg"));
        }
    }

    public static h a() {
        if (f14096b == null) {
            synchronized (h.class) {
                if (f14096b == null) {
                    f14096b = new h();
                }
            }
        }
        return f14096b;
    }

    public String b(String str, String str2) throws MobPersistence.NoValidDataException {
        return this.f14097c.getStringThrowable(str, str2);
    }

    public long c(String str) {
        return this.f14097c.getLong(str);
    }

    public long d(String str) throws MobPersistence.NoValidDataException {
        return this.f14097c.getLongThrowable(str);
    }

    public int e(String str) {
        return this.f14097c.getInt(str);
    }

    public double f(String str) throws MobPersistence.NoValidDataException {
        return this.f14097c.getDoubleThrowable(str);
    }

    public Object g(String str) throws MobPersistence.NoValidDataException {
        return this.f14097c.getThrowable(str);
    }

    public void h(String str) {
        this.f14097c.remove(str);
    }

    public boolean b(String str) throws MobPersistence.NoValidDataException {
        return this.f14097c.getBooleanThrowable(str);
    }

    public <T extends Parcelable> List<T> c(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return this.f14097c.getParcelListThrowable(str, cls);
    }

    public <T extends Parcelable> T[] d(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return (T[]) this.f14097c.getParcelArrayThrowable(str, cls);
    }

    public int b(String str, int i) throws MobPersistence.NoValidDataException {
        return this.f14097c.getIntThrowable(str, i);
    }

    public <T extends Parcelable> Map<String, T> b(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return this.f14097c.getParcelMapThrowable(str, cls);
    }

    public Object b(String str, Object obj) throws MobPersistence.NoValidDataException {
        return this.f14097c.getThrowable(str, obj);
    }

    public void a(String str, String str2) {
        this.f14097c.putString(str, str2);
    }

    public void a(String str, String str2, long j) {
        this.f14097c.putString(str, str2, j);
    }

    public String a(String str) throws MobPersistence.NoValidDataException {
        return this.f14097c.getStringThrowable(str);
    }

    public void a(String str, Boolean bool) {
        this.f14097c.putBoolean(str, bool);
    }

    public void a(String str, Boolean bool, long j) {
        this.f14097c.putBoolean(str, bool, j);
    }

    public boolean a(String str, boolean z) throws MobPersistence.NoValidDataException {
        return this.f14097c.getBooleanThrowable(str, z);
    }

    public void a(String str, Long l) {
        this.f14097c.putLong(str, l);
    }

    public void a(String str, Long l, long j) {
        this.f14097c.putLong(str, l, j);
    }

    public long a(String str, long j) throws MobPersistence.NoValidDataException {
        return this.f14097c.getLongThrowable(str, j);
    }

    public void a(String str, Integer num) {
        this.f14097c.putInt(str, num);
    }

    public void a(String str, Integer num, long j) {
        this.f14097c.putInt(str, num, j);
    }

    public int a(String str, int i) {
        return this.f14097c.getInt(str, i);
    }

    public void a(String str, Double d) {
        this.f14097c.putDouble(str, d);
    }

    public void a(String str, Double d, long j) {
        this.f14097c.putDouble(str, d, j);
    }

    public double a(String str, double d) throws MobPersistence.NoValidDataException {
        return this.f14097c.getDoubleThrowable(str, d);
    }

    public void a(String str, Parcelable parcelable) {
        this.f14097c.putParcel(str, parcelable);
    }

    public void a(String str, Parcelable parcelable, long j) {
        this.f14097c.putParcel(str, parcelable, j);
    }

    public <T extends Parcelable> T a(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return (T) this.f14097c.getParcelThrowable(str, cls);
    }

    public <T> T a(String str, Class<T> cls, T t) throws MobPersistence.NoValidDataException {
        return (T) this.f14097c.getParcelThrowable(str, cls, t);
    }

    public <T extends Parcelable> void a(String str, Map<String, T> map) {
        this.f14097c.putParcelMap(str, map);
    }

    public <T extends Parcelable> void a(String str, Map<String, T> map, long j) {
        this.f14097c.putParcelMap(str, map, j);
    }

    public <T extends Parcelable> Map<String, T> a(String str, Class<T> cls, Map<String, T> map) throws MobPersistence.NoValidDataException {
        return this.f14097c.getParcelMapThrowable(str, cls, map);
    }

    public <T extends Parcelable> void a(String str, List<T> list) {
        this.f14097c.putParcelList(str, list);
    }

    public <T extends Parcelable> void a(String str, List<T> list, long j) {
        this.f14097c.putParcelList(str, list, j);
    }

    public <T extends Parcelable> List<T> a(String str, Class<T> cls, List<T> list) throws MobPersistence.NoValidDataException {
        return this.f14097c.getParcelListThrowable(str, cls, list);
    }

    public <T extends Parcelable> void a(String str, T[] tArr) {
        this.f14097c.putParcelArray(str, tArr);
    }

    public <T extends Parcelable> void a(String str, T[] tArr, long j) {
        this.f14097c.putParcelArray(str, tArr, j);
    }

    public <T extends Parcelable> T[] a(String str, Class<T> cls, T[] tArr) throws MobPersistence.NoValidDataException {
        return (T[]) this.f14097c.getParcelArrayThrowable(str, cls, tArr);
    }

    public void a(String str, Object obj) {
        this.f14097c.put(str, obj);
    }

    public void a(String str, Object obj, long j) {
        this.f14097c.put(str, obj, j);
    }
}
