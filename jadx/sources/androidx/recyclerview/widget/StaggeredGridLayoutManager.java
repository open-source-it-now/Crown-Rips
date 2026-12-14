package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC3833p implements RecyclerView.AbstractC3843z.b {

    /* JADX INFO: renamed from: B */
    private BitSet f15358B;

    /* JADX INFO: renamed from: G */
    private boolean f15363G;

    /* JADX INFO: renamed from: H */
    private boolean f15364H;

    /* JADX INFO: renamed from: I */
    private C3848e f15365I;

    /* JADX INFO: renamed from: J */
    private int f15366J;

    /* JADX INFO: renamed from: O */
    private int[] f15371O;

    /* JADX INFO: renamed from: t */
    C3849f[] f15374t;

    /* JADX INFO: renamed from: u */
    AbstractC3858i f15375u;

    /* JADX INFO: renamed from: v */
    AbstractC3858i f15376v;

    /* JADX INFO: renamed from: w */
    private int f15377w;

    /* JADX INFO: renamed from: x */
    private int f15378x;

    /* JADX INFO: renamed from: y */
    private final C3855f f15379y;

    /* JADX INFO: renamed from: s */
    private int f15373s = -1;

    /* JADX INFO: renamed from: z */
    boolean f15380z = false;

    /* JADX INFO: renamed from: A */
    boolean f15357A = false;

    /* JADX INFO: renamed from: C */
    int f15359C = -1;

    /* JADX INFO: renamed from: D */
    int f15360D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E */
    C3847d f15361E = new C3847d();

    /* JADX INFO: renamed from: F */
    private int f15362F = 2;

    /* JADX INFO: renamed from: K */
    private final Rect f15367K = new Rect();

    /* JADX INFO: renamed from: L */
    private final C3845b f15368L = new C3845b();

    /* JADX INFO: renamed from: M */
    private boolean f15369M = false;

    /* JADX INFO: renamed from: N */
    private boolean f15370N = true;

    /* JADX INFO: renamed from: P */
    private final Runnable f15372P = new RunnableC3844a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3844a implements Runnable {
        RunnableC3844a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m17121W1();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3845b {

        /* JADX INFO: renamed from: a */
        int f15382a;

        /* JADX INFO: renamed from: b */
        int f15383b;

        /* JADX INFO: renamed from: c */
        boolean f15384c;

        /* JADX INFO: renamed from: d */
        boolean f15385d;

        /* JADX INFO: renamed from: e */
        boolean f15386e;

        /* JADX INFO: renamed from: f */
        int[] f15387f;

        C3845b() {
            m17132c();
        }

        /* JADX INFO: renamed from: a */
        void m17130a() {
            this.f15383b = this.f15384c ? StaggeredGridLayoutManager.this.f15375u.mo17307i() : StaggeredGridLayoutManager.this.f15375u.mo17311m();
        }

        /* JADX INFO: renamed from: b */
        void m17131b(int i10) {
            if (this.f15384c) {
                this.f15383b = StaggeredGridLayoutManager.this.f15375u.mo17307i() - i10;
            } else {
                this.f15383b = StaggeredGridLayoutManager.this.f15375u.mo17311m() + i10;
            }
        }

        /* JADX INFO: renamed from: c */
        void m17132c() {
            this.f15382a = -1;
            this.f15383b = Integer.MIN_VALUE;
            this.f15384c = false;
            this.f15385d = false;
            this.f15386e = false;
            int[] iArr = this.f15387f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        void m17133d(C3849f[] c3849fArr) {
            int length = c3849fArr.length;
            int[] iArr = this.f15387f;
            if (iArr == null || iArr.length < length) {
                this.f15387f = new int[StaggeredGridLayoutManager.this.f15374t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f15387f[i10] = c3849fArr[i10].m17172p(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3846c extends RecyclerView.C3834q {

        /* JADX INFO: renamed from: e */
        C3849f f15389e;

        /* JADX INFO: renamed from: f */
        boolean f15390f;

        public C3846c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: e */
        public boolean m17134e() {
            return this.f15390f;
        }

        public C3846c(int i10, int i11) {
            super(i10, i11);
        }

        public C3846c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C3846c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3848e implements Parcelable {
        public static final Parcelable.Creator<C3848e> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        int f15397a;

        /* JADX INFO: renamed from: b */
        int f15398b;

        /* JADX INFO: renamed from: c */
        int f15399c;

        /* JADX INFO: renamed from: d */
        int[] f15400d;

        /* JADX INFO: renamed from: e */
        int f15401e;

        /* JADX INFO: renamed from: f */
        int[] f15402f;

        /* JADX INFO: renamed from: i */
        List f15403i;

        /* JADX INFO: renamed from: n */
        boolean f15404n;

        /* JADX INFO: renamed from: o */
        boolean f15405o;

        /* JADX INFO: renamed from: p */
        boolean f15406p;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3848e createFromParcel(Parcel parcel) {
                return new C3848e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3848e[] newArray(int i10) {
                return new C3848e[i10];
            }
        }

        public C3848e() {
        }

        /* JADX INFO: renamed from: a */
        void m17153a() {
            this.f15400d = null;
            this.f15399c = 0;
            this.f15397a = -1;
            this.f15398b = -1;
        }

        /* JADX INFO: renamed from: b */
        void m17154b() {
            this.f15400d = null;
            this.f15399c = 0;
            this.f15401e = 0;
            this.f15402f = null;
            this.f15403i = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15397a);
            parcel.writeInt(this.f15398b);
            parcel.writeInt(this.f15399c);
            if (this.f15399c > 0) {
                parcel.writeIntArray(this.f15400d);
            }
            parcel.writeInt(this.f15401e);
            if (this.f15401e > 0) {
                parcel.writeIntArray(this.f15402f);
            }
            parcel.writeInt(this.f15404n ? 1 : 0);
            parcel.writeInt(this.f15405o ? 1 : 0);
            parcel.writeInt(this.f15406p ? 1 : 0);
            parcel.writeList(this.f15403i);
        }

        C3848e(Parcel parcel) {
            this.f15397a = parcel.readInt();
            this.f15398b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f15399c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f15400d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f15401e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f15402f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f15404n = parcel.readInt() == 1;
            this.f15405o = parcel.readInt() == 1;
            this.f15406p = parcel.readInt() == 1;
            this.f15403i = parcel.readArrayList(C3847d.a.class.getClassLoader());
        }

        public C3848e(C3848e c3848e) {
            this.f15399c = c3848e.f15399c;
            this.f15397a = c3848e.f15397a;
            this.f15398b = c3848e.f15398b;
            this.f15400d = c3848e.f15400d;
            this.f15401e = c3848e.f15401e;
            this.f15402f = c3848e.f15402f;
            this.f15404n = c3848e.f15404n;
            this.f15405o = c3848e.f15405o;
            this.f15406p = c3848e.f15406p;
            this.f15403i = c3848e.f15403i;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3849f {

        /* JADX INFO: renamed from: a */
        ArrayList f15407a = new ArrayList();

        /* JADX INFO: renamed from: b */
        int f15408b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c */
        int f15409c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        int f15410d = 0;

        /* JADX INFO: renamed from: e */
        final int f15411e;

        C3849f(int i10) {
            this.f15411e = i10;
        }

        /* JADX INFO: renamed from: a */
        void m17157a(View view) {
            C3846c c3846cM17170n = m17170n(view);
            c3846cM17170n.f15389e = this;
            this.f15407a.add(view);
            this.f15409c = Integer.MIN_VALUE;
            if (this.f15407a.size() == 1) {
                this.f15408b = Integer.MIN_VALUE;
            }
            if (c3846cM17170n.m16986c() || c3846cM17170n.m16985b()) {
                this.f15410d += StaggeredGridLayoutManager.this.f15375u.mo17303e(view);
            }
        }

        /* JADX INFO: renamed from: b */
        void m17158b(boolean z10, int i10) {
            int iM17168l = z10 ? m17168l(Integer.MIN_VALUE) : m17172p(Integer.MIN_VALUE);
            m17161e();
            if (iM17168l == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iM17168l >= StaggeredGridLayoutManager.this.f15375u.mo17307i()) {
                if (z10 || iM17168l <= StaggeredGridLayoutManager.this.f15375u.mo17311m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iM17168l += i10;
                    }
                    this.f15409c = iM17168l;
                    this.f15408b = iM17168l;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m17159c() {
            C3847d.a aVarM17143f;
            ArrayList arrayList = this.f15407a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            C3846c c3846cM17170n = m17170n(view);
            this.f15409c = StaggeredGridLayoutManager.this.f15375u.mo17302d(view);
            if (c3846cM17170n.f15390f && (aVarM17143f = StaggeredGridLayoutManager.this.f15361E.m17143f(c3846cM17170n.m16984a())) != null && aVarM17143f.f15394b == 1) {
                this.f15409c += aVarM17143f.m17150a(this.f15411e);
            }
        }

        /* JADX INFO: renamed from: d */
        void m17160d() {
            C3847d.a aVarM17143f;
            View view = (View) this.f15407a.get(0);
            C3846c c3846cM17170n = m17170n(view);
            this.f15408b = StaggeredGridLayoutManager.this.f15375u.mo17305g(view);
            if (c3846cM17170n.f15390f && (aVarM17143f = StaggeredGridLayoutManager.this.f15361E.m17143f(c3846cM17170n.m16984a())) != null && aVarM17143f.f15394b == -1) {
                this.f15408b -= aVarM17143f.m17150a(this.f15411e);
            }
        }

        /* JADX INFO: renamed from: e */
        void m17161e() {
            this.f15407a.clear();
            m17173q();
            this.f15410d = 0;
        }

        /* JADX INFO: renamed from: f */
        public int m17162f() {
            return StaggeredGridLayoutManager.this.f15380z ? m17165i(this.f15407a.size() - 1, -1, true) : m17165i(0, this.f15407a.size(), true);
        }

        /* JADX INFO: renamed from: g */
        public int m17163g() {
            return StaggeredGridLayoutManager.this.f15380z ? m17165i(0, this.f15407a.size(), true) : m17165i(this.f15407a.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: h */
        int m17164h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iMo17311m = StaggeredGridLayoutManager.this.f15375u.mo17311m();
            int iMo17307i = StaggeredGridLayoutManager.this.f15375u.mo17307i();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.f15407a.get(i10);
                int iMo17305g = StaggeredGridLayoutManager.this.f15375u.mo17305g(view);
                int iMo17302d = StaggeredGridLayoutManager.this.f15375u.mo17302d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iMo17305g >= iMo17307i : iMo17305g > iMo17307i;
                if (!z12 ? iMo17302d > iMo17311m : iMo17302d >= iMo17311m) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iMo17305g >= iMo17311m && iMo17302d <= iMo17307i) {
                            return StaggeredGridLayoutManager.this.m16950l0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.m16950l0(view);
                        }
                        if (iMo17305g < iMo17311m || iMo17302d > iMo17307i) {
                            return StaggeredGridLayoutManager.this.m16950l0(view);
                        }
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        /* JADX INFO: renamed from: i */
        int m17165i(int i10, int i11, boolean z10) {
            return m17164h(i10, i11, false, false, z10);
        }

        /* JADX INFO: renamed from: j */
        public int m17166j() {
            return this.f15410d;
        }

        /* JADX INFO: renamed from: k */
        int m17167k() {
            int i10 = this.f15409c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            m17159c();
            return this.f15409c;
        }

        /* JADX INFO: renamed from: l */
        int m17168l(int i10) {
            int i11 = this.f15409c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f15407a.size() == 0) {
                return i10;
            }
            m17159c();
            return this.f15409c;
        }

        /* JADX INFO: renamed from: m */
        public View m17169m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f15407a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f15407a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f15380z && staggeredGridLayoutManager.m16950l0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f15380z && staggeredGridLayoutManager2.m16950l0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f15407a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = (View) this.f15407a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f15380z && staggeredGridLayoutManager3.m16950l0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f15380z && staggeredGridLayoutManager4.m16950l0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        /* JADX INFO: renamed from: n */
        C3846c m17170n(View view) {
            return (C3846c) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: o */
        int m17171o() {
            int i10 = this.f15408b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            m17160d();
            return this.f15408b;
        }

        /* JADX INFO: renamed from: p */
        int m17172p(int i10) {
            int i11 = this.f15408b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f15407a.size() == 0) {
                return i10;
            }
            m17160d();
            return this.f15408b;
        }

        /* JADX INFO: renamed from: q */
        void m17173q() {
            this.f15408b = Integer.MIN_VALUE;
            this.f15409c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: r */
        void m17174r(int i10) {
            int i11 = this.f15408b;
            if (i11 != Integer.MIN_VALUE) {
                this.f15408b = i11 + i10;
            }
            int i12 = this.f15409c;
            if (i12 != Integer.MIN_VALUE) {
                this.f15409c = i12 + i10;
            }
        }

        /* JADX INFO: renamed from: s */
        void m17175s() {
            int size = this.f15407a.size();
            View view = (View) this.f15407a.remove(size - 1);
            C3846c c3846cM17170n = m17170n(view);
            c3846cM17170n.f15389e = null;
            if (c3846cM17170n.m16986c() || c3846cM17170n.m16985b()) {
                this.f15410d -= StaggeredGridLayoutManager.this.f15375u.mo17303e(view);
            }
            if (size == 1) {
                this.f15408b = Integer.MIN_VALUE;
            }
            this.f15409c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: t */
        void m17176t() {
            View view = (View) this.f15407a.remove(0);
            C3846c c3846cM17170n = m17170n(view);
            c3846cM17170n.f15389e = null;
            if (this.f15407a.size() == 0) {
                this.f15409c = Integer.MIN_VALUE;
            }
            if (c3846cM17170n.m16986c() || c3846cM17170n.m16985b()) {
                this.f15410d -= StaggeredGridLayoutManager.this.f15375u.mo17303e(view);
            }
            this.f15408b = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: u */
        void m17177u(View view) {
            C3846c c3846cM17170n = m17170n(view);
            c3846cM17170n.f15389e = this;
            this.f15407a.add(0, view);
            this.f15408b = Integer.MIN_VALUE;
            if (this.f15407a.size() == 1) {
                this.f15409c = Integer.MIN_VALUE;
            }
            if (c3846cM17170n.m16986c() || c3846cM17170n.m16985b()) {
                this.f15410d += StaggeredGridLayoutManager.this.f15375u.mo17303e(view);
            }
        }

        /* JADX INFO: renamed from: v */
        void m17178v(int i10) {
            this.f15408b = i10;
            this.f15409c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.AbstractC3833p.d dVarM16881m0 = RecyclerView.AbstractC3833p.m16881m0(context, attributeSet, i10, i11);
        m17113L2(dVarM16881m0.f15318a);
        m17115N2(dVarM16881m0.f15319b);
        m17114M2(dVarM16881m0.f15320c);
        this.f15379y = new C3855f();
        m17097e2();
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX INFO: renamed from: A2 */
    private void m17072A2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10) {
        boolean z11;
        C3848e c3848e;
        C3845b c3845b = this.f15368L;
        if (!(this.f15365I == null && this.f15359C == -1) && c3814a.m16749b() == 0) {
            m16958o1(c3839v);
            c3845b.m17132c();
            return;
        }
        boolean z12 = (c3845b.f15386e && this.f15359C == -1 && this.f15365I == null) ? false : true;
        if (z12) {
            c3845b.m17132c();
            if (this.f15365I != null) {
                m17084R1(c3845b);
            } else {
                m17079I2();
                c3845b.f15384c = this.f15357A;
            }
            m17117R2(c3814a, c3845b);
            c3845b.f15386e = true;
        }
        if (this.f15365I == null && this.f15359C == -1 && (c3845b.f15384c != this.f15363G || m17129x2() != this.f15364H)) {
            this.f15361E.m17139b();
            c3845b.f15385d = true;
        }
        if (m16912O() > 0 && ((c3848e = this.f15365I) == null || c3848e.f15399c < 1)) {
            if (c3845b.f15385d) {
                for (int i10 = 0; i10 < this.f15373s; i10++) {
                    this.f15374t[i10].m17161e();
                    int i11 = c3845b.f15383b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f15374t[i10].m17178v(i11);
                    }
                }
            } else if (z12 || this.f15368L.f15387f == null) {
                for (int i12 = 0; i12 < this.f15373s; i12++) {
                    this.f15374t[i12].m17158b(this.f15357A, c3845b.f15383b);
                }
                this.f15368L.m17133d(this.f15374t);
            } else {
                for (int i13 = 0; i13 < this.f15373s; i13++) {
                    C3849f c3849f = this.f15374t[i13];
                    c3849f.m17161e();
                    c3849f.m17178v(this.f15368L.f15387f[i13]);
                }
            }
        }
        m16885B(c3839v);
        this.f15379y.f15532a = false;
        this.f15369M = false;
        m17120T2(this.f15376v.mo17312n());
        m17085S2(c3845b.f15382a, c3814a);
        if (c3845b.f15384c) {
            m17080K2(-1);
            m17098f2(c3839v, this.f15379y, c3814a);
            m17080K2(1);
            C3855f c3855f = this.f15379y;
            c3855f.f15534c = c3845b.f15382a + c3855f.f15535d;
            m17098f2(c3839v, c3855f, c3814a);
        } else {
            m17080K2(1);
            m17098f2(c3839v, this.f15379y, c3814a);
            m17080K2(-1);
            C3855f c3855f2 = this.f15379y;
            c3855f2.f15534c = c3845b.f15382a + c3855f2.f15535d;
            m17098f2(c3839v, c3855f2, c3814a);
        }
        m17078H2();
        if (m16912O() > 0) {
            if (this.f15357A) {
                m17101l2(c3839v, c3814a, true);
                m17102m2(c3839v, c3814a, false);
            } else {
                m17102m2(c3839v, c3814a, true);
                m17101l2(c3839v, c3814a, false);
            }
        }
        if (z10 && !c3814a.m16752e() && this.f15362F != 0 && m16912O() > 0 && (this.f15369M || m17127v2() != null)) {
            m16966s1(this.f15372P);
            z11 = m17121W1();
        }
        if (c3814a.m16752e()) {
            this.f15368L.m17132c();
        }
        this.f15363G = c3845b.f15384c;
        this.f15364H = m17129x2();
        if (z11) {
            this.f15368L.m17132c();
            m17072A2(c3839v, c3814a, false);
        }
    }

    /* JADX INFO: renamed from: B2 */
    private boolean m17073B2(int i10) {
        if (this.f15377w == 0) {
            return (i10 == -1) != this.f15357A;
        }
        return ((i10 == -1) == this.f15357A) == m17129x2();
    }

    /* JADX INFO: renamed from: D2 */
    private void m17074D2(View view) {
        for (int i10 = this.f15373s - 1; i10 >= 0; i10--) {
            this.f15374t[i10].m17177u(view);
        }
    }

    /* JADX INFO: renamed from: E2 */
    private void m17075E2(RecyclerView.C3839v c3839v, C3855f c3855f) {
        int iMin;
        if (!c3855f.f15532a || c3855f.f15540i) {
            return;
        }
        if (c3855f.f15533b == 0) {
            if (c3855f.f15536e == -1) {
                m17076F2(c3839v, c3855f.f15538g);
                return;
            } else {
                m17077G2(c3839v, c3855f.f15537f);
                return;
            }
        }
        if (c3855f.f15536e == -1) {
            int i10 = c3855f.f15537f;
            int iM17104q2 = i10 - m17104q2(i10);
            m17076F2(c3839v, iM17104q2 < 0 ? c3855f.f15538g : c3855f.f15538g - Math.min(iM17104q2, c3855f.f15533b));
        } else {
            int iM17105r2 = m17105r2(c3855f.f15538g) - c3855f.f15538g;
            if (iM17105r2 < 0) {
                iMin = c3855f.f15537f;
            } else {
                iMin = Math.min(iM17105r2, c3855f.f15533b) + c3855f.f15537f;
            }
            m17077G2(c3839v, iMin);
        }
    }

    /* JADX INFO: renamed from: F2 */
    private void m17076F2(RecyclerView.C3839v c3839v, int i10) {
        for (int iM16912O = m16912O() - 1; iM16912O >= 0; iM16912O--) {
            View viewM16910N = m16910N(iM16912O);
            if (this.f15375u.mo17305g(viewM16910N) < i10 || this.f15375u.mo17315q(viewM16910N) < i10) {
                return;
            }
            C3846c c3846c = (C3846c) viewM16910N.getLayoutParams();
            if (c3846c.f15390f) {
                for (int i11 = 0; i11 < this.f15373s; i11++) {
                    if (this.f15374t[i11].f15407a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f15373s; i12++) {
                    this.f15374t[i12].m17175s();
                }
            } else if (c3846c.f15389e.f15407a.size() == 1) {
                return;
            } else {
                c3846c.f15389e.m17175s();
            }
            m16962q1(viewM16910N, c3839v);
        }
    }

    /* JADX INFO: renamed from: G2 */
    private void m17077G2(RecyclerView.C3839v c3839v, int i10) {
        while (m16912O() > 0) {
            View viewM16910N = m16910N(0);
            if (this.f15375u.mo17302d(viewM16910N) > i10 || this.f15375u.mo17314p(viewM16910N) > i10) {
                return;
            }
            C3846c c3846c = (C3846c) viewM16910N.getLayoutParams();
            if (c3846c.f15390f) {
                for (int i11 = 0; i11 < this.f15373s; i11++) {
                    if (this.f15374t[i11].f15407a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f15373s; i12++) {
                    this.f15374t[i12].m17176t();
                }
            } else if (c3846c.f15389e.f15407a.size() == 1) {
                return;
            } else {
                c3846c.f15389e.m17176t();
            }
            m16962q1(viewM16910N, c3839v);
        }
    }

    /* JADX INFO: renamed from: H2 */
    private void m17078H2() {
        if (this.f15376v.mo17309k() == 1073741824) {
            return;
        }
        int iM16912O = m16912O();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iM16912O; i10++) {
            View viewM16910N = m16910N(i10);
            float fMo17303e = this.f15376v.mo17303e(viewM16910N);
            if (fMo17303e >= fMax) {
                if (((C3846c) viewM16910N.getLayoutParams()).m17134e()) {
                    fMo17303e = (fMo17303e * 1.0f) / this.f15373s;
                }
                fMax = Math.max(fMax, fMo17303e);
            }
        }
        int i11 = this.f15378x;
        int iRound = Math.round(fMax * this.f15373s);
        if (this.f15376v.mo17309k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f15376v.mo17312n());
        }
        m17120T2(iRound);
        if (this.f15378x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iM16912O; i12++) {
            View viewM16910N2 = m16910N(i12);
            C3846c c3846c = (C3846c) viewM16910N2.getLayoutParams();
            if (!c3846c.f15390f) {
                if (m17129x2() && this.f15377w == 1) {
                    int i13 = this.f15373s;
                    int i14 = c3846c.f15389e.f15411e;
                    viewM16910N2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f15378x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = c3846c.f15389e.f15411e;
                    int i16 = this.f15378x * i15;
                    int i17 = i15 * i11;
                    if (this.f15377w == 1) {
                        viewM16910N2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewM16910N2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: I2 */
    private void m17079I2() {
        if (this.f15377w == 1 || !m17129x2()) {
            this.f15357A = this.f15380z;
        } else {
            this.f15357A = !this.f15380z;
        }
    }

    /* JADX INFO: renamed from: K2 */
    private void m17080K2(int i10) {
        C3855f c3855f = this.f15379y;
        c3855f.f15536e = i10;
        c3855f.f15535d = this.f15357A != (i10 == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: O2 */
    private void m17081O2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f15373s; i12++) {
            if (!this.f15374t[i12].f15407a.isEmpty()) {
                m17087U2(this.f15374t[i12], i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: P2 */
    private boolean m17082P2(RecyclerView.C3814A c3814a, C3845b c3845b) {
        c3845b.f15382a = this.f15363G ? m17100k2(c3814a.m16749b()) : m17099g2(c3814a.m16749b());
        c3845b.f15383b = Integer.MIN_VALUE;
        return true;
    }

    /* JADX INFO: renamed from: Q1 */
    private void m17083Q1(View view) {
        for (int i10 = this.f15373s - 1; i10 >= 0; i10--) {
            this.f15374t[i10].m17157a(view);
        }
    }

    /* JADX INFO: renamed from: R1 */
    private void m17084R1(C3845b c3845b) {
        C3848e c3848e = this.f15365I;
        int i10 = c3848e.f15399c;
        if (i10 > 0) {
            if (i10 == this.f15373s) {
                for (int i11 = 0; i11 < this.f15373s; i11++) {
                    this.f15374t[i11].m17161e();
                    C3848e c3848e2 = this.f15365I;
                    int iMo17307i = c3848e2.f15400d[i11];
                    if (iMo17307i != Integer.MIN_VALUE) {
                        iMo17307i += c3848e2.f15405o ? this.f15375u.mo17307i() : this.f15375u.mo17311m();
                    }
                    this.f15374t[i11].m17178v(iMo17307i);
                }
            } else {
                c3848e.m17154b();
                C3848e c3848e3 = this.f15365I;
                c3848e3.f15397a = c3848e3.f15398b;
            }
        }
        C3848e c3848e4 = this.f15365I;
        this.f15364H = c3848e4.f15406p;
        m17114M2(c3848e4.f15404n);
        m17079I2();
        C3848e c3848e5 = this.f15365I;
        int i12 = c3848e5.f15397a;
        if (i12 != -1) {
            this.f15359C = i12;
            c3845b.f15384c = c3848e5.f15405o;
        } else {
            c3845b.f15384c = this.f15357A;
        }
        if (c3848e5.f15401e > 1) {
            C3847d c3847d = this.f15361E;
            c3847d.f15391a = c3848e5.f15402f;
            c3847d.f15392b = c3848e5.f15403i;
        }
    }

    /* JADX INFO: renamed from: S2 */
    private void m17085S2(int i10, RecyclerView.C3814A c3814a) {
        int iMo17312n;
        int iMo17312n2;
        int iM16750c;
        C3855f c3855f = this.f15379y;
        boolean z10 = false;
        c3855f.f15533b = 0;
        c3855f.f15534c = i10;
        if (!m16886B0() || (iM16750c = c3814a.m16750c()) == -1) {
            iMo17312n = 0;
            iMo17312n2 = 0;
        } else {
            if (this.f15357A == (iM16750c < i10)) {
                iMo17312n = this.f15375u.mo17312n();
                iMo17312n2 = 0;
            } else {
                iMo17312n2 = this.f15375u.mo17312n();
                iMo17312n = 0;
            }
        }
        if (m16916R()) {
            this.f15379y.f15537f = this.f15375u.mo17311m() - iMo17312n2;
            this.f15379y.f15538g = this.f15375u.mo17307i() + iMo17312n;
        } else {
            this.f15379y.f15538g = this.f15375u.mo17306h() + iMo17312n;
            this.f15379y.f15537f = -iMo17312n2;
        }
        C3855f c3855f2 = this.f15379y;
        c3855f2.f15539h = false;
        c3855f2.f15532a = true;
        if (this.f15375u.mo17309k() == 0 && this.f15375u.mo17306h() == 0) {
            z10 = true;
        }
        c3855f2.f15540i = z10;
    }

    /* JADX INFO: renamed from: U1 */
    private void m17086U1(View view, C3846c c3846c, C3855f c3855f) {
        if (c3855f.f15536e == 1) {
            if (c3846c.f15390f) {
                m17083Q1(view);
                return;
            } else {
                c3846c.f15389e.m17157a(view);
                return;
            }
        }
        if (c3846c.f15390f) {
            m17074D2(view);
        } else {
            c3846c.f15389e.m17177u(view);
        }
    }

    /* JADX INFO: renamed from: U2 */
    private void m17087U2(C3849f c3849f, int i10, int i11) {
        int iM17166j = c3849f.m17166j();
        if (i10 == -1) {
            if (c3849f.m17171o() + iM17166j <= i11) {
                this.f15358B.set(c3849f.f15411e, false);
            }
        } else if (c3849f.m17167k() - iM17166j >= i11) {
            this.f15358B.set(c3849f.f15411e, false);
        }
    }

    /* JADX INFO: renamed from: V1 */
    private int m17088V1(int i10) {
        if (m16912O() == 0) {
            return this.f15357A ? 1 : -1;
        }
        return (i10 < m17125n2()) != this.f15357A ? -1 : 1;
    }

    /* JADX INFO: renamed from: V2 */
    private int m17089V2(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    /* JADX INFO: renamed from: X1 */
    private boolean m17090X1(C3849f c3849f) {
        boolean z10;
        if (!this.f15357A) {
            if (c3849f.m17171o() > this.f15375u.mo17311m()) {
                z10 = c3849f.m17170n((View) c3849f.f15407a.get(0)).f15390f;
                return !z10;
            }
            return false;
        }
        if (c3849f.m17167k() < this.f15375u.mo17307i()) {
            ArrayList arrayList = c3849f.f15407a;
            z10 = c3849f.m17170n((View) arrayList.get(arrayList.size() - 1)).f15390f;
            return !z10;
        }
        return false;
    }

    /* JADX INFO: renamed from: Y1 */
    private int m17091Y1(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0) {
            return 0;
        }
        return AbstractC3861l.m17333a(c3814a, this.f15375u, m17123i2(!this.f15370N), m17122h2(!this.f15370N), this, this.f15370N);
    }

    /* JADX INFO: renamed from: Z1 */
    private int m17092Z1(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0) {
            return 0;
        }
        return AbstractC3861l.m17334b(c3814a, this.f15375u, m17123i2(!this.f15370N), m17122h2(!this.f15370N), this, this.f15370N, this.f15357A);
    }

    /* JADX INFO: renamed from: a2 */
    private int m17093a2(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0) {
            return 0;
        }
        return AbstractC3861l.m17335c(c3814a, this.f15375u, m17123i2(!this.f15370N), m17122h2(!this.f15370N), this, this.f15370N);
    }

    /* JADX INFO: renamed from: b2 */
    private int m17094b2(int i10) {
        if (i10 == 1) {
            return (this.f15377w != 1 && m17129x2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f15377w != 1 && m17129x2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f15377w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f15377w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f15377w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f15377w == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: c2 */
    private C3847d.a m17095c2(int i10) {
        C3847d.a aVar = new C3847d.a();
        aVar.f15395c = new int[this.f15373s];
        for (int i11 = 0; i11 < this.f15373s; i11++) {
            aVar.f15395c[i11] = i10 - this.f15374t[i11].m17168l(i10);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: d2 */
    private C3847d.a m17096d2(int i10) {
        C3847d.a aVar = new C3847d.a();
        aVar.f15395c = new int[this.f15373s];
        for (int i11 = 0; i11 < this.f15373s; i11++) {
            aVar.f15395c[i11] = this.f15374t[i11].m17172p(i10) - i10;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: e2 */
    private void m17097e2() {
        this.f15375u = AbstractC3858i.m17300b(this, this.f15377w);
        this.f15376v = AbstractC3858i.m17300b(this, 1 - this.f15377w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: f2 */
    private int m17098f2(RecyclerView.C3839v c3839v, C3855f c3855f, RecyclerView.C3814A c3814a) {
        int i10;
        int iM17103p2;
        C3849f c3849fM17107t2;
        int iM17106s2;
        int iMo17303e;
        int iMo17311m;
        int iMo17303e2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.f15358B.set(0, staggeredGridLayoutManager.f15373s, true);
        if (staggeredGridLayoutManager.f15379y.f15540i) {
            i10 = c3855f.f15536e == 1 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : Integer.MIN_VALUE;
        } else {
            i10 = c3855f.f15536e == 1 ? c3855f.f15538g + c3855f.f15533b : c3855f.f15537f - c3855f.f15533b;
        }
        int i11 = i10;
        staggeredGridLayoutManager.m17081O2(c3855f.f15536e, i11);
        int iMo17307i = staggeredGridLayoutManager.f15357A ? staggeredGridLayoutManager.f15375u.mo17307i() : staggeredGridLayoutManager.f15375u.mo17311m();
        boolean z10 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (c3855f.m17280a(c3814a) && (r12.f15379y.f15540i || !r12.f15358B.isEmpty())) {
            View viewM17281b = c3855f.m17281b(c3839v);
            C3846c c3846c = (C3846c) viewM17281b.getLayoutParams();
            int iM16984a = c3846c.m16984a();
            int iM17144g = r12.f15361E.m17144g(iM16984a);
            ?? r13 = iM17144g == -1 ? 1 : r11;
            if (r13 != 0) {
                c3849fM17107t2 = c3846c.f15390f ? r12.f15374t[r11] : r12.m17107t2(c3855f);
                r12.f15361E.m17148n(iM16984a, c3849fM17107t2);
            } else {
                c3849fM17107t2 = r12.f15374t[iM17144g];
            }
            C3849f c3849f = c3849fM17107t2;
            c3846c.f15389e = c3849f;
            if (c3855f.f15536e == 1) {
                r12.m16942i(viewM17281b);
            } else {
                r12.m16945j(viewM17281b, r11);
            }
            r12.m17110z2(viewM17281b, c3846c, r11);
            if (c3855f.f15536e == 1) {
                iMo17303e = c3846c.f15390f ? r12.m17103p2(iMo17307i) : c3849f.m17168l(iMo17307i);
                iM17106s2 = r12.f15375u.mo17303e(viewM17281b) + iMo17303e;
                if (r13 != 0 && c3846c.f15390f) {
                    C3847d.a aVarM17095c2 = r12.m17095c2(iMo17303e);
                    aVarM17095c2.f15394b = -1;
                    aVarM17095c2.f15393a = iM16984a;
                    r12.f15361E.m17138a(aVarM17095c2);
                }
            } else {
                iM17106s2 = c3846c.f15390f ? r12.m17106s2(iMo17307i) : c3849f.m17172p(iMo17307i);
                iMo17303e = iM17106s2 - r12.f15375u.mo17303e(viewM17281b);
                if (r13 != 0 && c3846c.f15390f) {
                    C3847d.a aVarM17096d2 = r12.m17096d2(iM17106s2);
                    aVarM17096d2.f15394b = 1;
                    aVarM17096d2.f15393a = iM16984a;
                    r12.f15361E.m17138a(aVarM17096d2);
                }
            }
            if (c3846c.f15390f && c3855f.f15535d == -1) {
                if (r13 != 0) {
                    r12.f15369M = true;
                } else {
                    if (!(c3855f.f15536e == 1 ? r12.m17118S1() : r12.m17119T1())) {
                        C3847d.a aVarM17143f = r12.f15361E.m17143f(iM16984a);
                        if (aVarM17143f != null) {
                            aVarM17143f.f15396d = true;
                        }
                        r12.f15369M = true;
                    }
                }
            }
            r12.m17086U1(viewM17281b, c3846c, c3855f);
            if (r12.m17129x2() && r12.f15377w == 1) {
                iMo17303e2 = c3846c.f15390f ? r12.f15376v.mo17307i() : r12.f15376v.mo17307i() - (((r12.f15373s - 1) - c3849f.f15411e) * r12.f15378x);
                iMo17311m = iMo17303e2 - r12.f15376v.mo17303e(viewM17281b);
            } else {
                iMo17311m = c3846c.f15390f ? r12.f15376v.mo17311m() : (c3849f.f15411e * r12.f15378x) + r12.f15376v.mo17311m();
                iMo17303e2 = r12.f15376v.mo17303e(viewM17281b) + iMo17311m;
            }
            int i12 = iMo17303e2;
            int i13 = iMo17311m;
            if (r12.f15377w == 1) {
                r12.m16889D0(viewM17281b, i13, iMo17303e, i12, iM17106s2);
                r10 = this;
            } else {
                r12.m16889D0(viewM17281b, iMo17303e, i13, iM17106s2, i12);
                r10 = r12;
            }
            if (c3846c.f15390f) {
                r10.m17081O2(r10.f15379y.f15536e, i11);
            } else {
                r10.m17087U2(c3849f, r10.f15379y.f15536e, i11);
            }
            r10.m17075E2(c3839v, r10.f15379y);
            if (r10.f15379y.f15539h && viewM17281b.hasFocusable()) {
                if (c3846c.f15390f) {
                    r10.f15358B.clear();
                } else {
                    r10.f15358B.set(c3849f.f15411e, false);
                }
            }
            z10 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z10) {
            r12.m17075E2(c3839v, r12.f15379y);
        }
        if (r12.f15379y.f15536e == -1) {
            iM17103p2 = r12.f15375u.mo17311m() - r12.m17106s2(r12.f15375u.mo17311m());
        } else {
            iM17103p2 = r12.m17103p2(r12.f15375u.mo17307i()) - r12.f15375u.mo17307i();
        }
        if (iM17103p2 > 0) {
            return Math.min(c3855f.f15533b, iM17103p2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g2 */
    private int m17099g2(int i10) {
        int iM16912O = m16912O();
        for (int i11 = 0; i11 < iM16912O; i11++) {
            int iM16950l0 = m16950l0(m16910N(i11));
            if (iM16950l0 >= 0 && iM16950l0 < i10) {
                return iM16950l0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: k2 */
    private int m17100k2(int i10) {
        for (int iM16912O = m16912O() - 1; iM16912O >= 0; iM16912O--) {
            int iM16950l0 = m16950l0(m16910N(iM16912O));
            if (iM16950l0 >= 0 && iM16950l0 < i10) {
                return iM16950l0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: l2 */
    private void m17101l2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10) {
        int iMo17307i;
        int iM17103p2 = m17103p2(Integer.MIN_VALUE);
        if (iM17103p2 != Integer.MIN_VALUE && (iMo17307i = this.f15375u.mo17307i() - iM17103p2) > 0) {
            int i10 = iMo17307i - (-m17112J2(-iMo17307i, c3839v, c3814a));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f15375u.mo17316r(i10);
        }
    }

    /* JADX INFO: renamed from: m2 */
    private void m17102m2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10) {
        int iMo17311m;
        int iM17106s2 = m17106s2(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        if (iM17106s2 != Integer.MAX_VALUE && (iMo17311m = iM17106s2 - this.f15375u.mo17311m()) > 0) {
            int iM17112J2 = iMo17311m - m17112J2(iMo17311m, c3839v, c3814a);
            if (!z10 || iM17112J2 <= 0) {
                return;
            }
            this.f15375u.mo17316r(-iM17112J2);
        }
    }

    /* JADX INFO: renamed from: p2 */
    private int m17103p2(int i10) {
        int iM17168l = this.f15374t[0].m17168l(i10);
        for (int i11 = 1; i11 < this.f15373s; i11++) {
            int iM17168l2 = this.f15374t[i11].m17168l(i10);
            if (iM17168l2 > iM17168l) {
                iM17168l = iM17168l2;
            }
        }
        return iM17168l;
    }

    /* JADX INFO: renamed from: q2 */
    private int m17104q2(int i10) {
        int iM17172p = this.f15374t[0].m17172p(i10);
        for (int i11 = 1; i11 < this.f15373s; i11++) {
            int iM17172p2 = this.f15374t[i11].m17172p(i10);
            if (iM17172p2 > iM17172p) {
                iM17172p = iM17172p2;
            }
        }
        return iM17172p;
    }

    /* JADX INFO: renamed from: r2 */
    private int m17105r2(int i10) {
        int iM17168l = this.f15374t[0].m17168l(i10);
        for (int i11 = 1; i11 < this.f15373s; i11++) {
            int iM17168l2 = this.f15374t[i11].m17168l(i10);
            if (iM17168l2 < iM17168l) {
                iM17168l = iM17168l2;
            }
        }
        return iM17168l;
    }

    /* JADX INFO: renamed from: s2 */
    private int m17106s2(int i10) {
        int iM17172p = this.f15374t[0].m17172p(i10);
        for (int i11 = 1; i11 < this.f15373s; i11++) {
            int iM17172p2 = this.f15374t[i11].m17172p(i10);
            if (iM17172p2 < iM17172p) {
                iM17172p = iM17172p2;
            }
        }
        return iM17172p;
    }

    /* JADX INFO: renamed from: t2 */
    private C3849f m17107t2(C3855f c3855f) {
        int i10;
        int i11;
        int i12;
        if (m17073B2(c3855f.f15536e)) {
            i11 = this.f15373s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f15373s;
            i11 = 0;
            i12 = 1;
        }
        C3849f c3849f = null;
        if (c3855f.f15536e == 1) {
            int iMo17311m = this.f15375u.mo17311m();
            int i13 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            while (i11 != i10) {
                C3849f c3849f2 = this.f15374t[i11];
                int iM17168l = c3849f2.m17168l(iMo17311m);
                if (iM17168l < i13) {
                    c3849f = c3849f2;
                    i13 = iM17168l;
                }
                i11 += i12;
            }
            return c3849f;
        }
        int iMo17307i = this.f15375u.mo17307i();
        int i14 = Integer.MIN_VALUE;
        while (i11 != i10) {
            C3849f c3849f3 = this.f15374t[i11];
            int iM17172p = c3849f3.m17172p(iMo17307i);
            if (iM17172p > i14) {
                c3849f = c3849f3;
                i14 = iM17172p;
            }
            i11 += i12;
        }
        return c3849f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: u2 */
    private void m17108u2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iM17126o2;
        int iM17126o3 = this.f15357A ? m17126o2() : m17125n2();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f15361E.m17145h(i14);
            if (i12 != 1) {
                this.f15361E.m17146j(i10, i11);
            } else if (i12 != 2) {
                this.f15361E.m17147k(i10, i11);
            } else if (i12 == 8) {
                this.f15361E.m17147k(i10, 1);
                this.f15361E.m17146j(i11, 1);
            }
            if (i13 <= iM17126o3) {
                return;
            }
            if (this.f15357A) {
                iM17126o2 = m17125n2();
            } else {
                iM17126o2 = m17126o2();
            }
            if (i14 <= iM17126o2) {
                m16974x1();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f15361E.m17145h(i14);
        if (i12 != 1) {
            this.f15361E.m17146j(i10, i11);
        } else if (i12 != 2) {
            this.f15361E.m17147k(i10, i11);
        } else if (i12 == 8) {
            this.f15361E.m17147k(i10, 1);
            this.f15361E.m17146j(i11, 1);
        }
        if (i13 <= iM17126o3) {
            return;
        }
        if (this.f15357A) {
            iM17126o2 = m17125n2();
        } else {
            iM17126o2 = m17126o2();
        }
        if (i14 <= iM17126o2) {
            m16974x1();
        }
    }

    /* JADX INFO: renamed from: y2 */
    private void m17109y2(View view, int i10, int i11, boolean z10) {
        m16957o(view, this.f15367K);
        C3846c c3846c = (C3846c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c3846c).leftMargin;
        Rect rect = this.f15367K;
        int iM17089V2 = m17089V2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) c3846c).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) c3846c).topMargin;
        Rect rect2 = this.f15367K;
        int iM17089V3 = m17089V2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) c3846c).bottomMargin + rect2.bottom);
        if (z10 ? m16908L1(view, iM17089V2, iM17089V3, c3846c) : m16904J1(view, iM17089V2, iM17089V3, c3846c)) {
            view.measure(iM17089V2, iM17089V3);
        }
    }

    /* JADX INFO: renamed from: z2 */
    private void m17110z2(View view, C3846c c3846c, boolean z10) {
        if (c3846c.f15390f) {
            if (this.f15377w == 1) {
                m17109y2(view, this.f15366J, RecyclerView.AbstractC3833p.m16878P(m16929b0(), m16930c0(), m16948k0() + m16941h0(), ((ViewGroup.MarginLayoutParams) c3846c).height, true), z10);
                return;
            } else {
                m17109y2(view, RecyclerView.AbstractC3833p.m16878P(m16965s0(), m16967t0(), m16943i0() + m16946j0(), ((ViewGroup.MarginLayoutParams) c3846c).width, true), this.f15366J, z10);
                return;
            }
        }
        if (this.f15377w == 1) {
            m17109y2(view, RecyclerView.AbstractC3833p.m16878P(this.f15378x, m16967t0(), 0, ((ViewGroup.MarginLayoutParams) c3846c).width, false), RecyclerView.AbstractC3833p.m16878P(m16929b0(), m16930c0(), m16948k0() + m16941h0(), ((ViewGroup.MarginLayoutParams) c3846c).height, true), z10);
        } else {
            m17109y2(view, RecyclerView.AbstractC3833p.m16878P(m16965s0(), m16967t0(), m16943i0() + m16946j0(), ((ViewGroup.MarginLayoutParams) c3846c).width, true), RecyclerView.AbstractC3833p.m16878P(this.f15378x, m16930c0(), 0, ((ViewGroup.MarginLayoutParams) c3846c).height, false), z10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A */
    public int mo16505A(RecyclerView.C3814A c3814a) {
        return m17093a2(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A1 */
    public int mo16506A1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        return m17112J2(i10, c3839v, c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: B1 */
    public void mo16570B1(int i10) {
        C3848e c3848e = this.f15365I;
        if (c3848e != null && c3848e.f15397a != i10) {
            c3848e.m17153a();
        }
        this.f15359C = i10;
        this.f15360D = Integer.MIN_VALUE;
        m16974x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: C1 */
    public int mo16507C1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        return m17112J2(i10, c3839v, c3814a);
    }

    /* JADX INFO: renamed from: C2 */
    void m17111C2(int i10, RecyclerView.C3814A c3814a) {
        int iM17125n2;
        int i11;
        if (i10 > 0) {
            iM17125n2 = m17126o2();
            i11 = 1;
        } else {
            iM17125n2 = m17125n2();
            i11 = -1;
        }
        this.f15379y.f15532a = true;
        m17085S2(iM17125n2, c3814a);
        m17080K2(i11);
        C3855f c3855f = this.f15379y;
        c3855f.f15534c = iM17125n2 + c3855f.f15535d;
        c3855f.f15533b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: G0 */
    public void mo16898G0(int i10) {
        super.mo16898G0(i10);
        for (int i11 = 0; i11 < this.f15373s; i11++) {
            this.f15374t[i11].m17174r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: G1 */
    public void mo16509G1(Rect rect, int i10, int i11) {
        int iM16882s;
        int iM16882s2;
        int iM16943i0 = m16943i0() + m16946j0();
        int iM16948k0 = m16948k0() + m16941h0();
        if (this.f15377w == 1) {
            iM16882s2 = RecyclerView.AbstractC3833p.m16882s(i11, rect.height() + iM16948k0, m16936f0());
            iM16882s = RecyclerView.AbstractC3833p.m16882s(i10, (this.f15378x * this.f15373s) + iM16943i0, m16939g0());
        } else {
            iM16882s = RecyclerView.AbstractC3833p.m16882s(i10, rect.width() + iM16943i0, m16939g0());
            iM16882s2 = RecyclerView.AbstractC3833p.m16882s(i11, (this.f15378x * this.f15373s) + iM16948k0, m16936f0());
        }
        m16896F1(iM16882s, iM16882s2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: H0 */
    public void mo16899H0(int i10) {
        super.mo16899H0(i10);
        for (int i11 = 0; i11 < this.f15373s; i11++) {
            this.f15374t[i11].m17174r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: I */
    public RecyclerView.C3834q mo16510I() {
        return this.f15377w == 0 ? new C3846c(-2, -1) : new C3846c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: I0 */
    public void mo16901I0(RecyclerView.AbstractC3825h abstractC3825h, RecyclerView.AbstractC3825h abstractC3825h2) {
        this.f15361E.m17139b();
        for (int i10 = 0; i10 < this.f15373s; i10++) {
            this.f15374t[i10].m17161e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: J */
    public RecyclerView.C3834q mo16511J(Context context, AttributeSet attributeSet) {
        return new C3846c(context, attributeSet);
    }

    /* JADX INFO: renamed from: J2 */
    int m17112J2(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (m16912O() == 0 || i10 == 0) {
            return 0;
        }
        m17111C2(i10, c3814a);
        int iM17098f2 = m17098f2(c3839v, this.f15379y, c3814a);
        if (this.f15379y.f15533b >= iM17098f2) {
            i10 = i10 < 0 ? -iM17098f2 : iM17098f2;
        }
        this.f15375u.mo17316r(-i10);
        this.f15363G = this.f15357A;
        C3855f c3855f = this.f15379y;
        c3855f.f15533b = 0;
        m17075E2(c3839v, c3855f);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: K */
    public RecyclerView.C3834q mo16512K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3846c((ViewGroup.MarginLayoutParams) layoutParams) : new C3846c(layoutParams);
    }

    /* JADX INFO: renamed from: L2 */
    public void m17113L2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo16593l(null);
        if (i10 == this.f15377w) {
            return;
        }
        this.f15377w = i10;
        AbstractC3858i abstractC3858i = this.f15375u;
        this.f15375u = this.f15376v;
        this.f15376v = abstractC3858i;
        m16974x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M0 */
    public void mo16576M0(RecyclerView recyclerView, RecyclerView.C3839v c3839v) {
        super.mo16576M0(recyclerView, c3839v);
        m16966s1(this.f15372P);
        for (int i10 = 0; i10 < this.f15373s; i10++) {
            this.f15374t[i10].m17161e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M1 */
    public void mo16577M1(RecyclerView recyclerView, RecyclerView.C3814A c3814a, int i10) {
        C3856g c3856g = new C3856g(recyclerView.getContext());
        c3856g.m17064p(i10);
        m16911N1(c3856g);
    }

    /* JADX INFO: renamed from: M2 */
    public void m17114M2(boolean z10) {
        mo16593l(null);
        C3848e c3848e = this.f15365I;
        if (c3848e != null && c3848e.f15404n != z10) {
            c3848e.f15404n = z10;
        }
        this.f15380z = z10;
        m16974x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: N0 */
    public View mo16513N0(View view, int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        View viewM16897G;
        View viewM17169m;
        if (m16912O() == 0 || (viewM16897G = m16897G(view)) == null) {
            return null;
        }
        m17079I2();
        int iM17094b2 = m17094b2(i10);
        if (iM17094b2 == Integer.MIN_VALUE) {
            return null;
        }
        C3846c c3846c = (C3846c) viewM16897G.getLayoutParams();
        boolean z10 = c3846c.f15390f;
        C3849f c3849f = c3846c.f15389e;
        int iM17126o2 = iM17094b2 == 1 ? m17126o2() : m17125n2();
        m17085S2(iM17126o2, c3814a);
        m17080K2(iM17094b2);
        C3855f c3855f = this.f15379y;
        c3855f.f15534c = c3855f.f15535d + iM17126o2;
        c3855f.f15533b = (int) (this.f15375u.mo17312n() * 0.33333334f);
        C3855f c3855f2 = this.f15379y;
        c3855f2.f15539h = true;
        c3855f2.f15532a = false;
        m17098f2(c3839v, c3855f2, c3814a);
        this.f15363G = this.f15357A;
        if (!z10 && (viewM17169m = c3849f.m17169m(iM17126o2, iM17094b2)) != null && viewM17169m != viewM16897G) {
            return viewM17169m;
        }
        if (m17073B2(iM17094b2)) {
            for (int i11 = this.f15373s - 1; i11 >= 0; i11--) {
                View viewM17169m2 = this.f15374t[i11].m17169m(iM17126o2, iM17094b2);
                if (viewM17169m2 != null && viewM17169m2 != viewM16897G) {
                    return viewM17169m2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f15373s; i12++) {
                View viewM17169m3 = this.f15374t[i12].m17169m(iM17126o2, iM17094b2);
                if (viewM17169m3 != null && viewM17169m3 != viewM16897G) {
                    return viewM17169m3;
                }
            }
        }
        boolean z11 = (this.f15380z ^ true) == (iM17094b2 == -1);
        if (!z10) {
            View viewMo16574H = mo16574H(z11 ? c3849f.m17162f() : c3849f.m17163g());
            if (viewMo16574H != null && viewMo16574H != viewM16897G) {
                return viewMo16574H;
            }
        }
        if (m17073B2(iM17094b2)) {
            for (int i13 = this.f15373s - 1; i13 >= 0; i13--) {
                if (i13 != c3849f.f15411e) {
                    View viewMo16574H2 = mo16574H(z11 ? this.f15374t[i13].m17162f() : this.f15374t[i13].m17163g());
                    if (viewMo16574H2 != null && viewMo16574H2 != viewM16897G) {
                        return viewMo16574H2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f15373s; i14++) {
                View viewMo16574H3 = mo16574H(z11 ? this.f15374t[i14].m17162f() : this.f15374t[i14].m17163g());
                if (viewMo16574H3 != null && viewMo16574H3 != viewM16897G) {
                    return viewMo16574H3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: N2 */
    public void m17115N2(int i10) {
        mo16593l(null);
        if (i10 != this.f15373s) {
            m17128w2();
            this.f15373s = i10;
            this.f15358B = new BitSet(this.f15373s);
            this.f15374t = new C3849f[this.f15373s];
            for (int i11 = 0; i11 < this.f15373s; i11++) {
                this.f15374t[i11] = new C3849f(i11);
            }
            m16974x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: O0 */
    public void mo16578O0(AccessibilityEvent accessibilityEvent) {
        super.mo16578O0(accessibilityEvent);
        if (m16912O() > 0) {
            View viewM17123i2 = m17123i2(false);
            View viewM17122h2 = m17122h2(false);
            if (viewM17123i2 == null || viewM17122h2 == null) {
                return;
            }
            int iM16950l0 = m16950l0(viewM17123i2);
            int iM16950l1 = m16950l0(viewM17122h2);
            if (iM16950l0 < iM16950l1) {
                accessibilityEvent.setFromIndex(iM16950l0);
                accessibilityEvent.setToIndex(iM16950l1);
            } else {
                accessibilityEvent.setFromIndex(iM16950l1);
                accessibilityEvent.setToIndex(iM16950l0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: P1 */
    public boolean mo16514P1() {
        return this.f15365I == null;
    }

    /* JADX INFO: renamed from: Q2 */
    boolean m17116Q2(RecyclerView.C3814A c3814a, C3845b c3845b) {
        int i10;
        if (!c3814a.m16752e() && (i10 = this.f15359C) != -1) {
            if (i10 >= 0 && i10 < c3814a.m16749b()) {
                C3848e c3848e = this.f15365I;
                if (c3848e == null || c3848e.f15397a == -1 || c3848e.f15399c < 1) {
                    View viewMo16574H = mo16574H(this.f15359C);
                    if (viewMo16574H != null) {
                        c3845b.f15382a = this.f15357A ? m17126o2() : m17125n2();
                        if (this.f15360D != Integer.MIN_VALUE) {
                            if (c3845b.f15384c) {
                                c3845b.f15383b = (this.f15375u.mo17307i() - this.f15360D) - this.f15375u.mo17302d(viewMo16574H);
                            } else {
                                c3845b.f15383b = (this.f15375u.mo17311m() + this.f15360D) - this.f15375u.mo17305g(viewMo16574H);
                            }
                            return true;
                        }
                        if (this.f15375u.mo17303e(viewMo16574H) > this.f15375u.mo17312n()) {
                            c3845b.f15383b = c3845b.f15384c ? this.f15375u.mo17307i() : this.f15375u.mo17311m();
                            return true;
                        }
                        int iMo17305g = this.f15375u.mo17305g(viewMo16574H) - this.f15375u.mo17311m();
                        if (iMo17305g < 0) {
                            c3845b.f15383b = -iMo17305g;
                            return true;
                        }
                        int iMo17307i = this.f15375u.mo17307i() - this.f15375u.mo17302d(viewMo16574H);
                        if (iMo17307i < 0) {
                            c3845b.f15383b = iMo17307i;
                            return true;
                        }
                        c3845b.f15383b = Integer.MIN_VALUE;
                    } else {
                        int i11 = this.f15359C;
                        c3845b.f15382a = i11;
                        int i12 = this.f15360D;
                        if (i12 == Integer.MIN_VALUE) {
                            c3845b.f15384c = m17088V1(i11) == 1;
                            c3845b.m17130a();
                        } else {
                            c3845b.m17131b(i12);
                        }
                        c3845b.f15385d = true;
                    }
                } else {
                    c3845b.f15383b = Integer.MIN_VALUE;
                    c3845b.f15382a = this.f15359C;
                }
                return true;
            }
            this.f15359C = -1;
            this.f15360D = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: R2 */
    void m17117R2(RecyclerView.C3814A c3814a, C3845b c3845b) {
        if (m17116Q2(c3814a, c3845b) || m17082P2(c3814a, c3845b)) {
            return;
        }
        c3845b.m17130a();
        c3845b.f15382a = 0;
    }

    /* JADX INFO: renamed from: S1 */
    boolean m17118S1() {
        int iM17168l = this.f15374t[0].m17168l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f15373s; i10++) {
            if (this.f15374t[i10].m17168l(Integer.MIN_VALUE) != iM17168l) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T1 */
    boolean m17119T1() {
        int iM17172p = this.f15374t[0].m17172p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f15373s; i10++) {
            if (this.f15374t[i10].m17172p(Integer.MIN_VALUE) != iM17172p) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T2 */
    void m17120T2(int i10) {
        this.f15378x = i10 / this.f15373s;
        this.f15366J = View.MeasureSpec.makeMeasureSpec(i10, this.f15376v.mo17309k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: V0 */
    public void mo16518V0(RecyclerView recyclerView, int i10, int i11) {
        m17108u2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: W0 */
    public void mo16519W0(RecyclerView recyclerView) {
        this.f15361E.m17139b();
        m16974x1();
    }

    /* JADX INFO: renamed from: W1 */
    boolean m17121W1() {
        int iM17125n2;
        int iM17126o2;
        if (m16912O() == 0 || this.f15362F == 0 || !m16971v0()) {
            return false;
        }
        if (this.f15357A) {
            iM17125n2 = m17126o2();
            iM17126o2 = m17125n2();
        } else {
            iM17125n2 = m17125n2();
            iM17126o2 = m17126o2();
        }
        if (iM17125n2 == 0 && m17127v2() != null) {
            this.f15361E.m17139b();
            m16976y1();
            m16974x1();
            return true;
        }
        if (!this.f15369M) {
            return false;
        }
        int i10 = this.f15357A ? -1 : 1;
        int i11 = iM17126o2 + 1;
        C3847d.a aVarM17142e = this.f15361E.m17142e(iM17125n2, i11, i10, true);
        if (aVarM17142e == null) {
            this.f15369M = false;
            this.f15361E.m17141d(i11);
            return false;
        }
        C3847d.a aVarM17142e2 = this.f15361E.m17142e(iM17125n2, aVarM17142e.f15393a, i10 * (-1), true);
        if (aVarM17142e2 == null) {
            this.f15361E.m17141d(aVarM17142e.f15393a);
        } else {
            this.f15361E.m17141d(aVarM17142e2.f15393a + 1);
        }
        m16976y1();
        m16974x1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: X0 */
    public void mo16521X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        m17108u2(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: Y0 */
    public void mo16522Y0(RecyclerView recyclerView, int i10, int i11) {
        m17108u2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: a1 */
    public void mo16523a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        m17108u2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: b1 */
    public void mo16524b1(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        m17072A2(c3839v, c3814a, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z.b
    /* JADX INFO: renamed from: c */
    public PointF mo16586c(int i10) {
        int iM17088V1 = m17088V1(i10);
        PointF pointF = new PointF();
        if (iM17088V1 == 0) {
            return null;
        }
        if (this.f15377w == 0) {
            pointF.x = iM17088V1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iM17088V1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: c1 */
    public void mo16525c1(RecyclerView.C3814A c3814a) {
        super.mo16525c1(c3814a);
        this.f15359C = -1;
        this.f15360D = Integer.MIN_VALUE;
        this.f15365I = null;
        this.f15368L.m17132c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: g1 */
    public void mo16590g1(Parcelable parcelable) {
        if (parcelable instanceof C3848e) {
            C3848e c3848e = (C3848e) parcelable;
            this.f15365I = c3848e;
            if (this.f15359C != -1) {
                c3848e.m17153a();
                this.f15365I.m17154b();
            }
            m16974x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: h1 */
    public Parcelable mo16592h1() {
        int iM17172p;
        int iMo17311m;
        int[] iArr;
        if (this.f15365I != null) {
            return new C3848e(this.f15365I);
        }
        C3848e c3848e = new C3848e();
        c3848e.f15404n = this.f15380z;
        c3848e.f15405o = this.f15363G;
        c3848e.f15406p = this.f15364H;
        C3847d c3847d = this.f15361E;
        if (c3847d == null || (iArr = c3847d.f15391a) == null) {
            c3848e.f15401e = 0;
        } else {
            c3848e.f15402f = iArr;
            c3848e.f15401e = iArr.length;
            c3848e.f15403i = c3847d.f15392b;
        }
        if (m16912O() <= 0) {
            c3848e.f15397a = -1;
            c3848e.f15398b = -1;
            c3848e.f15399c = 0;
            return c3848e;
        }
        c3848e.f15397a = this.f15363G ? m17126o2() : m17125n2();
        c3848e.f15398b = m17124j2();
        int i10 = this.f15373s;
        c3848e.f15399c = i10;
        c3848e.f15400d = new int[i10];
        for (int i11 = 0; i11 < this.f15373s; i11++) {
            if (this.f15363G) {
                iM17172p = this.f15374t[i11].m17168l(Integer.MIN_VALUE);
                if (iM17172p != Integer.MIN_VALUE) {
                    iMo17311m = this.f15375u.mo17307i();
                    iM17172p -= iMo17311m;
                }
            } else {
                iM17172p = this.f15374t[i11].m17172p(Integer.MIN_VALUE);
                if (iM17172p != Integer.MIN_VALUE) {
                    iMo17311m = this.f15375u.mo17311m();
                    iM17172p -= iMo17311m;
                }
            }
            c3848e.f15400d[i11] = iM17172p;
        }
        return c3848e;
    }

    /* JADX INFO: renamed from: h2 */
    View m17122h2(boolean z10) {
        int iMo17311m = this.f15375u.mo17311m();
        int iMo17307i = this.f15375u.mo17307i();
        View view = null;
        for (int iM16912O = m16912O() - 1; iM16912O >= 0; iM16912O--) {
            View viewM16910N = m16910N(iM16912O);
            int iMo17305g = this.f15375u.mo17305g(viewM16910N);
            int iMo17302d = this.f15375u.mo17302d(viewM16910N);
            if (iMo17302d > iMo17311m && iMo17305g < iMo17307i) {
                if (iMo17302d <= iMo17307i || !z10) {
                    return viewM16910N;
                }
                if (view == null) {
                    view = viewM16910N;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: i1 */
    public void mo16944i1(int i10) {
        if (i10 == 0) {
            m17121W1();
        }
    }

    /* JADX INFO: renamed from: i2 */
    View m17123i2(boolean z10) {
        int iMo17311m = this.f15375u.mo17311m();
        int iMo17307i = this.f15375u.mo17307i();
        int iM16912O = m16912O();
        View view = null;
        for (int i10 = 0; i10 < iM16912O; i10++) {
            View viewM16910N = m16910N(i10);
            int iMo17305g = this.f15375u.mo17305g(viewM16910N);
            if (this.f15375u.mo17302d(viewM16910N) > iMo17311m && iMo17305g < iMo17307i) {
                if (iMo17305g >= iMo17311m || !z10) {
                    return viewM16910N;
                }
                if (view == null) {
                    view = viewM16910N;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: j2 */
    int m17124j2() {
        View viewM17122h2 = this.f15357A ? m17122h2(true) : m17123i2(true);
        if (viewM17122h2 == null) {
            return -1;
        }
        return m16950l0(viewM17122h2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: l */
    public void mo16593l(String str) {
        if (this.f15365I == null) {
            super.mo16593l(str);
        }
    }

    /* JADX INFO: renamed from: n2 */
    int m17125n2() {
        if (m16912O() == 0) {
            return 0;
        }
        return m16950l0(m16910N(0));
    }

    /* JADX INFO: renamed from: o2 */
    int m17126o2() {
        int iM16912O = m16912O();
        if (iM16912O == 0) {
            return 0;
        }
        return m16950l0(m16910N(iM16912O - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: p */
    public boolean mo16595p() {
        return this.f15377w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: q */
    public boolean mo16597q() {
        return this.f15377w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: r */
    public boolean mo16529r(RecyclerView.C3834q c3834q) {
        return c3834q instanceof C3846c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: t */
    public void mo16600t(int i10, int i11, RecyclerView.C3814A c3814a, RecyclerView.AbstractC3833p.c cVar) {
        int iM17168l;
        int iM17172p;
        if (this.f15377w != 0) {
            i10 = i11;
        }
        if (m16912O() == 0 || i10 == 0) {
            return;
        }
        m17111C2(i10, c3814a);
        int[] iArr = this.f15371O;
        if (iArr == null || iArr.length < this.f15373s) {
            this.f15371O = new int[this.f15373s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f15373s; i13++) {
            C3855f c3855f = this.f15379y;
            if (c3855f.f15535d == -1) {
                iM17168l = c3855f.f15537f;
                iM17172p = this.f15374t[i13].m17172p(iM17168l);
            } else {
                iM17168l = this.f15374t[i13].m17168l(c3855f.f15538g);
                iM17172p = this.f15379y.f15538g;
            }
            int i14 = iM17168l - iM17172p;
            if (i14 >= 0) {
                this.f15371O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f15371O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f15379y.m17280a(c3814a); i15++) {
            cVar.mo16983a(this.f15379y.f15534c, this.f15371O[i15]);
            C3855f c3855f2 = this.f15379y;
            c3855f2.f15534c += c3855f2.f15535d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: v */
    public int mo16602v(RecyclerView.C3814A c3814a) {
        return m17091Y1(c3814a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: v2 */
    View m17127v2() {
        int i10;
        View viewM16910N;
        int iMo17305g;
        int iMo17305g2;
        boolean z10;
        boolean z11;
        int iMo17302d;
        int iMo17302d2;
        int iM16912O = m16912O();
        int i11 = iM16912O - 1;
        BitSet bitSet = new BitSet(this.f15373s);
        bitSet.set(0, this.f15373s, true);
        byte b10 = (this.f15377w == 1 && m17129x2()) ? (byte) 1 : (byte) -1;
        if (this.f15357A) {
            iM16912O = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iM16912O ? 1 : -1;
        while (i11 != iM16912O) {
            View viewM16910N2 = m16910N(i11);
            C3846c c3846c = (C3846c) viewM16910N2.getLayoutParams();
            if (!bitSet.get(c3846c.f15389e.f15411e)) {
                if (!c3846c.f15390f && (i10 = i11 + i12) != iM16912O) {
                    viewM16910N = m16910N(i10);
                    if (this.f15357A) {
                        iMo17302d = this.f15375u.mo17302d(viewM16910N2);
                        iMo17302d2 = this.f15375u.mo17302d(viewM16910N);
                        if (iMo17302d >= iMo17302d2) {
                            if (iMo17302d == iMo17302d2) {
                                if (c3846c.f15389e.f15411e - ((C3846c) viewM16910N.getLayoutParams()).f15389e.f15411e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo17305g = this.f15375u.mo17305g(viewM16910N2);
                        iMo17305g2 = this.f15375u.mo17305g(viewM16910N);
                        if (iMo17305g <= iMo17305g2) {
                            if (iMo17305g == iMo17305g2) {
                                if (c3846c.f15389e.f15411e - ((C3846c) viewM16910N.getLayoutParams()).f15389e.f15411e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!m17090X1(c3846c.f15389e)) {
                bitSet.clear(c3846c.f15389e.f15411e);
                if (!c3846c.f15390f) {
                    viewM16910N = m16910N(i10);
                    if (this.f15357A) {
                        iMo17302d = this.f15375u.mo17302d(viewM16910N2);
                        iMo17302d2 = this.f15375u.mo17302d(viewM16910N);
                        if (iMo17302d >= iMo17302d2) {
                            if (iMo17302d == iMo17302d2) {
                                if (c3846c.f15389e.f15411e - ((C3846c) viewM16910N.getLayoutParams()).f15389e.f15411e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo17305g = this.f15375u.mo17305g(viewM16910N2);
                        iMo17305g2 = this.f15375u.mo17305g(viewM16910N);
                        if (iMo17305g <= iMo17305g2) {
                            if (iMo17305g == iMo17305g2) {
                                if (c3846c.f15389e.f15411e - ((C3846c) viewM16910N.getLayoutParams()).f15389e.f15411e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return viewM16910N2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w */
    public int mo16532w(RecyclerView.C3814A c3814a) {
        return m17092Z1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w0 */
    public boolean mo16603w0() {
        return this.f15362F != 0;
    }

    /* JADX INFO: renamed from: w2 */
    public void m17128w2() {
        this.f15361E.m17139b();
        m16974x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: x */
    public int mo16533x(RecyclerView.C3814A c3814a) {
        return m17093a2(c3814a);
    }

    /* JADX INFO: renamed from: x2 */
    boolean m17129x2() {
        return m16931d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: y */
    public int mo16604y(RecyclerView.C3814A c3814a) {
        return m17091Y1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: z */
    public int mo16534z(RecyclerView.C3814A c3814a) {
        return m17092Z1(c3814a);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3847d {

        /* JADX INFO: renamed from: a */
        int[] f15391a;

        /* JADX INFO: renamed from: b */
        List f15392b;

        C3847d() {
        }

        /* JADX INFO: renamed from: i */
        private int m17135i(int i10) {
            if (this.f15392b == null) {
                return -1;
            }
            a aVarM17143f = m17143f(i10);
            if (aVarM17143f != null) {
                this.f15392b.remove(aVarM17143f);
            }
            int size = this.f15392b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((a) this.f15392b.get(i11)).f15393a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = (a) this.f15392b.get(i11);
            this.f15392b.remove(i11);
            return aVar.f15393a;
        }

        /* JADX INFO: renamed from: l */
        private void m17136l(int i10, int i11) {
            List list = this.f15392b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15392b.get(size);
                int i12 = aVar.f15393a;
                if (i12 >= i10) {
                    aVar.f15393a = i12 + i11;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        private void m17137m(int i10, int i11) {
            List list = this.f15392b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15392b.get(size);
                int i13 = aVar.f15393a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f15392b.remove(size);
                    } else {
                        aVar.f15393a = i13 - i11;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m17138a(a aVar) {
            if (this.f15392b == null) {
                this.f15392b = new ArrayList();
            }
            int size = this.f15392b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f15392b.get(i10);
                if (aVar2.f15393a == aVar.f15393a) {
                    this.f15392b.remove(i10);
                }
                if (aVar2.f15393a >= aVar.f15393a) {
                    this.f15392b.add(i10, aVar);
                    return;
                }
            }
            this.f15392b.add(aVar);
        }

        /* JADX INFO: renamed from: b */
        void m17139b() {
            int[] iArr = this.f15391a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f15392b = null;
        }

        /* JADX INFO: renamed from: c */
        void m17140c(int i10) {
            int[] iArr = this.f15391a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f15391a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[m17149o(i10)];
                this.f15391a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f15391a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        int m17141d(int i10) {
            List list = this.f15392b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f15392b.get(size)).f15393a >= i10) {
                        this.f15392b.remove(size);
                    }
                }
            }
            return m17145h(i10);
        }

        /* JADX INFO: renamed from: e */
        public a m17142e(int i10, int i11, int i12, boolean z10) {
            List list = this.f15392b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f15392b.get(i13);
                int i14 = aVar.f15393a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f15394b == i12 || (z10 && aVar.f15396d))) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public a m17143f(int i10) {
            List list = this.f15392b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15392b.get(size);
                if (aVar.f15393a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        int m17144g(int i10) {
            int[] iArr = this.f15391a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        /* JADX INFO: renamed from: h */
        int m17145h(int i10) {
            int[] iArr = this.f15391a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int iM17135i = m17135i(i10);
            if (iM17135i == -1) {
                int[] iArr2 = this.f15391a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f15391a.length;
            }
            int iMin = Math.min(iM17135i + 1, this.f15391a.length);
            Arrays.fill(this.f15391a, i10, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: j */
        void m17146j(int i10, int i11) {
            int[] iArr = this.f15391a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m17140c(i12);
            int[] iArr2 = this.f15391a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f15391a, i10, i12, -1);
            m17136l(i10, i11);
        }

        /* JADX INFO: renamed from: k */
        void m17147k(int i10, int i11) {
            int[] iArr = this.f15391a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m17140c(i12);
            int[] iArr2 = this.f15391a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f15391a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m17137m(i10, i11);
        }

        /* JADX INFO: renamed from: n */
        void m17148n(int i10, C3849f c3849f) {
            m17140c(i10);
            this.f15391a[i10] = c3849f.f15411e;
        }

        /* JADX INFO: renamed from: o */
        int m17149o(int i10) {
            int length = this.f15391a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C9561a();

            /* JADX INFO: renamed from: a */
            int f15393a;

            /* JADX INFO: renamed from: b */
            int f15394b;

            /* JADX INFO: renamed from: c */
            int[] f15395c;

            /* JADX INFO: renamed from: d */
            boolean f15396d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            class C9561a implements Parcelable.Creator {
                C9561a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f15393a = parcel.readInt();
                this.f15394b = parcel.readInt();
                this.f15396d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f15395c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* JADX INFO: renamed from: a */
            int m17150a(int i10) {
                int[] iArr = this.f15395c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f15393a + ", mGapDir=" + this.f15394b + ", mHasUnwantedGapAfter=" + this.f15396d + ", mGapPerSpan=" + Arrays.toString(this.f15395c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f15393a);
                parcel.writeInt(this.f15394b);
                parcel.writeInt(this.f15396d ? 1 : 0);
                int[] iArr = this.f15395c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f15395c);
                }
            }

            a() {
            }
        }
    }
}
