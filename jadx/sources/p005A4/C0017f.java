package p005A4;

import java.util.Arrays;

/* JADX INFO: renamed from: A4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0017f extends AbstractC0023l {

    /* JADX INFO: renamed from: a */
    private final long f132a;

    /* JADX INFO: renamed from: b */
    private final Integer f133b;

    /* JADX INFO: renamed from: c */
    private final long f134c;

    /* JADX INFO: renamed from: d */
    private final byte[] f135d;

    /* JADX INFO: renamed from: e */
    private final String f136e;

    /* JADX INFO: renamed from: f */
    private final long f137f;

    /* JADX INFO: renamed from: g */
    private final AbstractC0026o f138g;

    /* JADX INFO: renamed from: A4.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0023l.a {

        /* JADX INFO: renamed from: a */
        private Long f139a;

        /* JADX INFO: renamed from: b */
        private Integer f140b;

        /* JADX INFO: renamed from: c */
        private Long f141c;

        /* JADX INFO: renamed from: d */
        private byte[] f142d;

        /* JADX INFO: renamed from: e */
        private String f143e;

        /* JADX INFO: renamed from: f */
        private Long f144f;

        /* JADX INFO: renamed from: g */
        private AbstractC0026o f145g;

        b() {
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: a */
        public AbstractC0023l mo67a() {
            String str = "";
            if (this.f139a == null) {
                str = " eventTimeMs";
            }
            if (this.f141c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f144f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new C0017f(this.f139a.longValue(), this.f140b, this.f141c.longValue(), this.f142d, this.f143e, this.f144f.longValue(), this.f145g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: b */
        public AbstractC0023l.a mo68b(Integer num) {
            this.f140b = num;
            return this;
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: c */
        public AbstractC0023l.a mo69c(long j10) {
            this.f139a = Long.valueOf(j10);
            return this;
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: d */
        public AbstractC0023l.a mo70d(long j10) {
            this.f141c = Long.valueOf(j10);
            return this;
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: e */
        public AbstractC0023l.a mo71e(AbstractC0026o abstractC0026o) {
            this.f145g = abstractC0026o;
            return this;
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: f */
        AbstractC0023l.a mo72f(byte[] bArr) {
            this.f142d = bArr;
            return this;
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: g */
        AbstractC0023l.a mo73g(String str) {
            this.f143e = str;
            return this;
        }

        @Override // p005A4.AbstractC0023l.a
        /* JADX INFO: renamed from: h */
        public AbstractC0023l.a mo74h(long j10) {
            this.f144f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: b */
    public Integer mo60b() {
        return this.f133b;
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: c */
    public long mo61c() {
        return this.f132a;
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: d */
    public long mo62d() {
        return this.f134c;
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: e */
    public AbstractC0026o mo63e() {
        return this.f138g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        AbstractC0026o abstractC0026o;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0023l) {
            AbstractC0023l abstractC0023l = (AbstractC0023l) obj;
            if (this.f132a == abstractC0023l.mo61c() && ((num = this.f133b) != null ? num.equals(abstractC0023l.mo60b()) : abstractC0023l.mo60b() == null) && this.f134c == abstractC0023l.mo62d()) {
                if (Arrays.equals(this.f135d, abstractC0023l instanceof C0017f ? ((C0017f) abstractC0023l).f135d : abstractC0023l.mo64f()) && ((str = this.f136e) != null ? str.equals(abstractC0023l.mo65g()) : abstractC0023l.mo65g() == null) && this.f137f == abstractC0023l.mo66h() && ((abstractC0026o = this.f138g) != null ? abstractC0026o.equals(abstractC0023l.mo63e()) : abstractC0023l.mo63e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: f */
    public byte[] mo64f() {
        return this.f135d;
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: g */
    public String mo65g() {
        return this.f136e;
    }

    @Override // p005A4.AbstractC0023l
    /* JADX INFO: renamed from: h */
    public long mo66h() {
        return this.f137f;
    }

    public int hashCode() {
        long j10 = this.f132a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f133b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f134c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f135d)) * 1000003;
        String str = this.f136e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f137f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        AbstractC0026o abstractC0026o = this.f138g;
        return i11 ^ (abstractC0026o != null ? abstractC0026o.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f132a + ", eventCode=" + this.f133b + ", eventUptimeMs=" + this.f134c + ", sourceExtension=" + Arrays.toString(this.f135d) + ", sourceExtensionJsonProto3=" + this.f136e + ", timezoneOffsetSeconds=" + this.f137f + ", networkConnectionInfo=" + this.f138g + "}";
    }

    private C0017f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, AbstractC0026o abstractC0026o) {
        this.f132a = j10;
        this.f133b = num;
        this.f134c = j11;
        this.f135d = bArr;
        this.f136e = str;
        this.f137f = j12;
        this.f138g = abstractC0026o;
    }
}
