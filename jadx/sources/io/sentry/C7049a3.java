package io.sentry;

/* JADX INFO: renamed from: io.sentry.a3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7049a3 {

    /* JADX INFO: renamed from: a */
    private boolean f27816a = false;

    /* JADX INFO: renamed from: b */
    private boolean f27817b = true;

    /* JADX INFO: renamed from: c */
    private boolean f27818c = false;

    /* JADX INFO: renamed from: d */
    private boolean f27819d = true;

    /* JADX INFO: renamed from: e */
    private boolean f27820e = true;

    /* JADX INFO: renamed from: f */
    private boolean f27821f = true;

    /* JADX INFO: renamed from: g */
    private CharSequence f27822g = "Report a Bug";

    /* JADX INFO: renamed from: h */
    private CharSequence f27823h = "Send Bug Report";

    /* JADX INFO: renamed from: i */
    private CharSequence f27824i = "Cancel";

    /* JADX INFO: renamed from: j */
    private CharSequence f27825j = "Name";

    /* JADX INFO: renamed from: k */
    private CharSequence f27826k = "Your Name";

    /* JADX INFO: renamed from: l */
    private CharSequence f27827l = "Email";

    /* JADX INFO: renamed from: m */
    private CharSequence f27828m = "your.email@example.org";

    /* JADX INFO: renamed from: n */
    private CharSequence f27829n = " (Required)";

    /* JADX INFO: renamed from: o */
    private CharSequence f27830o = "Description";

    /* JADX INFO: renamed from: p */
    private CharSequence f27831p = "What's the bug? What did you expect?";

    /* JADX INFO: renamed from: q */
    private CharSequence f27832q = "Thank you for your report!";

    /* JADX INFO: renamed from: r */
    private a f27833r;

    /* JADX INFO: renamed from: io.sentry.a3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
    }

    public C7049a3(a aVar) {
        this.f27833r = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m30835a() {
        return this.f27818c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m30836b() {
        return this.f27816a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m30837c() {
        return this.f27821f;
    }

    /* JADX INFO: renamed from: d */
    public boolean m30838d() {
        return this.f27819d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m30839e() {
        return this.f27817b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m30840f() {
        return this.f27820e;
    }

    /* JADX INFO: renamed from: g */
    public void m30841g(a aVar) {
        this.f27833r = aVar;
    }

    /* JADX INFO: renamed from: h */
    public void m30842h(boolean z10) {
        this.f27818c = z10;
    }

    /* JADX INFO: renamed from: i */
    public void m30843i(boolean z10) {
        this.f27816a = z10;
    }

    /* JADX INFO: renamed from: j */
    public void m30844j(boolean z10) {
        this.f27821f = z10;
    }

    /* JADX INFO: renamed from: k */
    public void m30845k(boolean z10) {
        this.f27819d = z10;
    }

    /* JADX INFO: renamed from: l */
    public void m30846l(boolean z10) {
        this.f27817b = z10;
    }

    /* JADX INFO: renamed from: m */
    public void m30847m(boolean z10) {
        this.f27820e = z10;
    }

    public String toString() {
        return "SentryFeedbackOptions{isNameRequired=" + this.f27816a + ", showName=" + this.f27817b + ", isEmailRequired=" + this.f27818c + ", showEmail=" + this.f27819d + ", useSentryUser=" + this.f27820e + ", showBranding=" + this.f27821f + ", formTitle='" + ((Object) this.f27822g) + "', submitButtonLabel='" + ((Object) this.f27823h) + "', cancelButtonLabel='" + ((Object) this.f27824i) + "', nameLabel='" + ((Object) this.f27825j) + "', namePlaceholder='" + ((Object) this.f27826k) + "', emailLabel='" + ((Object) this.f27827l) + "', emailPlaceholder='" + ((Object) this.f27828m) + "', isRequiredLabel='" + ((Object) this.f27829n) + "', messageLabel='" + ((Object) this.f27830o) + "', messagePlaceholder='" + ((Object) this.f27831p) + "'}";
    }
}
