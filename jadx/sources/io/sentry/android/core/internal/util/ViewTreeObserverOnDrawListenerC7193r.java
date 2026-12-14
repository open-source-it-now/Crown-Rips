package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import io.sentry.android.core.C7133e0;
import io.sentry.android.core.internal.gestures.WindowCallbackC7144b;
import io.sentry.android.core.performance.C7225j;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ViewTreeObserverOnDrawListenerC7193r implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a */
    private final Handler f28319a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    private final AtomicReference f28320b;

    /* JADX INFO: renamed from: c */
    private final Runnable f28321c;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnDrawListener(ViewTreeObserverOnDrawListenerC7193r.this);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    private ViewTreeObserverOnDrawListenerC7193r(View view, Runnable runnable) {
        this.f28320b = new AtomicReference(view);
        this.f28321c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31322a(ViewTreeObserverOnDrawListenerC7193r viewTreeObserverOnDrawListenerC7193r, View view) {
        viewTreeObserverOnDrawListenerC7193r.getClass();
        view.getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC7193r);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m31323b(Window window, Window.Callback callback, Runnable runnable, C7133e0 c7133e0) {
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView != null) {
            window.setCallback(callback);
            m31326e(viewPeekDecorView, runnable, c7133e0);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m31324c(View view) {
        return view.getViewTreeObserver().isAlive() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: d */
    public static void m31325d(Activity activity, final Runnable runnable, final C7133e0 c7133e0) {
        final Window window = activity.getWindow();
        if (window != null) {
            View viewPeekDecorView = window.peekDecorView();
            if (viewPeekDecorView != null) {
                m31326e(viewPeekDecorView, runnable, c7133e0);
            } else {
                final Window.Callback callback = window.getCallback();
                window.setCallback(new C7225j(callback != null ? callback : new WindowCallbackC7144b(), new Runnable() { // from class: io.sentry.android.core.internal.util.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewTreeObserverOnDrawListenerC7193r.m31323b(window, callback, runnable, c7133e0);
                    }
                }));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m31326e(View view, Runnable runnable, C7133e0 c7133e0) {
        ViewTreeObserverOnDrawListenerC7193r viewTreeObserverOnDrawListenerC7193r = new ViewTreeObserverOnDrawListenerC7193r(view, runnable);
        if (c7133e0.m31140d() >= 26 || m31324c(view)) {
            view.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC7193r);
        } else {
            view.addOnAttachStateChangeListener(viewTreeObserverOnDrawListenerC7193r.new a());
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View view = (View) this.f28320b.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.sentry.android.core.internal.util.q
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserverOnDrawListenerC7193r.m31322a(this.f28317a, view);
            }
        });
        this.f28319a.postAtFrontOfQueue(this.f28321c);
    }
}
