package p005A4;

import java.util.List;

/* JADX INFO: renamed from: A4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0018g extends AbstractC0024m {

    /* JADX INFO: renamed from: a */
    private final long f146a;

    /* JADX INFO: renamed from: b */
    private final long f147b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0022k f148c;

    /* JADX INFO: renamed from: d */
    private final Integer f149d;

    /* JADX INFO: renamed from: e */
    private final String f150e;

    /* JADX INFO: renamed from: f */
    private final List f151f;

    /* JADX INFO: renamed from: g */
    private final EnumC0027p f152g;

    /* JADX INFO: renamed from: A4.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0024m.a {

        /* JADX INFO: renamed from: a */
        private Long f153a;

        /* JADX INFO: renamed from: b */
        private Long f154b;

        /* JADX INFO: renamed from: c */
        private AbstractC0022k f155c;

        /* JADX INFO: renamed from: d */
        private Integer f156d;

        /* JADX INFO: renamed from: e */
        private String f157e;

        /* JADX INFO: renamed from: f */
        private List f158f;

        /* JADX INFO: renamed from: g */
        private EnumC0027p f159g;

        b() {
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: a */
        public AbstractC0024m mo82a() {
            String str = "";
            if (this.f153a == null) {
                str = " requestTimeMs";
            }
            if (this.f154b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new C0018g(this.f153a.longValue(), this.f154b.longValue(), this.f155c, this.f156d, this.f157e, this.f158f, this.f159g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: b */
        public AbstractC0024m.a mo83b(AbstractC0022k abstractC0022k) {
            this.f155c = abstractC0022k;
            return this;
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: c */
        public AbstractC0024m.a mo84c(List list) {
            this.f158f = list;
            return this;
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: d */
        AbstractC0024m.a mo85d(Integer num) {
            this.f156d = num;
            return this;
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: e */
        AbstractC0024m.a mo86e(String str) {
            this.f157e = str;
            return this;
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: f */
        public AbstractC0024m.a mo87f(EnumC0027p enumC0027p) {
            this.f159g = enumC0027p;
            return this;
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: g */
        public AbstractC0024m.a mo88g(long j10) {
            this.f153a = Long.valueOf(j10);
            return this;
        }

        @Override // p005A4.AbstractC0024m.a
        /* JADX INFO: renamed from: h */
        public AbstractC0024m.a mo89h(long j10) {
            this.f154b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: b */
    public AbstractC0022k mo75b() {
        return this.f148c;
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: c */
    public List mo76c() {
        return this.f151f;
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: d */
    public Integer mo77d() {
        return this.f149d;
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: e */
    public String mo78e() {
        return this.f150e;
    }

    public boolean equals(Object obj) {
        AbstractC0022k abstractC0022k;
        Integer num;
        String str;
        List list;
        EnumC0027p enumC0027p;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0024m) {
            AbstractC0024m abstractC0024m = (AbstractC0024m) obj;
            if (this.f146a == abstractC0024m.mo80g() && this.f147b == abstractC0024m.mo81h() && ((abstractC0022k = this.f148c) != null ? abstractC0022k.equals(abstractC0024m.mo75b()) : abstractC0024m.mo75b() == null) && ((num = this.f149d) != null ? num.equals(abstractC0024m.mo77d()) : abstractC0024m.mo77d() == null) && ((str = this.f150e) != null ? str.equals(abstractC0024m.mo78e()) : abstractC0024m.mo78e() == null) && ((list = this.f151f) != null ? list.equals(abstractC0024m.mo76c()) : abstractC0024m.mo76c() == null) && ((enumC0027p = this.f152g) != null ? enumC0027p.equals(abstractC0024m.mo79f()) : abstractC0024m.mo79f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: f */
    public EnumC0027p mo79f() {
        return this.f152g;
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: g */
    public long mo80g() {
        return this.f146a;
    }

    @Override // p005A4.AbstractC0024m
    /* JADX INFO: renamed from: h */
    public long mo81h() {
        return this.f147b;
    }

    public int hashCode() {
        long j10 = this.f146a;
        long j11 = this.f147b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        AbstractC0022k abstractC0022k = this.f148c;
        int iHashCode = (i10 ^ (abstractC0022k == null ? 0 : abstractC0022k.hashCode())) * 1000003;
        Integer num = this.f149d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f150e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f151f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        EnumC0027p enumC0027p = this.f152g;
        return iHashCode4 ^ (enumC0027p != null ? enumC0027p.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f146a + ", requestUptimeMs=" + this.f147b + ", clientInfo=" + this.f148c + ", logSource=" + this.f149d + ", logSourceName=" + this.f150e + ", logEvents=" + this.f151f + ", qosTier=" + this.f152g + "}";
    }

    private C0018g(long j10, long j11, AbstractC0022k abstractC0022k, Integer num, String str, List list, EnumC0027p enumC0027p) {
        this.f146a = j10;
        this.f147b = j11;
        this.f148c = abstractC0022k;
        this.f149d = num;
        this.f150e = str;
        this.f151f = list;
        this.f152g = enumC0027p;
    }
}
