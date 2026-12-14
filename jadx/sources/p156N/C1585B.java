package p156N;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: N.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1585B {

    /* JADX INFO: renamed from: a */
    private ViewParent f5325a;

    /* JADX INFO: renamed from: b */
    private ViewParent f5326b;

    /* JADX INFO: renamed from: c */
    private final View f5327c;

    /* JADX INFO: renamed from: d */
    private boolean f5328d;

    /* JADX INFO: renamed from: e */
    private int[] f5329e;

    public C1585B(View view) {
        this.f5327c = view;
    }

    /* JADX INFO: renamed from: g */
    private boolean m5964g(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentM5965h;
        int i15;
        int i16;
        int[] iArr3;
        if (!m5976l() || (viewParentM5965h = m5965h(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f5327c.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM5966i = m5966i();
            iArrM5966i[0] = 0;
            iArrM5966i[1] = 0;
            iArr3 = iArrM5966i;
        } else {
            iArr3 = iArr2;
        }
        AbstractC1629d0.m6266d(viewParentM5965h, this.f5327c, i10, i11, i12, i13, i14, iArr3);
        if (iArr != null) {
            this.f5327c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private ViewParent m5965h(int i10) {
        if (i10 == 0) {
            return this.f5325a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f5326b;
    }

    /* JADX INFO: renamed from: i */
    private int[] m5966i() {
        if (this.f5329e == null) {
            this.f5329e = new int[2];
        }
        return this.f5329e;
    }

    /* JADX INFO: renamed from: n */
    private void m5967n(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.f5325a = viewParent;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f5326b = viewParent;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m5968a(float f10, float f11, boolean z10) {
        ViewParent viewParentM5965h;
        if (!m5976l() || (viewParentM5965h = m5965h(0)) == null) {
            return false;
        }
        return AbstractC1629d0.m6263a(viewParentM5965h, this.f5327c, f10, f11, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m5969b(float f10, float f11) {
        ViewParent viewParentM5965h;
        if (!m5976l() || (viewParentM5965h = m5965h(0)) == null) {
            return false;
        }
        return AbstractC1629d0.m6264b(viewParentM5965h, this.f5327c, f10, f11);
    }

    /* JADX INFO: renamed from: c */
    public boolean m5970c(int i10, int i11, int[] iArr, int[] iArr2) {
        return m5971d(i10, i11, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m5971d(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentM5965h;
        int i13;
        int i14;
        if (!m5976l() || (viewParentM5965h = m5965h(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f5327c.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            iArr = m5966i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        AbstractC1629d0.m6265c(viewParentM5965h, this.f5327c, i10, i11, iArr3, i12);
        if (iArr2 != null) {
            this.f5327c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public void m5972e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        m5964g(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m5973f(int i10, int i11, int i12, int i13, int[] iArr) {
        return m5964g(i10, i11, i12, i13, iArr, 0, null);
    }

    /* JADX INFO: renamed from: j */
    public boolean m5974j() {
        return m5975k(0);
    }

    /* JADX INFO: renamed from: k */
    public boolean m5975k(int i10) {
        return m5965h(i10) != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m5976l() {
        return this.f5328d;
    }

    /* JADX INFO: renamed from: m */
    public void m5977m(boolean z10) {
        if (this.f5328d) {
            AbstractC1618W.m6063C0(this.f5327c);
        }
        this.f5328d = z10;
    }

    /* JADX INFO: renamed from: o */
    public boolean m5978o(int i10) {
        return m5979p(i10, 0);
    }

    /* JADX INFO: renamed from: p */
    public boolean m5979p(int i10, int i11) {
        if (m5975k(i11)) {
            return true;
        }
        if (!m5976l()) {
            return false;
        }
        View view = this.f5327c;
        for (ViewParent parent = this.f5327c.getParent(); parent != null; parent = parent.getParent()) {
            if (AbstractC1629d0.m6268f(parent, view, this.f5327c, i10, i11)) {
                m5967n(i11, parent);
                AbstractC1629d0.m6267e(parent, view, this.f5327c, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public void m5980q() {
        m5981r(0);
    }

    /* JADX INFO: renamed from: r */
    public void m5981r(int i10) {
        ViewParent viewParentM5965h = m5965h(i10);
        if (viewParentM5965h != null) {
            AbstractC1629d0.m6269g(viewParentM5965h, this.f5327c, i10);
            m5967n(i10, null);
        }
    }
}
