package io.sentry;

/* JADX INFO: renamed from: io.sentry.o2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7523o2 implements Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC7523o2 abstractC7523o2) {
        return Long.valueOf(mo31898f()).compareTo(Long.valueOf(abstractC7523o2.mo31898f()));
    }

    /* JADX INFO: renamed from: b */
    public long mo32505b(AbstractC7523o2 abstractC7523o2) {
        return mo31898f() - abstractC7523o2.mo31898f();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m32506c(AbstractC7523o2 abstractC7523o2) {
        return mo32505b(abstractC7523o2) > 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m32507d(AbstractC7523o2 abstractC7523o2) {
        return mo32505b(abstractC7523o2) < 0;
    }

    /* JADX INFO: renamed from: e */
    public long mo32508e(AbstractC7523o2 abstractC7523o2) {
        return (abstractC7523o2 == null || compareTo(abstractC7523o2) >= 0) ? mo31898f() : abstractC7523o2.mo31898f();
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo31898f();
}
