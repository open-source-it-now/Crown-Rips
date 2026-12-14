package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.C3398O;
import p376f.AbstractC6393d;
import p376f.AbstractC6396g;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnKeyListenerC3368l extends AbstractC3364h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC3366j, View.OnKeyListener {

    /* JADX INFO: renamed from: B */
    private static final int f12221B = AbstractC6396g.f24396m;

    /* JADX INFO: renamed from: A */
    private boolean f12222A;

    /* JADX INFO: renamed from: b */
    private final Context f12223b;

    /* JADX INFO: renamed from: c */
    private final C3361e f12224c;

    /* JADX INFO: renamed from: d */
    private final C3360d f12225d;

    /* JADX INFO: renamed from: e */
    private final boolean f12226e;

    /* JADX INFO: renamed from: f */
    private final int f12227f;

    /* JADX INFO: renamed from: i */
    private final int f12228i;

    /* JADX INFO: renamed from: n */
    private final int f12229n;

    /* JADX INFO: renamed from: o */
    final C3398O f12230o;

    /* JADX INFO: renamed from: r */
    private PopupWindow.OnDismissListener f12233r;

    /* JADX INFO: renamed from: s */
    private View f12234s;

    /* JADX INFO: renamed from: t */
    View f12235t;

    /* JADX INFO: renamed from: u */
    private InterfaceC3366j.a f12236u;

    /* JADX INFO: renamed from: v */
    ViewTreeObserver f12237v;

    /* JADX INFO: renamed from: w */
    private boolean f12238w;

    /* JADX INFO: renamed from: x */
    private boolean f12239x;

    /* JADX INFO: renamed from: y */
    private int f12240y;

    /* JADX INFO: renamed from: p */
    final ViewTreeObserver.OnGlobalLayoutListener f12231p = new a();

    /* JADX INFO: renamed from: q */
    private final View.OnAttachStateChangeListener f12232q = new b();

    /* JADX INFO: renamed from: z */
    private int f12241z = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC3368l.this.mo13135a() || ViewOnKeyListenerC3368l.this.f12230o.m13495A()) {
                return;
            }
            View view = ViewOnKeyListenerC3368l.this.f12235t;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC3368l.this.dismiss();
            } else {
                ViewOnKeyListenerC3368l.this.f12230o.show();
            }
        }
    }

    public ViewOnKeyListenerC3368l(Context context, C3361e c3361e, View view, int i10, int i11, boolean z10) {
        this.f12223b = context;
        this.f12224c = c3361e;
        this.f12226e = z10;
        this.f12225d = new C3360d(c3361e, LayoutInflater.from(context), z10, f12221B);
        this.f12228i = i10;
        this.f12229n = i11;
        Resources resources = context.getResources();
        this.f12227f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC6393d.f24304b));
        this.f12234s = view;
        this.f12230o = new C3398O(context, null, i10, i11);
        c3361e.m13193c(this, context);
    }

    /* JADX INFO: renamed from: y */
    private boolean m13262y() {
        View view;
        if (mo13135a()) {
            return true;
        }
        if (this.f12238w || (view = this.f12234s) == null) {
            return false;
        }
        this.f12235t = view;
        this.f12230o.m13503J(this);
        this.f12230o.m13504K(this);
        this.f12230o.m13502I(true);
        View view2 = this.f12235t;
        boolean z10 = this.f12237v == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f12237v = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f12231p);
        }
        view2.addOnAttachStateChangeListener(this.f12232q);
        this.f12230o.m13496C(view2);
        this.f12230o.m13499F(this.f12241z);
        if (!this.f12239x) {
            this.f12240y = AbstractC3364h.m13243n(this.f12225d, null, this.f12223b, this.f12227f);
            this.f12239x = true;
        }
        this.f12230o.m13498E(this.f12240y);
        this.f12230o.m13501H(2);
        this.f12230o.m13500G(m13246m());
        this.f12230o.show();
        ListView listViewMo13137i = this.f12230o.mo13137i();
        listViewMo13137i.setOnKeyListener(this);
        if (this.f12222A && this.f12224c.m13212x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f12223b).inflate(AbstractC6396g.f24395l, (ViewGroup) listViewMo13137i, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f12224c.m13212x());
            }
            frameLayout.setEnabled(false);
            listViewMo13137i.addHeaderView(frameLayout, null, false);
        }
        this.f12230o.mo13516o(this.f12225d);
        this.f12230o.show();
        return true;
    }

    @Override // p439k.InterfaceC7813e
    /* JADX INFO: renamed from: a */
    public boolean mo13135a() {
        return !this.f12238w && this.f12230o.mo13135a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: b */
    public void mo13113b(C3361e c3361e, boolean z10) {
        if (c3361e != this.f12224c) {
            return;
        }
        dismiss();
        InterfaceC3366j.a aVar = this.f12236u;
        if (aVar != null) {
            aVar.mo12935b(c3361e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: c */
    public void mo13114c(boolean z10) {
        this.f12239x = false;
        C3360d c3360d = this.f12225d;
        if (c3360d != null) {
            c3360d.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: d */
    public boolean mo13136d() {
        return false;
    }

    @Override // p439k.InterfaceC7813e
    public void dismiss() {
        if (mo13135a()) {
            this.f12230o.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: g */
    public void mo13117g(InterfaceC3366j.a aVar) {
        this.f12236u = aVar;
    }

    @Override // p439k.InterfaceC7813e
    /* JADX INFO: renamed from: i */
    public ListView mo13137i() {
        return this.f12230o.mo13137i();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: j */
    public boolean mo13120j(SubMenuC3369m subMenuC3369m) {
        if (subMenuC3369m.hasVisibleItems()) {
            C3365i c3365i = new C3365i(this.f12223b, subMenuC3369m, this.f12235t, this.f12226e, this.f12228i, this.f12229n);
            c3365i.m13258j(this.f12236u);
            c3365i.m13255g(AbstractC3364h.m13244w(subMenuC3369m));
            c3365i.m13257i(this.f12233r);
            this.f12233r = null;
            this.f12224c.m13196e(false);
            int iM13510b = this.f12230o.m13510b();
            int iM13515n = this.f12230o.m13515n();
            if ((Gravity.getAbsoluteGravity(this.f12241z, this.f12234s.getLayoutDirection()) & 7) == 5) {
                iM13510b += this.f12234s.getWidth();
            }
            if (c3365i.m13261n(iM13510b, iM13515n)) {
                InterfaceC3366j.a aVar = this.f12236u;
                if (aVar == null) {
                    return true;
                }
                aVar.mo12936c(subMenuC3369m);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: o */
    public void mo13140o(View view) {
        this.f12234s = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f12238w = true;
        this.f12224c.close();
        ViewTreeObserver viewTreeObserver = this.f12237v;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f12237v = this.f12235t.getViewTreeObserver();
            }
            this.f12237v.removeGlobalOnLayoutListener(this.f12231p);
            this.f12237v = null;
        }
        this.f12235t.removeOnAttachStateChangeListener(this.f12232q);
        PopupWindow.OnDismissListener onDismissListener = this.f12233r;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: q */
    public void mo13141q(boolean z10) {
        this.f12225d.m13157d(z10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: r */
    public void mo13142r(int i10) {
        this.f12241z = i10;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: s */
    public void mo13143s(int i10) {
        this.f12230o.m13511d(i10);
    }

    @Override // p439k.InterfaceC7813e
    public void show() {
        if (!m13262y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: t */
    public void mo13144t(PopupWindow.OnDismissListener onDismissListener) {
        this.f12233r = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: u */
    public void mo13145u(boolean z10) {
        this.f12222A = z10;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: v */
    public void mo13146v(int i10) {
        this.f12230o.m13514k(i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC3368l.this.f12237v;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC3368l.this.f12237v = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC3368l viewOnKeyListenerC3368l = ViewOnKeyListenerC3368l.this;
                viewOnKeyListenerC3368l.f12237v.removeGlobalOnLayoutListener(viewOnKeyListenerC3368l.f12231p);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: k */
    public void mo13138k(C3361e c3361e) {
    }
}
