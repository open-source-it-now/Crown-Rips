package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Api;
import java.util.Set;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0926m;
import p098I1.AbstractC0929p;
import p110J1.AbstractC1026a;
import p134L1.InterfaceC1292d;
import p134L1.InterfaceC1294f;
import p243U2.C2496z;
import p243U2.InterfaceC2470A;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4367a implements InterfaceC1294f {

    /* JADX INFO: renamed from: a */
    private final Class f17652a;

    /* JADX INFO: renamed from: b */
    final InterfaceC1292d f17653b;

    /* JADX INFO: renamed from: c */
    final C2496z f17654c;

    /* JADX INFO: renamed from: d */
    final SparseArray f17655d;

    /* JADX INFO: renamed from: e */
    final Set f17656e;

    /* JADX INFO: renamed from: f */
    private boolean f17657f;

    /* JADX INFO: renamed from: g */
    final a f17658g;

    /* JADX INFO: renamed from: h */
    final a f17659h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC2470A f17660i;

    /* JADX INFO: renamed from: j */
    private boolean f17661j;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        int f17662a;

        /* JADX INFO: renamed from: b */
        int f17663b;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public void m19420a(int i10) {
            int i11;
            int i12 = this.f17663b;
            if (i12 < i10 || (i11 = this.f17662a) <= 0) {
                AbstractC1026a.m3949K("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i10), Integer.valueOf(this.f17663b), Integer.valueOf(this.f17662a));
            } else {
                this.f17662a = i11 - 1;
                this.f17663b = i12 - i10;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m19421b(int i10) {
            this.f17662a++;
            this.f17663b += i10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends RuntimeException {
        public b(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends RuntimeException {
        public c(int i10, int i11, int i12, int i13) {
            super("Pool hard cap violation? Hard cap = " + i10 + " Used size = " + i11 + " Free size = " + i12 + " Request size = " + i13);
        }
    }

    public AbstractC4367a(InterfaceC1292d interfaceC1292d, C2496z c2496z, InterfaceC2470A interfaceC2470A) {
        this.f17652a = getClass();
        this.f17653b = (InterfaceC1292d) AbstractC0924k.m3502g(interfaceC1292d);
        C2496z c2496z2 = (C2496z) AbstractC0924k.m3502g(c2496z);
        this.f17654c = c2496z2;
        this.f17660i = (InterfaceC2470A) AbstractC0924k.m3502g(interfaceC2470A);
        this.f17655d = new SparseArray();
        if (c2496z2.f8776f) {
            m19404s();
        } else {
            m19405w(new SparseIntArray(0));
        }
        this.f17656e = AbstractC0926m.m3508b();
        this.f17659h = new a();
        this.f17658g = new a();
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m19401j() {
        try {
            AbstractC0924k.m3504i(!m19416u() || this.f17659h.f17663b == 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m19402k(SparseIntArray sparseIntArray) {
        this.f17655d.clear();
        for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
            int iKeyAt = sparseIntArray.keyAt(i10);
            this.f17655d.put(iKeyAt, new C4368b(mo19413q(iKeyAt), sparseIntArray.valueAt(i10), 0, this.f17654c.f8776f));
        }
    }

    /* JADX INFO: renamed from: n */
    private synchronized C4368b m19403n(int i10) {
        return (C4368b) this.f17655d.get(i10);
    }

    /* JADX INFO: renamed from: s */
    private synchronized void m19404s() {
        try {
            SparseIntArray sparseIntArray = this.f17654c.f8773c;
            if (sparseIntArray != null) {
                m19402k(sparseIntArray);
                this.f17657f = false;
            } else {
                this.f17657f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    private synchronized void m19405w(SparseIntArray sparseIntArray) {
        try {
            AbstractC0924k.m3502g(sparseIntArray);
            this.f17655d.clear();
            SparseIntArray sparseIntArray2 = this.f17654c.f8773c;
            if (sparseIntArray2 != null) {
                for (int i10 = 0; i10 < sparseIntArray2.size(); i10++) {
                    int iKeyAt = sparseIntArray2.keyAt(i10);
                    this.f17655d.put(iKeyAt, new C4368b(mo19413q(iKeyAt), sparseIntArray2.valueAt(i10), sparseIntArray.get(iKeyAt, 0), this.f17654c.f8776f));
                }
                this.f17657f = false;
            } else {
                this.f17657f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m19406x() {
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3974y(this.f17652a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f17658g.f17662a), Integer.valueOf(this.f17658g.f17663b), Integer.valueOf(this.f17659h.f17662a), Integer.valueOf(this.f17659h.f17663b));
        }
    }

    /* JADX INFO: renamed from: A */
    synchronized void m19407A() {
        if (m19416u()) {
            m19419z(this.f17654c.f8772b);
        }
    }

    @Override // p134L1.InterfaceC1294f, p146M1.InterfaceC1467h
    /* JADX INFO: renamed from: a */
    public void mo4003a(Object obj) {
        AbstractC0924k.m3502g(obj);
        int iMo19412p = mo19412p(obj);
        int iMo19413q = mo19413q(iMo19412p);
        synchronized (this) {
            try {
                C4368b c4368bM19403n = m19403n(iMo19412p);
                if (!this.f17656e.remove(obj)) {
                    AbstractC1026a.m3957h(this.f17652a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iMo19412p));
                    mo19409l(obj);
                    this.f17660i.mo9527e(iMo19413q);
                } else if (c4368bM19403n == null || c4368bM19403n.m19427f() || m19416u() || !mo19417v(obj)) {
                    if (c4368bM19403n != null) {
                        c4368bM19403n.m19423b();
                    }
                    if (AbstractC1026a.m3969t(2)) {
                        AbstractC1026a.m3972w(this.f17652a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iMo19412p));
                    }
                    mo19409l(obj);
                    this.f17658g.m19420a(iMo19413q);
                    this.f17660i.mo9527e(iMo19413q);
                } else {
                    c4368bM19403n.m19429h(obj);
                    this.f17659h.m19421b(iMo19413q);
                    this.f17658g.m19420a(iMo19413q);
                    this.f17660i.mo9529g(iMo19413q);
                    if (AbstractC1026a.m3969t(2)) {
                        AbstractC1026a.m3972w(this.f17652a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iMo19412p));
                    }
                }
                m19406x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p134L1.InterfaceC1294f
    public Object get(int i10) throws Throwable {
        Object objMo19397h;
        Object objMo19414r;
        m19401j();
        int iMo19411o = mo19411o(i10);
        synchronized (this) {
            try {
                C4368b c4368bM19410m = m19410m(iMo19411o);
                if (c4368bM19410m != null && (objMo19414r = mo19414r(c4368bM19410m)) != null) {
                    AbstractC0924k.m3504i(this.f17656e.add(objMo19414r));
                    int iMo19412p = mo19412p(objMo19414r);
                    int iMo19413q = mo19413q(iMo19412p);
                    this.f17658g.m19421b(iMo19413q);
                    this.f17659h.m19420a(iMo19413q);
                    this.f17660i.mo9524b(iMo19413q);
                    m19406x();
                    if (AbstractC1026a.m3969t(2)) {
                        AbstractC1026a.m3972w(this.f17652a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objMo19414r)), Integer.valueOf(iMo19412p));
                    }
                    return objMo19414r;
                }
                int iMo19413q2 = mo19413q(iMo19411o);
                if (!m19408i(iMo19413q2)) {
                    throw new c(this.f17654c.f8771a, this.f17658g.f17663b, this.f17659h.f17663b, iMo19413q2);
                }
                this.f17658g.m19421b(iMo19413q2);
                if (c4368bM19410m != null) {
                    c4368bM19410m.m19426e();
                }
                try {
                    objMo19397h = mo19397h(iMo19411o);
                } catch (Throwable th) {
                    synchronized (this) {
                        try {
                            this.f17658g.m19420a(iMo19413q2);
                            C4368b c4368bM19410m2 = m19410m(iMo19411o);
                            if (c4368bM19410m2 != null) {
                                c4368bM19410m2.m19423b();
                            }
                            AbstractC0929p.m3516c(th);
                            objMo19397h = null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                synchronized (this) {
                    try {
                        AbstractC0924k.m3504i(this.f17656e.add(objMo19397h));
                        m19407A();
                        this.f17660i.mo9523a(iMo19413q2);
                        m19406x();
                        if (AbstractC1026a.m3969t(2)) {
                            AbstractC1026a.m3972w(this.f17652a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objMo19397h)), Integer.valueOf(iMo19411o));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return objMo19397h;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    protected abstract Object mo19397h(int i10);

    /* JADX INFO: renamed from: i */
    synchronized boolean m19408i(int i10) {
        if (this.f17661j) {
            return true;
        }
        C2496z c2496z = this.f17654c;
        int i11 = c2496z.f8771a;
        int i12 = this.f17658g.f17663b;
        if (i10 > i11 - i12) {
            this.f17660i.mo9528f();
            return false;
        }
        int i13 = c2496z.f8772b;
        if (i10 > i13 - (i12 + this.f17659h.f17663b)) {
            m19419z(i13 - i10);
        }
        if (i10 <= i11 - (this.f17658g.f17663b + this.f17659h.f17663b)) {
            return true;
        }
        this.f17660i.mo9528f();
        return false;
    }

    /* JADX INFO: renamed from: l */
    protected abstract void mo19409l(Object obj);

    /* JADX INFO: renamed from: m */
    synchronized C4368b m19410m(int i10) {
        try {
            C4368b c4368b = (C4368b) this.f17655d.get(i10);
            if (c4368b == null && this.f17657f) {
                if (AbstractC1026a.m3969t(2)) {
                    AbstractC1026a.m3971v(this.f17652a, "creating new bucket %s", Integer.valueOf(i10));
                }
                C4368b c4368bMo19418y = mo19418y(i10);
                this.f17655d.put(i10, c4368bMo19418y);
                return c4368bMo19418y;
            }
            return c4368b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    protected abstract int mo19411o(int i10);

    /* JADX INFO: renamed from: p */
    protected abstract int mo19412p(Object obj);

    /* JADX INFO: renamed from: q */
    protected abstract int mo19413q(int i10);

    /* JADX INFO: renamed from: r */
    protected synchronized Object mo19414r(C4368b c4368b) {
        return c4368b.m19424c();
    }

    /* JADX INFO: renamed from: t */
    protected void m19415t() {
        this.f17653b.mo4851a(this);
        this.f17660i.mo9525c(this);
    }

    /* JADX INFO: renamed from: u */
    synchronized boolean m19416u() {
        boolean z10;
        z10 = this.f17658g.f17663b + this.f17659h.f17663b > this.f17654c.f8772b;
        if (z10) {
            this.f17660i.mo9526d();
        }
        return z10;
    }

    /* JADX INFO: renamed from: v */
    protected boolean mo19417v(Object obj) {
        AbstractC0924k.m3502g(obj);
        return true;
    }

    /* JADX INFO: renamed from: y */
    C4368b mo19418y(int i10) {
        return new C4368b(mo19413q(i10), Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, this.f17654c.f8776f);
    }

    /* JADX INFO: renamed from: z */
    synchronized void m19419z(int i10) {
        try {
            int i11 = this.f17658g.f17663b;
            int i12 = this.f17659h.f17663b;
            int iMin = Math.min((i11 + i12) - i10, i12);
            if (iMin <= 0) {
                return;
            }
            if (AbstractC1026a.m3969t(2)) {
                AbstractC1026a.m3973x(this.f17652a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i10), Integer.valueOf(this.f17658g.f17663b + this.f17659h.f17663b), Integer.valueOf(iMin));
            }
            m19406x();
            for (int i13 = 0; i13 < this.f17655d.size() && iMin > 0; i13++) {
                C4368b c4368b = (C4368b) AbstractC0924k.m3502g((C4368b) this.f17655d.valueAt(i13));
                while (iMin > 0) {
                    Object objMo19428g = c4368b.mo19428g();
                    if (objMo19428g == null) {
                        break;
                    }
                    mo19409l(objMo19428g);
                    int i14 = c4368b.f17664a;
                    iMin -= i14;
                    this.f17659h.m19420a(i14);
                }
            }
            m19406x();
            if (AbstractC1026a.m3969t(2)) {
                AbstractC1026a.m3972w(this.f17652a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i10), Integer.valueOf(this.f17658g.f17663b + this.f17659h.f17663b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public AbstractC4367a(InterfaceC1292d interfaceC1292d, C2496z c2496z, InterfaceC2470A interfaceC2470A, boolean z10) {
        this(interfaceC1292d, c2496z, interfaceC2470A);
        this.f17661j = z10;
    }
}
