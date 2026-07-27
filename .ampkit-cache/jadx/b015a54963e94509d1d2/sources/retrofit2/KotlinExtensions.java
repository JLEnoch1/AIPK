package retrofit2;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import defpackage.e31;
import defpackage.j90;
import defpackage.jj0;
import defpackage.k34;
import defpackage.lu;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class KotlinExtensions {

    /* JADX INFO: renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    @j90(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(o40 o40Var) {
            super(o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    public static final <T> Object await(final Call<T> call, o40<? super T> o40Var) {
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.l(new e31<Throwable, k34>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                invoke2(th);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                call.cancel();
            }
        });
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable th) {
                pn1.g(call2, NotificationCompat.CATEGORY_CALL);
                pn1.g(th, "t");
                lu luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(p83.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                pn1.g(call2, NotificationCompat.CATEGORY_CALL);
                pn1.g(response, "response");
                if (!response.isSuccessful()) {
                    lu luVar = muVar;
                    HttpException httpException = new HttpException(response);
                    Result.a aVar = Result.Companion;
                    luVar.resumeWith(Result.m788constructorimpl(p83.a(httpException)));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    muVar.resumeWith(Result.m788constructorimpl(tBody));
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                if (objTag == null) {
                    pn1.r();
                }
                pn1.b(objTag, "call.request().tag(Invocation::class.java)!!");
                Method method = ((Invocation) objTag).method();
                StringBuilder sb = new StringBuilder();
                sb.append("Response from ");
                pn1.b(method, "method");
                Class<?> declaringClass = method.getDeclaringClass();
                pn1.b(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append('.');
                sb.append(method.getName());
                sb.append(" was null but response body type was declared as non-null");
                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb.toString());
                lu luVar2 = muVar;
                Result.a aVar2 = Result.Companion;
                luVar2.resumeWith(Result.m788constructorimpl(p83.a(kotlinNullPointerException)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    public static final <T> Object awaitNullable(final Call<T> call, o40<? super T> o40Var) {
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.l(new e31<Throwable, k34>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                invoke2(th);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                call.cancel();
            }
        });
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable th) {
                pn1.g(call2, NotificationCompat.CATEGORY_CALL);
                pn1.g(th, "t");
                lu luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(p83.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                pn1.g(call2, NotificationCompat.CATEGORY_CALL);
                pn1.g(response, "response");
                if (response.isSuccessful()) {
                    muVar.resumeWith(Result.m788constructorimpl(response.body()));
                    return;
                }
                lu luVar = muVar;
                HttpException httpException = new HttpException(response);
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(p83.a(httpException)));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    public static final <T> Object awaitResponse(final Call<T> call, o40<? super Response<T>> o40Var) {
        final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.l(new e31<Throwable, k34>() { // from class: retrofit2.KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                invoke2(th);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                call.cancel();
            }
        });
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable th) {
                pn1.g(call2, NotificationCompat.CATEGORY_CALL);
                pn1.g(th, "t");
                lu luVar = muVar;
                Result.a aVar = Result.Companion;
                luVar.resumeWith(Result.m788constructorimpl(p83.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                pn1.g(call2, NotificationCompat.CATEGORY_CALL);
                pn1.g(response, "response");
                muVar.resumeWith(Result.m788constructorimpl(response));
            }
        });
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    public static final /* synthetic */ <T> T create(Retrofit retrofit) {
        pn1.g(retrofit, "$this$create");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) retrofit.create(Object.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object suspendAndThrow(final Exception exc, o40<?> o40Var) {
        final AnonymousClass1 anonymousClass1;
        if (o40Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) o40Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(o40Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            p83.b(obj);
            anonymousClass1.L$0 = exc;
            anonymousClass1.label = 1;
            jj0.a().dispatch(anonymousClass1.getContext(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(anonymousClass1);
                    Exception exc2 = exc;
                    Result.a aVar = Result.Companion;
                    o40VarC.resumeWith(Result.m788constructorimpl(p83.a(exc2)));
                }
            });
            Object objD2 = kotlin.coroutines.intrinsics.b.d();
            if (objD2 == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(anonymousClass1);
            }
            if (objD2 == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return k34.f23233a;
    }
}
