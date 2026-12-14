package p113J4;

import p017B4.AbstractC0159i;
import p017B4.AbstractC0165o;

/* JADX INFO: renamed from: J4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C1060b extends AbstractC1069k {

    /* JADX INFO: renamed from: a */
    private final long f3454a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0165o f3455b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0159i f3456c;

    C1060b(long j10, AbstractC0165o abstractC0165o, AbstractC0159i abstractC0159i) {
        this.f3454a = j10;
        if (abstractC0165o == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f3455b = abstractC0165o;
        if (abstractC0159i == null) {
            throw new NullPointerException("Null event");
        }
        this.f3456c = abstractC0159i;
    }

    @Override // p113J4.AbstractC1069k
    /* JADX INFO: renamed from: b */
    public AbstractC0159i mo4096b() {
        return this.f3456c;
    }

    @Override // p113J4.AbstractC1069k
    /* JADX INFO: renamed from: c */
    public long mo4097c() {
        return this.f3454a;
    }

    @Override // p113J4.AbstractC1069k
    /* JADX INFO: renamed from: d */
    public AbstractC0165o mo4098d() {
        return this.f3455b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1069k) {
            AbstractC1069k abstractC1069k = (AbstractC1069k) obj;
            if (this.f3454a == abstractC1069k.mo4097c() && this.f3455b.equals(abstractC1069k.mo4098d()) && this.f3456c.equals(abstractC1069k.mo4096b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f3454a;
        return this.f3456c.hashCode() ^ ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f3455b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f3454a + ", transportContext=" + this.f3455b + ", event=" + this.f3456c + "}";
    }
}
