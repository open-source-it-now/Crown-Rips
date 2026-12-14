package io.sentry.react.replay;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.AbstractC3714w;
import androidx.fragment.app.Fragment;
import io.sentry.C6997Q1;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7738z1;
import io.sentry.android.replay.ReplayIntegration;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.react.replay.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7606a extends AbstractC3714w.k {

    /* JADX INFO: renamed from: a */
    private final ILogger f29660a;

    /* JADX INFO: renamed from: b */
    private ReplayIntegration f29661b;

    /* JADX INFO: renamed from: c */
    private int f29662c = -1;

    /* JADX INFO: renamed from: d */
    private int f29663d = -1;

    /* JADX INFO: renamed from: e */
    private WeakReference f29664e;

    /* JADX INFO: renamed from: f */
    private ViewTreeObserver.OnGlobalLayoutListener f29665f;

    /* JADX INFO: renamed from: io.sentry.react.replay.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f29666a;

        a(WeakReference weakReference) {
            this.f29666a = weakReference;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view = (View) this.f29666a.get();
            if (view != null) {
                C7606a.this.m33093q(view);
            }
        }
    }

    public C7606a(ILogger iLogger) {
        this.f29660a = iLogger;
    }

    /* JADX INFO: renamed from: p */
    private void m33092p(View view) {
        a aVar = new a(new WeakReference(view));
        this.f29664e = new WeakReference(view);
        this.f29665f = aVar;
        view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m33093q(View view) {
        try {
            DisplayMetrics displayMetrics = view.getContext().getResources().getDisplayMetrics();
            int i10 = displayMetrics.widthPixels;
            int i11 = displayMetrics.heightPixels;
            if (this.f29662c == i10 && this.f29663d == i11) {
                return;
            }
            this.f29662c = i10;
            this.f29663d = i11;
            m33096t(i10, i11);
        } catch (Exception e10) {
            this.f29660a.mo30529b(EnumC7422f3.DEBUG, "Failed to check window size", e10);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m33094r() {
        WeakReference weakReference = this.f29664e;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && this.f29665f != null) {
            try {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this.f29665f);
                }
            } catch (Exception e10) {
                this.f29660a.mo30529b(EnumC7422f3.DEBUG, "Failed to remove layout change listener", e10);
            }
        }
        this.f29664e = null;
        this.f29665f = null;
    }

    /* JADX INFO: renamed from: s */
    private ReplayIntegration m33095s() {
        try {
            InterfaceC7738z1 replayController = C6997Q1.m30636z().mo30559j().getReplayController();
            if (replayController instanceof ReplayIntegration) {
                return (ReplayIntegration) replayController;
            }
            this.f29660a.mo30530c(EnumC7422f3.DEBUG, "Error getting replay integration", new Object[0]);
            return null;
        } catch (Exception e10) {
            this.f29660a.mo30529b(EnumC7422f3.DEBUG, "Error getting replay integration", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m33096t(int i10, int i11) {
        if (this.f29661b == null) {
            this.f29661b = m33095s();
        }
        ReplayIntegration replayIntegration = this.f29661b;
        if (replayIntegration == null) {
            return;
        }
        try {
            replayIntegration.mo31521j(i10, i11);
        } catch (Exception e10) {
            this.f29660a.mo30529b(EnumC7422f3.DEBUG, "Failed to notify replay integration of size change", e10);
        }
    }

    @Override // androidx.fragment.app.AbstractC3714w.k
    /* JADX INFO: renamed from: m */
    public void mo16146m(AbstractC3714w abstractC3714w, Fragment fragment, View view, Bundle bundle) {
        m33094r();
        m33092p(view);
    }

    @Override // androidx.fragment.app.AbstractC3714w.k
    /* JADX INFO: renamed from: n */
    public void mo16147n(AbstractC3714w abstractC3714w, Fragment fragment) {
        m33094r();
    }
}
