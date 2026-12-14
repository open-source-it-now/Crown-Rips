package p017B4;

import java.util.Map;

/* JADX INFO: renamed from: B4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0152b extends AbstractC0159i {

    /* JADX INFO: renamed from: a */
    private final String f563a;

    /* JADX INFO: renamed from: b */
    private final Integer f564b;

    /* JADX INFO: renamed from: c */
    private final C0158h f565c;

    /* JADX INFO: renamed from: d */
    private final long f566d;

    /* JADX INFO: renamed from: e */
    private final long f567e;

    /* JADX INFO: renamed from: f */
    private final Map f568f;

    /* JADX INFO: renamed from: B4.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0159i.a {

        /* JADX INFO: renamed from: a */
        private String f569a;

        /* JADX INFO: renamed from: b */
        private Integer f570b;

        /* JADX INFO: renamed from: c */
        private C0158h f571c;

        /* JADX INFO: renamed from: d */
        private Long f572d;

        /* JADX INFO: renamed from: e */
        private Long f573e;

        /* JADX INFO: renamed from: f */
        private Map f574f;

        b() {
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: d */
        public AbstractC0159i mo631d() {
            String str = "";
            if (this.f569a == null) {
                str = " transportName";
            }
            if (this.f571c == null) {
                str = str + " encodedPayload";
            }
            if (this.f572d == null) {
                str = str + " eventMillis";
            }
            if (this.f573e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f574f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new C0152b(this.f569a, this.f570b, this.f571c, this.f572d.longValue(), this.f573e.longValue(), this.f574f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: e */
        protected Map mo632e() {
            Map map = this.f574f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: f */
        protected AbstractC0159i.a mo633f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f574f = map;
            return this;
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: g */
        public AbstractC0159i.a mo634g(Integer num) {
            this.f570b = num;
            return this;
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: h */
        public AbstractC0159i.a mo635h(C0158h c0158h) {
            if (c0158h == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f571c = c0158h;
            return this;
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: i */
        public AbstractC0159i.a mo636i(long j10) {
            this.f572d = Long.valueOf(j10);
            return this;
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: j */
        public AbstractC0159i.a mo637j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f569a = str;
            return this;
        }

        @Override // p017B4.AbstractC0159i.a
        /* JADX INFO: renamed from: k */
        public AbstractC0159i.a mo638k(long j10) {
            this.f573e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p017B4.AbstractC0159i
    /* JADX INFO: renamed from: c */
    protected Map mo625c() {
        return this.f568f;
    }

    @Override // p017B4.AbstractC0159i
    /* JADX INFO: renamed from: d */
    public Integer mo626d() {
        return this.f564b;
    }

    @Override // p017B4.AbstractC0159i
    /* JADX INFO: renamed from: e */
    public C0158h mo627e() {
        return this.f565c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0159i) {
            AbstractC0159i abstractC0159i = (AbstractC0159i) obj;
            if (this.f563a.equals(abstractC0159i.mo629j()) && ((num = this.f564b) != null ? num.equals(abstractC0159i.mo626d()) : abstractC0159i.mo626d() == null) && this.f565c.equals(abstractC0159i.mo627e()) && this.f566d == abstractC0159i.mo628f() && this.f567e == abstractC0159i.mo630k() && this.f568f.equals(abstractC0159i.mo625c())) {
                return true;
            }
        }
        return false;
    }

    @Override // p017B4.AbstractC0159i
    /* JADX INFO: renamed from: f */
    public long mo628f() {
        return this.f566d;
    }

    public int hashCode() {
        int iHashCode = (this.f563a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f564b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f565c.hashCode()) * 1000003;
        long j10 = this.f566d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f567e;
        return this.f568f.hashCode() ^ ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003);
    }

    @Override // p017B4.AbstractC0159i
    /* JADX INFO: renamed from: j */
    public String mo629j() {
        return this.f563a;
    }

    @Override // p017B4.AbstractC0159i
    /* JADX INFO: renamed from: k */
    public long mo630k() {
        return this.f567e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f563a + ", code=" + this.f564b + ", encodedPayload=" + this.f565c + ", eventMillis=" + this.f566d + ", uptimeMillis=" + this.f567e + ", autoMetadata=" + this.f568f + "}";
    }

    private C0152b(String str, Integer num, C0158h c0158h, long j10, long j11, Map map) {
        this.f563a = str;
        this.f564b = num;
        this.f565c = c0158h;
        this.f566d = j10;
        this.f567e = j11;
        this.f568f = map;
    }
}
