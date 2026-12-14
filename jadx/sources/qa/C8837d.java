package qa;

import java.math.BigInteger;
import la.InterfaceC8224b;

/* JADX INFO: renamed from: qa.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8837d implements InterfaceC8224b {

    /* JADX INFO: renamed from: a */
    private BigInteger f33020a;

    /* JADX INFO: renamed from: b */
    private BigInteger f33021b;

    /* JADX INFO: renamed from: c */
    private BigInteger f33022c;

    /* JADX INFO: renamed from: d */
    private C8838e f33023d;

    public C8837d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, C8838e c8838e) {
        this.f33020a = bigInteger3;
        this.f33022c = bigInteger;
        this.f33021b = bigInteger2;
        this.f33023d = c8838e;
    }

    /* JADX INFO: renamed from: a */
    public BigInteger m37750a() {
        return this.f33020a;
    }

    /* JADX INFO: renamed from: b */
    public BigInteger m37751b() {
        return this.f33022c;
    }

    /* JADX INFO: renamed from: c */
    public BigInteger m37752c() {
        return this.f33021b;
    }

    /* JADX INFO: renamed from: d */
    public C8838e m37753d() {
        return this.f33023d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8837d)) {
            return false;
        }
        C8837d c8837d = (C8837d) obj;
        return c8837d.m37751b().equals(this.f33022c) && c8837d.m37752c().equals(this.f33021b) && c8837d.m37750a().equals(this.f33020a);
    }

    public int hashCode() {
        return m37750a().hashCode() ^ (m37751b().hashCode() ^ m37752c().hashCode());
    }
}
