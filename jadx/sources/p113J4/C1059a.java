package p113J4;

/* JADX INFO: renamed from: J4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C1059a extends AbstractC1063e {

    /* JADX INFO: renamed from: b */
    private final long f3444b;

    /* JADX INFO: renamed from: c */
    private final int f3445c;

    /* JADX INFO: renamed from: d */
    private final int f3446d;

    /* JADX INFO: renamed from: e */
    private final long f3447e;

    /* JADX INFO: renamed from: f */
    private final int f3448f;

    /* JADX INFO: renamed from: J4.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC1063e.a {

        /* JADX INFO: renamed from: a */
        private Long f3449a;

        /* JADX INFO: renamed from: b */
        private Integer f3450b;

        /* JADX INFO: renamed from: c */
        private Integer f3451c;

        /* JADX INFO: renamed from: d */
        private Long f3452d;

        /* JADX INFO: renamed from: e */
        private Integer f3453e;

        b() {
        }

        @Override // p113J4.AbstractC1063e.a
        /* JADX INFO: renamed from: a */
        AbstractC1063e mo4090a() {
            String str = "";
            if (this.f3449a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f3450b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f3451c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f3452d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f3453e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C1059a(this.f3449a.longValue(), this.f3450b.intValue(), this.f3451c.intValue(), this.f3452d.longValue(), this.f3453e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p113J4.AbstractC1063e.a
        /* JADX INFO: renamed from: b */
        AbstractC1063e.a mo4091b(int i10) {
            this.f3451c = Integer.valueOf(i10);
            return this;
        }

        @Override // p113J4.AbstractC1063e.a
        /* JADX INFO: renamed from: c */
        AbstractC1063e.a mo4092c(long j10) {
            this.f3452d = Long.valueOf(j10);
            return this;
        }

        @Override // p113J4.AbstractC1063e.a
        /* JADX INFO: renamed from: d */
        AbstractC1063e.a mo4093d(int i10) {
            this.f3450b = Integer.valueOf(i10);
            return this;
        }

        @Override // p113J4.AbstractC1063e.a
        /* JADX INFO: renamed from: e */
        AbstractC1063e.a mo4094e(int i10) {
            this.f3453e = Integer.valueOf(i10);
            return this;
        }

        @Override // p113J4.AbstractC1063e.a
        /* JADX INFO: renamed from: f */
        AbstractC1063e.a mo4095f(long j10) {
            this.f3449a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p113J4.AbstractC1063e
    /* JADX INFO: renamed from: b */
    int mo4085b() {
        return this.f3446d;
    }

    @Override // p113J4.AbstractC1063e
    /* JADX INFO: renamed from: c */
    long mo4086c() {
        return this.f3447e;
    }

    @Override // p113J4.AbstractC1063e
    /* JADX INFO: renamed from: d */
    int mo4087d() {
        return this.f3445c;
    }

    @Override // p113J4.AbstractC1063e
    /* JADX INFO: renamed from: e */
    int mo4088e() {
        return this.f3448f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1063e) {
            AbstractC1063e abstractC1063e = (AbstractC1063e) obj;
            if (this.f3444b == abstractC1063e.mo4089f() && this.f3445c == abstractC1063e.mo4087d() && this.f3446d == abstractC1063e.mo4085b() && this.f3447e == abstractC1063e.mo4086c() && this.f3448f == abstractC1063e.mo4088e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p113J4.AbstractC1063e
    /* JADX INFO: renamed from: f */
    long mo4089f() {
        return this.f3444b;
    }

    public int hashCode() {
        long j10 = this.f3444b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f3445c) * 1000003) ^ this.f3446d) * 1000003;
        long j11 = this.f3447e;
        return this.f3448f ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f3444b + ", loadBatchSize=" + this.f3445c + ", criticalSectionEnterTimeoutMs=" + this.f3446d + ", eventCleanUpAge=" + this.f3447e + ", maxBlobByteSizePerRow=" + this.f3448f + "}";
    }

    private C1059a(long j10, int i10, int i11, long j11, int i12) {
        this.f3444b = j10;
        this.f3445c = i10;
        this.f3446d = i11;
        this.f3447e = j11;
        this.f3448f = i12;
    }
}
