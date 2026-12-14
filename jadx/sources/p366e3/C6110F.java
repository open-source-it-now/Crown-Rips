package p366e3;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.facebook.C4322M;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p430j3.C7754a;

/* JADX INFO: renamed from: e3.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6110F {

    /* JADX INFO: renamed from: a */
    public static final C6110F f23121a = new C6110F();

    /* JADX INFO: renamed from: e3.F$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo25934a(String str);
    }

    /* JADX INFO: renamed from: e3.F$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InstallReferrerStateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InstallReferrerClient f23122a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ a f23123b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CountDownLatch f23124c;

        b(InstallReferrerClient installReferrerClient, a aVar, CountDownLatch countDownLatch) {
            this.f23122a = installReferrerClient;
            this.f23123b = aVar;
            this.f23124c = countDownLatch;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            CountDownLatch countDownLatch = this.f23124c;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            CountDownLatch countDownLatch;
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                try {
                    if (i10 == 0) {
                        try {
                            ReferrerDetails installReferrer = this.f23122a.getInstallReferrer();
                            Intrinsics.checkNotNullExpressionValue(installReferrer, "{\n                      …r\n                      }");
                            String installReferrer2 = installReferrer.getInstallReferrer();
                            if (installReferrer2 != null && (StringsKt.m34864Q(installReferrer2, "fb", false, 2, null) || StringsKt.m34864Q(installReferrer2, "facebook", false, 2, null))) {
                                this.f23123b.mo25934a(installReferrer2);
                            }
                            C6110F.f23121a.m25933g();
                        } catch (RemoteException unused) {
                            countDownLatch = this.f23124c;
                            if (countDownLatch == null) {
                                return;
                            }
                        }
                    } else if (i10 == 2) {
                        C6110F.f23121a.m25933g();
                    }
                    try {
                        this.f23122a.endConnection();
                    } catch (Exception unused2) {
                    }
                    countDownLatch = this.f23124c;
                    if (countDownLatch == null) {
                        return;
                    }
                    countDownLatch.countDown();
                } catch (Throwable th) {
                    CountDownLatch countDownLatch2 = this.f23124c;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                C7754a.m33776b(th2, this);
            }
        }
    }

    private C6110F() {
    }

    /* JADX INFO: renamed from: b */
    private final boolean m25928b() {
        return C4322M.m19014m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    /* JADX INFO: renamed from: c */
    private final void m25929c(a aVar, CountDownLatch countDownLatch) {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(C4322M.m19014m()).build();
        try {
            installReferrerClientBuild.startConnection(new b(installReferrerClientBuild, aVar, countDownLatch));
        } catch (Exception unused) {
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m25930d(C6110F c6110f, a aVar, CountDownLatch countDownLatch, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            countDownLatch = null;
        }
        c6110f.m25929c(aVar, countDownLatch);
    }

    /* JADX INFO: renamed from: e */
    public static final void m25931e(a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C6110F c6110f = f23121a;
        if (c6110f.m25928b()) {
            return;
        }
        m25930d(c6110f, callback, null, 2, null);
    }

    /* JADX INFO: renamed from: f */
    public static final void m25932f(a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C6110F c6110f = f23121a;
        if (c6110f.m25928b()) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c6110f.m25929c(callback, countDownLatch);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m25933g() {
        C4322M.m19014m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
