package io.sentry;

import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7675H;

/* JADX INFO: renamed from: io.sentry.x1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7728x1 {

    /* JADX INFO: renamed from: a */
    private C7574x f29982a;

    /* JADX INFO: renamed from: b */
    private C7024V3 f29983b;

    /* JADX INFO: renamed from: c */
    private C7024V3 f29984c;

    /* JADX INFO: renamed from: d */
    private Boolean f29985d;

    /* JADX INFO: renamed from: e */
    private final C7404d f29986e;

    public C7728x1() {
        this(new C7574x(), new C7024V3(), null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public C7404d m33635a() {
        return this.f29986e;
    }

    /* JADX INFO: renamed from: b */
    public C7024V3 m33636b() {
        return this.f29984c;
    }

    /* JADX INFO: renamed from: c */
    public Double m33637c() {
        Double dM32067i = this.f29986e.m32067i();
        return Double.valueOf(dM32067i == null ? 0.0d : dM32067i.doubleValue());
    }

    /* JADX INFO: renamed from: d */
    public C7024V3 m33638d() {
        return this.f29983b;
    }

    /* JADX INFO: renamed from: e */
    public C7574x m33639e() {
        return this.f29982a;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m33640f() {
        return this.f29985d;
    }

    /* JADX INFO: renamed from: g */
    public C6999Q3 m33641g() {
        C6999Q3 c6999q3 = new C6999Q3(this.f29982a, this.f29983b, "default", null, null);
        c6999q3.m30656t("auto");
        return c6999q3;
    }

    /* JADX INFO: renamed from: h */
    public C7360c4 m33642h() {
        return this.f29986e.m32059J();
    }

    public C7728x1(C7728x1 c7728x1) {
        this(c7728x1.m33639e(), c7728x1.m33638d(), c7728x1.m33636b(), c7728x1.m33635a(), c7728x1.m33640f());
    }

    public C7728x1(C7574x c7574x, C7024V3 c7024v3, C7024V3 c7024v4, C7404d c7404d, Boolean bool) {
        this.f29982a = c7574x;
        this.f29983b = c7024v3;
        this.f29984c = c7024v4;
        this.f29986e = AbstractC7675H.m33350e(c7404d, bool, null, null);
        this.f29985d = bool;
    }
}
