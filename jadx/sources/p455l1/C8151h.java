package p455l1;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p466m1.C8248a;
import p466m1.C8253f;

/* JADX INFO: renamed from: l1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8151h {

    /* JADX INFO: renamed from: a */
    public static final C8151h f31017a = new C8151h();

    /* JADX INFO: renamed from: l1.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private final C8248a f31018a;

        /* JADX INFO: renamed from: b */
        private final WeakReference f31019b;

        /* JADX INFO: renamed from: c */
        private final WeakReference f31020c;

        /* JADX INFO: renamed from: d */
        private final View.OnTouchListener f31021d;

        /* JADX INFO: renamed from: e */
        private boolean f31022e;

        public a(C8248a mapping, View rootView, View hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.f31018a = mapping;
            this.f31019b = new WeakReference(hostView);
            this.f31020c = new WeakReference(rootView);
            this.f31021d = C8253f.m35346h(hostView);
            this.f31022e = true;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m35135a() {
            return this.f31022e;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            View view2 = (View) this.f31020c.get();
            View view3 = (View) this.f31019b.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                C8145b.m35091d(this.f31018a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.f31021d;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    private C8151h() {
    }

    /* JADX INFO: renamed from: a */
    public static final a m35134a(C8248a mapping, View rootView, View hostView) {
        if (C7754a.m33777c(C8151h.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8151h.class);
            return null;
        }
    }
}
