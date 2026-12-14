package com.google.android.recaptcha;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzdz;
import com.google.android.recaptcha.internal.zzeq;
import kotlin.Metadata;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u000bJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\f\u0010\u000fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0087@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34231d2 = {"Lcom/google/android/recaptcha/Recaptcha;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "siteKey", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/recaptcha/RecaptchaTasksClient;", "fetchTaskClient", "(Landroid/app/Application;Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;", "getTasksClient", "", "timeout", "(Landroid/app/Application;Ljava/lang/String;J)Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/recaptcha/RecaptchaClient;", "fetchClient", "(Landroid/app/Application;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;", "Ll8/m;", "getClient-BWLJW6A", "(Landroid/app/Application;Ljava/lang/String;JLo8/c;)Ljava/lang/Object;", "getClient", "java.com.google.android.libraries.abuse.recaptcha.enterprise_enterprise"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class Recaptcha {
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    public static final Task<RecaptchaTasksClient> fetchTaskClient(Application application, String siteKey) {
        return zzdz.zze(application, siteKey);
    }

    /* JADX INFO: renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m40394getClientBWLJW6A$default(Recaptcha recaptcha, Application application, String str, long j10, InterfaceC8486c interfaceC8486c, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = 10000;
        }
        return recaptcha.m40395getClientBWLJW6A(application, str, j10, interfaceC8486c);
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String siteKey) {
        return zzdz.zzc(application, siteKey, 10000L);
    }

    public final Object fetchClient(Application application, String str, InterfaceC8486c interfaceC8486c) {
        return zzdz.zzd(application, str, interfaceC8486c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: getClient-BWLJW6A, reason: not valid java name */
    public final Object m40395getClientBWLJW6A(Application application, String str, long j10, InterfaceC8486c interfaceC8486c) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        if (interfaceC8486c instanceof Recaptcha$getClient$1) {
            recaptcha$getClient$1 = (Recaptcha$getClient$1) interfaceC8486c;
            int i10 = recaptcha$getClient$1.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                recaptcha$getClient$1.zzc = i10 - Integer.MIN_VALUE;
            } else {
                recaptcha$getClient$1 = new Recaptcha$getClient$1(this, interfaceC8486c);
            }
        } else {
            recaptcha$getClient$1 = new Recaptcha$getClient$1(this, interfaceC8486c);
        }
        Object objZzb = recaptcha$getClient$1.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = recaptcha$getClient$1.zzc;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objZzb);
                C8208m.a aVar = C8208m.f31136b;
                recaptcha$getClient$1.zzc = 1;
                objZzb = zzdz.zzb(application, str, j10, recaptcha$getClient$1);
                if (objZzb == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objZzb);
            }
            return C8208m.m35233b((zzeq) objZzb);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            return C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
    }

    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String siteKey, long timeout) {
        return zzdz.zzc(application, siteKey, timeout);
    }
}
