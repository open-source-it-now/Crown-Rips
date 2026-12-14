package p156N;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: N.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1599I implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    private final View f5332a;

    /* JADX INFO: renamed from: b */
    private ViewTreeObserver f5333b;

    /* JADX INFO: renamed from: c */
    private final Runnable f5334c;

    private ViewTreeObserverOnPreDrawListenerC1599I(View view, Runnable runnable) {
        this.f5332a = view;
        this.f5333b = view.getViewTreeObserver();
        this.f5334c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC1599I m6002a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC1599I viewTreeObserverOnPreDrawListenerC1599I = new ViewTreeObserverOnPreDrawListenerC1599I(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1599I);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1599I);
        return viewTreeObserverOnPreDrawListenerC1599I;
    }

    /* JADX INFO: renamed from: b */
    public void m6003b() {
        if (this.f5333b.isAlive()) {
            this.f5333b.removeOnPreDrawListener(this);
        } else {
            this.f5332a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f5332a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m6003b();
        this.f5334c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f5333b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m6003b();
    }
}
