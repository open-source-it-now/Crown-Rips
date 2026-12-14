package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: androidx.appcompat.app.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC3340r extends Service {

    /* JADX INFO: renamed from: androidx.appcompat.app.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static int m12998a() {
            return UserVerificationMethods.USER_VERIFY_NONE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ServiceInfo m12997a(Context context) {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC3340r.class), a.m12998a() | 128);
    }
}
