package io.sentry.android.replay;

import android.view.View;
import android.view.ViewOverlay;
import android.view.ViewTreeObserver;
import io.sentry.C7725w3;
import io.sentry.EnumC7006S1;
import io.sentry.EnumC7422f3;
import io.sentry.android.replay.screenshot.C7304d;
import io.sentry.android.replay.screenshot.C7309i;
import io.sentry.android.replay.screenshot.InterfaceC7310j;
import io.sentry.android.replay.util.AbstractC7336q;
import io.sentry.android.replay.util.C7323d;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: io.sentry.android.replay.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewTreeObserverOnDrawListenerC7298q implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a */
    private final C7300s f28754a;

    /* JADX INFO: renamed from: b */
    private final C7725w3 f28755b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7267b f28756c;

    /* JADX INFO: renamed from: d */
    private WeakReference f28757d;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f28758e;

    /* JADX INFO: renamed from: f */
    private final C7323d f28759f;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f28760i;

    /* JADX INFO: renamed from: n */
    private final InterfaceC7310j f28761n;

    /* JADX INFO: renamed from: io.sentry.android.replay.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28762a;

        static {
            int[] iArr = new int[EnumC7006S1.values().length];
            try {
                iArr[EnumC7006S1.CANVAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7006S1.PIXEL_COPY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28762a = iArr;
        }
    }

    public ViewTreeObserverOnDrawListenerC7298q(C7300s config, C7725w3 options, InterfaceC7267b executorProvider, InterfaceC7299r interfaceC7299r) {
        InterfaceC7310j c7304d;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(executorProvider, "executorProvider");
        this.f28754a = config;
        this.f28755b = options;
        this.f28756c = executorProvider;
        this.f28758e = new AtomicBoolean(true);
        C7323d c7323d = new C7323d();
        this.f28759f = c7323d;
        this.f28760i = new AtomicBoolean(false);
        int i10 = a.f28762a[options.getSessionReplay().m33692n().ordinal()];
        if (i10 == 1) {
            c7304d = new C7304d(executorProvider, interfaceC7299r, options, config);
        } else {
            if (i10 != 2) {
                throw new C8206k();
            }
            c7304d = new C7309i(executorProvider, interfaceC7299r, options, config, c7323d);
        }
        this.f28761n = c7304d;
    }

    /* JADX INFO: renamed from: a */
    public final void m31709a(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        WeakReference weakReference = this.f28757d;
        m31714f(weakReference != null ? (View) weakReference.get() : null);
        WeakReference weakReference2 = this.f28757d;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f28757d = new WeakReference(root);
        AbstractC7336q.m31803a(root, this);
        this.f28760i.set(true);
        this.f28761n.onContentChanged();
    }

    /* JADX INFO: renamed from: b */
    public final void m31710b() {
        if (this.f28755b.getSessionReplay().m33699u()) {
            this.f28755b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Capturing screenshot, isCapturing: %s", Boolean.valueOf(this.f28758e.get()));
        }
        if (!this.f28758e.get()) {
            if (this.f28755b.getSessionReplay().m33699u()) {
                this.f28755b.getLogger().mo30530c(EnumC7422f3.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
                return;
            }
            return;
        }
        if (this.f28755b.getSessionReplay().m33699u()) {
            this.f28755b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s", Boolean.valueOf(this.f28760i.get()), Boolean.valueOf(this.f28761n.mo31731a()));
        }
        if (!this.f28760i.get()) {
            this.f28761n.mo31733c();
            return;
        }
        WeakReference weakReference = this.f28757d;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            this.f28755b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (AbstractC7345y.m31885a(view) == null) {
            this.f28755b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        try {
            this.f28760i.set(false);
            this.f28761n.mo31732b(view);
        } catch (Throwable th) {
            this.f28755b.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to capture replay recording", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m31711c() {
        this.f28758e.set(false);
        WeakReference weakReference = this.f28757d;
        m31714f(weakReference != null ? (View) weakReference.get() : null);
        WeakReference weakReference2 = this.f28757d;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f28761n.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m31712d() {
        this.f28758e.set(false);
        WeakReference weakReference = this.f28757d;
        m31714f(weakReference != null ? (View) weakReference.get() : null);
    }

    /* JADX INFO: renamed from: e */
    public final void m31713e() {
        View view;
        WeakReference weakReference = this.f28757d;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            AbstractC7336q.m31803a(view, this);
        }
        this.f28758e.set(true);
    }

    /* JADX INFO: renamed from: f */
    public final void m31714f(View view) {
        ViewOverlay overlay;
        if (this.f28755b.getReplayController().mo30635p() && view != null && (overlay = view.getOverlay()) != null) {
            overlay.remove(this.f28759f);
        }
        if (view != null) {
            AbstractC7336q.m31810h(view, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        if (this.f28758e.get()) {
            WeakReference weakReference = this.f28757d;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
                this.f28755b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            } else {
                this.f28760i.set(true);
                this.f28761n.onContentChanged();
            }
        }
    }
}
