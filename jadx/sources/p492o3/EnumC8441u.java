package p492o3;

/* JADX INFO: renamed from: o3.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8441u {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true, true),
    NATIVE_ONLY(true, true, false, false, false, true, true),
    KATANA_ONLY(false, true, false, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false, false),
    DIALOG_ONLY(false, true, true, false, true, true, true),
    DEVICE_AUTH(false, false, false, true, false, false, false);


    /* JADX INFO: renamed from: a */
    private final boolean f32058a;

    /* JADX INFO: renamed from: b */
    private final boolean f32059b;

    /* JADX INFO: renamed from: c */
    private final boolean f32060c;

    /* JADX INFO: renamed from: d */
    private final boolean f32061d;

    /* JADX INFO: renamed from: e */
    private final boolean f32062e;

    /* JADX INFO: renamed from: f */
    private final boolean f32063f;

    /* JADX INFO: renamed from: i */
    private final boolean f32064i;

    EnumC8441u(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f32058a = z10;
        this.f32059b = z11;
        this.f32060c = z12;
        this.f32061d = z13;
        this.f32062e = z14;
        this.f32063f = z15;
        this.f32064i = z16;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m36499b() {
        return this.f32062e;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m36500c() {
        return this.f32061d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m36501d() {
        return this.f32058a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m36502e() {
        return this.f32064i;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m36503f() {
        return this.f32059b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m36504h() {
        return this.f32060c;
    }
}
