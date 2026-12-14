package io.sentry;

import java.util.Date;

/* JADX INFO: renamed from: io.sentry.o3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7524o3 extends AbstractC7523o2 {

    /* JADX INFO: renamed from: a */
    private final Date f29308a;

    /* JADX INFO: renamed from: b */
    private final long f29309b;

    public C7524o3() {
        this(AbstractC7487l.m32407d(), System.nanoTime());
    }

    /* JADX INFO: renamed from: h */
    private long m32509h(C7524o3 c7524o3, C7524o3 c7524o4) {
        return c7524o3.mo31898f() + (c7524o4.f29309b - c7524o3.f29309b);
    }

    @Override // io.sentry.AbstractC7523o2, java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public int compareTo(AbstractC7523o2 abstractC7523o2) {
        if (!(abstractC7523o2 instanceof C7524o3)) {
            return super.compareTo(abstractC7523o2);
        }
        C7524o3 c7524o3 = (C7524o3) abstractC7523o2;
        long time = this.f29308a.getTime();
        long time2 = c7524o3.f29308a.getTime();
        return time == time2 ? Long.valueOf(this.f29309b).compareTo(Long.valueOf(c7524o3.f29309b)) : Long.valueOf(time).compareTo(Long.valueOf(time2));
    }

    @Override // io.sentry.AbstractC7523o2
    /* JADX INFO: renamed from: b */
    public long mo32505b(AbstractC7523o2 abstractC7523o2) {
        return abstractC7523o2 instanceof C7524o3 ? this.f29309b - ((C7524o3) abstractC7523o2).f29309b : super.mo32505b(abstractC7523o2);
    }

    @Override // io.sentry.AbstractC7523o2
    /* JADX INFO: renamed from: e */
    public long mo32508e(AbstractC7523o2 abstractC7523o2) {
        if (abstractC7523o2 == null || !(abstractC7523o2 instanceof C7524o3)) {
            return super.mo32508e(abstractC7523o2);
        }
        C7524o3 c7524o3 = (C7524o3) abstractC7523o2;
        return compareTo(abstractC7523o2) < 0 ? m32509h(this, c7524o3) : m32509h(c7524o3, this);
    }

    @Override // io.sentry.AbstractC7523o2
    /* JADX INFO: renamed from: f */
    public long mo31898f() {
        return AbstractC7487l.m32404a(this.f29308a);
    }

    public C7524o3(Date date, long j10) {
        this.f29308a = date;
        this.f29309b = j10;
    }
}
