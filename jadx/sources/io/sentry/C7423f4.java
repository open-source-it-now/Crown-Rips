package io.sentry;

import io.sentry.protocol.C7574x;
import io.sentry.protocol.EnumC7544H;
import io.sentry.util.AbstractC7675H;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.f4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7423f4 extends C6999Q3 {

    /* JADX INFO: renamed from: z */
    private static final EnumC7544H f29109z = EnumC7544H.CUSTOM;

    /* JADX INFO: renamed from: v */
    private String f29110v;

    /* JADX INFO: renamed from: w */
    private EnumC7544H f29111w;

    /* JADX INFO: renamed from: x */
    private C7415e4 f29112x;

    /* JADX INFO: renamed from: y */
    private boolean f29113y;

    public C7423f4(String str, String str2) {
        this(str, str2, (C7415e4) null);
    }

    /* JADX INFO: renamed from: x */
    public static C7423f4 m32146x(C7728x1 c7728x1) {
        Boolean boolM33640f = c7728x1.m33640f();
        C7404d c7404dM33635a = c7728x1.m33635a();
        return new C7423f4(c7728x1.m33639e(), c7728x1.m33638d(), c7728x1.m33636b(), boolM33640f == null ? null : new C7415e4(boolM33640f, c7404dM33635a.m32068j(), c7728x1.m33637c()), c7404dM33635a);
    }

    /* JADX INFO: renamed from: A */
    public EnumC7544H m32147A() {
        return this.f29111w;
    }

    /* JADX INFO: renamed from: B */
    public void m32148B(boolean z10) {
        this.f29113y = z10;
    }

    /* JADX INFO: renamed from: y */
    public String m32149y() {
        return this.f29110v;
    }

    /* JADX INFO: renamed from: z */
    public C7415e4 m32150z() {
        return this.f29112x;
    }

    public C7423f4(String str, EnumC7544H enumC7544H, String str2) {
        this(str, enumC7544H, str2, null);
    }

    public C7423f4(String str, String str2, C7415e4 c7415e4) {
        this(str, EnumC7544H.CUSTOM, str2, c7415e4);
    }

    public C7423f4(String str, EnumC7544H enumC7544H, String str2, C7415e4 c7415e4) {
        super(str2);
        this.f29113y = false;
        this.f29110v = (String) AbstractC7706w.m33458c(str, "name is required");
        this.f29111w = enumC7544H;
        m30657u(c7415e4);
        this.f27736s = AbstractC7675H.m33349d(null, c7415e4);
    }

    public C7423f4(C7574x c7574x, C7024V3 c7024v3, C7024V3 c7024v4, C7415e4 c7415e4, C7404d c7404d) {
        super(c7574x, c7024v3, "default", c7024v4, null);
        this.f29113y = false;
        this.f29110v = "<unlabeled transaction>";
        this.f29112x = c7415e4;
        this.f29111w = f29109z;
        this.f27736s = AbstractC7675H.m33349d(c7404d, c7415e4);
    }
}
