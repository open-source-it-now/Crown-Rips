package p162N5;

import java.nio.charset.StandardCharsets;
import p090H5.AbstractC0866b;

/* JADX INFO: renamed from: N5.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1709h {

    /* JADX INFO: renamed from: a */
    private final String f5587a;

    /* JADX INFO: renamed from: b */
    private EnumC1713l f5588b;

    /* JADX INFO: renamed from: c */
    private final StringBuilder f5589c;

    /* JADX INFO: renamed from: d */
    int f5590d;

    /* JADX INFO: renamed from: e */
    private int f5591e;

    /* JADX INFO: renamed from: f */
    private C1712k f5592f;

    /* JADX INFO: renamed from: g */
    private int f5593g;

    C1709h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.f5587a = sb2.toString();
        this.f5588b = EnumC1713l.FORCE_NONE;
        this.f5589c = new StringBuilder(str.length());
        this.f5591e = -1;
    }

    /* JADX INFO: renamed from: h */
    private int m6604h() {
        return this.f5587a.length() - this.f5593g;
    }

    /* JADX INFO: renamed from: a */
    public int m6605a() {
        return this.f5589c.length();
    }

    /* JADX INFO: renamed from: b */
    public StringBuilder m6606b() {
        return this.f5589c;
    }

    /* JADX INFO: renamed from: c */
    public char m6607c() {
        return this.f5587a.charAt(this.f5590d);
    }

    /* JADX INFO: renamed from: d */
    public String m6608d() {
        return this.f5587a;
    }

    /* JADX INFO: renamed from: e */
    public int m6609e() {
        return this.f5591e;
    }

    /* JADX INFO: renamed from: f */
    public int m6610f() {
        return m6604h() - this.f5590d;
    }

    /* JADX INFO: renamed from: g */
    public C1712k m6611g() {
        return this.f5592f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m6612i() {
        return this.f5590d < m6604h();
    }

    /* JADX INFO: renamed from: j */
    public void m6613j() {
        this.f5591e = -1;
    }

    /* JADX INFO: renamed from: k */
    public void m6614k() {
        this.f5592f = null;
    }

    /* JADX INFO: renamed from: m */
    public void m6616m(int i10) {
        this.f5593g = i10;
    }

    /* JADX INFO: renamed from: n */
    public void m6617n(EnumC1713l enumC1713l) {
        this.f5588b = enumC1713l;
    }

    /* JADX INFO: renamed from: o */
    public void m6618o(int i10) {
        this.f5591e = i10;
    }

    /* JADX INFO: renamed from: p */
    public void m6619p() {
        m6620q(m6605a());
    }

    /* JADX INFO: renamed from: q */
    public void m6620q(int i10) {
        C1712k c1712k = this.f5592f;
        if (c1712k == null || i10 > c1712k.m6644a()) {
            this.f5592f = C1712k.m6643l(i10, this.f5588b, null, null, true);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m6621r(char c10) {
        this.f5589c.append(c10);
    }

    /* JADX INFO: renamed from: s */
    public void m6622s(String str) {
        this.f5589c.append(str);
    }

    /* JADX INFO: renamed from: l */
    public void m6615l(AbstractC0866b abstractC0866b, AbstractC0866b abstractC0866b2) {
    }
}
