package io.sentry;

/* JADX INFO: renamed from: io.sentry.e4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7415e4 {

    /* JADX INFO: renamed from: a */
    private final Boolean f29089a;

    /* JADX INFO: renamed from: b */
    private final Double f29090b;

    /* JADX INFO: renamed from: c */
    private final Double f29091c;

    /* JADX INFO: renamed from: d */
    private final Boolean f29092d;

    /* JADX INFO: renamed from: e */
    private final Double f29093e;

    public C7415e4(Boolean bool) {
        this(bool, null);
    }

    /* JADX INFO: renamed from: a */
    public Double m32123a() {
        return this.f29093e;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m32124b() {
        return this.f29092d;
    }

    /* JADX INFO: renamed from: c */
    public Double m32125c() {
        return this.f29091c;
    }

    /* JADX INFO: renamed from: d */
    public Double m32126d() {
        return this.f29090b;
    }

    /* JADX INFO: renamed from: e */
    public Boolean m32127e() {
        return this.f29089a;
    }

    public C7415e4(Boolean bool, Double d10) {
        this(bool, d10, null, Boolean.FALSE, null);
    }

    public C7415e4(Boolean bool, Double d10, Double d11) {
        this(bool, d10, d11, Boolean.FALSE, null);
    }

    public C7415e4(Boolean bool, Double d10, Boolean bool2, Double d11) {
        this(bool, d10, null, bool2, d11);
    }

    public C7415e4(Boolean bool, Double d10, Double d11, Boolean bool2, Double d12) {
        this.f29089a = bool;
        this.f29090b = d10;
        this.f29091c = d11;
        this.f29092d = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f29093e = d12;
    }
}
