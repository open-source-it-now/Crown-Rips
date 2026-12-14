package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.support.v4.media.session.AbstractC3267b;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.AbstractC3347b;
import androidx.appcompat.view.C3346a;
import androidx.appcompat.view.C3352g;
import androidx.appcompat.view.C3353h;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.InterfaceC3390G;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p156N.AbstractC1618W;
import p156N.AbstractC1637h0;
import p156N.C1633f0;
import p156N.InterfaceC1635g0;
import p156N.InterfaceC1639i0;
import p376f.AbstractC6390a;
import p376f.AbstractC6395f;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.app.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3345w extends AbstractC3323a implements ActionBarOverlayLayout.InterfaceC3376d {

    /* JADX INFO: renamed from: D */
    private static final Interpolator f11936D = new AccelerateInterpolator();

    /* JADX INFO: renamed from: E */
    private static final Interpolator f11937E = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    Context f11941a;

    /* JADX INFO: renamed from: b */
    private Context f11942b;

    /* JADX INFO: renamed from: c */
    private Activity f11943c;

    /* JADX INFO: renamed from: d */
    ActionBarOverlayLayout f11944d;

    /* JADX INFO: renamed from: e */
    ActionBarContainer f11945e;

    /* JADX INFO: renamed from: f */
    InterfaceC3390G f11946f;

    /* JADX INFO: renamed from: g */
    ActionBarContextView f11947g;

    /* JADX INFO: renamed from: h */
    View f11948h;

    /* JADX INFO: renamed from: k */
    private boolean f11951k;

    /* JADX INFO: renamed from: l */
    d f11952l;

    /* JADX INFO: renamed from: m */
    AbstractC3347b f11953m;

    /* JADX INFO: renamed from: n */
    AbstractC3347b.a f11954n;

    /* JADX INFO: renamed from: o */
    private boolean f11955o;

    /* JADX INFO: renamed from: q */
    private boolean f11957q;

    /* JADX INFO: renamed from: t */
    boolean f11960t;

    /* JADX INFO: renamed from: u */
    boolean f11961u;

    /* JADX INFO: renamed from: v */
    private boolean f11962v;

    /* JADX INFO: renamed from: x */
    C3353h f11964x;

    /* JADX INFO: renamed from: y */
    private boolean f11965y;

    /* JADX INFO: renamed from: z */
    boolean f11966z;

    /* JADX INFO: renamed from: i */
    private ArrayList f11949i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private int f11950j = -1;

    /* JADX INFO: renamed from: p */
    private ArrayList f11956p = new ArrayList();

    /* JADX INFO: renamed from: r */
    private int f11958r = 0;

    /* JADX INFO: renamed from: s */
    boolean f11959s = true;

    /* JADX INFO: renamed from: w */
    private boolean f11963w = true;

    /* JADX INFO: renamed from: A */
    final InterfaceC1635g0 f11938A = new a();

    /* JADX INFO: renamed from: B */
    final InterfaceC1635g0 f11939B = new b();

    /* JADX INFO: renamed from: C */
    final InterfaceC1639i0 f11940C = new c();

    /* JADX INFO: renamed from: androidx.appcompat.app.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC1637h0 {
        a() {
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: b */
        public void mo6293b(View view) {
            View view2;
            C3345w c3345w = C3345w.this;
            if (c3345w.f11959s && (view2 = c3345w.f11948h) != null) {
                view2.setTranslationY(0.0f);
                C3345w.this.f11945e.setTranslationY(0.0f);
            }
            C3345w.this.f11945e.setVisibility(8);
            C3345w.this.f11945e.setTransitioning(false);
            C3345w c3345w2 = C3345w.this;
            c3345w2.f11964x = null;
            c3345w2.m13033w();
            ActionBarOverlayLayout actionBarOverlayLayout = C3345w.this.f11944d;
            if (actionBarOverlayLayout != null) {
                AbstractC1618W.m6098f0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC1637h0 {
        b() {
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: b */
        public void mo6293b(View view) {
            C3345w c3345w = C3345w.this;
            c3345w.f11964x = null;
            c3345w.f11945e.requestLayout();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.w$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC1639i0 {
        c() {
        }

        @Override // p156N.InterfaceC1639i0
        /* JADX INFO: renamed from: a */
        public void mo6297a(View view) {
            ((View) C3345w.this.f11945e.getParent()).invalidate();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.w$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class d extends AbstractC3347b implements C3361e.a {

        /* JADX INFO: renamed from: c */
        private final Context f11970c;

        /* JADX INFO: renamed from: d */
        private final C3361e f11971d;

        /* JADX INFO: renamed from: e */
        private AbstractC3347b.a f11972e;

        /* JADX INFO: renamed from: f */
        private WeakReference f11973f;

        public d(Context context, AbstractC3347b.a aVar) {
            this.f11970c = context;
            this.f11972e = aVar;
            C3361e c3361eM13183T = new C3361e(context).m13183T(1);
            this.f11971d = c3361eM13183T;
            c3361eM13183T.mo13182S(this);
        }

        @Override // androidx.appcompat.view.menu.C3361e.a
        /* JADX INFO: renamed from: a */
        public boolean mo12917a(C3361e c3361e, MenuItem menuItem) {
            AbstractC3347b.a aVar = this.f11972e;
            if (aVar != null) {
                return aVar.mo12940d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C3361e.a
        /* JADX INFO: renamed from: b */
        public void mo12919b(C3361e c3361e) {
            if (this.f11972e == null) {
                return;
            }
            mo13042k();
            C3345w.this.f11947g.m13273l();
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: c */
        public void mo13036c() {
            C3345w c3345w = C3345w.this;
            if (c3345w.f11952l != this) {
                return;
            }
            if (C3345w.m13019v(c3345w.f11960t, c3345w.f11961u, false)) {
                this.f11972e.mo12937a(this);
            } else {
                C3345w c3345w2 = C3345w.this;
                c3345w2.f11953m = this;
                c3345w2.f11954n = this.f11972e;
            }
            this.f11972e = null;
            C3345w.this.m13032u(false);
            C3345w.this.f11947g.m13269g();
            C3345w c3345w3 = C3345w.this;
            c3345w3.f11944d.setHideOnContentScrollEnabled(c3345w3.f11966z);
            C3345w.this.f11952l = null;
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: d */
        public View mo13037d() {
            WeakReference weakReference = this.f11973f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: e */
        public Menu mo13038e() {
            return this.f11971d;
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: f */
        public MenuInflater mo13039f() {
            return new C3352g(this.f11970c);
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: g */
        public CharSequence mo13040g() {
            return C3345w.this.f11947g.getSubtitle();
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: i */
        public CharSequence mo13041i() {
            return C3345w.this.f11947g.getTitle();
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: k */
        public void mo13042k() {
            if (C3345w.this.f11952l != this) {
                return;
            }
            this.f11971d.m13197e0();
            try {
                this.f11972e.mo12939c(this, this.f11971d);
            } finally {
                this.f11971d.m13195d0();
            }
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: l */
        public boolean mo13043l() {
            return C3345w.this.f11947g.m13271j();
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: m */
        public void mo13044m(View view) {
            C3345w.this.f11947g.setCustomView(view);
            this.f11973f = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: n */
        public void mo13045n(int i10) {
            mo13046o(C3345w.this.f11941a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: o */
        public void mo13046o(CharSequence charSequence) {
            C3345w.this.f11947g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: q */
        public void mo13047q(int i10) {
            mo13048r(C3345w.this.f11941a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: r */
        public void mo13048r(CharSequence charSequence) {
            C3345w.this.f11947g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.AbstractC3347b
        /* JADX INFO: renamed from: s */
        public void mo13049s(boolean z10) {
            super.mo13049s(z10);
            C3345w.this.f11947g.setTitleOptional(z10);
        }

        /* JADX INFO: renamed from: t */
        public boolean m13050t() {
            this.f11971d.m13197e0();
            try {
                return this.f11972e.mo12938b(this, this.f11971d);
            } finally {
                this.f11971d.m13195d0();
            }
        }
    }

    public C3345w(Activity activity, boolean z10) {
        this.f11943c = activity;
        View decorView = activity.getWindow().getDecorView();
        m13014C(decorView);
        if (z10) {
            return;
        }
        this.f11948h = decorView.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: B */
    private void m13013B() {
        if (this.f11962v) {
            this.f11962v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f11944d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m13018L(false);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m13014C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(AbstractC6395f.f24373p);
        this.f11944d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f11946f = m13020z(view.findViewById(AbstractC6395f.f24358a));
        this.f11947g = (ActionBarContextView) view.findViewById(AbstractC6395f.f24363f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(AbstractC6395f.f24360c);
        this.f11945e = actionBarContainer;
        InterfaceC3390G interfaceC3390G = this.f11946f;
        if (interfaceC3390G == null || this.f11947g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f11941a = interfaceC3390G.getContext();
        boolean z10 = (this.f11946f.mo13430q() & 4) != 0;
        if (z10) {
            this.f11951k = true;
        }
        C3346a c3346aM13051b = C3346a.m13051b(this.f11941a);
        m13026I(c3346aM13051b.m13052a() || z10);
        m13015G(c3346aM13051b.m13055e());
        TypedArray typedArrayObtainStyledAttributes = this.f11941a.obtainStyledAttributes(null, AbstractC6399j.f24530a, AbstractC6390a.f24270c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24580k, false)) {
            m13025H(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6399j.f24570i, 0);
        if (dimensionPixelSize != 0) {
            m13024F(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: G */
    private void m13015G(boolean z10) {
        this.f11957q = z10;
        if (z10) {
            this.f11945e.setTabContainer(null);
            this.f11946f.mo13422i(null);
        } else {
            this.f11946f.mo13422i(null);
            this.f11945e.setTabContainer(null);
        }
        boolean z11 = false;
        boolean z12 = m13021A() == 2;
        this.f11946f.mo13433t(!this.f11957q && z12);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f11944d;
        if (!this.f11957q && z12) {
            z11 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z11);
    }

    /* JADX INFO: renamed from: J */
    private boolean m13016J() {
        return this.f11945e.isLaidOut();
    }

    /* JADX INFO: renamed from: K */
    private void m13017K() {
        if (this.f11962v) {
            return;
        }
        this.f11962v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f11944d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m13018L(false);
    }

    /* JADX INFO: renamed from: L */
    private void m13018L(boolean z10) {
        if (m13019v(this.f11960t, this.f11961u, this.f11962v)) {
            if (this.f11963w) {
                return;
            }
            this.f11963w = true;
            m13035y(z10);
            return;
        }
        if (this.f11963w) {
            this.f11963w = false;
            m13034x(z10);
        }
    }

    /* JADX INFO: renamed from: v */
    static boolean m13019v(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    private InterfaceC3390G m13020z(View view) {
        if (view instanceof InterfaceC3390G) {
            return (InterfaceC3390G) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: A */
    public int m13021A() {
        return this.f11946f.mo13426m();
    }

    /* JADX INFO: renamed from: D */
    public void m13022D(boolean z10) {
        m13023E(z10 ? 4 : 0, 4);
    }

    /* JADX INFO: renamed from: E */
    public void m13023E(int i10, int i11) {
        int iMo13430q = this.f11946f.mo13430q();
        if ((i11 & 4) != 0) {
            this.f11951k = true;
        }
        this.f11946f.mo13424k((i10 & i11) | ((~i11) & iMo13430q));
    }

    /* JADX INFO: renamed from: F */
    public void m13024F(float f10) {
        AbstractC1618W.m6118p0(this.f11945e, f10);
    }

    /* JADX INFO: renamed from: H */
    public void m13025H(boolean z10) {
        if (z10 && !this.f11944d.m13296x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f11966z = z10;
        this.f11944d.setHideOnContentScrollEnabled(z10);
    }

    /* JADX INFO: renamed from: I */
    public void m13026I(boolean z10) {
        this.f11946f.mo13429p(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC3376d
    /* JADX INFO: renamed from: a */
    public void mo13027a() {
        if (this.f11961u) {
            this.f11961u = false;
            m13018L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC3376d
    /* JADX INFO: renamed from: c */
    public void mo13029c(boolean z10) {
        this.f11959s = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC3376d
    /* JADX INFO: renamed from: d */
    public void mo13030d() {
        if (this.f11961u) {
            return;
        }
        this.f11961u = true;
        m13018L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC3376d
    /* JADX INFO: renamed from: e */
    public void mo13031e() {
        C3353h c3353h = this.f11964x;
        if (c3353h != null) {
            c3353h.m13080a();
            this.f11964x = null;
        }
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: g */
    public boolean mo12773g() {
        InterfaceC3390G interfaceC3390G = this.f11946f;
        if (interfaceC3390G == null || !interfaceC3390G.mo13423j()) {
            return false;
        }
        this.f11946f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: h */
    public void mo12774h(boolean z10) {
        if (z10 == this.f11955o) {
            return;
        }
        this.f11955o = z10;
        if (this.f11956p.size() <= 0) {
            return;
        }
        AbstractC3267b.m12643a(this.f11956p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: i */
    public int mo12775i() {
        return this.f11946f.mo13430q();
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: j */
    public Context mo12776j() {
        if (this.f11942b == null) {
            TypedValue typedValue = new TypedValue();
            this.f11941a.getTheme().resolveAttribute(AbstractC6390a.f24272e, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f11942b = new ContextThemeWrapper(this.f11941a, i10);
            } else {
                this.f11942b = this.f11941a;
            }
        }
        return this.f11942b;
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: l */
    public void mo12778l(Configuration configuration) {
        m13015G(C3346a.m13051b(this.f11941a).m13055e());
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: n */
    public boolean mo12780n(int i10, KeyEvent keyEvent) {
        Menu menuMo13038e;
        d dVar = this.f11952l;
        if (dVar == null || (menuMo13038e = dVar.mo13038e()) == null) {
            return false;
        }
        menuMo13038e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo13038e.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC3376d
    public void onWindowVisibilityChanged(int i10) {
        this.f11958r = i10;
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: q */
    public void mo12783q(boolean z10) {
        if (this.f11951k) {
            return;
        }
        m13022D(z10);
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: r */
    public void mo12784r(boolean z10) {
        C3353h c3353h;
        this.f11965y = z10;
        if (z10 || (c3353h = this.f11964x) == null) {
            return;
        }
        c3353h.m13080a();
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: s */
    public void mo12785s(CharSequence charSequence) {
        this.f11946f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC3323a
    /* JADX INFO: renamed from: t */
    public AbstractC3347b mo12786t(AbstractC3347b.a aVar) {
        d dVar = this.f11952l;
        if (dVar != null) {
            dVar.mo13036c();
        }
        this.f11944d.setHideOnContentScrollEnabled(false);
        this.f11947g.m13272k();
        d dVar2 = new d(this.f11947g.getContext(), aVar);
        if (!dVar2.m13050t()) {
            return null;
        }
        this.f11952l = dVar2;
        dVar2.mo13042k();
        this.f11947g.m13270h(dVar2);
        m13032u(true);
        return dVar2;
    }

    /* JADX INFO: renamed from: u */
    public void m13032u(boolean z10) {
        C1633f0 c1633f0Mo13268f;
        C1633f0 c1633f0Mo13268f2;
        if (z10) {
            m13017K();
        } else {
            m13013B();
        }
        if (!m13016J()) {
            if (z10) {
                this.f11946f.mo13428o(4);
                this.f11947g.setVisibility(0);
                return;
            } else {
                this.f11946f.mo13428o(0);
                this.f11947g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c1633f0Mo13268f = this.f11946f.mo13427n(4, 100L);
            c1633f0Mo13268f2 = this.f11947g.mo13268f(0, 200L);
        } else {
            C1633f0 c1633f0Mo13427n = this.f11946f.mo13427n(0, 200L);
            c1633f0Mo13268f = this.f11947g.mo13268f(8, 100L);
            c1633f0Mo13268f2 = c1633f0Mo13427n;
        }
        C3353h c3353h = new C3353h();
        c3353h.m13083d(c1633f0Mo13268f, c1633f0Mo13268f2);
        c3353h.m13087h();
    }

    /* JADX INFO: renamed from: w */
    void m13033w() {
        AbstractC3347b.a aVar = this.f11954n;
        if (aVar != null) {
            aVar.mo12937a(this.f11953m);
            this.f11953m = null;
            this.f11954n = null;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m13034x(boolean z10) {
        View view;
        C3353h c3353h = this.f11964x;
        if (c3353h != null) {
            c3353h.m13080a();
        }
        if (this.f11958r != 0 || (!this.f11965y && !z10)) {
            this.f11938A.mo6293b(null);
            return;
        }
        this.f11945e.setAlpha(1.0f);
        this.f11945e.setTransitioning(true);
        C3353h c3353h2 = new C3353h();
        float f10 = -this.f11945e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f11945e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        C1633f0 c1633f0M6290l = AbstractC1618W.m6095e(this.f11945e).m6290l(f10);
        c1633f0M6290l.m6288j(this.f11940C);
        c3353h2.m13082c(c1633f0M6290l);
        if (this.f11959s && (view = this.f11948h) != null) {
            c3353h2.m13082c(AbstractC1618W.m6095e(view).m6290l(f10));
        }
        c3353h2.m13085f(f11936D);
        c3353h2.m13084e(250L);
        c3353h2.m13086g(this.f11938A);
        this.f11964x = c3353h2;
        c3353h2.m13087h();
    }

    /* JADX INFO: renamed from: y */
    public void m13035y(boolean z10) {
        View view;
        View view2;
        C3353h c3353h = this.f11964x;
        if (c3353h != null) {
            c3353h.m13080a();
        }
        this.f11945e.setVisibility(0);
        if (this.f11958r == 0 && (this.f11965y || z10)) {
            this.f11945e.setTranslationY(0.0f);
            float f10 = -this.f11945e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f11945e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f11945e.setTranslationY(f10);
            C3353h c3353h2 = new C3353h();
            C1633f0 c1633f0M6290l = AbstractC1618W.m6095e(this.f11945e).m6290l(0.0f);
            c1633f0M6290l.m6288j(this.f11940C);
            c3353h2.m13082c(c1633f0M6290l);
            if (this.f11959s && (view2 = this.f11948h) != null) {
                view2.setTranslationY(f10);
                c3353h2.m13082c(AbstractC1618W.m6095e(this.f11948h).m6290l(0.0f));
            }
            c3353h2.m13085f(f11937E);
            c3353h2.m13084e(250L);
            c3353h2.m13086g(this.f11939B);
            this.f11964x = c3353h2;
            c3353h2.m13087h();
        } else {
            this.f11945e.setAlpha(1.0f);
            this.f11945e.setTranslationY(0.0f);
            if (this.f11959s && (view = this.f11948h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f11939B.mo6293b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f11944d;
        if (actionBarOverlayLayout != null) {
            AbstractC1618W.m6098f0(actionBarOverlayLayout);
        }
    }

    public C3345w(Dialog dialog) {
        m13014C(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC3376d
    /* JADX INFO: renamed from: b */
    public void mo13028b() {
    }
}
