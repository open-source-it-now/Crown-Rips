package p123K2;

import com.google.android.gms.common.api.Api;
import java.util.concurrent.TimeUnit;
import p098I1.InterfaceC0927n;

/* JADX INFO: renamed from: K2.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1201q implements InterfaceC0927n {

    /* JADX INFO: renamed from: a */
    private static final long f3874a = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: b */
    private int m4485b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            return 1048576;
        }
        return iMin < 33554432 ? 2097152 : 4194304;
    }

    @Override // p098I1.InterfaceC0927n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1209y get() {
        int iM4485b = m4485b();
        return new C1209y(iM4485b, Api.BaseClientBuilder.API_PRIORITY_OTHER, iM4485b, Api.BaseClientBuilder.API_PRIORITY_OTHER, iM4485b / 8, f3874a);
    }
}
