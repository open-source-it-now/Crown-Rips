package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.internal.http2.Http2Connection;
import p564u.AbstractC9084k;
import p564u.AbstractC9085l;
import p564u.C9077d;
import p564u.C9078e;
import p564u.C9079f;
import p564u.C9081h;
import p576v.C9180b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: D */
    private static C3523j f13076D;

    /* JADX INFO: renamed from: A */
    C3513c f13077A;

    /* JADX INFO: renamed from: B */
    private int f13078B;

    /* JADX INFO: renamed from: C */
    private int f13079C;

    /* JADX INFO: renamed from: a */
    SparseArray f13080a;

    /* JADX INFO: renamed from: b */
    private ArrayList f13081b;

    /* JADX INFO: renamed from: c */
    protected C9079f f13082c;

    /* JADX INFO: renamed from: d */
    private int f13083d;

    /* JADX INFO: renamed from: e */
    private int f13084e;

    /* JADX INFO: renamed from: f */
    private int f13085f;

    /* JADX INFO: renamed from: i */
    private int f13086i;

    /* JADX INFO: renamed from: n */
    protected boolean f13087n;

    /* JADX INFO: renamed from: o */
    private int f13088o;

    /* JADX INFO: renamed from: p */
    private C3518e f13089p;

    /* JADX INFO: renamed from: q */
    protected C3517d f13090q;

    /* JADX INFO: renamed from: r */
    private int f13091r;

    /* JADX INFO: renamed from: s */
    private HashMap f13092s;

    /* JADX INFO: renamed from: t */
    private int f13093t;

    /* JADX INFO: renamed from: u */
    private int f13094u;

    /* JADX INFO: renamed from: v */
    int f13095v;

    /* JADX INFO: renamed from: w */
    int f13096w;

    /* JADX INFO: renamed from: x */
    int f13097x;

    /* JADX INFO: renamed from: y */
    int f13098y;

    /* JADX INFO: renamed from: z */
    private SparseArray f13099z;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C3511a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f13100a;

        static {
            int[] iArr = new int[C9078e.b.values().length];
            f13100a = iArr;
            try {
                iArr[C9078e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13100a[C9078e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13100a[C9078e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13100a[C9078e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3513c implements C9180b.b {

        /* JADX INFO: renamed from: a */
        ConstraintLayout f13176a;

        /* JADX INFO: renamed from: b */
        int f13177b;

        /* JADX INFO: renamed from: c */
        int f13178c;

        /* JADX INFO: renamed from: d */
        int f13179d;

        /* JADX INFO: renamed from: e */
        int f13180e;

        /* JADX INFO: renamed from: f */
        int f13181f;

        /* JADX INFO: renamed from: g */
        int f13182g;

        public C3513c(ConstraintLayout constraintLayout) {
            this.f13176a = constraintLayout;
        }

        /* JADX INFO: renamed from: d */
        private boolean m14269d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        @Override // p576v.C9180b.b
        /* JADX INFO: renamed from: a */
        public final void mo14270a() {
            int childCount = this.f13176a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f13176a.getChildAt(i10);
            }
            int size = this.f13176a.f13081b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((AbstractC3516c) this.f13176a.f13081b.get(i11)).m14287l(this.f13176a);
                }
            }
        }

        @Override // p576v.C9180b.b
        /* JADX INFO: renamed from: b */
        public final void mo14271b(C9078e c9078e, C9180b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (c9078e == null) {
                return;
            }
            if (c9078e.m38909S() == 8 && !c9078e.m38938g0()) {
                aVar.f34436e = 0;
                aVar.f34437f = 0;
                aVar.f34438g = 0;
                return;
            }
            if (c9078e.m38893K() == null) {
                return;
            }
            C9078e.b bVar = aVar.f34432a;
            C9078e.b bVar2 = aVar.f34433b;
            int i11 = aVar.f34434c;
            int i12 = aVar.f34435d;
            int i13 = this.f13177b + this.f13178c;
            int i14 = this.f13179d;
            View view = (View) c9078e.m38962s();
            int[] iArr = C3511a.f13100a;
            int i15 = iArr[bVar.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f13181f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f13181f, i14 + c9078e.m38875B(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f13181f, i14, -2);
                boolean z10 = c9078e.f34079v == 1;
                int i16 = aVar.f34441j;
                if (i16 == C9180b.a.f34430l || i16 == C9180b.a.f34431m) {
                    boolean z11 = view.getMeasuredHeight() == c9078e.m38972x();
                    if (aVar.f34441j == C9180b.a.f34431m || !z10 || ((z10 && z11) || c9078e.mo38833k0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c9078e.m38911T(), 1073741824);
                    }
                }
            }
            int i17 = iArr[bVar2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f13182g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f13182g, i13 + c9078e.m38907R(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f13182g, i13, -2);
                boolean z12 = c9078e.f34081w == 1;
                int i18 = aVar.f34441j;
                if (i18 == C9180b.a.f34430l || i18 == C9180b.a.f34431m) {
                    boolean z13 = view.getMeasuredWidth() == c9078e.m38911T();
                    if (aVar.f34441j == C9180b.a.f34431m || !z12 || ((z12 && z13) || c9078e.mo38834l0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c9078e.m38972x(), 1073741824);
                    }
                }
            }
            C9079f c9079f = (C9079f) c9078e.m38893K();
            if (c9079f != null && AbstractC9084k.m39083b(ConstraintLayout.this.f13088o, UserVerificationMethods.USER_VERIFY_HANDPRINT) && view.getMeasuredWidth() == c9078e.m38911T() && view.getMeasuredWidth() < c9079f.m38911T() && view.getMeasuredHeight() == c9078e.m38972x() && view.getMeasuredHeight() < c9079f.m38972x() && view.getBaseline() == c9078e.m38956p() && !c9078e.m38945j0() && m14269d(c9078e.m38877C(), iMakeMeasureSpec, c9078e.m38911T()) && m14269d(c9078e.m38879D(), iMakeMeasureSpec2, c9078e.m38972x())) {
                aVar.f34436e = c9078e.m38911T();
                aVar.f34437f = c9078e.m38972x();
                aVar.f34438g = c9078e.m38956p();
                return;
            }
            C9078e.b bVar3 = C9078e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar3;
            boolean z15 = bVar2 == bVar3;
            C9078e.b bVar4 = C9078e.b.MATCH_PARENT;
            boolean z16 = bVar2 == bVar4 || bVar2 == C9078e.b.FIXED;
            boolean z17 = bVar == bVar4 || bVar == C9078e.b.FIXED;
            boolean z18 = z14 && c9078e.f34042c0 > 0.0f;
            boolean z19 = z15 && c9078e.f34042c0 > 0.0f;
            if (view == null) {
                return;
            }
            C3512b c3512b = (C3512b) view.getLayoutParams();
            int i19 = aVar.f34441j;
            if (i19 != C9180b.a.f34430l && i19 != C9180b.a.f34431m && z14 && c9078e.f34079v == 0 && z15 && c9078e.f34081w == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof AbstractC3524k) && (c9078e instanceof AbstractC9085l)) {
                    ((AbstractC3524k) view).mo14247p((AbstractC9085l) c9078e, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c9078e.m38904P0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = c9078e.f34085y;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = c9078e.f34087z;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = c9078e.f34005B;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = c9078e.f34007C;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                if (!AbstractC9084k.m39083b(ConstraintLayout.this.f13088o, 1)) {
                    if (z18 && z16) {
                        iMax = (int) ((iMax2 * c9078e.f34042c0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / c9078e.f34042c0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c9078e.m38904P0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z21 = baseline != i10;
            aVar.f34440i = (iMax == aVar.f34434c && iMax2 == aVar.f34435d) ? false : true;
            if (c3512b.f13138f0) {
                z21 = true;
            }
            if (z21 && baseline != -1 && c9078e.m38956p() != baseline) {
                aVar.f34440i = true;
            }
            aVar.f34436e = iMax;
            aVar.f34437f = iMax2;
            aVar.f34439h = z21;
            aVar.f34438g = baseline;
        }

        /* JADX INFO: renamed from: c */
        public void m14272c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f13177b = i12;
            this.f13178c = i13;
            this.f13179d = i14;
            this.f13180e = i15;
            this.f13181f = i10;
            this.f13182g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13080a = new SparseArray();
        this.f13081b = new ArrayList(4);
        this.f13082c = new C9079f();
        this.f13083d = 0;
        this.f13084e = 0;
        this.f13085f = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f13086i = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f13087n = true;
        this.f13088o = 257;
        this.f13089p = null;
        this.f13090q = null;
        this.f13091r = -1;
        this.f13092s = new HashMap();
        this.f13093t = -1;
        this.f13094u = -1;
        this.f13095v = -1;
        this.f13096w = -1;
        this.f13097x = 0;
        this.f13098y = 0;
        this.f13099z = new SparseArray();
        this.f13077A = new C3513c(this);
        this.f13078B = 0;
        this.f13079C = 0;
        m14252q(attributeSet, 0, 0);
    }

    /* JADX INFO: renamed from: A */
    private boolean m14248A() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            m14254w();
        }
        return z10;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C3523j getSharedValues() {
        if (f13076D == null) {
            f13076D = new C3523j();
        }
        return f13076D;
    }

    /* JADX INFO: renamed from: h */
    private final C9078e m14251h(int i10) {
        if (i10 == 0) {
            return this.f13082c;
        }
        View viewFindViewById = (View) this.f13080a.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f13082c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C3512b) viewFindViewById.getLayoutParams()).f13168u0;
    }

    /* JADX INFO: renamed from: q */
    private void m14252q(AttributeSet attributeSet, int i10, int i11) {
        this.f13082c.m38969v0(this);
        this.f13082c.m38997P1(this.f13077A);
        this.f13080a.put(getId(), this);
        this.f13089p = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3522i.f13690m1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == AbstractC3522i.f13780w1) {
                    this.f13083d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13083d);
                } else if (index == AbstractC3522i.f13789x1) {
                    this.f13084e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13084e);
                } else if (index == AbstractC3522i.f13762u1) {
                    this.f13085f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13085f);
                } else if (index == AbstractC3522i.f13771v1) {
                    this.f13086i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13086i);
                } else if (index == AbstractC3522i.f13620e3) {
                    this.f13088o = typedArrayObtainStyledAttributes.getInt(index, this.f13088o);
                } else if (index == AbstractC3522i.f13574Z1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m14263t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f13090q = null;
                        }
                    }
                } else if (index == AbstractC3522i.f13399E1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C3518e c3518e = new C3518e();
                        this.f13089p = c3518e;
                        c3518e.m14311k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f13089p = null;
                    }
                    this.f13091r = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f13082c.m38998Q1(this.f13088o);
    }

    /* JADX INFO: renamed from: s */
    private void m14253s() {
        this.f13087n = true;
        this.f13093t = -1;
        this.f13094u = -1;
        this.f13095v = -1;
        this.f13096w = -1;
        this.f13097x = 0;
        this.f13098y = 0;
    }

    /* JADX INFO: renamed from: w */
    private void m14254w() {
        ConstraintLayout constraintLayout;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C9078e c9078eM14261p = m14261p(getChildAt(i10));
            if (c9078eM14261p != null) {
                c9078eM14261p.mo38959q0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m14266x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m14251h(childAt.getId()).m38971w0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f13091r != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).getId();
            }
        }
        C3518e c3518e = this.f13089p;
        if (c3518e != null) {
            c3518e.m14307d(this, true);
        }
        this.f13082c.m39108o1();
        int size = this.f13081b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((AbstractC3516c) this.f13081b.get(i13)).m14289n(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14);
        }
        this.f13099z.clear();
        this.f13099z.put(0, this.f13082c);
        this.f13099z.put(getId(), this.f13082c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            this.f13099z.put(childAt2.getId(), m14261p(childAt2));
        }
        int i16 = 0;
        while (i16 < childCount) {
            View childAt3 = this.getChildAt(i16);
            C9078e c9078eM14261p2 = this.m14261p(childAt3);
            if (c9078eM14261p2 == null) {
                constraintLayout = this;
            } else {
                C3512b c3512b = (C3512b) childAt3.getLayoutParams();
                this.f13082c.m39105a(c9078eM14261p2);
                constraintLayout = this;
                constraintLayout.m14256d(zIsInEditMode, childAt3, c9078eM14261p2, c3512b, this.f13099z);
            }
            i16++;
            this = constraintLayout;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m14255z(C9078e c9078e, C3512b c3512b, SparseArray sparseArray, int i10, C9077d.b bVar) {
        View view = (View) this.f13080a.get(i10);
        C9078e c9078e2 = (C9078e) sparseArray.get(i10);
        if (c9078e2 == null || view == null || !(view.getLayoutParams() instanceof C3512b)) {
            return;
        }
        c3512b.f13138f0 = true;
        C9077d.b bVar2 = C9077d.b.BASELINE;
        if (bVar == bVar2) {
            C3512b c3512b2 = (C3512b) view.getLayoutParams();
            c3512b2.f13138f0 = true;
            c3512b2.f13168u0.m38882E0(true);
        }
        c9078e.mo38954o(bVar2).m38850b(c9078e2.mo38954o(bVar), c3512b.f13103C, c3512b.f13102B, true);
        c9078e.m38882E0(true);
        c9078e.mo38954o(C9077d.b.TOP).m38865q();
        c9078e.mo38954o(C9077d.b.BOTTOM).m38865q();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3512b;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX INFO: renamed from: d */
    protected void m14256d(boolean z10, View view, C9078e c9078e, C3512b c3512b, SparseArray sparseArray) {
        C9078e c9078e2;
        C9078e c9078e3;
        C9078e c9078e4;
        C9078e c9078e5;
        C3512b c3512b2;
        C9078e c9078e6;
        float f10;
        int i10;
        c3512b.m14268a();
        c3512b.f13170v0 = false;
        c9078e.m38931d1(view.getVisibility());
        if (c3512b.f13144i0) {
            c9078e.m38900N0(true);
            c9078e.m38931d1(8);
        }
        c9078e.m38969v0(view);
        if (view instanceof AbstractC3516c) {
            ((AbstractC3516c) view).mo14246j(c9078e, this.f13082c.m38993J1());
        }
        if (c3512b.f13140g0) {
            C9081h c9081h = (C9081h) c9078e;
            int i11 = c3512b.f13162r0;
            int i12 = c3512b.f13164s0;
            float f11 = c3512b.f13166t0;
            if (f11 != -1.0f) {
                c9081h.m39075t1(f11);
                return;
            } else if (i11 != -1) {
                c9081h.m39073r1(i11);
                return;
            } else {
                if (i12 != -1) {
                    c9081h.m39074s1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = c3512b.f13148k0;
        int i14 = c3512b.f13150l0;
        int i15 = c3512b.f13152m0;
        int i16 = c3512b.f13154n0;
        int i17 = c3512b.f13156o0;
        int i18 = c3512b.f13158p0;
        float f12 = c3512b.f13160q0;
        int i19 = c3512b.f13155o;
        if (i19 != -1) {
            C9078e c9078e7 = (C9078e) sparseArray.get(i19);
            if (c9078e7 != null) {
                c9078e.m38949l(c9078e7, c3512b.f13159q, c3512b.f13157p);
            }
            c9078e6 = c9078e;
            c3512b2 = c3512b;
        } else {
            if (i13 != -1) {
                C9078e c9078e8 = (C9078e) sparseArray.get(i13);
                if (c9078e8 != null) {
                    C9077d.b bVar = C9077d.b.LEFT;
                    c9078e.m38927b0(bVar, c9078e8, bVar, ((ViewGroup.MarginLayoutParams) c3512b).leftMargin, i17);
                }
            } else if (i14 != -1 && (c9078e2 = (C9078e) sparseArray.get(i14)) != null) {
                c9078e.m38927b0(C9077d.b.LEFT, c9078e2, C9077d.b.RIGHT, ((ViewGroup.MarginLayoutParams) c3512b).leftMargin, i17);
            }
            if (i15 != -1) {
                C9078e c9078e9 = (C9078e) sparseArray.get(i15);
                if (c9078e9 != null) {
                    c9078e.m38927b0(C9077d.b.RIGHT, c9078e9, C9077d.b.LEFT, ((ViewGroup.MarginLayoutParams) c3512b).rightMargin, i18);
                }
            } else if (i16 != -1 && (c9078e3 = (C9078e) sparseArray.get(i16)) != null) {
                C9077d.b bVar2 = C9077d.b.RIGHT;
                c9078e.m38927b0(bVar2, c9078e3, bVar2, ((ViewGroup.MarginLayoutParams) c3512b).rightMargin, i18);
            }
            int i20 = c3512b.f13141h;
            if (i20 != -1) {
                C9078e c9078e10 = (C9078e) sparseArray.get(i20);
                if (c9078e10 != null) {
                    C9077d.b bVar3 = C9077d.b.TOP;
                    c9078e.m38927b0(bVar3, c9078e10, bVar3, ((ViewGroup.MarginLayoutParams) c3512b).topMargin, c3512b.f13171w);
                }
            } else {
                int i21 = c3512b.f13143i;
                if (i21 != -1 && (c9078e4 = (C9078e) sparseArray.get(i21)) != null) {
                    c9078e.m38927b0(C9077d.b.TOP, c9078e4, C9077d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) c3512b).topMargin, c3512b.f13171w);
                }
            }
            int i22 = c3512b.f13145j;
            if (i22 != -1) {
                C9078e c9078e11 = (C9078e) sparseArray.get(i22);
                if (c9078e11 != null) {
                    c9078e.m38927b0(C9077d.b.BOTTOM, c9078e11, C9077d.b.TOP, ((ViewGroup.MarginLayoutParams) c3512b).bottomMargin, c3512b.f13173y);
                }
            } else {
                int i23 = c3512b.f13147k;
                if (i23 != -1 && (c9078e5 = (C9078e) sparseArray.get(i23)) != null) {
                    C9077d.b bVar4 = C9077d.b.BOTTOM;
                    c9078e.m38927b0(bVar4, c9078e5, bVar4, ((ViewGroup.MarginLayoutParams) c3512b).bottomMargin, c3512b.f13173y);
                }
            }
            int i24 = c3512b.f13149l;
            if (i24 != -1) {
                c3512b2 = c3512b;
                m14255z(c9078e, c3512b2, sparseArray, i24, C9077d.b.BASELINE);
            } else {
                c3512b2 = c3512b;
                int i25 = c3512b2.f13151m;
                if (i25 != -1) {
                    m14255z(c9078e, c3512b2, sparseArray, i25, C9077d.b.TOP);
                } else {
                    int i26 = c3512b2.f13153n;
                    if (i26 != -1) {
                        m14255z(c9078e, c3512b2, sparseArray, i26, C9077d.b.BOTTOM);
                        c9078e6 = c9078e;
                    }
                    if (f12 >= 0.0f) {
                        c9078e6.m38886G0(f12);
                    }
                    f10 = c3512b2.f13107G;
                    if (f10 >= 0.0f) {
                        c9078e6.m38920X0(f10);
                    }
                }
            }
            c9078e6 = c9078e;
            if (f12 >= 0.0f) {
                c9078e6.m38886G0(f12);
            }
            f10 = c3512b2.f13107G;
            if (f10 >= 0.0f) {
                c9078e6.m38920X0(f10);
            }
        }
        if (z10 && ((i10 = c3512b2.f13123W) != -1 || c3512b2.f13124X != -1)) {
            c9078e6.m38916V0(i10, c3512b2.f13124X);
        }
        if (c3512b2.f13134d0) {
            c9078e6.m38892J0(C9078e.b.FIXED);
            c9078e6.m38934e1(((ViewGroup.MarginLayoutParams) c3512b2).width);
            if (((ViewGroup.MarginLayoutParams) c3512b2).width == -2) {
                c9078e6.m38892J0(C9078e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c3512b2).width == -1) {
            if (c3512b2.f13126Z) {
                c9078e6.m38892J0(C9078e.b.MATCH_CONSTRAINT);
            } else {
                c9078e6.m38892J0(C9078e.b.MATCH_PARENT);
            }
            c9078e6.mo38954o(C9077d.b.LEFT).f33988g = ((ViewGroup.MarginLayoutParams) c3512b2).leftMargin;
            c9078e6.mo38954o(C9077d.b.RIGHT).f33988g = ((ViewGroup.MarginLayoutParams) c3512b2).rightMargin;
        } else {
            c9078e6.m38892J0(C9078e.b.MATCH_CONSTRAINT);
            c9078e6.m38934e1(0);
        }
        if (c3512b2.f13136e0) {
            c9078e6.m38926a1(C9078e.b.FIXED);
            c9078e6.m38884F0(((ViewGroup.MarginLayoutParams) c3512b2).height);
            if (((ViewGroup.MarginLayoutParams) c3512b2).height == -2) {
                c9078e6.m38926a1(C9078e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c3512b2).height == -1) {
            if (c3512b2.f13128a0) {
                c9078e6.m38926a1(C9078e.b.MATCH_CONSTRAINT);
            } else {
                c9078e6.m38926a1(C9078e.b.MATCH_PARENT);
            }
            c9078e6.mo38954o(C9077d.b.TOP).f33988g = ((ViewGroup.MarginLayoutParams) c3512b2).topMargin;
            c9078e6.mo38954o(C9077d.b.BOTTOM).f33988g = ((ViewGroup.MarginLayoutParams) c3512b2).bottomMargin;
        } else {
            c9078e6.m38926a1(C9078e.b.MATCH_CONSTRAINT);
            c9078e6.m38884F0(0);
        }
        c9078e6.m38973x0(c3512b2.f13108H);
        c9078e6.m38896L0(c3512b2.f13111K);
        c9078e6.m38929c1(c3512b2.f13112L);
        c9078e6.m38888H0(c3512b2.f13113M);
        c9078e6.m38922Y0(c3512b2.f13114N);
        c9078e6.m38937f1(c3512b2.f13132c0);
        c9078e6.m38894K0(c3512b2.f13115O, c3512b2.f13117Q, c3512b2.f13119S, c3512b2.f13121U);
        c9078e6.m38928b1(c3512b2.f13116P, c3512b2.f13118R, c3512b2.f13120T, c3512b2.f13122V);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f13081b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3516c) this.f13081b.get(i10)).m14288m(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C3512b generateDefaultLayoutParams() {
        return new C3512b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C3512b generateLayoutParams(AttributeSet attributeSet) {
        return new C3512b(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void forceLayout() {
        m14253s();
        super.forceLayout();
    }

    /* JADX INFO: renamed from: g */
    public Object m14259g(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f13092s;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f13092s.get(str);
    }

    public int getMaxHeight() {
        return this.f13086i;
    }

    public int getMaxWidth() {
        return this.f13085f;
    }

    public int getMinHeight() {
        return this.f13084e;
    }

    public int getMinWidth() {
        return this.f13083d;
    }

    public int getOptimizationLevel() {
        return this.f13082c.m38987D1();
    }

    /* JADX INFO: renamed from: i */
    public View m14260i(int i10) {
        return (View) this.f13080a.get(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C3512b c3512b = (C3512b) childAt.getLayoutParams();
            C9078e c9078e = c3512b.f13168u0;
            if ((childAt.getVisibility() != 8 || c3512b.f13140g0 || c3512b.f13142h0 || c3512b.f13146j0 || zIsInEditMode) && !c3512b.f13144i0) {
                int iM38913U = c9078e.m38913U();
                int iM38915V = c9078e.m38915V();
                childAt.layout(iM38913U, iM38915V, c9078e.m38911T() + iM38913U, c9078e.m38972x() + iM38915V);
            }
        }
        int size = this.f13081b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                ((AbstractC3516c) this.f13081b.get(i15)).m14286k(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f13078B == i10) {
            int i12 = this.f13079C;
        }
        if (!this.f13087n) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).isLayoutRequested()) {
                    this.f13087n = true;
                    break;
                }
            }
        }
        this.f13078B = i10;
        this.f13079C = i11;
        this.f13082c.m39000S1(m14262r());
        if (this.f13087n) {
            this.f13087n = false;
            if (m14248A()) {
                this.f13082c.m39002U1();
            }
        }
        m14265v(this.f13082c, this.f13088o, i10, i11);
        m14264u(i10, i11, this.f13082c.m38911T(), this.f13082c.m38972x(), this.f13082c.m38994K1(), this.f13082c.m38992I1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C9078e c9078eM14261p = m14261p(view);
        if ((view instanceof C3520g) && !(c9078eM14261p instanceof C9081h)) {
            C3512b c3512b = (C3512b) view.getLayoutParams();
            C9081h c9081h = new C9081h();
            c3512b.f13168u0 = c9081h;
            c3512b.f13140g0 = true;
            c9081h.m39076u1(c3512b.f13125Y);
        }
        if (view instanceof AbstractC3516c) {
            AbstractC3516c abstractC3516c = (AbstractC3516c) view;
            abstractC3516c.m14290o();
            ((C3512b) view.getLayoutParams()).f13142h0 = true;
            if (!this.f13081b.contains(abstractC3516c)) {
                this.f13081b.add(abstractC3516c);
            }
        }
        this.f13080a.put(view.getId(), view);
        this.f13087n = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f13080a.remove(view.getId());
        this.f13082c.m39107n1(m14261p(view));
        this.f13081b.remove(view);
        this.f13087n = true;
    }

    /* JADX INFO: renamed from: p */
    public final C9078e m14261p(View view) {
        if (view == this) {
            return this.f13082c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C3512b) {
            return ((C3512b) view.getLayoutParams()).f13168u0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C3512b) {
            return ((C3512b) view.getLayoutParams()).f13168u0;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    protected boolean m14262r() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m14253s();
        super.requestLayout();
    }

    public void setConstraintSet(C3518e c3518e) {
        this.f13089p = c3518e;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f13080a.remove(getId());
        super.setId(i10);
        this.f13080a.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f13086i) {
            return;
        }
        this.f13086i = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f13085f) {
            return;
        }
        this.f13085f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f13084e) {
            return;
        }
        this.f13084e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f13083d) {
            return;
        }
        this.f13083d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC3519f abstractC3519f) {
        C3517d c3517d = this.f13090q;
        if (c3517d != null) {
            c3517d.m14293c(abstractC3519f);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f13088o = i10;
        this.f13082c.m38998Q1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    protected void m14263t(int i10) {
        this.f13090q = new C3517d(getContext(), this, i10);
    }

    /* JADX INFO: renamed from: u */
    protected void m14264u(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        C3513c c3513c = this.f13077A;
        int i14 = c3513c.f13180e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + c3513c.f13179d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f13085f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f13086i, iResolveSizeAndState2);
        if (z10) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z11) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f13093t = iMin;
        this.f13094u = iMin2;
    }

    /* JADX INFO: renamed from: v */
    protected void m14265v(C9079f c9079f, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f13077A.m14272c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (m14262r()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            m14267y(c9079f, mode, i15, mode2, i16);
            c9079f.m38995L1(i10, mode, i15, mode2, i16, this.f13093t, this.f13094u, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        m14267y(c9079f, mode, i17, mode2, i18);
        c9079f.m38995L1(i10, mode, i17, mode2, i18, this.f13093t, this.f13094u, i13, iMax);
    }

    /* JADX INFO: renamed from: x */
    public void m14266x(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f13092s == null) {
                this.f13092s = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f13092s.put(strSubstring, (Integer) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 u.e$b) = (r2v3 u.e$b), (r2v0 u.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: y */
    protected void m14267y(C9079f c9079f, int i10, int i11, int i12, int i13) {
        C9078e.b bVar;
        C3513c c3513c = this.f13077A;
        int i14 = c3513c.f13180e;
        int i15 = c3513c.f13179d;
        C9078e.b bVar2 = C9078e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = C9078e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f13083d);
            }
        } else if (i10 == 0) {
            bVar = C9078e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f13083d) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f13085f - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = C9078e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f13084e);
            }
        } else if (i12 == 0) {
            bVar2 = C9078e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f13084e);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f13086i - i14, i13);
        }
        if (i11 != c9079f.m38911T() || i13 != c9079f.m38972x()) {
            c9079f.m38991H1();
        }
        c9079f.m38939g1(0);
        c9079f.m38941h1(0);
        c9079f.m38908R0(this.f13085f - i15);
        c9079f.m38906Q0(this.f13086i - i14);
        c9079f.m38914U0(0);
        c9079f.m38912T0(0);
        c9079f.m38892J0(bVar);
        c9079f.m38934e1(i11);
        c9079f.m38926a1(bVar2);
        c9079f.m38884F0(i13);
        c9079f.m38914U0(this.f13083d - i15);
        c9079f.m38912T0(this.f13084e - i14);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C3512b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f13080a = new SparseArray();
        this.f13081b = new ArrayList(4);
        this.f13082c = new C9079f();
        this.f13083d = 0;
        this.f13084e = 0;
        this.f13085f = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f13086i = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f13087n = true;
        this.f13088o = 257;
        this.f13089p = null;
        this.f13090q = null;
        this.f13091r = -1;
        this.f13092s = new HashMap();
        this.f13093t = -1;
        this.f13094u = -1;
        this.f13095v = -1;
        this.f13096w = -1;
        this.f13097x = 0;
        this.f13098y = 0;
        this.f13099z = new SparseArray();
        this.f13077A = new C3513c(this);
        this.f13078B = 0;
        this.f13079C = 0;
        m14252q(attributeSet, i10, 0);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3512b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A */
        public int f13101A;

        /* JADX INFO: renamed from: B */
        public int f13102B;

        /* JADX INFO: renamed from: C */
        public int f13103C;

        /* JADX INFO: renamed from: D */
        boolean f13104D;

        /* JADX INFO: renamed from: E */
        boolean f13105E;

        /* JADX INFO: renamed from: F */
        public float f13106F;

        /* JADX INFO: renamed from: G */
        public float f13107G;

        /* JADX INFO: renamed from: H */
        public String f13108H;

        /* JADX INFO: renamed from: I */
        float f13109I;

        /* JADX INFO: renamed from: J */
        int f13110J;

        /* JADX INFO: renamed from: K */
        public float f13111K;

        /* JADX INFO: renamed from: L */
        public float f13112L;

        /* JADX INFO: renamed from: M */
        public int f13113M;

        /* JADX INFO: renamed from: N */
        public int f13114N;

        /* JADX INFO: renamed from: O */
        public int f13115O;

        /* JADX INFO: renamed from: P */
        public int f13116P;

        /* JADX INFO: renamed from: Q */
        public int f13117Q;

        /* JADX INFO: renamed from: R */
        public int f13118R;

        /* JADX INFO: renamed from: S */
        public int f13119S;

        /* JADX INFO: renamed from: T */
        public int f13120T;

        /* JADX INFO: renamed from: U */
        public float f13121U;

        /* JADX INFO: renamed from: V */
        public float f13122V;

        /* JADX INFO: renamed from: W */
        public int f13123W;

        /* JADX INFO: renamed from: X */
        public int f13124X;

        /* JADX INFO: renamed from: Y */
        public int f13125Y;

        /* JADX INFO: renamed from: Z */
        public boolean f13126Z;

        /* JADX INFO: renamed from: a */
        public int f13127a;

        /* JADX INFO: renamed from: a0 */
        public boolean f13128a0;

        /* JADX INFO: renamed from: b */
        public int f13129b;

        /* JADX INFO: renamed from: b0 */
        public String f13130b0;

        /* JADX INFO: renamed from: c */
        public float f13131c;

        /* JADX INFO: renamed from: c0 */
        public int f13132c0;

        /* JADX INFO: renamed from: d */
        public int f13133d;

        /* JADX INFO: renamed from: d0 */
        boolean f13134d0;

        /* JADX INFO: renamed from: e */
        public int f13135e;

        /* JADX INFO: renamed from: e0 */
        boolean f13136e0;

        /* JADX INFO: renamed from: f */
        public int f13137f;

        /* JADX INFO: renamed from: f0 */
        boolean f13138f0;

        /* JADX INFO: renamed from: g */
        public int f13139g;

        /* JADX INFO: renamed from: g0 */
        boolean f13140g0;

        /* JADX INFO: renamed from: h */
        public int f13141h;

        /* JADX INFO: renamed from: h0 */
        boolean f13142h0;

        /* JADX INFO: renamed from: i */
        public int f13143i;

        /* JADX INFO: renamed from: i0 */
        boolean f13144i0;

        /* JADX INFO: renamed from: j */
        public int f13145j;

        /* JADX INFO: renamed from: j0 */
        boolean f13146j0;

        /* JADX INFO: renamed from: k */
        public int f13147k;

        /* JADX INFO: renamed from: k0 */
        int f13148k0;

        /* JADX INFO: renamed from: l */
        public int f13149l;

        /* JADX INFO: renamed from: l0 */
        int f13150l0;

        /* JADX INFO: renamed from: m */
        public int f13151m;

        /* JADX INFO: renamed from: m0 */
        int f13152m0;

        /* JADX INFO: renamed from: n */
        public int f13153n;

        /* JADX INFO: renamed from: n0 */
        int f13154n0;

        /* JADX INFO: renamed from: o */
        public int f13155o;

        /* JADX INFO: renamed from: o0 */
        int f13156o0;

        /* JADX INFO: renamed from: p */
        public int f13157p;

        /* JADX INFO: renamed from: p0 */
        int f13158p0;

        /* JADX INFO: renamed from: q */
        public float f13159q;

        /* JADX INFO: renamed from: q0 */
        float f13160q0;

        /* JADX INFO: renamed from: r */
        public int f13161r;

        /* JADX INFO: renamed from: r0 */
        int f13162r0;

        /* JADX INFO: renamed from: s */
        public int f13163s;

        /* JADX INFO: renamed from: s0 */
        int f13164s0;

        /* JADX INFO: renamed from: t */
        public int f13165t;

        /* JADX INFO: renamed from: t0 */
        float f13166t0;

        /* JADX INFO: renamed from: u */
        public int f13167u;

        /* JADX INFO: renamed from: u0 */
        C9078e f13168u0;

        /* JADX INFO: renamed from: v */
        public int f13169v;

        /* JADX INFO: renamed from: v0 */
        public boolean f13170v0;

        /* JADX INFO: renamed from: w */
        public int f13171w;

        /* JADX INFO: renamed from: x */
        public int f13172x;

        /* JADX INFO: renamed from: y */
        public int f13173y;

        /* JADX INFO: renamed from: z */
        public int f13174z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class a {

            /* JADX INFO: renamed from: a */
            public static final SparseIntArray f13175a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f13175a = sparseIntArray;
                sparseIntArray.append(AbstractC3522i.f13495P2, 64);
                sparseIntArray.append(AbstractC3522i.f13745s2, 65);
                sparseIntArray.append(AbstractC3522i.f13373B2, 8);
                sparseIntArray.append(AbstractC3522i.f13382C2, 9);
                sparseIntArray.append(AbstractC3522i.f13400E2, 10);
                sparseIntArray.append(AbstractC3522i.f13409F2, 11);
                sparseIntArray.append(AbstractC3522i.f13463L2, 12);
                sparseIntArray.append(AbstractC3522i.f13454K2, 13);
                sparseIntArray.append(AbstractC3522i.f13655i2, 14);
                sparseIntArray.append(AbstractC3522i.f13646h2, 15);
                sparseIntArray.append(AbstractC3522i.f13610d2, 16);
                sparseIntArray.append(AbstractC3522i.f13628f2, 52);
                sparseIntArray.append(AbstractC3522i.f13619e2, 53);
                sparseIntArray.append(AbstractC3522i.f13664j2, 2);
                sparseIntArray.append(AbstractC3522i.f13682l2, 3);
                sparseIntArray.append(AbstractC3522i.f13673k2, 4);
                sparseIntArray.append(AbstractC3522i.f13535U2, 49);
                sparseIntArray.append(AbstractC3522i.f13543V2, 50);
                sparseIntArray.append(AbstractC3522i.f13718p2, 5);
                sparseIntArray.append(AbstractC3522i.f13727q2, 6);
                sparseIntArray.append(AbstractC3522i.f13736r2, 7);
                sparseIntArray.append(AbstractC3522i.f13699n1, 1);
                sparseIntArray.append(AbstractC3522i.f13418G2, 17);
                sparseIntArray.append(AbstractC3522i.f13427H2, 18);
                sparseIntArray.append(AbstractC3522i.f13709o2, 19);
                sparseIntArray.append(AbstractC3522i.f13700n2, 20);
                sparseIntArray.append(AbstractC3522i.f13575Z2, 21);
                sparseIntArray.append(AbstractC3522i.f13602c3, 22);
                sparseIntArray.append(AbstractC3522i.f13584a3, 23);
                sparseIntArray.append(AbstractC3522i.f13559X2, 24);
                sparseIntArray.append(AbstractC3522i.f13593b3, 25);
                sparseIntArray.append(AbstractC3522i.f13567Y2, 26);
                sparseIntArray.append(AbstractC3522i.f13551W2, 55);
                sparseIntArray.append(AbstractC3522i.f13611d3, 54);
                sparseIntArray.append(AbstractC3522i.f13790x2, 29);
                sparseIntArray.append(AbstractC3522i.f13471M2, 30);
                sparseIntArray.append(AbstractC3522i.f13691m2, 44);
                sparseIntArray.append(AbstractC3522i.f13808z2, 45);
                sparseIntArray.append(AbstractC3522i.f13487O2, 46);
                sparseIntArray.append(AbstractC3522i.f13799y2, 47);
                sparseIntArray.append(AbstractC3522i.f13479N2, 48);
                sparseIntArray.append(AbstractC3522i.f13592b2, 27);
                sparseIntArray.append(AbstractC3522i.f13583a2, 28);
                sparseIntArray.append(AbstractC3522i.f13503Q2, 31);
                sparseIntArray.append(AbstractC3522i.f13754t2, 32);
                sparseIntArray.append(AbstractC3522i.f13519S2, 33);
                sparseIntArray.append(AbstractC3522i.f13511R2, 34);
                sparseIntArray.append(AbstractC3522i.f13527T2, 35);
                sparseIntArray.append(AbstractC3522i.f13772v2, 36);
                sparseIntArray.append(AbstractC3522i.f13763u2, 37);
                sparseIntArray.append(AbstractC3522i.f13781w2, 38);
                sparseIntArray.append(AbstractC3522i.f13364A2, 39);
                sparseIntArray.append(AbstractC3522i.f13445J2, 40);
                sparseIntArray.append(AbstractC3522i.f13391D2, 41);
                sparseIntArray.append(AbstractC3522i.f13637g2, 42);
                sparseIntArray.append(AbstractC3522i.f13601c2, 43);
                sparseIntArray.append(AbstractC3522i.f13436I2, 51);
                sparseIntArray.append(AbstractC3522i.f13629f3, 66);
            }
        }

        public C3512b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f13127a = -1;
            this.f13129b = -1;
            this.f13131c = -1.0f;
            this.f13133d = -1;
            this.f13135e = -1;
            this.f13137f = -1;
            this.f13139g = -1;
            this.f13141h = -1;
            this.f13143i = -1;
            this.f13145j = -1;
            this.f13147k = -1;
            this.f13149l = -1;
            this.f13151m = -1;
            this.f13153n = -1;
            this.f13155o = -1;
            this.f13157p = 0;
            this.f13159q = 0.0f;
            this.f13161r = -1;
            this.f13163s = -1;
            this.f13165t = -1;
            this.f13167u = -1;
            this.f13169v = Integer.MIN_VALUE;
            this.f13171w = Integer.MIN_VALUE;
            this.f13172x = Integer.MIN_VALUE;
            this.f13173y = Integer.MIN_VALUE;
            this.f13174z = Integer.MIN_VALUE;
            this.f13101A = Integer.MIN_VALUE;
            this.f13102B = Integer.MIN_VALUE;
            this.f13103C = 0;
            this.f13104D = true;
            this.f13105E = true;
            this.f13106F = 0.5f;
            this.f13107G = 0.5f;
            this.f13108H = null;
            this.f13109I = 0.0f;
            this.f13110J = 1;
            this.f13111K = -1.0f;
            this.f13112L = -1.0f;
            this.f13113M = 0;
            this.f13114N = 0;
            this.f13115O = 0;
            this.f13116P = 0;
            this.f13117Q = 0;
            this.f13118R = 0;
            this.f13119S = 0;
            this.f13120T = 0;
            this.f13121U = 1.0f;
            this.f13122V = 1.0f;
            this.f13123W = -1;
            this.f13124X = -1;
            this.f13125Y = -1;
            this.f13126Z = false;
            this.f13128a0 = false;
            this.f13130b0 = null;
            this.f13132c0 = 0;
            this.f13134d0 = true;
            this.f13136e0 = true;
            this.f13138f0 = false;
            this.f13140g0 = false;
            this.f13142h0 = false;
            this.f13144i0 = false;
            this.f13146j0 = false;
            this.f13148k0 = -1;
            this.f13150l0 = -1;
            this.f13152m0 = -1;
            this.f13154n0 = -1;
            this.f13156o0 = Integer.MIN_VALUE;
            this.f13158p0 = Integer.MIN_VALUE;
            this.f13160q0 = 0.5f;
            this.f13168u0 = new C9078e();
            this.f13170v0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3522i.f13690m1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f13175a.get(index);
                switch (i11) {
                    case 1:
                        this.f13125Y = typedArrayObtainStyledAttributes.getInt(index, this.f13125Y);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f13155o);
                        this.f13155o = resourceId;
                        if (resourceId == -1) {
                            this.f13155o = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f13157p = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13157p);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f13159q) % 360.0f;
                        this.f13159q = f10;
                        if (f10 < 0.0f) {
                            this.f13159q = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f13127a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13127a);
                        break;
                    case 6:
                        this.f13129b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13129b);
                        break;
                    case 7:
                        this.f13131c = typedArrayObtainStyledAttributes.getFloat(index, this.f13131c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13133d);
                        this.f13133d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f13133d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13135e);
                        this.f13135e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f13135e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13137f);
                        this.f13137f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f13137f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13139g);
                        this.f13139g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f13139g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13141h);
                        this.f13141h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f13141h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13143i);
                        this.f13143i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f13143i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13145j);
                        this.f13145j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f13145j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13147k);
                        this.f13147k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f13147k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13149l);
                        this.f13149l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f13149l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13161r);
                        this.f13161r = resourceId11;
                        if (resourceId11 == -1) {
                            this.f13161r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13163s);
                        this.f13163s = resourceId12;
                        if (resourceId12 == -1) {
                            this.f13163s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13165t);
                        this.f13165t = resourceId13;
                        if (resourceId13 == -1) {
                            this.f13165t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13167u);
                        this.f13167u = resourceId14;
                        if (resourceId14 == -1) {
                            this.f13167u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        this.f13169v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13169v);
                        break;
                    case 22:
                        this.f13171w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13171w);
                        break;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        this.f13172x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13172x);
                        break;
                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        this.f13173y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13173y);
                        break;
                    case 25:
                        this.f13174z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13174z);
                        break;
                    case 26:
                        this.f13101A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13101A);
                        break;
                    case 27:
                        this.f13126Z = typedArrayObtainStyledAttributes.getBoolean(index, this.f13126Z);
                        break;
                    case 28:
                        this.f13128a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f13128a0);
                        break;
                    case 29:
                        this.f13106F = typedArrayObtainStyledAttributes.getFloat(index, this.f13106F);
                        break;
                    case 30:
                        this.f13107G = typedArrayObtainStyledAttributes.getFloat(index, this.f13107G);
                        break;
                    case 31:
                        int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f13115O = i12;
                        if (i12 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f13116P = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f13117Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13117Q);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f13117Q) == -2) {
                                this.f13117Q = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f13119S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13119S);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f13119S) == -2) {
                                this.f13119S = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f13121U = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f13121U));
                        this.f13115O = 2;
                        break;
                    case 36:
                        try {
                            this.f13118R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13118R);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f13118R) == -2) {
                                this.f13118R = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f13120T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13120T);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f13120T) == -2) {
                                this.f13120T = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f13122V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f13122V));
                        this.f13116P = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                C3518e.m14303p(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f13111K = typedArrayObtainStyledAttributes.getFloat(index, this.f13111K);
                                break;
                            case 46:
                                this.f13112L = typedArrayObtainStyledAttributes.getFloat(index, this.f13112L);
                                break;
                            case 47:
                                this.f13113M = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f13114N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f13123W = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13123W);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                this.f13124X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f13124X);
                                break;
                            case 51:
                                this.f13130b0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13151m);
                                this.f13151m = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f13151m = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f13153n);
                                this.f13153n = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f13153n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f13103C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13103C);
                                break;
                            case 55:
                                this.f13102B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f13102B);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        C3518e.m14301n(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f13104D = true;
                                        break;
                                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        C3518e.m14301n(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f13105E = true;
                                        break;
                                    case 66:
                                        this.f13132c0 = typedArrayObtainStyledAttributes.getInt(index, this.f13132c0);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m14268a();
        }

        /* JADX INFO: renamed from: a */
        public void m14268a() {
            this.f13140g0 = false;
            this.f13134d0 = true;
            this.f13136e0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f13126Z) {
                this.f13134d0 = false;
                if (this.f13115O == 0) {
                    this.f13115O = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f13128a0) {
                this.f13136e0 = false;
                if (this.f13116P == 0) {
                    this.f13116P = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f13134d0 = false;
                if (i10 == 0 && this.f13115O == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f13126Z = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f13136e0 = false;
                if (i11 == 0 && this.f13116P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f13128a0 = true;
                }
            }
            if (this.f13131c == -1.0f && this.f13127a == -1 && this.f13129b == -1) {
                return;
            }
            this.f13140g0 = true;
            this.f13134d0 = true;
            this.f13136e0 = true;
            if (!(this.f13168u0 instanceof C9081h)) {
                this.f13168u0 = new C9081h();
            }
            ((C9081h) this.f13168u0).m39076u1(this.f13125Y);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:36:0x0076  */
        /* JADX WARN: Code duplicated, block: B:37:0x007e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x0080  */
        /* JADX WARN: Code duplicated, block: B:39:0x0087 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0089  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f13152m0 = -1;
            this.f13154n0 = -1;
            this.f13148k0 = -1;
            this.f13150l0 = -1;
            this.f13156o0 = this.f13169v;
            this.f13158p0 = this.f13172x;
            float f10 = this.f13106F;
            this.f13160q0 = f10;
            int i17 = this.f13127a;
            this.f13162r0 = i17;
            int i18 = this.f13129b;
            this.f13164s0 = i18;
            float f11 = this.f13131c;
            this.f13166t0 = f11;
            if (z11) {
                int i19 = this.f13161r;
                if (i19 != -1) {
                    this.f13152m0 = i19;
                } else {
                    int i20 = this.f13163s;
                    if (i20 != -1) {
                        this.f13154n0 = i20;
                    } else {
                        i11 = this.f13165t;
                        if (i11 != -1) {
                            this.f13150l0 = i11;
                            z10 = true;
                        }
                        i12 = this.f13167u;
                        if (i12 != -1) {
                            this.f13148k0 = i12;
                            z10 = true;
                        }
                        i13 = this.f13174z;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f13158p0 = i13;
                        }
                        i14 = this.f13101A;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f13156o0 = i14;
                        }
                        if (z10) {
                            this.f13160q0 = 1.0f - f10;
                        }
                        if (this.f13140g0 && this.f13125Y == 1) {
                            if (f11 != -1.0f) {
                                this.f13166t0 = 1.0f - f11;
                                this.f13162r0 = -1;
                                this.f13164s0 = -1;
                            } else if (i17 != -1) {
                                this.f13164s0 = i17;
                                this.f13162r0 = -1;
                                this.f13166t0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f13162r0 = i18;
                                this.f13164s0 = -1;
                                this.f13166t0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f13165t;
                if (i11 != -1) {
                    this.f13150l0 = i11;
                    z10 = true;
                }
                i12 = this.f13167u;
                if (i12 != -1) {
                    this.f13148k0 = i12;
                    z10 = true;
                }
                i13 = this.f13174z;
                if (i13 != Integer.MIN_VALUE) {
                    this.f13158p0 = i13;
                }
                i14 = this.f13101A;
                if (i14 != Integer.MIN_VALUE) {
                    this.f13156o0 = i14;
                }
                if (z10) {
                    this.f13160q0 = 1.0f - f10;
                }
                if (this.f13140g0) {
                    if (f11 != -1.0f) {
                        this.f13166t0 = 1.0f - f11;
                        this.f13162r0 = -1;
                        this.f13164s0 = -1;
                    } else if (i17 != -1) {
                        this.f13164s0 = i17;
                        this.f13162r0 = -1;
                        this.f13166t0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f13162r0 = i18;
                        this.f13164s0 = -1;
                        this.f13166t0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f13161r;
                if (i21 != -1) {
                    this.f13150l0 = i21;
                }
                int i22 = this.f13163s;
                if (i22 != -1) {
                    this.f13148k0 = i22;
                }
                int i23 = this.f13165t;
                if (i23 != -1) {
                    this.f13152m0 = i23;
                }
                int i24 = this.f13167u;
                if (i24 != -1) {
                    this.f13154n0 = i24;
                }
                int i25 = this.f13174z;
                if (i25 != Integer.MIN_VALUE) {
                    this.f13156o0 = i25;
                }
                int i26 = this.f13101A;
                if (i26 != Integer.MIN_VALUE) {
                    this.f13158p0 = i26;
                }
            }
            if (this.f13165t == -1 && this.f13167u == -1 && this.f13163s == -1 && this.f13161r == -1) {
                int i27 = this.f13137f;
                if (i27 != -1) {
                    this.f13152m0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f13139g;
                    if (i28 != -1) {
                        this.f13154n0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f13133d;
                if (i29 != -1) {
                    this.f13148k0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f13135e;
                if (i30 != -1) {
                    this.f13150l0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public C3512b(int i10, int i11) {
            super(i10, i11);
            this.f13127a = -1;
            this.f13129b = -1;
            this.f13131c = -1.0f;
            this.f13133d = -1;
            this.f13135e = -1;
            this.f13137f = -1;
            this.f13139g = -1;
            this.f13141h = -1;
            this.f13143i = -1;
            this.f13145j = -1;
            this.f13147k = -1;
            this.f13149l = -1;
            this.f13151m = -1;
            this.f13153n = -1;
            this.f13155o = -1;
            this.f13157p = 0;
            this.f13159q = 0.0f;
            this.f13161r = -1;
            this.f13163s = -1;
            this.f13165t = -1;
            this.f13167u = -1;
            this.f13169v = Integer.MIN_VALUE;
            this.f13171w = Integer.MIN_VALUE;
            this.f13172x = Integer.MIN_VALUE;
            this.f13173y = Integer.MIN_VALUE;
            this.f13174z = Integer.MIN_VALUE;
            this.f13101A = Integer.MIN_VALUE;
            this.f13102B = Integer.MIN_VALUE;
            this.f13103C = 0;
            this.f13104D = true;
            this.f13105E = true;
            this.f13106F = 0.5f;
            this.f13107G = 0.5f;
            this.f13108H = null;
            this.f13109I = 0.0f;
            this.f13110J = 1;
            this.f13111K = -1.0f;
            this.f13112L = -1.0f;
            this.f13113M = 0;
            this.f13114N = 0;
            this.f13115O = 0;
            this.f13116P = 0;
            this.f13117Q = 0;
            this.f13118R = 0;
            this.f13119S = 0;
            this.f13120T = 0;
            this.f13121U = 1.0f;
            this.f13122V = 1.0f;
            this.f13123W = -1;
            this.f13124X = -1;
            this.f13125Y = -1;
            this.f13126Z = false;
            this.f13128a0 = false;
            this.f13130b0 = null;
            this.f13132c0 = 0;
            this.f13134d0 = true;
            this.f13136e0 = true;
            this.f13138f0 = false;
            this.f13140g0 = false;
            this.f13142h0 = false;
            this.f13144i0 = false;
            this.f13146j0 = false;
            this.f13148k0 = -1;
            this.f13150l0 = -1;
            this.f13152m0 = -1;
            this.f13154n0 = -1;
            this.f13156o0 = Integer.MIN_VALUE;
            this.f13158p0 = Integer.MIN_VALUE;
            this.f13160q0 = 0.5f;
            this.f13168u0 = new C9078e();
            this.f13170v0 = false;
        }

        public C3512b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f13127a = -1;
            this.f13129b = -1;
            this.f13131c = -1.0f;
            this.f13133d = -1;
            this.f13135e = -1;
            this.f13137f = -1;
            this.f13139g = -1;
            this.f13141h = -1;
            this.f13143i = -1;
            this.f13145j = -1;
            this.f13147k = -1;
            this.f13149l = -1;
            this.f13151m = -1;
            this.f13153n = -1;
            this.f13155o = -1;
            this.f13157p = 0;
            this.f13159q = 0.0f;
            this.f13161r = -1;
            this.f13163s = -1;
            this.f13165t = -1;
            this.f13167u = -1;
            this.f13169v = Integer.MIN_VALUE;
            this.f13171w = Integer.MIN_VALUE;
            this.f13172x = Integer.MIN_VALUE;
            this.f13173y = Integer.MIN_VALUE;
            this.f13174z = Integer.MIN_VALUE;
            this.f13101A = Integer.MIN_VALUE;
            this.f13102B = Integer.MIN_VALUE;
            this.f13103C = 0;
            this.f13104D = true;
            this.f13105E = true;
            this.f13106F = 0.5f;
            this.f13107G = 0.5f;
            this.f13108H = null;
            this.f13109I = 0.0f;
            this.f13110J = 1;
            this.f13111K = -1.0f;
            this.f13112L = -1.0f;
            this.f13113M = 0;
            this.f13114N = 0;
            this.f13115O = 0;
            this.f13116P = 0;
            this.f13117Q = 0;
            this.f13118R = 0;
            this.f13119S = 0;
            this.f13120T = 0;
            this.f13121U = 1.0f;
            this.f13122V = 1.0f;
            this.f13123W = -1;
            this.f13124X = -1;
            this.f13125Y = -1;
            this.f13126Z = false;
            this.f13128a0 = false;
            this.f13130b0 = null;
            this.f13132c0 = 0;
            this.f13134d0 = true;
            this.f13136e0 = true;
            this.f13138f0 = false;
            this.f13140g0 = false;
            this.f13142h0 = false;
            this.f13144i0 = false;
            this.f13146j0 = false;
            this.f13148k0 = -1;
            this.f13150l0 = -1;
            this.f13152m0 = -1;
            this.f13154n0 = -1;
            this.f13156o0 = Integer.MIN_VALUE;
            this.f13158p0 = Integer.MIN_VALUE;
            this.f13160q0 = 0.5f;
            this.f13168u0 = new C9078e();
            this.f13170v0 = false;
        }
    }
}
