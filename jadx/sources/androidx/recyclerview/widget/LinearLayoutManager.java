package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.Api;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC3833p implements RecyclerView.AbstractC3843z.b {

    /* JADX INFO: renamed from: A */
    int f15105A;

    /* JADX INFO: renamed from: B */
    int f15106B;

    /* JADX INFO: renamed from: C */
    private boolean f15107C;

    /* JADX INFO: renamed from: D */
    C3813d f15108D;

    /* JADX INFO: renamed from: E */
    final C3810a f15109E;

    /* JADX INFO: renamed from: F */
    private final C3811b f15110F;

    /* JADX INFO: renamed from: G */
    private int f15111G;

    /* JADX INFO: renamed from: H */
    private int[] f15112H;

    /* JADX INFO: renamed from: s */
    int f15113s;

    /* JADX INFO: renamed from: t */
    private C3812c f15114t;

    /* JADX INFO: renamed from: u */
    AbstractC3858i f15115u;

    /* JADX INFO: renamed from: v */
    private boolean f15116v;

    /* JADX INFO: renamed from: w */
    private boolean f15117w;

    /* JADX INFO: renamed from: x */
    boolean f15118x;

    /* JADX INFO: renamed from: y */
    private boolean f15119y;

    /* JADX INFO: renamed from: z */
    private boolean f15120z;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3810a {

        /* JADX INFO: renamed from: a */
        AbstractC3858i f15121a;

        /* JADX INFO: renamed from: b */
        int f15122b;

        /* JADX INFO: renamed from: c */
        int f15123c;

        /* JADX INFO: renamed from: d */
        boolean f15124d;

        /* JADX INFO: renamed from: e */
        boolean f15125e;

        C3810a() {
            m16610e();
        }

        /* JADX INFO: renamed from: a */
        void m16606a() {
            this.f15123c = this.f15124d ? this.f15121a.mo17307i() : this.f15121a.mo17311m();
        }

        /* JADX INFO: renamed from: b */
        public void m16607b(View view, int i10) {
            if (this.f15124d) {
                this.f15123c = this.f15121a.mo17302d(view) + this.f15121a.m17313o();
            } else {
                this.f15123c = this.f15121a.mo17305g(view);
            }
            this.f15122b = i10;
        }

        /* JADX INFO: renamed from: c */
        public void m16608c(View view, int i10) {
            int iM17313o = this.f15121a.m17313o();
            if (iM17313o >= 0) {
                m16607b(view, i10);
                return;
            }
            this.f15122b = i10;
            if (this.f15124d) {
                int iMo17307i = (this.f15121a.mo17307i() - iM17313o) - this.f15121a.mo17302d(view);
                this.f15123c = this.f15121a.mo17307i() - iMo17307i;
                if (iMo17307i > 0) {
                    int iMo17303e = this.f15123c - this.f15121a.mo17303e(view);
                    int iMo17311m = this.f15121a.mo17311m();
                    int iMin = iMo17303e - (iMo17311m + Math.min(this.f15121a.mo17305g(view) - iMo17311m, 0));
                    if (iMin < 0) {
                        this.f15123c += Math.min(iMo17307i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo17305g = this.f15121a.mo17305g(view);
            int iMo17311m2 = iMo17305g - this.f15121a.mo17311m();
            this.f15123c = iMo17305g;
            if (iMo17311m2 > 0) {
                int iMo17307i2 = (this.f15121a.mo17307i() - Math.min(0, (this.f15121a.mo17307i() - iM17313o) - this.f15121a.mo17302d(view))) - (iMo17305g + this.f15121a.mo17303e(view));
                if (iMo17307i2 < 0) {
                    this.f15123c -= Math.min(iMo17311m2, -iMo17307i2);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m16609d(View view, RecyclerView.C3814A c3814a) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return !c3834q.m16986c() && c3834q.m16984a() >= 0 && c3834q.m16984a() < c3814a.m16749b();
        }

        /* JADX INFO: renamed from: e */
        void m16610e() {
            this.f15122b = -1;
            this.f15123c = Integer.MIN_VALUE;
            this.f15124d = false;
            this.f15125e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f15122b + ", mCoordinate=" + this.f15123c + ", mLayoutFromEnd=" + this.f15124d + ", mValid=" + this.f15125e + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class C3811b {

        /* JADX INFO: renamed from: a */
        public int f15126a;

        /* JADX INFO: renamed from: b */
        public boolean f15127b;

        /* JADX INFO: renamed from: c */
        public boolean f15128c;

        /* JADX INFO: renamed from: d */
        public boolean f15129d;

        protected C3811b() {
        }

        /* JADX INFO: renamed from: a */
        void m16611a() {
            this.f15126a = 0;
            this.f15127b = false;
            this.f15128c = false;
            this.f15129d = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3812c {

        /* JADX INFO: renamed from: b */
        int f15131b;

        /* JADX INFO: renamed from: c */
        int f15132c;

        /* JADX INFO: renamed from: d */
        int f15133d;

        /* JADX INFO: renamed from: e */
        int f15134e;

        /* JADX INFO: renamed from: f */
        int f15135f;

        /* JADX INFO: renamed from: g */
        int f15136g;

        /* JADX INFO: renamed from: k */
        int f15140k;

        /* JADX INFO: renamed from: m */
        boolean f15142m;

        /* JADX INFO: renamed from: a */
        boolean f15130a = true;

        /* JADX INFO: renamed from: h */
        int f15137h = 0;

        /* JADX INFO: renamed from: i */
        int f15138i = 0;

        /* JADX INFO: renamed from: j */
        boolean f15139j = false;

        /* JADX INFO: renamed from: l */
        List f15141l = null;

        C3812c() {
        }

        /* JADX INFO: renamed from: e */
        private View m16612e() {
            int size = this.f15141l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = ((RecyclerView.AbstractC3817D) this.f15141l.get(i10)).f15255a;
                RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
                if (!c3834q.m16986c() && this.f15133d == c3834q.m16984a()) {
                    m16614b(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public void m16613a() {
            m16614b(null);
        }

        /* JADX INFO: renamed from: b */
        public void m16614b(View view) {
            View viewM16617f = m16617f(view);
            if (viewM16617f == null) {
                this.f15133d = -1;
            } else {
                this.f15133d = ((RecyclerView.C3834q) viewM16617f.getLayoutParams()).m16984a();
            }
        }

        /* JADX INFO: renamed from: c */
        boolean m16615c(RecyclerView.C3814A c3814a) {
            int i10 = this.f15133d;
            return i10 >= 0 && i10 < c3814a.m16749b();
        }

        /* JADX INFO: renamed from: d */
        View m16616d(RecyclerView.C3839v c3839v) {
            if (this.f15141l != null) {
                return m16612e();
            }
            View viewM17035o = c3839v.m17035o(this.f15133d);
            this.f15133d += this.f15134e;
            return viewM17035o;
        }

        /* JADX INFO: renamed from: f */
        public View m16617f(View view) {
            int iM16984a;
            int size = this.f15141l.size();
            View view2 = null;
            int i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = ((RecyclerView.AbstractC3817D) this.f15141l.get(i11)).f15255a;
                RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view3.getLayoutParams();
                if (view3 != view && !c3834q.m16986c() && (iM16984a = (c3834q.m16984a() - this.f15133d) * this.f15134e) >= 0 && iM16984a < i10) {
                    if (iM16984a == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iM16984a;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3813d implements Parcelable {
        public static final Parcelable.Creator<C3813d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        int f15143a;

        /* JADX INFO: renamed from: b */
        int f15144b;

        /* JADX INFO: renamed from: c */
        boolean f15145c;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3813d createFromParcel(Parcel parcel) {
                return new C3813d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3813d[] newArray(int i10) {
                return new C3813d[i10];
            }
        }

        public C3813d() {
        }

        /* JADX INFO: renamed from: a */
        boolean m16618a() {
            return this.f15143a >= 0;
        }

        /* JADX INFO: renamed from: b */
        void m16619b() {
            this.f15143a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15143a);
            parcel.writeInt(this.f15144b);
            parcel.writeInt(this.f15145c ? 1 : 0);
        }

        C3813d(Parcel parcel) {
            this.f15143a = parcel.readInt();
            this.f15144b = parcel.readInt();
            this.f15145c = parcel.readInt() == 1;
        }

        public C3813d(C3813d c3813d) {
            this.f15143a = c3813d.f15143a;
            this.f15144b = c3813d.f15144b;
            this.f15145c = c3813d.f15145c;
        }
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f15113s = 1;
        this.f15117w = false;
        this.f15118x = false;
        this.f15119y = false;
        this.f15120z = true;
        this.f15105A = -1;
        this.f15106B = Integer.MIN_VALUE;
        this.f15108D = null;
        this.f15109E = new C3810a();
        this.f15110F = new C3811b();
        this.f15111G = 2;
        this.f15112H = new int[2];
        m16572C2(i10);
        m16573D2(z10);
    }

    /* JADX INFO: renamed from: A2 */
    private void m16545A2() {
        if (this.f15113s == 1 || !m16598q2()) {
            this.f15118x = this.f15117w;
        } else {
            this.f15118x = !this.f15117w;
        }
    }

    /* JADX INFO: renamed from: F2 */
    private boolean m16546F2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, C3810a c3810a) {
        View viewMo16527j2;
        boolean z10 = false;
        if (m16912O() == 0) {
            return false;
        }
        View viewM16928a0 = m16928a0();
        if (viewM16928a0 != null && c3810a.m16609d(viewM16928a0, c3814a)) {
            c3810a.m16608c(viewM16928a0, m16950l0(viewM16928a0));
            return true;
        }
        boolean z11 = this.f15116v;
        boolean z12 = this.f15119y;
        if (z11 != z12 || (viewMo16527j2 = mo16527j2(c3839v, c3814a, c3810a.f15124d, z12)) == null) {
            return false;
        }
        c3810a.m16607b(viewMo16527j2, m16950l0(viewMo16527j2));
        if (!c3814a.m16752e() && mo16514P1()) {
            int iMo17305g = this.f15115u.mo17305g(viewMo16527j2);
            int iMo17302d = this.f15115u.mo17302d(viewMo16527j2);
            int iMo17311m = this.f15115u.mo17311m();
            int iMo17307i = this.f15115u.mo17307i();
            boolean z13 = iMo17302d <= iMo17311m && iMo17305g < iMo17311m;
            if (iMo17305g >= iMo17307i && iMo17302d > iMo17307i) {
                z10 = true;
            }
            if (z13 || z10) {
                if (c3810a.f15124d) {
                    iMo17311m = iMo17307i;
                }
                c3810a.f15123c = iMo17311m;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G2 */
    private boolean m16547G2(RecyclerView.C3814A c3814a, C3810a c3810a) {
        int i10;
        if (!c3814a.m16752e() && (i10 = this.f15105A) != -1) {
            if (i10 >= 0 && i10 < c3814a.m16749b()) {
                c3810a.f15122b = this.f15105A;
                C3813d c3813d = this.f15108D;
                if (c3813d != null && c3813d.m16618a()) {
                    boolean z10 = this.f15108D.f15145c;
                    c3810a.f15124d = z10;
                    if (z10) {
                        c3810a.f15123c = this.f15115u.mo17307i() - this.f15108D.f15144b;
                    } else {
                        c3810a.f15123c = this.f15115u.mo17311m() + this.f15108D.f15144b;
                    }
                    return true;
                }
                if (this.f15106B != Integer.MIN_VALUE) {
                    boolean z11 = this.f15118x;
                    c3810a.f15124d = z11;
                    if (z11) {
                        c3810a.f15123c = this.f15115u.mo17307i() - this.f15106B;
                    } else {
                        c3810a.f15123c = this.f15115u.mo17311m() + this.f15106B;
                    }
                    return true;
                }
                View viewMo16574H = mo16574H(this.f15105A);
                if (viewMo16574H == null) {
                    if (m16912O() > 0) {
                        c3810a.f15124d = (this.f15105A < m16950l0(m16910N(0))) == this.f15118x;
                    }
                    c3810a.m16606a();
                } else {
                    if (this.f15115u.mo17303e(viewMo16574H) > this.f15115u.mo17312n()) {
                        c3810a.m16606a();
                        return true;
                    }
                    if (this.f15115u.mo17305g(viewMo16574H) - this.f15115u.mo17311m() < 0) {
                        c3810a.f15123c = this.f15115u.mo17311m();
                        c3810a.f15124d = false;
                        return true;
                    }
                    if (this.f15115u.mo17307i() - this.f15115u.mo17302d(viewMo16574H) < 0) {
                        c3810a.f15123c = this.f15115u.mo17307i();
                        c3810a.f15124d = true;
                        return true;
                    }
                    c3810a.f15123c = c3810a.f15124d ? this.f15115u.mo17302d(viewMo16574H) + this.f15115u.m17313o() : this.f15115u.mo17305g(viewMo16574H);
                }
                return true;
            }
            this.f15105A = -1;
            this.f15106B = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: H2 */
    private void m16548H2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, C3810a c3810a) {
        if (m16547G2(c3814a, c3810a) || m16546F2(c3839v, c3814a, c3810a)) {
            return;
        }
        c3810a.m16606a();
        c3810a.f15122b = this.f15119y ? c3814a.m16749b() - 1 : 0;
    }

    /* JADX INFO: renamed from: I2 */
    private void m16549I2(int i10, int i11, boolean z10, RecyclerView.C3814A c3814a) {
        int iMo17311m;
        this.f15114t.f15142m = m16605z2();
        this.f15114t.f15135f = i10;
        int[] iArr = this.f15112H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo16579Q1(c3814a, iArr);
        int iMax = Math.max(0, this.f15112H[0]);
        int iMax2 = Math.max(0, this.f15112H[1]);
        boolean z11 = i10 == 1;
        C3812c c3812c = this.f15114t;
        int i12 = z11 ? iMax2 : iMax;
        c3812c.f15137h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        c3812c.f15138i = iMax;
        if (z11) {
            c3812c.f15137h = i12 + this.f15115u.mo17308j();
            View viewM16563m2 = m16563m2();
            C3812c c3812c2 = this.f15114t;
            c3812c2.f15134e = this.f15118x ? -1 : 1;
            int iM16950l0 = m16950l0(viewM16563m2);
            C3812c c3812c3 = this.f15114t;
            c3812c2.f15133d = iM16950l0 + c3812c3.f15134e;
            c3812c3.f15131b = this.f15115u.mo17302d(viewM16563m2);
            iMo17311m = this.f15115u.mo17302d(viewM16563m2) - this.f15115u.mo17307i();
        } else {
            View viewM16564n2 = m16564n2();
            this.f15114t.f15137h += this.f15115u.mo17311m();
            C3812c c3812c4 = this.f15114t;
            c3812c4.f15134e = this.f15118x ? 1 : -1;
            int iM16950l1 = m16950l0(viewM16564n2);
            C3812c c3812c5 = this.f15114t;
            c3812c4.f15133d = iM16950l1 + c3812c5.f15134e;
            c3812c5.f15131b = this.f15115u.mo17305g(viewM16564n2);
            iMo17311m = (-this.f15115u.mo17305g(viewM16564n2)) + this.f15115u.mo17311m();
        }
        C3812c c3812c6 = this.f15114t;
        c3812c6.f15132c = i11;
        if (z10) {
            c3812c6.f15132c = i11 - iMo17311m;
        }
        c3812c6.f15136g = iMo17311m;
    }

    /* JADX INFO: renamed from: J2 */
    private void m16550J2(int i10, int i11) {
        this.f15114t.f15132c = this.f15115u.mo17307i() - i11;
        C3812c c3812c = this.f15114t;
        c3812c.f15134e = this.f15118x ? -1 : 1;
        c3812c.f15133d = i10;
        c3812c.f15135f = 1;
        c3812c.f15131b = i11;
        c3812c.f15136g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: K2 */
    private void m16551K2(C3810a c3810a) {
        m16550J2(c3810a.f15122b, c3810a.f15123c);
    }

    /* JADX INFO: renamed from: L2 */
    private void m16552L2(int i10, int i11) {
        this.f15114t.f15132c = i11 - this.f15115u.mo17311m();
        C3812c c3812c = this.f15114t;
        c3812c.f15133d = i10;
        c3812c.f15134e = this.f15118x ? 1 : -1;
        c3812c.f15135f = -1;
        c3812c.f15131b = i11;
        c3812c.f15136g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: M2 */
    private void m16553M2(C3810a c3810a) {
        m16552L2(c3810a.f15122b, c3810a.f15123c);
    }

    /* JADX INFO: renamed from: S1 */
    private int m16554S1(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0) {
            return 0;
        }
        m16582X1();
        return AbstractC3861l.m17333a(c3814a, this.f15115u, m16585b2(!this.f15120z, true), m16584a2(!this.f15120z, true), this, this.f15120z);
    }

    /* JADX INFO: renamed from: T1 */
    private int m16555T1(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0) {
            return 0;
        }
        m16582X1();
        return AbstractC3861l.m17334b(c3814a, this.f15115u, m16585b2(!this.f15120z, true), m16584a2(!this.f15120z, true), this, this.f15120z, this.f15118x);
    }

    /* JADX INFO: renamed from: U1 */
    private int m16556U1(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0) {
            return 0;
        }
        m16582X1();
        return AbstractC3861l.m17335c(c3814a, this.f15115u, m16585b2(!this.f15120z, true), m16584a2(!this.f15120z, true), this, this.f15120z);
    }

    /* JADX INFO: renamed from: Z1 */
    private View m16557Z1() {
        return m16589f2(0, m16912O());
    }

    /* JADX INFO: renamed from: d2 */
    private View m16558d2() {
        return m16589f2(m16912O() - 1, -1);
    }

    /* JADX INFO: renamed from: h2 */
    private View m16559h2() {
        return this.f15118x ? m16557Z1() : m16558d2();
    }

    /* JADX INFO: renamed from: i2 */
    private View m16560i2() {
        return this.f15118x ? m16558d2() : m16557Z1();
    }

    /* JADX INFO: renamed from: k2 */
    private int m16561k2(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10) {
        int iMo17307i;
        int iMo17307i2 = this.f15115u.mo17307i() - i10;
        if (iMo17307i2 <= 0) {
            return 0;
        }
        int i11 = -m16571B2(-iMo17307i2, c3839v, c3814a);
        int i12 = i10 + i11;
        if (!z10 || (iMo17307i = this.f15115u.mo17307i() - i12) <= 0) {
            return i11;
        }
        this.f15115u.mo17316r(iMo17307i);
        return iMo17307i + i11;
    }

    /* JADX INFO: renamed from: l2 */
    private int m16562l2(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10) {
        int iMo17311m;
        int iMo17311m2 = i10 - this.f15115u.mo17311m();
        if (iMo17311m2 <= 0) {
            return 0;
        }
        int i11 = -m16571B2(iMo17311m2, c3839v, c3814a);
        int i12 = i10 + i11;
        if (!z10 || (iMo17311m = i12 - this.f15115u.mo17311m()) <= 0) {
            return i11;
        }
        this.f15115u.mo17316r(-iMo17311m);
        return i11 - iMo17311m;
    }

    /* JADX INFO: renamed from: m2 */
    private View m16563m2() {
        return m16910N(this.f15118x ? 0 : m16912O() - 1);
    }

    /* JADX INFO: renamed from: n2 */
    private View m16564n2() {
        return m16910N(this.f15118x ? m16912O() - 1 : 0);
    }

    /* JADX INFO: renamed from: t2 */
    private void m16565t2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, int i10, int i11) {
        if (!c3814a.m16754g() || m16912O() == 0 || c3814a.m16752e() || !mo16514P1()) {
            return;
        }
        List listM17031k = c3839v.m17031k();
        int size = listM17031k.size();
        int iM16950l0 = m16950l0(m16910N(0));
        int iMo17303e = 0;
        int iMo17303e2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.AbstractC3817D abstractC3817D = (RecyclerView.AbstractC3817D) listM17031k.get(i12);
            if (!abstractC3817D.m16794v()) {
                if ((abstractC3817D.m16785m() < iM16950l0) != this.f15118x) {
                    iMo17303e += this.f15115u.mo17303e(abstractC3817D.f15255a);
                } else {
                    iMo17303e2 += this.f15115u.mo17303e(abstractC3817D.f15255a);
                }
            }
        }
        this.f15114t.f15141l = listM17031k;
        if (iMo17303e > 0) {
            m16552L2(m16950l0(m16564n2()), i10);
            C3812c c3812c = this.f15114t;
            c3812c.f15137h = iMo17303e;
            c3812c.f15132c = 0;
            c3812c.m16613a();
            m16583Y1(c3839v, this.f15114t, c3814a, false);
        }
        if (iMo17303e2 > 0) {
            m16550J2(m16950l0(m16563m2()), i11);
            C3812c c3812c2 = this.f15114t;
            c3812c2.f15137h = iMo17303e2;
            c3812c2.f15132c = 0;
            c3812c2.m16613a();
            m16583Y1(c3839v, this.f15114t, c3814a, false);
        }
        this.f15114t.f15141l = null;
    }

    /* JADX INFO: renamed from: v2 */
    private void m16566v2(RecyclerView.C3839v c3839v, C3812c c3812c) {
        if (!c3812c.f15130a || c3812c.f15142m) {
            return;
        }
        int i10 = c3812c.f15136g;
        int i11 = c3812c.f15138i;
        if (c3812c.f15135f == -1) {
            m16568x2(c3839v, i10, i11);
        } else {
            m16569y2(c3839v, i10, i11);
        }
    }

    /* JADX INFO: renamed from: w2 */
    private void m16567w2(RecyclerView.C3839v c3839v, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                m16964r1(i10, c3839v);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                m16964r1(i12, c3839v);
            }
        }
    }

    /* JADX INFO: renamed from: x2 */
    private void m16568x2(RecyclerView.C3839v c3839v, int i10, int i11) {
        int iM16912O = m16912O();
        if (i10 < 0) {
            return;
        }
        int iMo17306h = (this.f15115u.mo17306h() - i10) + i11;
        if (this.f15118x) {
            for (int i12 = 0; i12 < iM16912O; i12++) {
                View viewM16910N = m16910N(i12);
                if (this.f15115u.mo17305g(viewM16910N) < iMo17306h || this.f15115u.mo17315q(viewM16910N) < iMo17306h) {
                    m16567w2(c3839v, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iM16912O - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewM16910N2 = m16910N(i14);
            if (this.f15115u.mo17305g(viewM16910N2) < iMo17306h || this.f15115u.mo17315q(viewM16910N2) < iMo17306h) {
                m16567w2(c3839v, i13, i14);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: y2 */
    private void m16569y2(RecyclerView.C3839v c3839v, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iM16912O = m16912O();
        if (!this.f15118x) {
            for (int i13 = 0; i13 < iM16912O; i13++) {
                View viewM16910N = m16910N(i13);
                if (this.f15115u.mo17302d(viewM16910N) > i12 || this.f15115u.mo17314p(viewM16910N) > i12) {
                    m16567w2(c3839v, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iM16912O - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewM16910N2 = m16910N(i15);
            if (this.f15115u.mo17302d(viewM16910N2) > i12 || this.f15115u.mo17314p(viewM16910N2) > i12) {
                m16567w2(c3839v, i14, i15);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A */
    public int mo16505A(RecyclerView.C3814A c3814a) {
        return m16556U1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A1 */
    public int mo16506A1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (this.f15113s == 1) {
            return 0;
        }
        return m16571B2(i10, c3839v, c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: B1 */
    public void mo16570B1(int i10) {
        this.f15105A = i10;
        this.f15106B = Integer.MIN_VALUE;
        C3813d c3813d = this.f15108D;
        if (c3813d != null) {
            c3813d.m16619b();
        }
        m16974x1();
    }

    /* JADX INFO: renamed from: B2 */
    int m16571B2(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (m16912O() == 0 || i10 == 0) {
            return 0;
        }
        m16582X1();
        this.f15114t.f15130a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        m16549I2(i11, iAbs, true, c3814a);
        C3812c c3812c = this.f15114t;
        int iM16583Y1 = c3812c.f15136g + m16583Y1(c3839v, c3812c, c3814a, false);
        if (iM16583Y1 < 0) {
            return 0;
        }
        if (iAbs > iM16583Y1) {
            i10 = i11 * iM16583Y1;
        }
        this.f15115u.mo17316r(-i10);
        this.f15114t.f15140k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: C1 */
    public int mo16507C1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (this.f15113s == 0) {
            return 0;
        }
        return m16571B2(i10, c3839v, c3814a);
    }

    /* JADX INFO: renamed from: C2 */
    public void m16572C2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        mo16593l(null);
        if (i10 != this.f15113s || this.f15115u == null) {
            AbstractC3858i abstractC3858iM17300b = AbstractC3858i.m17300b(this, i10);
            this.f15115u = abstractC3858iM17300b;
            this.f15109E.f15121a = abstractC3858iM17300b;
            this.f15113s = i10;
            m16974x1();
        }
    }

    /* JADX INFO: renamed from: D2 */
    public void m16573D2(boolean z10) {
        mo16593l(null);
        if (z10 == this.f15117w) {
            return;
        }
        this.f15117w = z10;
        m16974x1();
    }

    /* JADX INFO: renamed from: E2 */
    public void mo16508E2(boolean z10) {
        mo16593l(null);
        if (this.f15119y == z10) {
            return;
        }
        this.f15119y = z10;
        m16974x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: H */
    public View mo16574H(int i10) {
        int iM16912O = m16912O();
        if (iM16912O == 0) {
            return null;
        }
        int iM16950l0 = i10 - m16950l0(m16910N(0));
        if (iM16950l0 >= 0 && iM16950l0 < iM16912O) {
            View viewM16910N = m16910N(iM16950l0);
            if (m16950l0(viewM16910N) == i10) {
                return viewM16910N;
            }
        }
        return super.mo16574H(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: I */
    public RecyclerView.C3834q mo16510I() {
        return new RecyclerView.C3834q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: K1 */
    boolean mo16575K1() {
        return (m16930c0() == 1073741824 || m16967t0() == 1073741824 || !m16969u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M0 */
    public void mo16576M0(RecyclerView recyclerView, RecyclerView.C3839v c3839v) {
        super.mo16576M0(recyclerView, c3839v);
        if (this.f15107C) {
            m16958o1(c3839v);
            c3839v.m17023c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M1 */
    public void mo16577M1(RecyclerView recyclerView, RecyclerView.C3814A c3814a, int i10) {
        C3856g c3856g = new C3856g(recyclerView.getContext());
        c3856g.m17064p(i10);
        m16911N1(c3856g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: N0 */
    public View mo16513N0(View view, int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        int iM16580V1;
        m16545A2();
        if (m16912O() == 0 || (iM16580V1 = m16580V1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        m16582X1();
        m16549I2(iM16580V1, (int) (this.f15115u.mo17312n() * 0.33333334f), false, c3814a);
        C3812c c3812c = this.f15114t;
        c3812c.f15136g = Integer.MIN_VALUE;
        c3812c.f15130a = false;
        m16583Y1(c3839v, c3812c, c3814a, true);
        View viewM16560i2 = iM16580V1 == -1 ? m16560i2() : m16559h2();
        View viewM16564n2 = iM16580V1 == -1 ? m16564n2() : m16563m2();
        if (!viewM16564n2.hasFocusable()) {
            return viewM16560i2;
        }
        if (viewM16560i2 == null) {
            return null;
        }
        return viewM16564n2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: O0 */
    public void mo16578O0(AccessibilityEvent accessibilityEvent) {
        super.mo16578O0(accessibilityEvent);
        if (m16912O() > 0) {
            accessibilityEvent.setFromIndex(m16587c2());
            accessibilityEvent.setToIndex(m16588e2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: P1 */
    public boolean mo16514P1() {
        return this.f15108D == null && this.f15116v == this.f15119y;
    }

    /* JADX INFO: renamed from: Q1 */
    protected void mo16579Q1(RecyclerView.C3814A c3814a, int[] iArr) {
        int i10;
        int iM16594o2 = m16594o2(c3814a);
        if (this.f15114t.f15135f == -1) {
            i10 = 0;
        } else {
            i10 = iM16594o2;
            iM16594o2 = 0;
        }
        iArr[0] = iM16594o2;
        iArr[1] = i10;
    }

    /* JADX INFO: renamed from: R1 */
    void mo16515R1(RecyclerView.C3814A c3814a, C3812c c3812c, RecyclerView.AbstractC3833p.c cVar) {
        int i10 = c3812c.f15133d;
        if (i10 < 0 || i10 >= c3814a.m16749b()) {
            return;
        }
        cVar.mo16983a(i10, Math.max(0, c3812c.f15136g));
    }

    /* JADX INFO: renamed from: V1 */
    int m16580V1(int i10) {
        if (i10 == 1) {
            return (this.f15113s != 1 && m16598q2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f15113s != 1 && m16598q2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f15113s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f15113s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f15113s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f15113s == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: W1 */
    C3812c m16581W1() {
        return new C3812c();
    }

    /* JADX INFO: renamed from: X1 */
    void m16582X1() {
        if (this.f15114t == null) {
            this.f15114t = m16581W1();
        }
    }

    /* JADX INFO: renamed from: Y1 */
    int m16583Y1(RecyclerView.C3839v c3839v, C3812c c3812c, RecyclerView.C3814A c3814a, boolean z10) {
        int i10 = c3812c.f15132c;
        int i11 = c3812c.f15136g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                c3812c.f15136g = i11 + i10;
            }
            m16566v2(c3839v, c3812c);
        }
        int i12 = c3812c.f15132c + c3812c.f15137h;
        C3811b c3811b = this.f15110F;
        while (true) {
            if ((!c3812c.f15142m && i12 <= 0) || !c3812c.m16615c(c3814a)) {
                break;
            }
            c3811b.m16611a();
            mo16530s2(c3839v, c3814a, c3812c, c3811b);
            if (!c3811b.f15127b) {
                c3812c.f15131b += c3811b.f15126a * c3812c.f15135f;
                if (!c3811b.f15128c || c3812c.f15141l != null || !c3814a.m16752e()) {
                    int i13 = c3812c.f15132c;
                    int i14 = c3811b.f15126a;
                    c3812c.f15132c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = c3812c.f15136g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + c3811b.f15126a;
                    c3812c.f15136g = i16;
                    int i17 = c3812c.f15132c;
                    if (i17 < 0) {
                        c3812c.f15136g = i16 + i17;
                    }
                    m16566v2(c3839v, c3812c);
                }
                if (z10 && c3811b.f15129d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - c3812c.f15132c;
    }

    /* JADX INFO: renamed from: a2 */
    View m16584a2(boolean z10, boolean z11) {
        return this.f15118x ? m16591g2(0, m16912O(), z10, z11) : m16591g2(m16912O() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: b1 */
    public void mo16524b1(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iM16561k2;
        int i14;
        View viewMo16574H;
        int iMo17305g;
        int iMo17307i;
        int i15 = -1;
        if (!(this.f15108D == null && this.f15105A == -1) && c3814a.m16749b() == 0) {
            m16958o1(c3839v);
            return;
        }
        C3813d c3813d = this.f15108D;
        if (c3813d != null && c3813d.m16618a()) {
            this.f15105A = this.f15108D.f15143a;
        }
        m16582X1();
        this.f15114t.f15130a = false;
        m16545A2();
        View viewM16928a0 = m16928a0();
        C3810a c3810a = this.f15109E;
        if (!c3810a.f15125e || this.f15105A != -1 || this.f15108D != null) {
            c3810a.m16610e();
            C3810a c3810a2 = this.f15109E;
            c3810a2.f15124d = this.f15118x ^ this.f15119y;
            m16548H2(c3839v, c3814a, c3810a2);
            this.f15109E.f15125e = true;
        } else if (viewM16928a0 != null && (this.f15115u.mo17305g(viewM16928a0) >= this.f15115u.mo17307i() || this.f15115u.mo17302d(viewM16928a0) <= this.f15115u.mo17311m())) {
            this.f15109E.m16608c(viewM16928a0, m16950l0(viewM16928a0));
        }
        C3812c c3812c = this.f15114t;
        c3812c.f15135f = c3812c.f15140k >= 0 ? 1 : -1;
        int[] iArr = this.f15112H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo16579Q1(c3814a, iArr);
        int iMax = Math.max(0, this.f15112H[0]) + this.f15115u.mo17311m();
        int iMax2 = Math.max(0, this.f15112H[1]) + this.f15115u.mo17308j();
        if (c3814a.m16752e() && (i14 = this.f15105A) != -1 && this.f15106B != Integer.MIN_VALUE && (viewMo16574H = mo16574H(i14)) != null) {
            if (this.f15118x) {
                iMo17307i = this.f15115u.mo17307i() - this.f15115u.mo17302d(viewMo16574H);
                iMo17305g = this.f15106B;
            } else {
                iMo17305g = this.f15115u.mo17305g(viewMo16574H) - this.f15115u.mo17311m();
                iMo17307i = this.f15106B;
            }
            int i16 = iMo17307i - iMo17305g;
            if (i16 > 0) {
                iMax += i16;
            } else {
                iMax2 -= i16;
            }
        }
        C3810a c3810a3 = this.f15109E;
        if (!c3810a3.f15124d ? !this.f15118x : this.f15118x) {
            i15 = 1;
        }
        mo16531u2(c3839v, c3814a, c3810a3, i15);
        m16885B(c3839v);
        this.f15114t.f15142m = m16605z2();
        this.f15114t.f15139j = c3814a.m16752e();
        this.f15114t.f15138i = 0;
        C3810a c3810a4 = this.f15109E;
        if (c3810a4.f15124d) {
            m16553M2(c3810a4);
            C3812c c3812c2 = this.f15114t;
            c3812c2.f15137h = iMax;
            m16583Y1(c3839v, c3812c2, c3814a, false);
            C3812c c3812c3 = this.f15114t;
            i11 = c3812c3.f15131b;
            int i17 = c3812c3.f15133d;
            int i18 = c3812c3.f15132c;
            if (i18 > 0) {
                iMax2 += i18;
            }
            m16551K2(this.f15109E);
            C3812c c3812c4 = this.f15114t;
            c3812c4.f15137h = iMax2;
            c3812c4.f15133d += c3812c4.f15134e;
            m16583Y1(c3839v, c3812c4, c3814a, false);
            C3812c c3812c5 = this.f15114t;
            i10 = c3812c5.f15131b;
            int i19 = c3812c5.f15132c;
            if (i19 > 0) {
                m16552L2(i17, i11);
                C3812c c3812c6 = this.f15114t;
                c3812c6.f15137h = i19;
                m16583Y1(c3839v, c3812c6, c3814a, false);
                i11 = this.f15114t.f15131b;
            }
        } else {
            m16551K2(c3810a4);
            C3812c c3812c7 = this.f15114t;
            c3812c7.f15137h = iMax2;
            m16583Y1(c3839v, c3812c7, c3814a, false);
            C3812c c3812c8 = this.f15114t;
            i10 = c3812c8.f15131b;
            int i20 = c3812c8.f15133d;
            int i21 = c3812c8.f15132c;
            if (i21 > 0) {
                iMax += i21;
            }
            m16553M2(this.f15109E);
            C3812c c3812c9 = this.f15114t;
            c3812c9.f15137h = iMax;
            c3812c9.f15133d += c3812c9.f15134e;
            m16583Y1(c3839v, c3812c9, c3814a, false);
            C3812c c3812c10 = this.f15114t;
            i11 = c3812c10.f15131b;
            int i22 = c3812c10.f15132c;
            if (i22 > 0) {
                m16550J2(i20, i10);
                C3812c c3812c11 = this.f15114t;
                c3812c11.f15137h = i22;
                m16583Y1(c3839v, c3812c11, c3814a, false);
                i10 = this.f15114t.f15131b;
            }
        }
        if (m16912O() > 0) {
            if (this.f15118x ^ this.f15119y) {
                int iM16561k3 = m16561k2(i10, c3839v, c3814a, true);
                i12 = i11 + iM16561k3;
                i13 = i10 + iM16561k3;
                iM16561k2 = m16562l2(i12, c3839v, c3814a, false);
            } else {
                int iM16562l2 = m16562l2(i11, c3839v, c3814a, true);
                i12 = i11 + iM16562l2;
                i13 = i10 + iM16562l2;
                iM16561k2 = m16561k2(i13, c3839v, c3814a, false);
            }
            i11 = i12 + iM16561k2;
            i10 = i13 + iM16561k2;
        }
        m16565t2(c3839v, c3814a, i11, i10);
        if (c3814a.m16752e()) {
            this.f15109E.m16610e();
        } else {
            this.f15115u.m17317s();
        }
        this.f15116v = this.f15119y;
    }

    /* JADX INFO: renamed from: b2 */
    View m16585b2(boolean z10, boolean z11) {
        return this.f15118x ? m16591g2(m16912O() - 1, -1, z10, z11) : m16591g2(0, m16912O(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z.b
    /* JADX INFO: renamed from: c */
    public PointF mo16586c(int i10) {
        if (m16912O() == 0) {
            return null;
        }
        int i11 = (i10 < m16950l0(m16910N(0))) != this.f15118x ? -1 : 1;
        return this.f15113s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: c1 */
    public void mo16525c1(RecyclerView.C3814A c3814a) {
        super.mo16525c1(c3814a);
        this.f15108D = null;
        this.f15105A = -1;
        this.f15106B = Integer.MIN_VALUE;
        this.f15109E.m16610e();
    }

    /* JADX INFO: renamed from: c2 */
    public int m16587c2() {
        View viewM16591g2 = m16591g2(0, m16912O(), false, true);
        if (viewM16591g2 == null) {
            return -1;
        }
        return m16950l0(viewM16591g2);
    }

    /* JADX INFO: renamed from: e2 */
    public int m16588e2() {
        View viewM16591g2 = m16591g2(m16912O() - 1, -1, false, true);
        if (viewM16591g2 == null) {
            return -1;
        }
        return m16950l0(viewM16591g2);
    }

    /* JADX INFO: renamed from: f2 */
    View m16589f2(int i10, int i11) {
        int i12;
        int i13;
        m16582X1();
        if (i11 <= i10 && i11 >= i10) {
            return m16910N(i10);
        }
        if (this.f15115u.mo17305g(m16910N(i10)) < this.f15115u.mo17311m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f15113s == 0 ? this.f15302e.m17357a(i10, i11, i12, i13) : this.f15303f.m17357a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: g1 */
    public void mo16590g1(Parcelable parcelable) {
        if (parcelable instanceof C3813d) {
            C3813d c3813d = (C3813d) parcelable;
            this.f15108D = c3813d;
            if (this.f15105A != -1) {
                c3813d.m16619b();
            }
            m16974x1();
        }
    }

    /* JADX INFO: renamed from: g2 */
    View m16591g2(int i10, int i11, boolean z10, boolean z11) {
        m16582X1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f15113s == 0 ? this.f15302e.m17357a(i10, i11, i12, i13) : this.f15303f.m17357a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: h1 */
    public Parcelable mo16592h1() {
        if (this.f15108D != null) {
            return new C3813d(this.f15108D);
        }
        C3813d c3813d = new C3813d();
        if (m16912O() <= 0) {
            c3813d.m16619b();
            return c3813d;
        }
        m16582X1();
        boolean z10 = this.f15116v ^ this.f15118x;
        c3813d.f15145c = z10;
        if (z10) {
            View viewM16563m2 = m16563m2();
            c3813d.f15144b = this.f15115u.mo17307i() - this.f15115u.mo17302d(viewM16563m2);
            c3813d.f15143a = m16950l0(viewM16563m2);
            return c3813d;
        }
        View viewM16564n2 = m16564n2();
        c3813d.f15143a = m16950l0(viewM16564n2);
        c3813d.f15144b = this.f15115u.mo17305g(viewM16564n2) - this.f15115u.mo17311m();
        return c3813d;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX INFO: renamed from: j2 */
    View mo16527j2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10, boolean z11) {
        int i10;
        int iM16912O;
        int i11;
        m16582X1();
        int iM16912O2 = m16912O();
        if (z11) {
            iM16912O = m16912O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iM16912O2;
            iM16912O = 0;
            i11 = 1;
        }
        int iM16749b = c3814a.m16749b();
        int iMo17311m = this.f15115u.mo17311m();
        int iMo17307i = this.f15115u.mo17307i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iM16912O != i10) {
            View viewM16910N = m16910N(iM16912O);
            int iM16950l0 = m16950l0(viewM16910N);
            int iMo17305g = this.f15115u.mo17305g(viewM16910N);
            int iMo17302d = this.f15115u.mo17302d(viewM16910N);
            if (iM16950l0 >= 0 && iM16950l0 < iM16749b) {
                if (!((RecyclerView.C3834q) viewM16910N.getLayoutParams()).m16986c()) {
                    boolean z12 = iMo17302d <= iMo17311m && iMo17305g < iMo17311m;
                    boolean z13 = iMo17305g >= iMo17307i && iMo17302d > iMo17307i;
                    if (!z12 && !z13) {
                        return viewM16910N;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewM16910N;
                        } else if (view == null) {
                            view = viewM16910N;
                        }
                    } else if (z12) {
                        view2 = viewM16910N;
                    } else if (view == null) {
                        view = viewM16910N;
                    }
                } else if (view3 == null) {
                    view3 = viewM16910N;
                }
            }
            iM16912O += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: l */
    public void mo16593l(String str) {
        if (this.f15108D == null) {
            super.mo16593l(str);
        }
    }

    /* JADX INFO: renamed from: o2 */
    protected int m16594o2(RecyclerView.C3814A c3814a) {
        if (c3814a.m16751d()) {
            return this.f15115u.mo17312n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: p */
    public boolean mo16595p() {
        return this.f15113s == 0;
    }

    /* JADX INFO: renamed from: p2 */
    public int m16596p2() {
        return this.f15113s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: q */
    public boolean mo16597q() {
        return this.f15113s == 1;
    }

    /* JADX INFO: renamed from: q2 */
    protected boolean m16598q2() {
        return m16931d0() == 1;
    }

    /* JADX INFO: renamed from: r2 */
    public boolean m16599r2() {
        return this.f15120z;
    }

    /* JADX INFO: renamed from: s2 */
    void mo16530s2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, C3812c c3812c, C3811b c3811b) {
        int iMo17304f;
        int i10;
        int i11;
        int i12;
        int iM16943i0;
        int iMo17304f2;
        int i13;
        int i14;
        View viewM16616d = c3812c.m16616d(c3839v);
        if (viewM16616d == null) {
            c3811b.f15127b = true;
            return;
        }
        RecyclerView.C3834q c3834q = (RecyclerView.C3834q) viewM16616d.getLayoutParams();
        if (c3812c.f15141l == null) {
            if (this.f15118x == (c3812c.f15135f == -1)) {
                m16942i(viewM16616d);
            } else {
                m16945j(viewM16616d, 0);
            }
        } else {
            if (this.f15118x == (c3812c.f15135f == -1)) {
                m16938g(viewM16616d);
            } else {
                m16940h(viewM16616d, 0);
            }
        }
        mo16892E0(viewM16616d, 0, 0);
        c3811b.f15126a = this.f15115u.mo17303e(viewM16616d);
        if (this.f15113s == 1) {
            if (m16598q2()) {
                iMo17304f2 = m16965s0() - m16946j0();
                iM16943i0 = iMo17304f2 - this.f15115u.mo17304f(viewM16616d);
            } else {
                iM16943i0 = m16943i0();
                iMo17304f2 = this.f15115u.mo17304f(viewM16616d) + iM16943i0;
            }
            if (c3812c.f15135f == -1) {
                i14 = c3812c.f15131b;
                i13 = i14 - c3811b.f15126a;
            } else {
                i13 = c3812c.f15131b;
                i14 = c3811b.f15126a + i13;
            }
            int i15 = iM16943i0;
            i12 = i13;
            i11 = i15;
            iMo17304f = i14;
            i10 = iMo17304f2;
        } else {
            int iM16948k0 = m16948k0();
            iMo17304f = this.f15115u.mo17304f(viewM16616d) + iM16948k0;
            if (c3812c.f15135f == -1) {
                int i16 = c3812c.f15131b;
                i11 = i16 - c3811b.f15126a;
                i10 = i16;
            } else {
                int i17 = c3812c.f15131b;
                i10 = c3811b.f15126a + i17;
                i11 = i17;
            }
            i12 = iM16948k0;
        }
        m16889D0(viewM16616d, i11, i12, i10, iMo17304f);
        if (c3834q.m16986c() || c3834q.m16985b()) {
            c3811b.f15128c = true;
        }
        c3811b.f15129d = viewM16616d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: t */
    public void mo16600t(int i10, int i11, RecyclerView.C3814A c3814a, RecyclerView.AbstractC3833p.c cVar) {
        if (this.f15113s != 0) {
            i10 = i11;
        }
        if (m16912O() == 0 || i10 == 0) {
            return;
        }
        m16582X1();
        m16549I2(i10 > 0 ? 1 : -1, Math.abs(i10), true, c3814a);
        mo16515R1(c3814a, this.f15114t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: u */
    public void mo16601u(int i10, RecyclerView.AbstractC3833p.c cVar) {
        boolean z10;
        int i11;
        C3813d c3813d = this.f15108D;
        if (c3813d == null || !c3813d.m16618a()) {
            m16545A2();
            z10 = this.f15118x;
            i11 = this.f15105A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            C3813d c3813d2 = this.f15108D;
            z10 = c3813d2.f15145c;
            i11 = c3813d2.f15143a;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f15111G && i11 >= 0 && i11 < i10; i13++) {
            cVar.mo16983a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: v */
    public int mo16602v(RecyclerView.C3814A c3814a) {
        return m16554S1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w */
    public int mo16532w(RecyclerView.C3814A c3814a) {
        return m16555T1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w0 */
    public boolean mo16603w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: x */
    public int mo16533x(RecyclerView.C3814A c3814a) {
        return m16556U1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: y */
    public int mo16604y(RecyclerView.C3814A c3814a) {
        return m16554S1(c3814a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: z */
    public int mo16534z(RecyclerView.C3814A c3814a) {
        return m16555T1(c3814a);
    }

    /* JADX INFO: renamed from: z2 */
    boolean m16605z2() {
        return this.f15115u.mo17309k() == 0 && this.f15115u.mo17306h() == 0;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f15113s = 1;
        this.f15117w = false;
        this.f15118x = false;
        this.f15119y = false;
        this.f15120z = true;
        this.f15105A = -1;
        this.f15106B = Integer.MIN_VALUE;
        this.f15108D = null;
        this.f15109E = new C3810a();
        this.f15110F = new C3811b();
        this.f15111G = 2;
        this.f15112H = new int[2];
        RecyclerView.AbstractC3833p.d dVarM16881m0 = RecyclerView.AbstractC3833p.m16881m0(context, attributeSet, i10, i11);
        m16572C2(dVarM16881m0.f15318a);
        m16573D2(dVarM16881m0.f15320c);
        mo16508E2(dVarM16881m0.f15321d);
    }

    /* JADX INFO: renamed from: u2 */
    void mo16531u2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, C3810a c3810a, int i10) {
    }
}
