package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.InterfaceC3366j;
import p156N.AbstractC1618W;
import p156N.AbstractC1637h0;
import p156N.C1633f0;
import p376f.AbstractC6390a;
import p376f.AbstractC6394e;
import p376f.AbstractC6395f;
import p376f.AbstractC6397h;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;
import p439k.C7809a;

/* JADX INFO: renamed from: androidx.appcompat.widget.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3427d0 implements InterfaceC3390G {

    /* JADX INFO: renamed from: a */
    Toolbar f12684a;

    /* JADX INFO: renamed from: b */
    private int f12685b;

    /* JADX INFO: renamed from: c */
    private View f12686c;

    /* JADX INFO: renamed from: d */
    private View f12687d;

    /* JADX INFO: renamed from: e */
    private Drawable f12688e;

    /* JADX INFO: renamed from: f */
    private Drawable f12689f;

    /* JADX INFO: renamed from: g */
    private Drawable f12690g;

    /* JADX INFO: renamed from: h */
    private boolean f12691h;

    /* JADX INFO: renamed from: i */
    CharSequence f12692i;

    /* JADX INFO: renamed from: j */
    private CharSequence f12693j;

    /* JADX INFO: renamed from: k */
    private CharSequence f12694k;

    /* JADX INFO: renamed from: l */
    Window.Callback f12695l;

    /* JADX INFO: renamed from: m */
    boolean f12696m;

    /* JADX INFO: renamed from: n */
    private C3424c f12697n;

    /* JADX INFO: renamed from: o */
    private int f12698o;

    /* JADX INFO: renamed from: p */
    private int f12699p;

    /* JADX INFO: renamed from: q */
    private Drawable f12700q;

    /* JADX INFO: renamed from: androidx.appcompat.widget.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final C7809a f12701a;

        a() {
            this.f12701a = new C7809a(C3427d0.this.f12684a.getContext(), 0, R.id.home, 0, 0, C3427d0.this.f12692i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3427d0 c3427d0 = C3427d0.this;
            Window.Callback callback = c3427d0.f12695l;
            if (callback == null || !c3427d0.f12696m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f12701a);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.d0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC1637h0 {

        /* JADX INFO: renamed from: a */
        private boolean f12703a = false;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f12704b;

        b(int i10) {
            this.f12704b = i10;
        }

        @Override // p156N.AbstractC1637h0, p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: a */
        public void mo6292a(View view) {
            this.f12703a = true;
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: b */
        public void mo6293b(View view) {
            if (this.f12703a) {
                return;
            }
            C3427d0.this.f12684a.setVisibility(this.f12704b);
        }

        @Override // p156N.AbstractC1637h0, p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: c */
        public void mo6294c(View view) {
            C3427d0.this.f12684a.setVisibility(0);
        }
    }

    public C3427d0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, AbstractC6397h.f24401a, AbstractC6394e.f24340n);
    }

    /* JADX INFO: renamed from: D */
    private void m13711D(CharSequence charSequence) {
        this.f12692i = charSequence;
        if ((this.f12685b & 8) != 0) {
            this.f12684a.setTitle(charSequence);
            if (this.f12691h) {
                AbstractC1618W.m6110l0(this.f12684a.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private void m13712E() {
        if ((this.f12685b & 4) != 0) {
            if (TextUtils.isEmpty(this.f12694k)) {
                this.f12684a.setNavigationContentDescription(this.f12699p);
            } else {
                this.f12684a.setNavigationContentDescription(this.f12694k);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private void m13713F() {
        if ((this.f12685b & 4) == 0) {
            this.f12684a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f12684a;
        Drawable drawable = this.f12690g;
        if (drawable == null) {
            drawable = this.f12700q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: G */
    private void m13714G() {
        Drawable drawable;
        int i10 = this.f12685b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f12689f) == null) {
            drawable = this.f12688e;
        }
        this.f12684a.setLogo(drawable);
    }

    /* JADX INFO: renamed from: u */
    private int m13715u() {
        if (this.f12684a.getNavigationIcon() == null) {
            return 11;
        }
        this.f12700q = this.f12684a.getNavigationIcon();
        return 15;
    }

    /* JADX INFO: renamed from: A */
    public void m13716A(Drawable drawable) {
        this.f12690g = drawable;
        m13713F();
    }

    /* JADX INFO: renamed from: B */
    public void m13717B(CharSequence charSequence) {
        this.f12693j = charSequence;
        if ((this.f12685b & 8) != 0) {
            this.f12684a.setSubtitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m13718C(CharSequence charSequence) {
        this.f12691h = true;
        m13711D(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: a */
    public void mo13414a(Menu menu, InterfaceC3366j.a aVar) {
        if (this.f12697n == null) {
            C3424c c3424c = new C3424c(this.f12684a.getContext());
            this.f12697n = c3424c;
            c3424c.m13126p(AbstractC6395f.f24364g);
        }
        this.f12697n.mo13117g(aVar);
        this.f12684a.m13603K((C3361e) menu, this.f12697n);
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: b */
    public boolean mo13415b() {
        return this.f12684a.m13600B();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: c */
    public void mo13416c() {
        this.f12696m = true;
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public void collapseActionView() {
        this.f12684a.m13610e();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: d */
    public boolean mo13417d() {
        return this.f12684a.m13609d();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: e */
    public boolean mo13418e() {
        return this.f12684a.m13599A();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: f */
    public boolean mo13419f() {
        return this.f12684a.m13617w();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: g */
    public boolean mo13420g() {
        return this.f12684a.m13606P();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public Context getContext() {
        return this.f12684a.getContext();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public CharSequence getTitle() {
        return this.f12684a.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: h */
    public void mo13421h() {
        this.f12684a.m13611f();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: i */
    public void mo13422i(AbstractC3403T abstractC3403T) {
        View view = this.f12686c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f12684a;
            if (parent == toolbar) {
                toolbar.removeView(this.f12686c);
            }
        }
        this.f12686c = abstractC3403T;
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: j */
    public boolean mo13423j() {
        return this.f12684a.m13616v();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: k */
    public void mo13424k(int i10) {
        View view;
        int i11 = this.f12685b ^ i10;
        this.f12685b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    m13712E();
                }
                m13713F();
            }
            if ((i11 & 3) != 0) {
                m13714G();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f12684a.setTitle(this.f12692i);
                    this.f12684a.setSubtitle(this.f12693j);
                } else {
                    this.f12684a.setTitle((CharSequence) null);
                    this.f12684a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f12687d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f12684a.addView(view);
            } else {
                this.f12684a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: l */
    public void mo13425l(int i10) {
        m13721x(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: m */
    public int mo13426m() {
        return this.f12698o;
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: n */
    public C1633f0 mo13427n(int i10, long j10) {
        return AbstractC1618W.m6095e(this.f12684a).m6281b(i10 == 0 ? 1.0f : 0.0f).m6284e(j10).m6286g(new b(i10));
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: o */
    public void mo13428o(int i10) {
        this.f12684a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: q */
    public int mo13430q() {
        return this.f12685b;
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: r */
    public void mo13431r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: s */
    public void mo13432s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public void setWindowCallback(Window.Callback callback) {
        this.f12695l = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f12691h) {
            return;
        }
        m13711D(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: t */
    public void mo13433t(boolean z10) {
        this.f12684a.setCollapsible(z10);
    }

    /* JADX INFO: renamed from: v */
    public void m13719v(View view) {
        View view2 = this.f12687d;
        if (view2 != null && (this.f12685b & 16) != 0) {
            this.f12684a.removeView(view2);
        }
        this.f12687d = view;
        if (view == null || (this.f12685b & 16) == 0) {
            return;
        }
        this.f12684a.addView(view);
    }

    /* JADX INFO: renamed from: w */
    public void m13720w(int i10) {
        if (i10 == this.f12699p) {
            return;
        }
        this.f12699p = i10;
        if (TextUtils.isEmpty(this.f12684a.getNavigationContentDescription())) {
            m13722y(this.f12699p);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m13721x(Drawable drawable) {
        this.f12689f = drawable;
        m13714G();
    }

    /* JADX INFO: renamed from: y */
    public void m13722y(int i10) {
        m13723z(i10 == 0 ? null : getContext().getString(i10));
    }

    /* JADX INFO: renamed from: z */
    public void m13723z(CharSequence charSequence) {
        this.f12694k = charSequence;
        m13712E();
    }

    public C3427d0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f12698o = 0;
        this.f12699p = 0;
        this.f12684a = toolbar;
        this.f12692i = toolbar.getTitle();
        this.f12693j = toolbar.getSubtitle();
        this.f12691h = this.f12692i != null;
        this.f12690g = toolbar.getNavigationIcon();
        C3419Z c3419zM13661v = C3419Z.m13661v(toolbar.getContext(), null, AbstractC6399j.f24530a, AbstractC6390a.f24270c, 0);
        this.f12700q = c3419zM13661v.m13668g(AbstractC6399j.f24585l);
        if (z10) {
            CharSequence charSequenceM13677p = c3419zM13661v.m13677p(AbstractC6399j.f24615r);
            if (!TextUtils.isEmpty(charSequenceM13677p)) {
                m13718C(charSequenceM13677p);
            }
            CharSequence charSequenceM13677p2 = c3419zM13661v.m13677p(AbstractC6399j.f24605p);
            if (!TextUtils.isEmpty(charSequenceM13677p2)) {
                m13717B(charSequenceM13677p2);
            }
            Drawable drawableM13668g = c3419zM13661v.m13668g(AbstractC6399j.f24595n);
            if (drawableM13668g != null) {
                m13721x(drawableM13668g);
            }
            Drawable drawableM13668g2 = c3419zM13661v.m13668g(AbstractC6399j.f24590m);
            if (drawableM13668g2 != null) {
                setIcon(drawableM13668g2);
            }
            if (this.f12690g == null && (drawable = this.f12700q) != null) {
                m13716A(drawable);
            }
            mo13424k(c3419zM13661v.m13672k(AbstractC6399j.f24565h, 0));
            int iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24560g, 0);
            if (iM13675n != 0) {
                m13719v(LayoutInflater.from(this.f12684a.getContext()).inflate(iM13675n, (ViewGroup) this.f12684a, false));
                mo13424k(this.f12685b | 16);
            }
            int iM13674m = c3419zM13661v.m13674m(AbstractC6399j.f24575j, 0);
            if (iM13674m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f12684a.getLayoutParams();
                layoutParams.height = iM13674m;
                this.f12684a.setLayoutParams(layoutParams);
            }
            int iM13666e = c3419zM13661v.m13666e(AbstractC6399j.f24555f, -1);
            int iM13666e2 = c3419zM13661v.m13666e(AbstractC6399j.f24550e, -1);
            if (iM13666e >= 0 || iM13666e2 >= 0) {
                this.f12684a.m13602J(Math.max(iM13666e, 0), Math.max(iM13666e2, 0));
            }
            int iM13675n2 = c3419zM13661v.m13675n(AbstractC6399j.f24620s, 0);
            if (iM13675n2 != 0) {
                Toolbar toolbar2 = this.f12684a;
                toolbar2.m13605M(toolbar2.getContext(), iM13675n2);
            }
            int iM13675n3 = c3419zM13661v.m13675n(AbstractC6399j.f24610q, 0);
            if (iM13675n3 != 0) {
                Toolbar toolbar3 = this.f12684a;
                toolbar3.m13604L(toolbar3.getContext(), iM13675n3);
            }
            int iM13675n4 = c3419zM13661v.m13675n(AbstractC6399j.f24600o, 0);
            if (iM13675n4 != 0) {
                this.f12684a.setPopupTheme(iM13675n4);
            }
        } else {
            this.f12685b = m13715u();
        }
        c3419zM13661v.m13682x();
        m13720w(i10);
        this.f12694k = this.f12684a.getNavigationContentDescription();
        this.f12684a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    public void setIcon(Drawable drawable) {
        this.f12688e = drawable;
        m13714G();
    }

    @Override // androidx.appcompat.widget.InterfaceC3390G
    /* JADX INFO: renamed from: p */
    public void mo13429p(boolean z10) {
    }
}
