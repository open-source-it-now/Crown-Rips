package io.sentry;

import io.sentry.protocol.C7568r;
import io.sentry.util.AbstractC7668A;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.y3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7735y3 {

    /* JADX INFO: renamed from: u */
    private static final List f30005u = Collections.unmodifiableList(Arrays.asList("Content-Type", "Content-Length", "Accept"));

    /* JADX INFO: renamed from: a */
    private Double f30006a;

    /* JADX INFO: renamed from: b */
    private Double f30007b;

    /* JADX INFO: renamed from: m */
    private C7568r f30018m;

    /* JADX INFO: renamed from: p */
    private List f30021p;

    /* JADX INFO: renamed from: q */
    private List f30022q;

    /* JADX INFO: renamed from: r */
    private boolean f30023r;

    /* JADX INFO: renamed from: s */
    private List f30024s;

    /* JADX INFO: renamed from: t */
    private List f30025t;

    /* JADX INFO: renamed from: c */
    private Set f30008c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d */
    private Set f30009d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e */
    private String f30010e = null;

    /* JADX INFO: renamed from: f */
    private String f30011f = null;

    /* JADX INFO: renamed from: g */
    private a f30012g = a.MEDIUM;

    /* JADX INFO: renamed from: h */
    private int f30013h = 1;

    /* JADX INFO: renamed from: i */
    private long f30014i = 30000;

    /* JADX INFO: renamed from: j */
    private long f30015j = 5000;

    /* JADX INFO: renamed from: k */
    private long f30016k = 3600000;

    /* JADX INFO: renamed from: l */
    private boolean f30017l = true;

    /* JADX INFO: renamed from: n */
    private boolean f30019n = false;

    /* JADX INFO: renamed from: o */
    private EnumC7006S1 f30020o = EnumC7006S1.PIXEL_COPY;

    /* JADX INFO: renamed from: io.sentry.y3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        LOW(0.8f, 50000, 10),
        MEDIUM(1.0f, 75000, 30),
        HIGH(1.0f, 100000, 50);

        public final int bitRate;
        public final int screenshotQuality;
        public final float sizeScale;

        a(float f10, int i10, int i11) {
            this.sizeScale = f10;
            this.bitRate = i10;
            this.screenshotQuality = i11;
        }

        public String serializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public C7735y3(boolean z10, C7568r c7568r) {
        List list = Collections.EMPTY_LIST;
        this.f30021p = list;
        this.f30022q = list;
        this.f30023r = true;
        List list2 = f30005u;
        this.f30024s = list2;
        this.f30025t = list2;
        if (z10) {
            return;
        }
        m33667C(true);
        m33666B(true);
        this.f30008c.add("android.webkit.WebView");
        this.f30008c.add("android.widget.VideoView");
        this.f30008c.add("androidx.media3.ui.PlayerView");
        this.f30008c.add("com.google.android.exoplayer2.ui.PlayerView");
        this.f30008c.add("com.google.android.exoplayer2.ui.StyledPlayerView");
        this.f30018m = c7568r;
    }

    /* JADX INFO: renamed from: i */
    public static List m33663i() {
        return f30005u;
    }

    /* JADX INFO: renamed from: z */
    private static List m33664z(List list, List list2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(list);
        linkedHashSet.addAll(list2);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    /* JADX INFO: renamed from: A */
    public void m33665A(boolean z10) {
        this.f30019n = z10;
    }

    /* JADX INFO: renamed from: B */
    public void m33666B(boolean z10) {
        if (z10) {
            m33680a("android.widget.ImageView");
            this.f30009d.remove("android.widget.ImageView");
        } else {
            m33681b("android.widget.ImageView");
            this.f30008c.remove("android.widget.ImageView");
        }
    }

    /* JADX INFO: renamed from: C */
    public void m33667C(boolean z10) {
        if (z10) {
            m33680a("android.widget.TextView");
            this.f30009d.remove("android.widget.TextView");
        } else {
            m33681b("android.widget.TextView");
            this.f30008c.remove("android.widget.TextView");
        }
    }

    /* JADX INFO: renamed from: D */
    public void m33668D(String str) {
        m33680a(str);
        this.f30010e = str;
    }

    /* JADX INFO: renamed from: E */
    public void m33669E(boolean z10) {
        this.f30023r = z10;
    }

    /* JADX INFO: renamed from: F */
    public void m33670F(List list) {
        this.f30021p = Collections.unmodifiableList(new ArrayList(list));
    }

    /* JADX INFO: renamed from: G */
    public void m33671G(List list) {
        this.f30022q = Collections.unmodifiableList(new ArrayList(list));
    }

    /* JADX INFO: renamed from: H */
    public void m33672H(List list) {
        this.f30024s = m33664z(f30005u, list);
    }

    /* JADX INFO: renamed from: I */
    public void m33673I(List list) {
        this.f30025t = m33664z(f30005u, list);
    }

    /* JADX INFO: renamed from: J */
    public void m33674J(Double d10) {
        if (AbstractC7668A.m33332f(d10)) {
            this.f30007b = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    /* JADX INFO: renamed from: K */
    public void m33675K(a aVar) {
        this.f30012g = aVar;
    }

    /* JADX INFO: renamed from: L */
    public void m33676L(EnumC7006S1 enumC7006S1) {
        this.f30020o = enumC7006S1;
    }

    /* JADX INFO: renamed from: M */
    public void m33677M(C7568r c7568r) {
        this.f30018m = c7568r;
    }

    /* JADX INFO: renamed from: N */
    public void m33678N(Double d10) {
        if (AbstractC7668A.m33332f(d10)) {
            this.f30006a = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    /* JADX INFO: renamed from: O */
    public void m33679O(String str) {
        this.f30011f = str;
    }

    /* JADX INFO: renamed from: a */
    public void m33680a(String str) {
        this.f30008c.add(str);
    }

    /* JADX INFO: renamed from: b */
    public void m33681b(String str) {
        this.f30009d.add(str);
    }

    /* JADX INFO: renamed from: c */
    public long m33682c() {
        return this.f30014i;
    }

    /* JADX INFO: renamed from: d */
    public int m33683d() {
        return this.f30013h;
    }

    /* JADX INFO: renamed from: e */
    public Set m33684e() {
        return this.f30008c;
    }

    /* JADX INFO: renamed from: f */
    public String m33685f() {
        return this.f30010e;
    }

    /* JADX INFO: renamed from: g */
    public List m33686g() {
        return this.f30021p;
    }

    /* JADX INFO: renamed from: h */
    public List m33687h() {
        return this.f30022q;
    }

    /* JADX INFO: renamed from: j */
    public List m33688j() {
        return this.f30024s;
    }

    /* JADX INFO: renamed from: k */
    public List m33689k() {
        return this.f30025t;
    }

    /* JADX INFO: renamed from: l */
    public Double m33690l() {
        return this.f30007b;
    }

    /* JADX INFO: renamed from: m */
    public a m33691m() {
        return this.f30012g;
    }

    /* JADX INFO: renamed from: n */
    public EnumC7006S1 m33692n() {
        return this.f30020o;
    }

    /* JADX INFO: renamed from: o */
    public C7568r m33693o() {
        return this.f30018m;
    }

    /* JADX INFO: renamed from: p */
    public long m33694p() {
        return this.f30016k;
    }

    /* JADX INFO: renamed from: q */
    public Double m33695q() {
        return this.f30006a;
    }

    /* JADX INFO: renamed from: r */
    public long m33696r() {
        return this.f30015j;
    }

    /* JADX INFO: renamed from: s */
    public Set m33697s() {
        return this.f30009d;
    }

    /* JADX INFO: renamed from: t */
    public String m33698t() {
        return this.f30011f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m33699u() {
        return this.f30019n;
    }

    /* JADX INFO: renamed from: v */
    public boolean m33700v() {
        return this.f30023r;
    }

    /* JADX INFO: renamed from: w */
    public boolean m33701w() {
        return m33695q() != null && m33695q().doubleValue() > 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public boolean m33702x() {
        return m33690l() != null && m33690l().doubleValue() > 0.0d;
    }

    /* JADX INFO: renamed from: y */
    public boolean m33703y() {
        return this.f30017l;
    }
}
