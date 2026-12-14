package io.sentry.android.core.internal.util;

import android.content.ContentProvider;
import io.sentry.C6981N0;
import io.sentry.android.core.C7133e0;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7187l {

    /* JADX INFO: renamed from: a */
    private final C7133e0 f28304a;

    public C7187l() {
        this(new C7133e0(C6981N0.m30595e()));
    }

    /* JADX INFO: renamed from: a */
    public void m31316a(ContentProvider contentProvider) {
        int iM31140d = this.f28304a.m31140d();
        if (iM31140d < 26 || iM31140d > 28) {
            return;
        }
        String callingPackage = contentProvider.getCallingPackage();
        String packageName = contentProvider.getContext().getPackageName();
        if (callingPackage == null || !callingPackage.equals(packageName)) {
            throw new SecurityException("Provider does not allow for granting of Uri permissions");
        }
    }

    public C7187l(C7133e0 c7133e0) {
        this.f28304a = c7133e0;
    }
}
