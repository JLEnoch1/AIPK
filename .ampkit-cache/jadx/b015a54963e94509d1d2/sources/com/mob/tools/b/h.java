package com.mob.tools.b;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.mob.commons.a.l;
import com.mob.commons.s;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f13808a;

        public a(Object obj) {
            this.f13808a = obj;
        }

        public float a() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("011^ej$fi[fdNccOdgdj[dcOec"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public double b() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("011<ej9fiDfeYdiAdi<iSdgdc?f"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public double c() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("012?ej!fi=fedkPeDejdiIi$dgdc^f"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public long d() {
            return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("007PejCfiQfcdidf9f"), 0L, new Object[0])).longValue();
        }

        public String e() {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("0110ejMfiCgldjdkdddidcLfHdj"), null, new Object[0]);
        }

        public double f() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("011YejWfiSfd'giYdi6iSdgdc[f"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public float g() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("010Iej6fi)fjBfdHdjdi%e5ej"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public float h() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("008?ejHfi;elCjffHdc"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public boolean i() {
            if (Build.VERSION.SDK_INT >= 26) {
                return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("019hdEfigkEf5dj9iQdiMcdg[fd4cc)dgdjIdc9ec"), Boolean.FALSE, new Object[0])).booleanValue();
            }
            return false;
        }

        public float j() {
            if (Build.VERSION.SDK_INT >= 26) {
                return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f13808a, s.a("0254ej5fiRgk0f6djSi[di9cdg(fd6ccTdgdjWdc!echcLfif^djfi"), Float.valueOf(0.0f), new Object[0])).floatValue();
            }
            return 0.0f;
        }

        public float a(Object obj) {
            if (obj != null) {
                try {
                    return ((Float) ReflectHelper.invokeInstanceMethod(this.f13808a, s.a("010;dcdifi=idecf5fcdk"), new Object[]{obj}, new Class[]{Class.forName(s.a("025deIdcdjdkdidcdl!g_dkHcdi]didk8eOdlfedk2cdi-didk.e"))})).floatValue();
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return 0.0f;
        }
    }

    public static Object a(Context context, String str) throws Throwable {
        int i;
        int i2;
        int i3;
        Object objA;
        Parcel parcel;
        Parcel parcel2;
        if (!com.mob.commons.d.f() || !com.mob.tools.utils.f.a().a(str) || (i = Build.VERSION.SDK_INT) < 23) {
            return null;
        }
        com.mob.tools.a.d dVarA = com.mob.tools.a.d.a(context);
        if (i >= 31) {
            Object objA2 = dVarA.a(s.a("036de1dcdjdkdidcdl6gKdkKcdi'didk+eIdlfeAdNfiNi:fedk<cdiXdidkVe^gjFf(dedg*f5fiLi") + "$" + s.a("007]fjdgdiVgOdcCf)dj"));
            if (objA2 != null) {
                i3 = 0;
                i2 = 1;
                objA = dVarA.a(s.a("036deXdcdjdkdidcdlKgFdkQcdiYdidk3e0dlfe:dDfi0iNfedkZcdiOdidkHe[gjWfGdedg1fPfiTi") + "$" + s.a("007!fjdgdiZgLdcDfOdj"), objA2, s.a("005Bffdgdi>g,dc"), (Class[]) null, (Object[]) null, (Object) null);
            } else {
                i2 = 1;
                i3 = 0;
                objA = null;
            }
        } else {
            i2 = 1;
            i3 = 0;
            objA = dVarA.a(s.a("032deYdcdjdkdidcdl0g<dk3cdiMdidkVeUdlfedk^cdi1didkMe^gjMfUdedgQfBfi[i"), (Object) null, s.a("028c1djVfdifWgcdjdkdfflYfj$dj!fcdif0dcgldjdkdddidc[fVdj"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, (Object) null);
        }
        Object obj = objA;
        int iIntValue = ((Integer) dVarA.a(s.a("033deAdcdjdkdidcdlPgUdkYcdi$didk>e:dleefedk@cdi[didk'e<hcKdedDejQf;dj") + "$" + s.a("004Jel(iSdgff"), s.a("027;fcgjfdegelfdedfceeghegdhejZfiBfeHd9fi4i2fedk%cdiOdidk e"), null, -1)).intValue();
        String strA = s.a("025deAdcdjdkdidcdldkfidlel9fTdjdddi$cfEhc(ded ej(f_dj");
        String strA2 = s.a("010AejQfi*el8fJdjdddiYcf");
        Class[] clsArr = new Class[i2];
        clsArr[i3] = String.class;
        Object[] objArr = new Object[i2];
        objArr[i3] = s.a("008gZdk$cdi7didk)e");
        IBinder iBinder = (IBinder) dVarA.a(strA, (Object) null, strA2, clsArr, objArr, (Object) null);
        if (obj == null || iBinder == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(s.a("033de0dcdjdkdidcdl$gQdk1cdi>didkOe2dleefedk cdiWdidkHe$hcVdedXejOfPdj"));
            if (i >= 31) {
                parcelObtain.writeString(str);
                parcelObtain.writeTypedObject((Parcelable) obj, i3);
                parcel = parcelObtain2;
                parcel2 = parcelObtain;
            } else {
                parcelObtain.writeInt(i2);
                Class<?> cls = obj.getClass();
                String strA3 = s.a("013_fgdjdiMifWfcdkglCd)dj<cfg");
                Class[] clsArr2 = new Class[2];
                clsArr2[i3] = Parcel.class;
                clsArr2[i2] = Integer.TYPE;
                Object[] objArr2 = new Object[2];
                objArr2[i3] = parcelObtain;
                objArr2[i2] = Integer.valueOf(i3);
                parcel = parcelObtain2;
                parcel2 = parcelObtain;
                try {
                    dVarA.a(cls, obj, strA3, clsArr2, objArr2, (Object) null);
                } catch (Throwable th) {
                    th = th;
                    com.mob.tools.a.d.a(context).b(context);
                    parcel.recycle();
                    parcel2.recycle();
                    throw th;
                }
            }
            parcel2.writeString(context.getPackageName());
            if (i >= 30) {
                parcel2.writeString(context.getAttributionTag());
            }
            iBinder.transact(iIntValue, parcel2, parcel, i3);
            parcel.readException();
            Object typedObject = parcel.readTypedObject(a());
            com.mob.tools.a.d.a(context).b(context);
            parcel.recycle();
            parcel2.recycle();
            return typedObject;
        } catch (Throwable th2) {
            th = th2;
            parcel = parcelObtain2;
            parcel2 = parcelObtain;
        }
    }

    private static Parcelable.Creator<?> a() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(s.a("025deBdcdjdkdidcdlPg:dk2cdi=didkRe;dlfedk_cdiRdidk$e")), s.a("007;edgjgifdfcghgj"));
    }

    public static Object a(Context context, String str, long j) throws Throwable {
        int i;
        String str2;
        int i2;
        Object objA;
        Parcel parcel;
        Parcel parcel2;
        Object objCreateProxy;
        Object objA2;
        char c2;
        if (!com.mob.commons.d.e() || !com.mob.tools.utils.f.a().a(str) || (i = Build.VERSION.SDK_INT) < 23) {
            return null;
        }
        com.mob.tools.a.d dVarA = com.mob.tools.a.d.a(context);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Object[] objArr = new Object[1];
        if (i >= 31) {
            Object objA3 = dVarA.a(s.a("032dePdcdjdkdidcdlDgHdkScdiJdidk9e2dlfedkQcdi6didk^e8gjBfGdedg3fEfi0i") + "$" + s.a("007Tfjdgdi3gDdc8fWdj"), new Class[]{Long.TYPE}, new Object[]{0L});
            if (objA3 != null) {
                i2 = 0;
                str2 = "$";
                objA = dVarA.a(s.a("032de=dcdjdkdidcdl;g0dkRcdiXdidk3e6dlfedk9cdi4didk9e(gj'fIdedg$f6fi@i") + "$" + s.a("007)fjdgdiKg6dcBf^dj"), objA3, s.a("005Uffdgdi7g_dc"), (Class[]) null, (Object[]) null, (Object) null);
            } else {
                str2 = "$";
                i2 = 0;
                objA = null;
            }
        } else {
            str2 = "$";
            i2 = 0;
            objA = dVarA.a(s.a("032deVdcdjdkdidcdlKg=dkUcdiGdidkTeIdlfedk+cdi+didk[e:gjYfCdedg7f?fiFi"), (Object) null, s.a("028c;dj'fdif,gcdjdkdffl)fj+djPfcdif*dcgldjdkdddidc@fEdj"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, (Object) null);
        }
        Object obj = objA;
        String strA = s.a("025de:dcdjdkdidcdldkfidlelNf@djdddiMcf2hc?dedOejYf3dj");
        String strA2 = s.a("010<ej8fiUelHf$djdddi0cf");
        Class[] clsArr = new Class[1];
        clsArr[i2] = String.class;
        Object[] objArr2 = new Object[1];
        objArr2[i2] = s.a("008gQdkQcdiUdidkUe");
        IBinder iBinder = (IBinder) dVarA.a(strA, (Object) null, strA2, clsArr, objArr2, (Object) null);
        if (obj == null || iBinder == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(s.a("033deUdcdjdkdidcdlJg5dk>cdiXdidkYe$dleefedkScdiTdidkWe:hc$ded1ej8fFdj"));
            if (i >= 31) {
                parcelObtain.writeString(str);
                parcelObtain.writeTypedObject((Parcelable) obj, i2);
                Consumer consumer = new Consumer() { // from class: com.mob.tools.b.h.1
                    @Override // java.util.function.Consumer
                    public void accept(Object obj2) {
                        try {
                            objArr[0] = obj2;
                        } finally {
                            try {
                            } finally {
                            }
                        }
                    }
                };
                StringBuilder sb = new StringBuilder(s.a("032deSdcdjdkdidcdl]g-dk^cdiUdidkEeVdlfedkYcdi5didk[e1hcNdedEej5f-dj"));
                String str3 = str2;
                sb.append(str3);
                sb.append(s.a("027-idMfi0eddgdjdj^fei4fedk4cdiZdidk<eDfcdj9de>fiRjSdkdjKi"));
                String string = sb.toString();
                Class[] clsArr2 = new Class[3];
                clsArr2[i2] = Executor.class;
                clsArr2[1] = Consumer.class;
                clsArr2[2] = CancellationSignal.class;
                Object[] objArr3 = new Object[3];
                objArr3[i2] = Executors.newSingleThreadExecutor();
                objArr3[1] = consumer;
                objArr3[2] = null;
                Object objA4 = dVarA.a(string, clsArr2, objArr3);
                String strA3 = s.a("012i@dkgj$fcfWdiddOf)djeedc");
                Class[] clsArr3 = new Class[1];
                clsArr3[i2] = Object.class;
                Object[] objArr4 = new Object[1];
                objArr4[i2] = consumer;
                try {
                    String str4 = (String) dVarA.a(AppOpsManager.class, (Object) null, strA3, clsArr3, objArr4, (Object) null);
                    if (TextUtils.isEmpty(str4)) {
                        parcel = parcelObtain2;
                    } else {
                        parcelObtain.writeStrongInterface((IInterface) objA4);
                        parcelObtain.writeString(context.getPackageName());
                        parcelObtain.writeString(context.getAttributionTag());
                        parcelObtain.writeString(str4);
                        parcel = parcelObtain2;
                        try {
                            iBinder.transact(((Integer) dVarA.a(s.a("033de<dcdjdkdidcdl>g@dk<cdiXdidkXeJdleefedkXcdiYdidk7eUhcBded(ejXfSdj") + str3 + s.a("004(elWi(dgff"), s.a("0305fcgjfdegelfdedfceeghegdhej3fiPeddgdjdj<fei,fedk'cdi_didkBe"), null, -1)).intValue(), parcelObtain, parcel, 0);
                        } catch (Throwable th) {
                            th = th;
                            parcel2 = parcelObtain;
                            parcel.recycle();
                            parcel2.recycle();
                            com.mob.tools.a.d.a(context).b(context);
                            throw th;
                        }
                    }
                    parcel2 = parcelObtain;
                    c2 = 0;
                    parcel.readException();
                    countDownLatch.await(j, TimeUnit.MILLISECONDS);
                    Object obj2 = objArr[c2];
                    parcel.recycle();
                    parcel2.recycle();
                    com.mob.tools.a.d.a(context).b(context);
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    parcel = parcelObtain2;
                }
            } else {
                parcel = parcelObtain2;
                String str5 = str2;
                try {
                    parcelObtain.writeInt(1);
                    try {
                        dVarA.a(obj.getClass(), obj, s.a("013UfgdjdiKif4fcdkglKd6djTcfg"), new Class[]{Parcel.class, Integer.TYPE}, new Object[]{parcelObtain, 0}, (Object) null);
                        HashMap map = new HashMap();
                        final int iIdentityHashCode = System.identityHashCode(map);
                        try {
                            map.put(s.a("0177dk)eQfedk7cdi0didk%eCed-hde;ej'fKdc"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.b.h.2
                                @Override // com.mob.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr5) {
                                    if (objArr5 != null) {
                                        try {
                                            if (objArr5.length > 0) {
                                                MobLog.getInstance().d("[212] oncge" + objArr5[0], new Object[0]);
                                                Object obj3 = objArr5[0];
                                                if (!(obj3 instanceof List) || ((List) obj3).size() <= 0) {
                                                    objArr[0] = objArr5[0];
                                                } else {
                                                    objArr[0] = ((List) objArr5[0]).get(r5.size() - 1);
                                                }
                                            }
                                        } finally {
                                            try {
                                            } catch (Throwable th3) {
                                            }
                                        }
                                    }
                                    countDownLatch.countDown();
                                    return null;
                                }
                            });
                            map.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.b.h.3
                                @Override // com.mob.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr5) {
                                    if (objArr5 != null) {
                                        Object obj3 = objArr5[0];
                                        if (obj3 != null) {
                                            return Boolean.valueOf(obj3.hashCode() == iIdentityHashCode);
                                        }
                                    }
                                    return Boolean.FALSE;
                                }
                            });
                            map.put(s.a("008hd*fiShDeddkdc?f"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.b.h.4
                                @Override // com.mob.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr5) {
                                    return Integer.valueOf(iIdentityHashCode);
                                }
                            });
                            objCreateProxy = ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) map, (Class<?>[]) new Class[]{Class.forName(s.a("033deEdcdjdkdidcdlXgEdkWcdiLdidk9e(dlfedk?cdiKdidkKeTfedifi+ifef)dj"))});
                        } catch (Throwable th3) {
                            MobLog.getInstance().d(th3);
                            objCreateProxy = null;
                        }
                        if (Build.VERSION.SDK_INT >= 30) {
                            objA2 = dVarA.a(s.a("032deGdcdjdkdidcdl]g5dkUcdiCdidk'eIdlfedkScdiLdidk$e;hcAded<ej(f%dj") + str5 + s.a("025Nfedk3cdiHdidk6e8fedifiZifef^djfcdj%deZfiEjJdkdjOi"), new Class[]{Class.forName(s.a("032de8dcdjdkdidcdl?gIdk_cdi%didkCe dlfedkJcdi6didk2e=hcVded2ej6f)dj")), Class.forName(s.a("033de?dcdjdkdidcdl@g!dk4cdi>didk@e<dlfedk=cdi+didkTe?fedifi@ifefIdj"))}, new Object[]{DH.SyncMtd.getSystemServiceSafe(s.a("008g9dk3cdi1didkUe")), objCreateProxy});
                            dVarA.a(objA2.getClass(), objA2, s.a("008Ydj'f<ejdifi>if!dj"), new Class[]{Executor.class}, new Object[]{Executors.newSingleThreadExecutor()}, (Object) null);
                        } else {
                            objA2 = dVarA.a(s.a("032de8dcdjdkdidcdl4g6dk*cdi[didk7e1dlfedk(cdi(didk6eUhc]dedRej_f+dj") + str5 + s.a("017PfedifiOifef0djfcdj$deIfi)j>dkdjFi"), new Class[]{Class.forName(s.a("032de9dcdjdkdidcdl@gOdkUcdi0didk.eIdlfedk cdiLdidkVe=hc[dedKejEfHdj")), Class.forName(s.a("033de'dcdjdkdidcdlIg'dkYcdi*didk1eAdlfedk2cdi,didkBeVfedifi_ifef]dj")), Looper.class}, new Object[]{DH.SyncMtd.getSystemServiceSafe(s.a("008g3dk]cdi)didkLe")), objCreateProxy, l.a().c()});
                        }
                        parcel2 = parcelObtain;
                        try {
                            parcel2.writeStrongBinder((IBinder) objA2);
                            parcel2.writeInt(0);
                            parcel2.writeString(context.getPackageName());
                            c2 = 0;
                            iBinder.transact(((Integer) dVarA.a(s.a("033deYdcdjdkdidcdl*g?dk1cdi3didk(eJdleefedk>cdiEdidkKe0hc!dedSej*fSdj") + str5 + s.a("0045el]i@dgff"), s.a("034Afcgjfdegelfdedfceeghegdhdj1fNdedgVf2fiPi6fedkLcdi<didkTeAek+jCdcBdifDfi"), null, -1)).intValue(), parcel2, parcel, 0);
                            parcel.readException();
                            countDownLatch.await(j, TimeUnit.MILLISECONDS);
                            Object obj22 = objArr[c2];
                            parcel.recycle();
                            parcel2.recycle();
                            com.mob.tools.a.d.a(context).b(context);
                            return obj22;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        parcel2 = parcelObtain;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    parcel2 = parcelObtain;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            parcel = parcelObtain2;
        }
        parcel2 = parcelObtain;
        parcel.recycle();
        parcel2.recycle();
        com.mob.tools.a.d.a(context).b(context);
        throw th;
    }
}
