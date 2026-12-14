package io.sentry.android.core;

import android.app.Activity;
import android.graphics.Bitmap;
import io.sentry.C6950H;
import io.sentry.C7023V2;
import io.sentry.C7346b;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6925C;
import io.sentry.android.core.internal.util.AbstractC7199x;
import io.sentry.android.core.internal.util.C7181f;
import io.sentry.android.core.internal.util.C7189n;
import io.sentry.protocol.C7541E;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ScreenshotEventProcessor implements InterfaceC6925C {

    /* JADX INFO: renamed from: a */
    private final SentryAndroidOptions f28005a;

    /* JADX INFO: renamed from: b */
    private final C7133e0 f28006b;

    /* JADX INFO: renamed from: c */
    private final C7189n f28007c = new C7189n(C7181f.m31303b(), 2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, C7133e0 c7133e0) {
        this.f28005a = (SentryAndroidOptions) AbstractC7706w.m33458c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f28006b = (C7133e0) AbstractC7706w.m33458c(c7133e0, "BuildInfoProvider is required");
        if (sentryAndroidOptions.isAttachScreenshot()) {
            AbstractC7691n.m33412a("Screenshot");
        }
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        final Bitmap bitmapM31336c;
        if (c7023v2.m30777z0()) {
            if (!this.f28005a.isAttachScreenshot()) {
                this.f28005a.getLogger().mo30530c(EnumC7422f3.DEBUG, "attachScreenshot is disabled.", new Object[0]);
                return c7023v2;
            }
            Activity activityM31371b = C7207l0.m31369c().m31371b();
            if (activityM31371b != null && !AbstractC7689l.m33398g(c6950h)) {
                boolean zM31320a = this.f28007c.m31320a();
                this.f28005a.getBeforeScreenshotCaptureCallback();
                if (!zM31320a && (bitmapM31336c = AbstractC7199x.m31336c(activityM31371b, this.f28005a.getThreadChecker(), this.f28005a.getLogger(), this.f28006b)) != null) {
                    c6950h.m30449m(C7346b.m31886a(new Callable() { // from class: io.sentry.android.core.N0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return AbstractC7199x.m31337d(bitmapM31336c, this.f27955a.f28005a.getLogger());
                        }
                    }, "screenshot.png", "image/png", false));
                    c6950h.m30447k("android:activity", activityM31371b);
                }
            }
        }
        return c7023v2;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: h */
    public C7541E mo30260h(C7541E c7541e, C6950H c6950h) {
        return c7541e;
    }
}
