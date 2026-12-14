package p576v;

import java.util.ArrayList;
import p564u.C9079f;

/* JADX INFO: renamed from: v.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C9191m {

    /* JADX INFO: renamed from: h */
    public static int f34480h;

    /* JADX INFO: renamed from: c */
    AbstractC9194p f34483c;

    /* JADX INFO: renamed from: d */
    AbstractC9194p f34484d;

    /* JADX INFO: renamed from: f */
    int f34486f;

    /* JADX INFO: renamed from: g */
    int f34487g;

    /* JADX INFO: renamed from: a */
    public int f34481a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f34482b = false;

    /* JADX INFO: renamed from: e */
    ArrayList f34485e = new ArrayList();

    public C9191m(AbstractC9194p abstractC9194p, int i10) {
        this.f34483c = null;
        this.f34484d = null;
        int i11 = f34480h;
        this.f34486f = i11;
        f34480h = i11 + 1;
        this.f34483c = abstractC9194p;
        this.f34484d = abstractC9194p;
        this.f34487g = i10;
    }

    /* JADX INFO: renamed from: c */
    private long m39465c(C9184f c9184f, long j10) {
        AbstractC9194p abstractC9194p = c9184f.f34456d;
        if (abstractC9194p instanceof C9189k) {
            return j10;
        }
        int size = c9184f.f34463k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC9182d interfaceC9182d = (InterfaceC9182d) c9184f.f34463k.get(i10);
            if (interfaceC9182d instanceof C9184f) {
                C9184f c9184f2 = (C9184f) interfaceC9182d;
                if (c9184f2.f34456d != abstractC9194p) {
                    jMin = Math.min(jMin, m39465c(c9184f2, ((long) c9184f2.f34458f) + j10));
                }
            }
        }
        if (c9184f != abstractC9194p.f34514i) {
            return jMin;
        }
        long jMo39429j = j10 - abstractC9194p.mo39429j();
        return Math.min(Math.min(jMin, m39465c(abstractC9194p.f34513h, jMo39429j)), jMo39429j - ((long) abstractC9194p.f34513h.f34458f));
    }

    /* JADX INFO: renamed from: d */
    private long m39466d(C9184f c9184f, long j10) {
        AbstractC9194p abstractC9194p = c9184f.f34456d;
        if (abstractC9194p instanceof C9189k) {
            return j10;
        }
        int size = c9184f.f34463k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC9182d interfaceC9182d = (InterfaceC9182d) c9184f.f34463k.get(i10);
            if (interfaceC9182d instanceof C9184f) {
                C9184f c9184f2 = (C9184f) interfaceC9182d;
                if (c9184f2.f34456d != abstractC9194p) {
                    jMax = Math.max(jMax, m39466d(c9184f2, ((long) c9184f2.f34458f) + j10));
                }
            }
        }
        if (c9184f != abstractC9194p.f34513h) {
            return jMax;
        }
        long jMo39429j = j10 + abstractC9194p.mo39429j();
        return Math.max(Math.max(jMax, m39466d(abstractC9194p.f34514i, jMo39429j)), jMo39429j - ((long) abstractC9194p.f34514i.f34458f));
    }

    /* JADX INFO: renamed from: a */
    public void m39467a(AbstractC9194p abstractC9194p) {
        this.f34485e.add(abstractC9194p);
        this.f34484d = abstractC9194p;
    }

    /* JADX INFO: renamed from: b */
    public long m39468b(C9079f c9079f, int i10) {
        AbstractC9194p abstractC9194p = this.f34483c;
        if (abstractC9194p instanceof C9181c) {
            if (((C9181c) abstractC9194p).f34511f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(abstractC9194p instanceof C9190l)) {
                return 0L;
            }
        } else if (!(abstractC9194p instanceof C9192n)) {
            return 0L;
        }
        C9184f c9184f = (i10 == 0 ? c9079f.f34045e : c9079f.f34047f).f34513h;
        C9184f c9184f2 = (i10 == 0 ? c9079f.f34045e : c9079f.f34047f).f34514i;
        boolean zContains = abstractC9194p.f34513h.f34464l.contains(c9184f);
        boolean zContains2 = this.f34483c.f34514i.f34464l.contains(c9184f2);
        long jMo39429j = this.f34483c.mo39429j();
        if (!zContains || !zContains2) {
            if (zContains) {
                C9184f c9184f3 = this.f34483c.f34513h;
                return Math.max(m39466d(c9184f3, c9184f3.f34458f), ((long) this.f34483c.f34513h.f34458f) + jMo39429j);
            }
            if (!zContains2) {
                AbstractC9194p abstractC9194p2 = this.f34483c;
                return (((long) abstractC9194p2.f34513h.f34458f) + abstractC9194p2.mo39429j()) - ((long) this.f34483c.f34514i.f34458f);
            }
            C9184f c9184f4 = this.f34483c.f34514i;
            return Math.max(-m39465c(c9184f4, c9184f4.f34458f), ((long) (-this.f34483c.f34514i.f34458f)) + jMo39429j);
        }
        long jM39466d = m39466d(this.f34483c.f34513h, 0L);
        long jM39465c = m39465c(this.f34483c.f34514i, 0L);
        long j10 = jM39466d - jMo39429j;
        AbstractC9194p abstractC9194p3 = this.f34483c;
        int i11 = abstractC9194p3.f34514i.f34458f;
        if (j10 >= (-i11)) {
            j10 += (long) i11;
        }
        int i12 = abstractC9194p3.f34513h.f34458f;
        long j11 = ((-jM39465c) - jMo39429j) - ((long) i12);
        if (j11 >= i12) {
            j11 -= (long) i12;
        }
        float fM38958q = abstractC9194p3.f34507b.m38958q(i10);
        float f10 = fM38958q > 0.0f ? (long) ((j11 / fM38958q) + (j10 / (1.0f - fM38958q))) : 0L;
        long j12 = ((long) ((f10 * fM38958q) + 0.5f)) + jMo39429j + ((long) ((f10 * (1.0f - fM38958q)) + 0.5f));
        AbstractC9194p abstractC9194p4 = this.f34483c;
        return (((long) abstractC9194p4.f34513h.f34458f) + j12) - ((long) abstractC9194p4.f34514i.f34458f);
    }
}
