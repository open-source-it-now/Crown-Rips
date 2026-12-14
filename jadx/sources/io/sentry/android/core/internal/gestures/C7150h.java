package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.Window;
import androidx.core.view.GestureDetectorCompat;
import io.sentry.C7725w3;
import io.sentry.EnumC7034X3;
import io.sentry.EnumC7422f3;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7150h extends AbstractWindowCallbackC7152j {

    /* JADX INFO: renamed from: b */
    private final Window.Callback f28184b;

    /* JADX INFO: renamed from: c */
    private final GestureDetectorOnGestureListenerC7149g f28185c;

    /* JADX INFO: renamed from: d */
    private final GestureDetectorCompat f28186d;

    /* JADX INFO: renamed from: e */
    private final C7725w3 f28187e;

    /* JADX INFO: renamed from: f */
    private final b f28188f;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements b {
        a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        default MotionEvent m31194a(MotionEvent motionEvent) {
            return MotionEvent.obtain(motionEvent);
        }
    }

    public C7150h(Window.Callback callback, Context context, GestureDetectorOnGestureListenerC7149g gestureDetectorOnGestureListenerC7149g, C7725w3 c7725w3) {
        this(callback, new GestureDetectorCompat(context, gestureDetectorOnGestureListenerC7149g, new Handler(Looper.getMainLooper())), gestureDetectorOnGestureListenerC7149g, c7725w3, new a());
    }

    /* JADX INFO: renamed from: b */
    private void m31191b(MotionEvent motionEvent) {
        this.f28186d.m14647a(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            this.f28185c.m31178k(motionEvent);
        }
    }

    /* JADX INFO: renamed from: a */
    public Window.Callback m31192a() {
        return this.f28184b;
    }

    /* JADX INFO: renamed from: c */
    public void m31193c() {
        this.f28185c.m31179m(EnumC7034X3.CANCELLED);
    }

    @Override // io.sentry.android.core.internal.gestures.AbstractWindowCallbackC7152j, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            MotionEvent motionEventM31194a = this.f28188f.m31194a(motionEvent);
            try {
                m31191b(motionEventM31194a);
            } catch (Throwable th) {
                try {
                    if (this.f28187e != null) {
                        this.f28187e.getLogger().mo30529b(EnumC7422f3.ERROR, "Error dispatching touch event", th);
                    }
                } finally {
                    motionEventM31194a.recycle();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    C7150h(Window.Callback callback, GestureDetectorCompat gestureDetectorCompat, GestureDetectorOnGestureListenerC7149g gestureDetectorOnGestureListenerC7149g, C7725w3 c7725w3, b bVar) {
        super(callback);
        this.f28184b = callback;
        this.f28185c = gestureDetectorOnGestureListenerC7149g;
        this.f28187e = c7725w3;
        this.f28186d = gestureDetectorCompat;
        this.f28188f = bVar;
    }
}
