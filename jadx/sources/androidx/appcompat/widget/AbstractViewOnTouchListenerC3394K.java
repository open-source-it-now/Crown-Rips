package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p439k.InterfaceC7813e;

/* JADX INFO: renamed from: androidx.appcompat.widget.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC3394K implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    private final float f12415a;

    /* JADX INFO: renamed from: b */
    private final int f12416b;

    /* JADX INFO: renamed from: c */
    private final int f12417c;

    /* JADX INFO: renamed from: d */
    final View f12418d;

    /* JADX INFO: renamed from: e */
    private Runnable f12419e;

    /* JADX INFO: renamed from: f */
    private Runnable f12420f;

    /* JADX INFO: renamed from: i */
    private boolean f12421i;

    /* JADX INFO: renamed from: n */
    private int f12422n;

    /* JADX INFO: renamed from: o */
    private final int[] f12423o = new int[2];

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC3394K.this.f12418d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC3394K.this.m13472e();
        }
    }

    public AbstractViewOnTouchListenerC3394K(View view) {
        this.f12418d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f12415a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f12416b = tapTimeout;
        this.f12417c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: a */
    private void m13465a() {
        Runnable runnable = this.f12420f;
        if (runnable != null) {
            this.f12418d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f12419e;
        if (runnable2 != null) {
            this.f12418d.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m13466f(MotionEvent motionEvent) {
        C3392I c3392i;
        View view = this.f12418d;
        InterfaceC7813e interfaceC7813eMo13101b = mo13101b();
        if (interfaceC7813eMo13101b != null && interfaceC7813eMo13101b.mo13135a() && (c3392i = (C3392I) interfaceC7813eMo13101b.mo13137i()) != null && c3392i.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m13469i(view, motionEventObtainNoHistory);
            m13470j(c3392i, motionEventObtainNoHistory);
            boolean zMo13453e = c3392i.mo13453e(motionEventObtainNoHistory, this.f12422n);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo13453e && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX INFO: renamed from: g */
    private boolean m13467g(MotionEvent motionEvent) {
        View view = this.f12418d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f12422n = motionEvent.getPointerId(0);
            if (this.f12419e == null) {
                this.f12419e = new a();
            }
            view.postDelayed(this.f12419e, this.f12416b);
            if (this.f12420f == null) {
                this.f12420f = new b();
            }
            view.postDelayed(this.f12420f, this.f12417c);
        } else if (actionMasked == 1) {
            m13465a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f12422n);
            if (iFindPointerIndex >= 0 && !m13468h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f12415a)) {
                m13465a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            m13465a();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m13468h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    /* JADX INFO: renamed from: i */
    private boolean m13469i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f12423o;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m13470j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f12423o;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC7813e mo13101b();

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo13102c();

    /* JADX INFO: renamed from: d */
    protected boolean mo13471d() {
        InterfaceC7813e interfaceC7813eMo13101b = mo13101b();
        if (interfaceC7813eMo13101b == null || !interfaceC7813eMo13101b.mo13135a()) {
            return true;
        }
        interfaceC7813eMo13101b.dismiss();
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m13472e() {
        m13465a();
        View view = this.f12418d;
        if (view.isEnabled() && !view.isLongClickable() && mo13102c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f12421i = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f12421i;
        if (z11) {
            z10 = m13466f(motionEvent) || !mo13471d();
        } else {
            z10 = m13467g(motionEvent) && mo13102c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f12418d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f12421i = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f12421i = false;
        this.f12422n = -1;
        Runnable runnable = this.f12419e;
        if (runnable != null) {
            this.f12418d.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
