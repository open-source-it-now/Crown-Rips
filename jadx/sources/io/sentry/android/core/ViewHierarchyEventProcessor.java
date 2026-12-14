package io.sentry.android.core;

import android.app.Activity;
import android.support.v4.media.session.AbstractC3267b;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import io.sentry.C6950H;
import io.sentry.C7023V2;
import io.sentry.C7346b;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6925C;
import io.sentry.android.core.internal.gestures.AbstractC7151i;
import io.sentry.android.core.internal.util.AbstractC7186k;
import io.sentry.android.core.internal.util.C7181f;
import io.sentry.android.core.internal.util.C7185j;
import io.sentry.android.core.internal.util.C7189n;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7546J;
import io.sentry.protocol.C7547K;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.thread.InterfaceC7701a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewHierarchyEventProcessor implements InterfaceC6925C {

    /* JADX INFO: renamed from: a */
    private final SentryAndroidOptions f28064a;

    /* JADX INFO: renamed from: b */
    private final C7189n f28065b = new C7189n(C7181f.m31303b(), 2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f28064a = (SentryAndroidOptions) AbstractC7706w.m33458c(sentryAndroidOptions, "SentryAndroidOptions is required");
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            AbstractC7691n.m33412a("ViewHierarchy");
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31048a(AtomicReference atomicReference, View view, List list, CountDownLatch countDownLatch, ILogger iLogger) {
        try {
            atomicReference.set(m31052f(view, list));
            countDownLatch.countDown();
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed to process view hierarchy.", th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m31049b(View view, C7547K c7547k, List list) {
        if (view instanceof ViewGroup) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                AbstractC3267b.m12643a(it.next());
                throw null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(childCount);
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    C7547K c7547kM31053i = m31053i(childAt);
                    arrayList.add(c7547kM31053i);
                    m31049b(childAt, c7547kM31053i, list);
                }
            }
            c7547k.m32672m(arrayList);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C7546J m31050d(Activity activity, ILogger iLogger) {
        return m31051e(activity, new ArrayList(0), C7185j.m31308e(), iLogger);
    }

    /* JADX INFO: renamed from: e */
    public static C7546J m31051e(Activity activity, final List list, InterfaceC7701a interfaceC7701a, ILogger iLogger) {
        final ILogger iLogger2;
        Throwable th;
        if (activity == null) {
            iLogger.mo30530c(EnumC7422f3.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            iLogger.mo30530c(EnumC7422f3.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        final View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            iLogger.mo30530c(EnumC7422f3.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
            return null;
        }
        try {
            if (!interfaceC7701a.mo31311c()) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final AtomicReference atomicReference = new AtomicReference(null);
                iLogger2 = iLogger;
                try {
                    activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.a1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewHierarchyEventProcessor.m31048a(atomicReference, viewPeekDecorView, list, countDownLatch, iLogger2);
                        }
                    });
                    if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                        return (C7546J) atomicReference.get();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    iLogger2.mo30529b(EnumC7422f3.ERROR, "Failed to process view hierarchy.", th);
                }
                return null;
            }
            try {
                return m31052f(viewPeekDecorView, list);
            } catch (Throwable th3) {
                th = th3;
                iLogger2 = iLogger;
            }
        } catch (Throwable th4) {
            th = th4;
            iLogger2 = iLogger;
        }
        th = th;
        iLogger2.mo30529b(EnumC7422f3.ERROR, "Failed to process view hierarchy.", th);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C7546J m31052f(View view, List list) {
        ArrayList arrayList = new ArrayList(1);
        C7546J c7546j = new C7546J("android_view_system", arrayList);
        C7547K c7547kM31053i = m31053i(view);
        arrayList.add(c7547kM31053i);
        m31049b(view, c7547kM31053i, list);
        return c7546j;
    }

    /* JADX INFO: renamed from: i */
    private static C7547K m31053i(View view) {
        C7547K c7547k = new C7547K();
        c7547k.m32675p(AbstractC7186k.m31315a(view));
        try {
            c7547k.m32674o(AbstractC7151i.m31196b(view));
        } catch (Throwable unused) {
        }
        c7547k.m32679t(Double.valueOf(view.getX()));
        c7547k.m32680u(Double.valueOf(view.getY()));
        c7547k.m32678s(Double.valueOf(view.getWidth()));
        c7547k.m32673n(Double.valueOf(view.getHeight()));
        c7547k.m32671l(Double.valueOf(view.getAlpha()));
        int visibility = view.getVisibility();
        if (visibility == 0) {
            c7547k.m32677r("visible");
        } else if (visibility == 4) {
            c7547k.m32677r("invisible");
        } else if (visibility == 8) {
            c7547k.m32677r("gone");
        }
        return c7547k;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        C7546J c7546jM31051e;
        if (c7023v2.m30777z0()) {
            if (!this.f28064a.isAttachViewHierarchy()) {
                this.f28064a.getLogger().mo30530c(EnumC7422f3.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
                return c7023v2;
            }
            if (!AbstractC7689l.m33398g(c6950h)) {
                boolean zM31320a = this.f28065b.m31320a();
                this.f28064a.getBeforeViewHierarchyCaptureCallback();
                if (!zM31320a && (c7546jM31051e = m31051e(C7207l0.m31369c().m31371b(), this.f28064a.getViewHierarchyExporters(), this.f28064a.getThreadChecker(), this.f28064a.getLogger())) != null) {
                    c6950h.m30451o(C7346b.m31888c(c7546jM31051e));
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
