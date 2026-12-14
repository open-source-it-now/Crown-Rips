package p123K2;

import android.app.ActivityManager;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.concurrent.TimeUnit;
import p098I1.InterfaceC0927n;

/* JADX INFO: renamed from: K2.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1199o implements InterfaceC0927n {

    /* JADX INFO: renamed from: b */
    private static final long f3870b = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a */
    private final ActivityManager f3871a;

    public C1199o(ActivityManager activityManager) {
        this.f3871a = activityManager;
    }

    /* JADX INFO: renamed from: b */
    private int m4481b() {
        int iMin = Math.min(this.f3871a.getMemoryClass() * 1048576, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        return iMin / 4;
    }

    @Override // p098I1.InterfaceC0927n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1209y get() {
        return new C1209y(m4481b(), UserVerificationMethods.USER_VERIFY_HANDPRINT, Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER, f3870b);
    }
}
