package p625ya;

import java.security.spec.KeySpec;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: ya.b */
/* JADX INFO: loaded from: classes3.dex */
public class C9467b implements KeySpec {

    /* JADX INFO: renamed from: a */
    private final byte[] f35440a;

    /* JADX INFO: renamed from: b */
    private final byte[] f35441b;

    /* JADX INFO: renamed from: c */
    private final C9466a f35442c;

    /* JADX INFO: renamed from: d */
    private final boolean f35443d;

    public C9467b(C9466a c9466a, byte[] bArr) {
        if (bArr.length != 64) {
            throw new IllegalArgumentException("incorrect length for seed");
        }
        this.f35443d = true;
        this.f35442c = c9466a;
        this.f35440a = AbstractC9170a.m39372f(bArr);
        this.f35441b = null;
    }

    /* JADX INFO: renamed from: a */
    public C9466a m40238a() {
        return this.f35442c;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m40239b() {
        if (m40242e()) {
            throw new IllegalStateException("KeySpec represents seed");
        }
        return AbstractC9170a.m39372f(this.f35440a);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m40240c() {
        if (m40242e()) {
            throw new IllegalStateException("KeySpec represents long form");
        }
        return AbstractC9170a.m39372f(this.f35441b);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m40241d() {
        if (m40242e()) {
            return AbstractC9170a.m39372f(this.f35440a);
        }
        throw new IllegalStateException("KeySpec represents long form");
    }

    /* JADX INFO: renamed from: e */
    public boolean m40242e() {
        return this.f35443d;
    }

    public C9467b(C9466a c9466a, byte[] bArr, byte[] bArr2) {
        this.f35443d = false;
        this.f35442c = c9466a;
        this.f35440a = AbstractC9170a.m39372f(bArr);
        this.f35441b = AbstractC9170a.m39372f(bArr2);
    }
}
