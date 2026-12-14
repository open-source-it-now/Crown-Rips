package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.drawable.AbstractC5211a;
import p156N.AbstractC1618W;
import p156N.C1604K0;
import p156N.C1669x0;
import p156N.InterfaceC1593F;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: com.google.android.material.internal.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5228n {

    /* JADX INFO: renamed from: com.google.android.material.internal.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1593F {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f21074a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ d f21075b;

        a(c cVar, d dVar) {
            this.f21074a = cVar;
            this.f21075b = dVar;
        }

        @Override // p156N.InterfaceC1593F
        /* JADX INFO: renamed from: a */
        public C1669x0 mo1123a(View view, C1669x0 c1669x0) {
            return this.f21074a.mo22551a(view, c1669x0, new d(this.f21075b));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        C1669x0 mo22551a(View view, C1669x0 c1669x0, d dVar);
    }

    /* JADX INFO: renamed from: b */
    public static void m23272b(View view, c cVar) {
        AbstractC1618W.m6128u0(view, new a(cVar, new d(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        m23279i(view);
    }

    /* JADX INFO: renamed from: c */
    public static float m23273c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public static Integer m23274d(View view) {
        ColorStateList colorStateListM23121f = AbstractC5211a.m23121f(view.getBackground());
        if (colorStateListM23121f != null) {
            return Integer.valueOf(colorStateListM23121f.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static InputMethodManager m23275e(View view) {
        return (InputMethodManager) AbstractC9471b.m40262k(view.getContext(), InputMethodManager.class);
    }

    /* JADX INFO: renamed from: f */
    public static float m23276f(View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        return elevation;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m23277g(View view) {
        return view.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: h */
    public static PorterDuff.Mode m23278h(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m23279i(View view) {
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m23280j(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.m
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5228n.m23281k(view, z10);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static void m23281k(View view, boolean z10) {
        C1604K0 c1604k0M6068H;
        if (!z10 || (c1604k0M6068H = AbstractC1618W.m6068H(view)) == null) {
            m23275e(view).showSoftInput(view, 1);
        } else {
            c1604k0M6068H.m6016g(C1669x0.o.m6457c());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d {

        /* JADX INFO: renamed from: a */
        public int f21076a;

        /* JADX INFO: renamed from: b */
        public int f21077b;

        /* JADX INFO: renamed from: c */
        public int f21078c;

        /* JADX INFO: renamed from: d */
        public int f21079d;

        public d(int i10, int i11, int i12, int i13) {
            this.f21076a = i10;
            this.f21077b = i11;
            this.f21078c = i12;
            this.f21079d = i13;
        }

        public d(d dVar) {
            this.f21076a = dVar.f21076a;
            this.f21077b = dVar.f21077b;
            this.f21078c = dVar.f21078c;
            this.f21079d = dVar.f21079d;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            view.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
