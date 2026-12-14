package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.C3346a;
import androidx.appcompat.view.menu.AbstractC3357a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.C3363g;
import androidx.appcompat.view.menu.C3365i;
import androidx.appcompat.view.menu.InterfaceC3366j;
import androidx.appcompat.view.menu.InterfaceC3367k;
import androidx.appcompat.view.menu.SubMenuC3369m;
import java.util.ArrayList;
import p036D.AbstractC0428a;
import p156N.AbstractC1624b;
import p376f.AbstractC6390a;
import p376f.AbstractC6396g;
import p439k.InterfaceC7813e;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3424c extends AbstractC3357a implements AbstractC1624b.a {

    /* JADX INFO: renamed from: A */
    private boolean f12650A;

    /* JADX INFO: renamed from: B */
    private boolean f12651B;

    /* JADX INFO: renamed from: C */
    private int f12652C;

    /* JADX INFO: renamed from: D */
    private final SparseBooleanArray f12653D;

    /* JADX INFO: renamed from: E */
    e f12654E;

    /* JADX INFO: renamed from: F */
    a f12655F;

    /* JADX INFO: renamed from: G */
    c f12656G;

    /* JADX INFO: renamed from: H */
    private b f12657H;

    /* JADX INFO: renamed from: I */
    final f f12658I;

    /* JADX INFO: renamed from: J */
    int f12659J;

    /* JADX INFO: renamed from: q */
    d f12660q;

    /* JADX INFO: renamed from: r */
    private Drawable f12661r;

    /* JADX INFO: renamed from: s */
    private boolean f12662s;

    /* JADX INFO: renamed from: t */
    private boolean f12663t;

    /* JADX INFO: renamed from: u */
    private boolean f12664u;

    /* JADX INFO: renamed from: v */
    private int f12665v;

    /* JADX INFO: renamed from: w */
    private int f12666w;

    /* JADX INFO: renamed from: x */
    private int f12667x;

    /* JADX INFO: renamed from: y */
    private boolean f12668y;

    /* JADX INFO: renamed from: z */
    private boolean f12669z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends C3365i {
        public a(Context context, SubMenuC3369m subMenuC3369m, View view) {
            super(context, subMenuC3369m, view, false, AbstractC6390a.f24276i);
            if (!((C3363g) subMenuC3369m.getItem()).m13228l()) {
                View view2 = C3424c.this.f12660q;
                m13254f(view2 == null ? (View) ((AbstractC3357a) C3424c.this).f12088o : view2);
            }
            m13258j(C3424c.this.f12658I);
        }

        @Override // androidx.appcompat.view.menu.C3365i
        /* JADX INFO: renamed from: e */
        protected void mo13253e() {
            C3424c c3424c = C3424c.this;
            c3424c.f12655F = null;
            c3424c.f12659J = 0;
            super.mo13253e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b extends ActionMenuItemView.AbstractC3356b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC3356b
        /* JADX INFO: renamed from: a */
        public InterfaceC7813e mo13103a() {
            a aVar = C3424c.this.f12655F;
            if (aVar != null) {
                return aVar.m13251c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private e f12672a;

        public c(e eVar) {
            this.f12672a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC3357a) C3424c.this).f12082c != null) {
                ((AbstractC3357a) C3424c.this).f12082c.m13194d();
            }
            View view = (View) ((AbstractC3357a) C3424c.this).f12088o;
            if (view != null && view.getWindowToken() != null && this.f12672a.m13260m()) {
                C3424c.this.f12654E = this.f12672a;
            }
            C3424c.this.f12656G = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d extends AppCompatImageView implements ActionMenuView.InterfaceC3379a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends AbstractViewOnTouchListenerC3394K {

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C3424c f12675p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C3424c c3424c) {
                super(view);
                this.f12675p = c3424c;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
            /* JADX INFO: renamed from: b */
            public InterfaceC7813e mo13101b() {
                e eVar = C3424c.this.f12654E;
                if (eVar == null) {
                    return null;
                }
                return eVar.m13251c();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
            /* JADX INFO: renamed from: c */
            public boolean mo13102c() {
                C3424c.this.m13708K();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
            /* JADX INFO: renamed from: d */
            public boolean mo13471d() {
                C3424c c3424c = C3424c.this;
                if (c3424c.f12656G != null) {
                    return false;
                }
                c3424c.m13699B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, AbstractC6390a.f24275h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            AbstractC3429e0.m13735a(this, getContentDescription());
            setOnTouchListener(new a(this, C3424c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3379a
        /* JADX INFO: renamed from: a */
        public boolean mo13096a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3379a
        /* JADX INFO: renamed from: c */
        public boolean mo13097c() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C3424c.this.m13708K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                AbstractC0428a.m1622l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class e extends C3365i {
        public e(Context context, C3361e c3361e, View view, boolean z10) {
            super(context, c3361e, view, z10, AbstractC6390a.f24276i);
            m13256h(8388613);
            m13258j(C3424c.this.f12658I);
        }

        @Override // androidx.appcompat.view.menu.C3365i
        /* JADX INFO: renamed from: e */
        protected void mo13253e() {
            if (((AbstractC3357a) C3424c.this).f12082c != null) {
                ((AbstractC3357a) C3424c.this).f12082c.close();
            }
            C3424c.this.f12654E = null;
            super.mo13253e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class f implements InterfaceC3366j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: b */
        public void mo12935b(C3361e c3361e, boolean z10) {
            if (c3361e instanceof SubMenuC3369m) {
                c3361e.mo13168D().m13196e(false);
            }
            InterfaceC3366j.a aVarM13123m = C3424c.this.m13123m();
            if (aVarM13123m != null) {
                aVarM13123m.mo12935b(c3361e, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: c */
        public boolean mo12936c(C3361e c3361e) {
            if (c3361e == ((AbstractC3357a) C3424c.this).f12082c) {
                return false;
            }
            C3424c.this.f12659J = ((SubMenuC3369m) c3361e).getItem().getItemId();
            InterfaceC3366j.a aVarM13123m = C3424c.this.m13123m();
            if (aVarM13123m != null) {
                return aVarM13123m.mo12936c(c3361e);
            }
            return false;
        }
    }

    public C3424c(Context context) {
        super(context, AbstractC6396g.f24386c, AbstractC6396g.f24385b);
        this.f12653D = new SparseBooleanArray();
        this.f12658I = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    private View m13697z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f12088o;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof InterfaceC3367k.a) && ((InterfaceC3367k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public Drawable m13698A() {
        d dVar = this.f12660q;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f12662s) {
            return this.f12661r;
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public boolean m13699B() {
        Object obj;
        c cVar = this.f12656G;
        if (cVar != null && (obj = this.f12088o) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f12656G = null;
            return true;
        }
        e eVar = this.f12654E;
        if (eVar == null) {
            return false;
        }
        eVar.m13250b();
        return true;
    }

    /* JADX INFO: renamed from: C */
    public boolean m13700C() {
        a aVar = this.f12655F;
        if (aVar == null) {
            return false;
        }
        aVar.m13250b();
        return true;
    }

    /* JADX INFO: renamed from: D */
    public boolean m13701D() {
        return this.f12656G != null || m13702E();
    }

    /* JADX INFO: renamed from: E */
    public boolean m13702E() {
        e eVar = this.f12654E;
        return eVar != null && eVar.m13252d();
    }

    /* JADX INFO: renamed from: F */
    public void m13703F(Configuration configuration) {
        if (!this.f12668y) {
            this.f12667x = C3346a.m13051b(this.f12081b).m13054d();
        }
        C3361e c3361e = this.f12082c;
        if (c3361e != null) {
            c3361e.m13176L(true);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m13704G(boolean z10) {
        this.f12651B = z10;
    }

    /* JADX INFO: renamed from: H */
    public void m13705H(ActionMenuView actionMenuView) {
        this.f12088o = actionMenuView;
        actionMenuView.mo13105b(this.f12082c);
    }

    /* JADX INFO: renamed from: I */
    public void m13706I(Drawable drawable) {
        d dVar = this.f12660q;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f12662s = true;
            this.f12661r = drawable;
        }
    }

    /* JADX INFO: renamed from: J */
    public void m13707J(boolean z10) {
        this.f12663t = z10;
        this.f12664u = true;
    }

    /* JADX INFO: renamed from: K */
    public boolean m13708K() {
        C3361e c3361e;
        if (!this.f12663t || m13702E() || (c3361e = this.f12082c) == null || this.f12088o == null || this.f12656G != null || c3361e.m13214z().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f12081b, this.f12082c, this.f12660q, true));
        this.f12656G = cVar;
        ((View) this.f12088o).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a, androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: b */
    public void mo13113b(C3361e c3361e, boolean z10) {
        m13709y();
        super.mo13113b(c3361e, z10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a, androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: c */
    public void mo13114c(boolean z10) {
        super.mo13114c(z10);
        ((View) this.f12088o).requestLayout();
        C3361e c3361e = this.f12082c;
        boolean z11 = false;
        if (c3361e != null) {
            ArrayList arrayListM13207s = c3361e.m13207s();
            int size = arrayListM13207s.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC1624b abstractC1624bMo2351b = ((C3363g) arrayListM13207s.get(i10)).mo2351b();
                if (abstractC1624bMo2351b != null) {
                    abstractC1624bMo2351b.m6236h(this);
                }
            }
        }
        C3361e c3361e2 = this.f12082c;
        ArrayList arrayListM13214z = c3361e2 != null ? c3361e2.m13214z() : null;
        if (this.f12663t && arrayListM13214z != null) {
            int size2 = arrayListM13214z.size();
            if (size2 == 1) {
                z11 = !((C3363g) arrayListM13214z.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f12660q == null) {
                this.f12660q = new d(this.f12080a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f12660q.getParent();
            if (viewGroup != this.f12088o) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f12660q);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f12088o;
                actionMenuView.addView(this.f12660q, actionMenuView.m13302D());
            }
        } else {
            d dVar = this.f12660q;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f12088o;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f12660q);
                }
            }
        }
        ((ActionMenuView) this.f12088o).setOverflowReserved(this.f12663t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: d */
    public boolean mo13136d() {
        ArrayList arrayListM13169E;
        int size;
        int i10;
        int iM13297J;
        ?? r10;
        C3424c c3424c = this;
        C3361e c3361e = c3424c.f12082c;
        View view = null;
        ?? r11 = 0;
        if (c3361e != null) {
            arrayListM13169E = c3361e.m13169E();
            size = arrayListM13169E.size();
        } else {
            arrayListM13169E = null;
            size = 0;
        }
        int i11 = c3424c.f12667x;
        int i12 = c3424c.f12666w;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c3424c.f12088o;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            C3363g c3363g = (C3363g) arrayListM13169E.get(i15);
            if (c3363g.m13231o()) {
                i13++;
            } else if (c3363g.m13230n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (c3424c.f12651B && c3363g.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (c3424c.f12663t && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = c3424c.f12653D;
        sparseBooleanArray.clear();
        if (c3424c.f12669z) {
            int i17 = c3424c.f12652C;
            iM13297J = i12 / i17;
            i10 = i17 + ((i12 % i17) / iM13297J);
        } else {
            i10 = 0;
            iM13297J = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = c3424c;
        while (i18 < size) {
            ?? r15 = (C3363g) arrayListM13169E.get(i18);
            if (r15.m13231o()) {
                View viewMo13124n = r12.mo13124n(r15, view, viewGroup);
                if (r12.f12669z) {
                    iM13297J -= ActionMenuView.m13297J(viewMo13124n, i10, iM13297J, iMakeMeasureSpec, r11);
                } else {
                    viewMo13124n.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo13124n.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.m13237u(true);
                r10 = r11;
            } else if (r15.m13230n()) {
                int groupId2 = r15.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f12669z || iM13297J > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewMo13124n2 = r12.mo13124n(r15, null, viewGroup);
                    if (r12.f12669z) {
                        int iM13297J2 = ActionMenuView.m13297J(viewMo13124n2, i10, iM13297J, iMakeMeasureSpec, 0);
                        iM13297J -= iM13297J2;
                        if (iM13297J2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewMo13124n2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewMo13124n2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f12669z ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        C3363g c3363g2 = (C3363g) arrayListM13169E.get(i20);
                        if (c3363g2.getGroupId() == groupId2) {
                            if (c3363g2.m13228l()) {
                                i16++;
                            }
                            c3363g2.m13237u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                r15.m13237u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                r15.m13237u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a, androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: h */
    public void mo13118h(Context context, C3361e c3361e) {
        super.mo13118h(context, c3361e);
        Resources resources = context.getResources();
        C3346a c3346aM13051b = C3346a.m13051b(context);
        if (!this.f12664u) {
            this.f12663t = c3346aM13051b.m13056f();
        }
        if (!this.f12650A) {
            this.f12665v = c3346aM13051b.m13053c();
        }
        if (!this.f12668y) {
            this.f12667x = c3346aM13051b.m13054d();
        }
        int measuredWidth = this.f12665v;
        if (this.f12663t) {
            if (this.f12660q == null) {
                d dVar = new d(this.f12080a);
                this.f12660q = dVar;
                if (this.f12662s) {
                    dVar.setImageDrawable(this.f12661r);
                    this.f12661r = null;
                    this.f12662s = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f12660q.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f12660q.getMeasuredWidth();
        } else {
            this.f12660q = null;
        }
        this.f12666w = measuredWidth;
        this.f12652C = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a
    /* JADX INFO: renamed from: i */
    public void mo13119i(C3363g c3363g, InterfaceC3367k.a aVar) {
        aVar.mo13099e(c3363g, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f12088o);
        if (this.f12657H == null) {
            this.f12657H = new b();
        }
        actionMenuItemView.setPopupCallback(this.f12657H);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a, androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: j */
    public boolean mo13120j(SubMenuC3369m subMenuC3369m) {
        boolean z10 = false;
        if (!subMenuC3369m.hasVisibleItems()) {
            return false;
        }
        SubMenuC3369m subMenuC3369m2 = subMenuC3369m;
        while (subMenuC3369m2.m13263f0() != this.f12082c) {
            subMenuC3369m2 = (SubMenuC3369m) subMenuC3369m2.m13263f0();
        }
        View viewM13697z = m13697z(subMenuC3369m2.getItem());
        if (viewM13697z == null) {
            return false;
        }
        this.f12659J = subMenuC3369m.getItem().getItemId();
        int size = subMenuC3369m.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = subMenuC3369m.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f12081b, subMenuC3369m, viewM13697z);
        this.f12655F = aVar;
        aVar.m13255g(z10);
        this.f12655F.m13259k();
        super.mo13120j(subMenuC3369m);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a
    /* JADX INFO: renamed from: l */
    public boolean mo13122l(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f12660q) {
            return false;
        }
        return super.mo13122l(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a
    /* JADX INFO: renamed from: n */
    public View mo13124n(C3363g c3363g, View view, ViewGroup viewGroup) {
        View actionView = c3363g.getActionView();
        if (actionView == null || c3363g.m13226j()) {
            actionView = super.mo13124n(c3363g, view, viewGroup);
        }
        actionView.setVisibility(c3363g.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a
    /* JADX INFO: renamed from: o */
    public InterfaceC3367k mo13125o(ViewGroup viewGroup) {
        InterfaceC3367k interfaceC3367k = this.f12088o;
        InterfaceC3367k interfaceC3367kMo13125o = super.mo13125o(viewGroup);
        if (interfaceC3367k != interfaceC3367kMo13125o) {
            ((ActionMenuView) interfaceC3367kMo13125o).setPresenter(this);
        }
        return interfaceC3367kMo13125o;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3357a
    /* JADX INFO: renamed from: q */
    public boolean mo13127q(int i10, C3363g c3363g) {
        return c3363g.m13228l();
    }

    /* JADX INFO: renamed from: y */
    public boolean m13709y() {
        return m13700C() | m13699B();
    }
}
