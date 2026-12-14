package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.C3398O;
import androidx.appcompat.widget.InterfaceC3397N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p156N.AbstractC1656r;
import p376f.AbstractC6393d;
import p376f.AbstractC6396g;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnKeyListenerC3358b extends AbstractC3364h implements InterfaceC3366j, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: H */
    private static final int f12090H = AbstractC6396g.f24388e;

    /* JADX INFO: renamed from: A */
    private int f12091A;

    /* JADX INFO: renamed from: C */
    private boolean f12093C;

    /* JADX INFO: renamed from: D */
    private InterfaceC3366j.a f12094D;

    /* JADX INFO: renamed from: E */
    ViewTreeObserver f12095E;

    /* JADX INFO: renamed from: F */
    private PopupWindow.OnDismissListener f12096F;

    /* JADX INFO: renamed from: G */
    boolean f12097G;

    /* JADX INFO: renamed from: b */
    private final Context f12098b;

    /* JADX INFO: renamed from: c */
    private final int f12099c;

    /* JADX INFO: renamed from: d */
    private final int f12100d;

    /* JADX INFO: renamed from: e */
    private final int f12101e;

    /* JADX INFO: renamed from: f */
    private final boolean f12102f;

    /* JADX INFO: renamed from: i */
    final Handler f12103i;

    /* JADX INFO: renamed from: u */
    private View f12111u;

    /* JADX INFO: renamed from: v */
    View f12112v;

    /* JADX INFO: renamed from: x */
    private boolean f12114x;

    /* JADX INFO: renamed from: y */
    private boolean f12115y;

    /* JADX INFO: renamed from: z */
    private int f12116z;

    /* JADX INFO: renamed from: n */
    private final List f12104n = new ArrayList();

    /* JADX INFO: renamed from: o */
    final List f12105o = new ArrayList();

    /* JADX INFO: renamed from: p */
    final ViewTreeObserver.OnGlobalLayoutListener f12106p = new a();

    /* JADX INFO: renamed from: q */
    private final View.OnAttachStateChangeListener f12107q = new b();

    /* JADX INFO: renamed from: r */
    private final InterfaceC3397N f12108r = new c();

    /* JADX INFO: renamed from: s */
    private int f12109s = 0;

    /* JADX INFO: renamed from: t */
    private int f12110t = 0;

    /* JADX INFO: renamed from: B */
    private boolean f12092B = false;

    /* JADX INFO: renamed from: w */
    private int f12113w = m13130C();

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC3358b.this.mo13135a() || ViewOnKeyListenerC3358b.this.f12105o.size() <= 0 || ((d) ViewOnKeyListenerC3358b.this.f12105o.get(0)).f12124a.m13495A()) {
                return;
            }
            View view = ViewOnKeyListenerC3358b.this.f12112v;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC3358b.this.dismiss();
                return;
            }
            Iterator it = ViewOnKeyListenerC3358b.this.f12105o.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f12124a.show();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC3397N {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ d f12120a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ MenuItem f12121b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C3361e f12122c;

            a(d dVar, MenuItem menuItem, C3361e c3361e) {
                this.f12120a = dVar;
                this.f12121b = menuItem;
                this.f12122c = c3361e;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f12120a;
                if (dVar != null) {
                    ViewOnKeyListenerC3358b.this.f12097G = true;
                    dVar.f12125b.m13196e(false);
                    ViewOnKeyListenerC3358b.this.f12097G = false;
                }
                if (this.f12121b.isEnabled() && this.f12121b.hasSubMenu()) {
                    this.f12122c.m13177M(this.f12121b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.InterfaceC3397N
        /* JADX INFO: renamed from: c */
        public void mo13147c(C3361e c3361e, MenuItem menuItem) {
            ViewOnKeyListenerC3358b.this.f12103i.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC3358b.this.f12105o.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (c3361e == ((d) ViewOnKeyListenerC3358b.this.f12105o.get(i10)).f12125b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            ViewOnKeyListenerC3358b.this.f12103i.postAtTime(new a(i11 < ViewOnKeyListenerC3358b.this.f12105o.size() ? (d) ViewOnKeyListenerC3358b.this.f12105o.get(i11) : null, menuItem, c3361e), c3361e, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC3397N
        /* JADX INFO: renamed from: f */
        public void mo13148f(C3361e c3361e, MenuItem menuItem) {
            ViewOnKeyListenerC3358b.this.f12103i.removeCallbacksAndMessages(c3361e);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d {

        /* JADX INFO: renamed from: a */
        public final C3398O f12124a;

        /* JADX INFO: renamed from: b */
        public final C3361e f12125b;

        /* JADX INFO: renamed from: c */
        public final int f12126c;

        public d(C3398O c3398o, C3361e c3361e, int i10) {
            this.f12124a = c3398o;
            this.f12125b = c3361e;
            this.f12126c = i10;
        }

        /* JADX INFO: renamed from: a */
        public ListView m13149a() {
            return this.f12124a.mo13137i();
        }
    }

    public ViewOnKeyListenerC3358b(Context context, View view, int i10, int i11, boolean z10) {
        this.f12098b = context;
        this.f12111u = view;
        this.f12100d = i10;
        this.f12101e = i11;
        this.f12102f = z10;
        Resources resources = context.getResources();
        this.f12099c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC6393d.f24304b));
        this.f12103i = new Handler();
    }

    /* JADX INFO: renamed from: A */
    private MenuItem m13128A(C3361e c3361e, C3361e c3361e2) {
        int size = c3361e.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c3361e.getItem(i10);
            if (item.hasSubMenu() && c3361e2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    private View m13129B(d dVar, C3361e c3361e) {
        C3360d c3360d;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM13128A = m13128A(dVar.f12125b, c3361e);
        if (menuItemM13128A == null) {
            return null;
        }
        ListView listViewM13149a = dVar.m13149a();
        ListAdapter adapter = listViewM13149a.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c3360d = (C3360d) headerViewListAdapter.getWrappedAdapter();
        } else {
            c3360d = (C3360d) adapter;
            headersCount = 0;
        }
        int count = c3360d.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemM13128A == c3360d.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewM13149a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM13149a.getChildCount()) {
            return listViewM13149a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    private int m13130C() {
        return this.f12111u.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: D */
    private int m13131D(int i10) {
        List list = this.f12105o;
        ListView listViewM13149a = ((d) list.get(list.size() - 1)).m13149a();
        int[] iArr = new int[2];
        listViewM13149a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f12112v.getWindowVisibleDisplayFrame(rect);
        if (this.f12113w == 1) {
            return (iArr[0] + listViewM13149a.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: E */
    private void m13132E(C3361e c3361e) {
        d dVar;
        View viewM13129B;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f12098b);
        C3360d c3360d = new C3360d(c3361e, layoutInflaterFrom, this.f12102f, f12090H);
        if (!mo13135a() && this.f12092B) {
            c3360d.m13157d(true);
        } else if (mo13135a()) {
            c3360d.m13157d(AbstractC3364h.m13244w(c3361e));
        }
        int iM13243n = AbstractC3364h.m13243n(c3360d, null, this.f12098b, this.f12099c);
        C3398O c3398oM13133y = m13133y();
        c3398oM13133y.mo13516o(c3360d);
        c3398oM13133y.m13498E(iM13243n);
        c3398oM13133y.m13499F(this.f12110t);
        if (this.f12105o.size() > 0) {
            List list = this.f12105o;
            dVar = (d) list.get(list.size() - 1);
            viewM13129B = m13129B(dVar, c3361e);
        } else {
            dVar = null;
            viewM13129B = null;
        }
        if (viewM13129B != null) {
            c3398oM13133y.m13532U(false);
            c3398oM13133y.m13529R(null);
            int iM13131D = m13131D(iM13243n);
            boolean z10 = iM13131D == 1;
            this.f12113w = iM13131D;
            c3398oM13133y.m13496C(viewM13129B);
            if ((this.f12110t & 5) != 5) {
                iM13243n = z10 ? viewM13129B.getWidth() : 0 - iM13243n;
            } else if (!z10) {
                iM13243n = 0 - viewM13129B.getWidth();
            }
            c3398oM13133y.m13511d(iM13243n);
            c3398oM13133y.m13506M(true);
            c3398oM13133y.m13514k(0);
        } else {
            if (this.f12114x) {
                c3398oM13133y.m13511d(this.f12116z);
            }
            if (this.f12115y) {
                c3398oM13133y.m13514k(this.f12091A);
            }
            c3398oM13133y.m13500G(m13246m());
        }
        this.f12105o.add(new d(c3398oM13133y, c3361e, this.f12113w));
        c3398oM13133y.show();
        ListView listViewMo13137i = c3398oM13133y.mo13137i();
        listViewMo13137i.setOnKeyListener(this);
        if (dVar == null && this.f12093C && c3361e.m13212x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(AbstractC6396g.f24395l, (ViewGroup) listViewMo13137i, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c3361e.m13212x());
            listViewMo13137i.addHeaderView(frameLayout, null, false);
            c3398oM13133y.show();
        }
    }

    /* JADX INFO: renamed from: y */
    private C3398O m13133y() {
        C3398O c3398o = new C3398O(this.f12098b, null, this.f12100d, this.f12101e);
        c3398o.m13531T(this.f12108r);
        c3398o.m13504K(this);
        c3398o.m13503J(this);
        c3398o.m13496C(this.f12111u);
        c3398o.m13499F(this.f12110t);
        c3398o.m13502I(true);
        c3398o.m13501H(2);
        return c3398o;
    }

    /* JADX INFO: renamed from: z */
    private int m13134z(C3361e c3361e) {
        int size = this.f12105o.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (c3361e == ((d) this.f12105o.get(i10)).f12125b) {
                return i10;
            }
        }
        return -1;
    }

    @Override // p439k.InterfaceC7813e
    /* JADX INFO: renamed from: a */
    public boolean mo13135a() {
        return this.f12105o.size() > 0 && ((d) this.f12105o.get(0)).f12124a.mo13135a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: b */
    public void mo13113b(C3361e c3361e, boolean z10) {
        int iM13134z = m13134z(c3361e);
        if (iM13134z < 0) {
            return;
        }
        int i10 = iM13134z + 1;
        if (i10 < this.f12105o.size()) {
            ((d) this.f12105o.get(i10)).f12125b.m13196e(false);
        }
        d dVar = (d) this.f12105o.remove(iM13134z);
        dVar.f12125b.m13179P(this);
        if (this.f12097G) {
            dVar.f12124a.m13530S(null);
            dVar.f12124a.m13497D(0);
        }
        dVar.f12124a.dismiss();
        int size = this.f12105o.size();
        if (size > 0) {
            this.f12113w = ((d) this.f12105o.get(size - 1)).f12126c;
        } else {
            this.f12113w = m13130C();
        }
        if (size != 0) {
            if (z10) {
                ((d) this.f12105o.get(0)).f12125b.m13196e(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC3366j.a aVar = this.f12094D;
        if (aVar != null) {
            aVar.mo12935b(c3361e, true);
        }
        ViewTreeObserver viewTreeObserver = this.f12095E;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f12095E.removeGlobalOnLayoutListener(this.f12106p);
            }
            this.f12095E = null;
        }
        this.f12112v.removeOnAttachStateChangeListener(this.f12107q);
        this.f12096F.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: c */
    public void mo13114c(boolean z10) {
        Iterator it = this.f12105o.iterator();
        while (it.hasNext()) {
            AbstractC3364h.m13245x(((d) it.next()).m13149a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: d */
    public boolean mo13136d() {
        return false;
    }

    @Override // p439k.InterfaceC7813e
    public void dismiss() {
        int size = this.f12105o.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f12105o.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f12124a.mo13135a()) {
                    dVar.f12124a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: g */
    public void mo13117g(InterfaceC3366j.a aVar) {
        this.f12094D = aVar;
    }

    @Override // p439k.InterfaceC7813e
    /* JADX INFO: renamed from: i */
    public ListView mo13137i() {
        if (this.f12105o.isEmpty()) {
            return null;
        }
        List list = this.f12105o;
        return ((d) list.get(list.size() - 1)).m13149a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: j */
    public boolean mo13120j(SubMenuC3369m subMenuC3369m) {
        for (d dVar : this.f12105o) {
            if (subMenuC3369m == dVar.f12125b) {
                dVar.m13149a().requestFocus();
                return true;
            }
        }
        if (!subMenuC3369m.hasVisibleItems()) {
            return false;
        }
        mo13138k(subMenuC3369m);
        InterfaceC3366j.a aVar = this.f12094D;
        if (aVar != null) {
            aVar.mo12936c(subMenuC3369m);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: k */
    public void mo13138k(C3361e c3361e) {
        c3361e.m13193c(this, this.f12098b);
        if (mo13135a()) {
            m13132E(c3361e);
        } else {
            this.f12104n.add(c3361e);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: l */
    protected boolean mo13139l() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: o */
    public void mo13140o(View view) {
        if (this.f12111u != view) {
            this.f12111u = view;
            this.f12110t = AbstractC1656r.m6370b(this.f12109s, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f12105o.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f12105o.get(i10);
            if (!dVar.f12124a.mo13135a()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f12125b.m13196e(false);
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
        this.f12092B = z10;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: r */
    public void mo13142r(int i10) {
        if (this.f12109s != i10) {
            this.f12109s = i10;
            this.f12110t = AbstractC1656r.m6370b(i10, this.f12111u.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: s */
    public void mo13143s(int i10) {
        this.f12114x = true;
        this.f12116z = i10;
    }

    @Override // p439k.InterfaceC7813e
    public void show() {
        if (mo13135a()) {
            return;
        }
        Iterator it = this.f12104n.iterator();
        while (it.hasNext()) {
            m13132E((C3361e) it.next());
        }
        this.f12104n.clear();
        View view = this.f12111u;
        this.f12112v = view;
        if (view != null) {
            boolean z10 = this.f12095E == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f12095E = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f12106p);
            }
            this.f12112v.addOnAttachStateChangeListener(this.f12107q);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: t */
    public void mo13144t(PopupWindow.OnDismissListener onDismissListener) {
        this.f12096F = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: u */
    public void mo13145u(boolean z10) {
        this.f12093C = z10;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3364h
    /* JADX INFO: renamed from: v */
    public void mo13146v(int i10) {
        this.f12115y = true;
        this.f12091A = i10;
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC3358b.this.f12095E;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC3358b.this.f12095E = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC3358b viewOnKeyListenerC3358b = ViewOnKeyListenerC3358b.this;
                viewOnKeyListenerC3358b.f12095E.removeGlobalOnLayoutListener(viewOnKeyListenerC3358b.f12106p);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
