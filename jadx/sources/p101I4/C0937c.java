package p101I4;

import java.util.Set;

/* JADX INFO: renamed from: I4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0937c extends AbstractC0940f.b {

    /* JADX INFO: renamed from: a */
    private final long f2948a;

    /* JADX INFO: renamed from: b */
    private final long f2949b;

    /* JADX INFO: renamed from: c */
    private final Set f2950c;

    /* JADX INFO: renamed from: I4.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0940f.b.a {

        /* JADX INFO: renamed from: a */
        private Long f2951a;

        /* JADX INFO: renamed from: b */
        private Long f2952b;

        /* JADX INFO: renamed from: c */
        private Set f2953c;

        b() {
        }

        @Override // p101I4.AbstractC0940f.b.a
        /* JADX INFO: renamed from: a */
        public AbstractC0940f.b mo3542a() {
            String str = "";
            if (this.f2951a == null) {
                str = " delta";
            }
            if (this.f2952b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f2953c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C0937c(this.f2951a.longValue(), this.f2952b.longValue(), this.f2953c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p101I4.AbstractC0940f.b.a
        /* JADX INFO: renamed from: b */
        public AbstractC0940f.b.a mo3543b(long j10) {
            this.f2951a = Long.valueOf(j10);
            return this;
        }

        @Override // p101I4.AbstractC0940f.b.a
        /* JADX INFO: renamed from: c */
        public AbstractC0940f.b.a mo3544c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f2953c = set;
            return this;
        }

        @Override // p101I4.AbstractC0940f.b.a
        /* JADX INFO: renamed from: d */
        public AbstractC0940f.b.a mo3545d(long j10) {
            this.f2952b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p101I4.AbstractC0940f.b
    /* JADX INFO: renamed from: b */
    long mo3539b() {
        return this.f2948a;
    }

    @Override // p101I4.AbstractC0940f.b
    /* JADX INFO: renamed from: c */
    Set mo3540c() {
        return this.f2950c;
    }

    @Override // p101I4.AbstractC0940f.b
    /* JADX INFO: renamed from: d */
    long mo3541d() {
        return this.f2949b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0940f.b) {
            AbstractC0940f.b bVar = (AbstractC0940f.b) obj;
            if (this.f2948a == bVar.mo3539b() && this.f2949b == bVar.mo3541d() && this.f2950c.equals(bVar.mo3540c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f2948a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f2949b;
        return this.f2950c.hashCode() ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f2948a + ", maxAllowedDelay=" + this.f2949b + ", flags=" + this.f2950c + "}";
    }

    private C0937c(long j10, long j11, Set set) {
        this.f2948a = j10;
        this.f2949b = j11;
        this.f2950c = set;
    }
}
