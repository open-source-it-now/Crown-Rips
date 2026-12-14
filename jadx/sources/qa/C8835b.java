package qa;

import java.math.BigInteger;
import la.InterfaceC8224b;
import p575ub.AbstractC9177h;

/* JADX INFO: renamed from: qa.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8835b implements InterfaceC8224b {

    /* JADX INFO: renamed from: a */
    private BigInteger f33011a;

    /* JADX INFO: renamed from: b */
    private BigInteger f33012b;

    /* JADX INFO: renamed from: c */
    private BigInteger f33013c;

    /* JADX INFO: renamed from: d */
    private BigInteger f33014d;

    /* JADX INFO: renamed from: e */
    private int f33015e;

    /* JADX INFO: renamed from: f */
    private int f33016f;

    /* JADX INFO: renamed from: i */
    private C8836c f33017i;

    public C8835b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, C8836c c8836c) {
        if (i11 != 0) {
            if (i11 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i11 < i10) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i10 > bigInteger.bitLength() && !AbstractC9177h.m39407b("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f33011a = bigInteger2;
        this.f33012b = bigInteger;
        this.f33013c = bigInteger3;
        this.f33015e = i10;
        this.f33016f = i11;
        this.f33014d = bigInteger4;
        this.f33017i = c8836c;
    }

    /* JADX INFO: renamed from: a */
    public BigInteger m37747a() {
        return this.f33011a;
    }

    /* JADX INFO: renamed from: b */
    public BigInteger m37748b() {
        return this.f33012b;
    }

    /* JADX INFO: renamed from: c */
    public BigInteger m37749c() {
        return this.f33013c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8835b)) {
            return false;
        }
        C8835b c8835b = (C8835b) obj;
        if (m37749c() != null) {
            if (!m37749c().equals(c8835b.m37749c())) {
                return false;
            }
        } else if (c8835b.m37749c() != null) {
            return false;
        }
        return c8835b.m37748b().equals(this.f33012b) && c8835b.m37747a().equals(this.f33011a);
    }

    public int hashCode() {
        return (m37749c() != null ? m37749c().hashCode() : 0) ^ (m37748b().hashCode() ^ m37747a().hashCode());
    }
}
