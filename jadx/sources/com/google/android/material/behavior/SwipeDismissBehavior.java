package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p156N.AbstractC1618W;
import p168O.C1759i;
import p168O.InterfaceC1762l;
import p216S.C2238c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: a */
    C2238c f20429a;

    /* JADX INFO: renamed from: b */
    private boolean f20430b;

    /* JADX INFO: renamed from: c */
    private boolean f20431c;

    /* JADX INFO: renamed from: e */
    private boolean f20433e;

    /* JADX INFO: renamed from: d */
    private float f20432d = 0.0f;

    /* JADX INFO: renamed from: f */
    int f20434f = 2;

    /* JADX INFO: renamed from: g */
    float f20435g = 0.5f;

    /* JADX INFO: renamed from: h */
    float f20436h = 0.0f;

    /* JADX INFO: renamed from: i */
    float f20437i = 0.5f;

    /* JADX INFO: renamed from: j */
    private final C2238c.c f20438j = new C5148a();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5148a extends C2238c.c {

        /* JADX INFO: renamed from: a */
        private int f20439a;

        /* JADX INFO: renamed from: b */
        private int f20440b = -1;

        C5148a() {
        }

        /* JADX INFO: renamed from: n */
        private boolean m22460n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f20439a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f20435g);
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f20434f;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: a */
        public int mo8684a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = view.getLayoutDirection() == 1;
            int i12 = SwipeDismissBehavior.this.f20434f;
            if (i12 == 0) {
                if (z10) {
                    width = this.f20439a - view.getWidth();
                    width2 = this.f20439a;
                } else {
                    width = this.f20439a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f20439a - view.getWidth();
                width2 = this.f20439a + view.getWidth();
            } else if (z10) {
                width = this.f20439a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f20439a - view.getWidth();
                width2 = this.f20439a;
            }
            return SwipeDismissBehavior.m22452H(width, i10, width2);
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: b */
        public int mo8685b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: d */
        public int mo8687d(View view) {
            return view.getWidth();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: i */
        public void mo8692i(View view, int i10) {
            this.f20440b = i10;
            this.f20439a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f20431c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f20431c = false;
            }
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: j */
        public void mo8693j(int i10) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: k */
        public void mo8694k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f20436h;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f20437i;
            float fAbs = Math.abs(i10 - this.f20439a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m22451G(0.0f, 1.0f - SwipeDismissBehavior.m22454J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: l */
        public void mo8695l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            this.f20440b = -1;
            int width = view.getWidth();
            if (m22460n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f20439a;
                    if (left < i11) {
                        i10 = this.f20439a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f20439a - width;
                }
                z10 = true;
            } else {
                i10 = this.f20439a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f20429a.m8670O(i10, view.getTop())) {
                view.postOnAnimation(new RunnableC5150c(view, z10));
            } else if (z10) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: m */
        public boolean mo8696m(View view, int i10) {
            int i11 = this.f20440b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.mo22456F(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5149b implements InterfaceC1762l {
        C5149b() {
        }

        @Override // p168O.InterfaceC1762l
        /* JADX INFO: renamed from: a */
        public boolean mo6976a(View view, InterfaceC1762l.a aVar) {
            if (!SwipeDismissBehavior.this.mo22456F(view)) {
                return false;
            }
            boolean z10 = view.getLayoutDirection() == 1;
            int i10 = SwipeDismissBehavior.this.f20434f;
            AbstractC1618W.m6079S(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class RunnableC5150c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final View f20443a;

        /* JADX INFO: renamed from: b */
        private final boolean f20444b;

        RunnableC5150c(View view, boolean z10) {
            this.f20443a = view;
            this.f20444b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2238c c2238c = SwipeDismissBehavior.this.f20429a;
            if (c2238c != null && c2238c.m8678m(true)) {
                this.f20443a.postOnAnimation(this);
            } else if (this.f20444b) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    static float m22451G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    /* JADX INFO: renamed from: H */
    static int m22452H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    /* JADX INFO: renamed from: I */
    private void m22453I(ViewGroup viewGroup) {
        if (this.f20429a == null) {
            this.f20429a = this.f20433e ? C2238c.m8653n(viewGroup, this.f20432d, this.f20438j) : C2238c.m8654o(viewGroup, this.f20438j);
        }
    }

    /* JADX INFO: renamed from: J */
    static float m22454J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    /* JADX INFO: renamed from: N */
    private void m22455N(View view) {
        AbstractC1618W.m6092c0(view, 1048576);
        if (mo22456F(view)) {
            AbstractC1618W.m6096e0(view, C1759i.a.f5816y, null, new C5149b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: D */
    public boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f20429a == null) {
            return false;
        }
        if (this.f20431c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f20429a.m8665F(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean mo22456F(View view) {
        return true;
    }

    /* JADX INFO: renamed from: K */
    public void m22457K(float f10) {
        this.f20437i = m22451G(0.0f, f10, 1.0f);
    }

    /* JADX INFO: renamed from: L */
    public void m22458L(float f10) {
        this.f20436h = m22451G(0.0f, f10, 1.0f);
    }

    /* JADX INFO: renamed from: M */
    public void m22459M(int i10) {
        this.f20434f = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: k */
    public boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM14370z = this.f20430b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM14370z = coordinatorLayout.m14370z(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f20430b = zM14370z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f20430b = false;
        }
        if (zM14370z) {
            m22453I(coordinatorLayout);
            if (!this.f20431c && this.f20429a.m8671P(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        boolean zMo14386l = super.mo14386l(coordinatorLayout, view, i10);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            m22455N(view);
        }
        return zMo14386l;
    }
}
