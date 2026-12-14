package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3267b;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.C3859j;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1790f;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1792h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5198i<S> extends AbstractC5206q {

    /* JADX INFO: renamed from: u */
    static final Object f20821u = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: v */
    static final Object f20822v = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: w */
    static final Object f20823w = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: x */
    static final Object f20824x = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: b */
    private int f20825b;

    /* JADX INFO: renamed from: c */
    private C5190a f20826c;

    /* JADX INFO: renamed from: d */
    private C5202m f20827d;

    /* JADX INFO: renamed from: e */
    private l f20828e;

    /* JADX INFO: renamed from: f */
    private C5192c f20829f;

    /* JADX INFO: renamed from: i */
    private RecyclerView f20830i;

    /* JADX INFO: renamed from: n */
    private RecyclerView f20831n;

    /* JADX INFO: renamed from: o */
    private View f20832o;

    /* JADX INFO: renamed from: p */
    private View f20833p;

    /* JADX INFO: renamed from: q */
    private View f20834q;

    /* JADX INFO: renamed from: r */
    private View f20835r;

    /* JADX INFO: renamed from: s */
    private MaterialButton f20836s;

    /* JADX INFO: renamed from: t */
    private AccessibilityManager f20837t;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5204o f20838a;

        a(C5204o c5204o) {
            this.f20838a = c5204o;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5198i.this.m23031B(this.f20838a.m23091v(C5198i.this.m23039y().m16588e2() - 1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f20840a;

        b(int i10) {
            this.f20840a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5198i.this.f20831n.m16727p1(this.f20840a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends C1622a {
        c() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6926r0(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC5207r {

        /* JADX INFO: renamed from: I */
        final /* synthetic */ int f20843I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f20843I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: Q1 */
        protected void mo16579Q1(RecyclerView.C3814A c3814a, int[] iArr) {
            if (this.f20843I == 0) {
                iArr[0] = C5198i.this.f20831n.getWidth();
                iArr[1] = C5198i.this.f20831n.getWidth();
            } else {
                iArr[0] = C5198i.this.f20831n.getHeight();
                iArr[1] = C5198i.this.f20831n.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.C5198i.m
        /* JADX INFO: renamed from: a */
        public void mo23040a(long j10) {
            if (C5198i.this.f20826c.m22986f().mo22997Y0(j10)) {
                C5198i.m23021l(C5198i.this);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends C1622a {
        f() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6872K0(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g extends RecyclerView.AbstractC3832o {

        /* JADX INFO: renamed from: a */
        private final Calendar f20847a = AbstractC5209t.m23108i();

        /* JADX INFO: renamed from: b */
        private final Calendar f20848b = AbstractC5209t.m23108i();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3832o
        /* JADX INFO: renamed from: g */
        public void mo16873g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C3814A c3814a) {
            if ((recyclerView.getAdapter() instanceof C5210u) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C5198i.m23021l(C5198i.this);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h extends C1622a {
        h() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6901b(new C1759i.a(16, C5198i.this.f20835r.getVisibility() == 0 ? C5198i.this.getString(AbstractC1792h.f6084u) : C5198i.this.getString(AbstractC1792h.f6082s)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i extends RecyclerView.AbstractC3837t {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5204o f20851a;

        i(C5204o c5204o) {
            this.f20851a = c5204o;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3837t
        /* JADX INFO: renamed from: b */
        public void mo16993b(RecyclerView recyclerView, int i10, int i11) {
            int iM16587c2 = i10 < 0 ? C5198i.this.m23039y().m16587c2() : C5198i.this.m23039y().m16588e2();
            C5202m c5202mM23091v = this.f20851a.m23091v(iM16587c2);
            C5198i.this.f20827d = c5202mM23091v;
            C5198i.this.f20836s.setText(this.f20851a.m23092w(iM16587c2));
            C5198i.this.m23018F(this.f20851a.m23093x(c5202mM23091v));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5198i.this.m23033E();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5204o f20854a;

        k(C5204o c5204o) {
            this.f20854a = c5204o;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5198i.this.m23031B(this.f20854a.m23091v(C5198i.this.m23039y().m16587c2() + 1));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface m {
        /* JADX INFO: renamed from: a */
        void mo23040a(long j10);
    }

    /* JADX INFO: renamed from: A */
    private void m23016A(int i10) {
        this.f20831n.post(new b(i10));
    }

    /* JADX INFO: renamed from: D */
    private void m23017D() {
        AbstractC1618W.m6104i0(this.f20831n, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m23018F(int i10) {
        this.f20833p.setEnabled(i10 + 1 < this.f20831n.getAdapter().mo16826d());
        this.f20832o.setEnabled(i10 - 1 >= 0);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ InterfaceC5193d m23021l(C5198i c5198i) {
        c5198i.getClass();
        return null;
    }

    /* JADX INFO: renamed from: q */
    private void m23026q(View view, C5204o c5204o) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(AbstractC1789e.f6036r);
        this.f20836s = materialButton;
        materialButton.setTag(f20824x);
        AbstractC1618W.m6104i0(this.f20836s, new h());
        View viewFindViewById = view.findViewById(AbstractC1789e.f6038t);
        this.f20832o = viewFindViewById;
        viewFindViewById.setTag(f20822v);
        View viewFindViewById2 = view.findViewById(AbstractC1789e.f6037s);
        this.f20833p = viewFindViewById2;
        viewFindViewById2.setTag(f20823w);
        this.f20834q = view.findViewById(AbstractC1789e.f6003A);
        this.f20835r = view.findViewById(AbstractC1789e.f6040v);
        m23032C(l.DAY);
        this.f20836s.setText(this.f20827d.m23068j());
        this.f20831n.m16715k(new i(c5204o));
        this.f20836s.setOnClickListener(new j());
        this.f20833p.setOnClickListener(new k(c5204o));
        this.f20832o.setOnClickListener(new a(c5204o));
        m23018F(c5204o.m23093x(this.f20827d));
    }

    /* JADX INFO: renamed from: r */
    private RecyclerView.AbstractC3832o m23027r() {
        return new g();
    }

    /* JADX INFO: renamed from: w */
    static int m23028w(Context context) {
        return context.getResources().getDimensionPixelSize(AbstractC1787c.f5950J);
    }

    /* JADX INFO: renamed from: x */
    private static int m23029x(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC1787c.f5957Q) + resources.getDimensionPixelOffset(AbstractC1787c.f5958R) + resources.getDimensionPixelOffset(AbstractC1787c.f5956P);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC1787c.f5952L);
        int i10 = C5203n.f20908e;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(AbstractC1787c.f5950J) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(AbstractC1787c.f5955O)) + resources.getDimensionPixelOffset(AbstractC1787c.f5948H);
    }

    /* JADX INFO: renamed from: z */
    public static C5198i m23030z(InterfaceC5193d interfaceC5193d, int i10, C5190a c5190a, AbstractC5196g abstractC5196g) {
        C5198i c5198i = new C5198i();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC5193d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c5190a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC5196g);
        bundle.putParcelable("CURRENT_MONTH_KEY", c5190a.m22990j());
        c5198i.setArguments(bundle);
        return c5198i;
    }

    /* JADX INFO: renamed from: B */
    void m23031B(C5202m c5202m) {
        C5204o c5204o = (C5204o) this.f20831n.getAdapter();
        int iM23093x = c5204o.m23093x(c5202m);
        AccessibilityManager accessibilityManager = this.f20837t;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iM23093x2 = iM23093x - c5204o.m23093x(this.f20827d);
            boolean z10 = Math.abs(iM23093x2) > 3;
            boolean z11 = iM23093x2 > 0;
            this.f20827d = c5202m;
            if (z10 && z11) {
                this.f20831n.m16710h1(iM23093x - 3);
                m23016A(iM23093x);
            } else if (z10) {
                this.f20831n.m16710h1(iM23093x + 3);
                m23016A(iM23093x);
            } else {
                m23016A(iM23093x);
            }
        } else {
            this.f20827d = c5202m;
            this.f20831n.m16710h1(iM23093x);
        }
        m23018F(iM23093x);
    }

    /* JADX INFO: renamed from: C */
    void m23032C(l lVar) {
        this.f20828e = lVar;
        if (lVar == l.YEAR) {
            this.f20830i.getLayoutManager().mo16570B1(((C5210u) this.f20830i.getAdapter()).m23112u(this.f20827d.f20903c));
            this.f20834q.setVisibility(0);
            this.f20835r.setVisibility(8);
            this.f20832o.setVisibility(8);
            this.f20833p.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f20834q.setVisibility(8);
            this.f20835r.setVisibility(0);
            this.f20832o.setVisibility(0);
            this.f20833p.setVisibility(0);
            m23031B(this.f20827d);
        }
    }

    /* JADX INFO: renamed from: E */
    void m23033E() {
        l lVar = this.f20828e;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            m23032C(l.DAY);
            this.f20831n.announceForAccessibility(getString(AbstractC1792h.f6085v));
        } else if (lVar == l.DAY) {
            m23032C(lVar2);
            this.f20830i.announceForAccessibility(getString(AbstractC1792h.f6086w));
        }
    }

    @Override // com.google.android.material.datepicker.AbstractC5206q
    /* JADX INFO: renamed from: h */
    public boolean mo23034h(AbstractC5205p abstractC5205p) {
        return super.mo23034h(abstractC5205p);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f20825b = bundle.getInt("THEME_RES_ID_KEY");
        AbstractC3267b.m12643a(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.f20826c = (C5190a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        AbstractC3267b.m12643a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f20827d = (C5202m) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f20825b);
        this.f20829f = new C5192c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f20837t = (AccessibilityManager) requireContext().getSystemService("accessibility");
        C5202m c5202mM22991k = this.f20826c.m22991k();
        if (C5200k.m23052t(contextThemeWrapper)) {
            i10 = AbstractC1791g.f6060o;
            i11 = 1;
        } else {
            i10 = AbstractC1791g.f6058m;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(m23029x(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(AbstractC1789e.f6041w);
        AbstractC1618W.m6104i0(gridView, new c());
        int iM22988h = this.f20826c.m22988h();
        gridView.setAdapter((ListAdapter) (iM22988h > 0 ? new C5197h(iM22988h) : new C5197h()));
        gridView.setNumColumns(c5202mM22991k.f20904d);
        gridView.setEnabled(false);
        this.f20831n = (RecyclerView) viewInflate.findViewById(AbstractC1789e.f6044z);
        this.f20831n.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f20831n.setTag(f20821u);
        C5204o c5204o = new C5204o(contextThemeWrapper, null, this.f20826c, null, new e());
        this.f20831n.setAdapter(c5204o);
        int integer = contextThemeWrapper.getResources().getInteger(AbstractC1790f.f6045a);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(AbstractC1789e.f6003A);
        this.f20830i = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f20830i.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f20830i.setAdapter(new C5210u(this));
            this.f20830i.m16709h(m23027r());
        }
        if (viewInflate.findViewById(AbstractC1789e.f6036r) != null) {
            m23026q(viewInflate, c5204o);
        }
        if (!C5200k.m23052t(contextThemeWrapper)) {
            new C3859j().m17355b(this.f20831n);
        }
        this.f20831n.m16710h1(c5204o.m23093x(this.f20827d));
        m23017D();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f20825b);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f20826c);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f20827d);
    }

    /* JADX INFO: renamed from: s */
    C5190a m23035s() {
        return this.f20826c;
    }

    /* JADX INFO: renamed from: t */
    C5192c m23036t() {
        return this.f20829f;
    }

    /* JADX INFO: renamed from: u */
    C5202m m23037u() {
        return this.f20827d;
    }

    /* JADX INFO: renamed from: v */
    public InterfaceC5193d m23038v() {
        return null;
    }

    /* JADX INFO: renamed from: y */
    LinearLayoutManager m23039y() {
        return (LinearLayoutManager) this.f20831n.getLayoutManager();
    }
}
