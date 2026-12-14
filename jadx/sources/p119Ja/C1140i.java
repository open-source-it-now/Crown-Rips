package p119Ja;

import la.InterfaceC8232j;

/* JADX INFO: renamed from: Ja.i */
/* JADX INFO: loaded from: classes.dex */
public class C1140i implements InterfaceC8232j {

    /* JADX INFO: renamed from: a */
    private final byte[] f3713a;

    /* JADX INFO: renamed from: b */
    private final C1137f f3714b;

    /* JADX INFO: renamed from: c */
    private final C1145n f3715c;

    /* JADX INFO: renamed from: d */
    private final byte[][] f3716d;

    /* JADX INFO: renamed from: e */
    private final Object f3717e = null;

    /* JADX INFO: renamed from: f */
    private volatile InterfaceC8232j f3718f;

    C1140i(C1137f c1137f, C1145n c1145n, InterfaceC8232j interfaceC8232j, byte[] bArr, byte[][] bArr2) {
        this.f3714b = c1137f;
        this.f3715c = c1145n;
        this.f3718f = interfaceC8232j;
        this.f3713a = bArr;
        this.f3716d = bArr2;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: a */
    public int mo4273a(byte[] bArr, int i10) {
        return this.f3718f.mo4273a(bArr, i10);
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: b */
    public void mo4274b(byte b10) {
        this.f3718f.mo4274b(b10);
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: d */
    public String mo4275d() {
        return this.f3718f.mo4275d();
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: e */
    public int mo4276e() {
        return this.f3718f.mo4276e();
    }

    /* JADX INFO: renamed from: f */
    byte[] m4307f() {
        return this.f3713a;
    }

    /* JADX INFO: renamed from: g */
    byte[][] m4308g() {
        return this.f3716d;
    }

    /* JADX INFO: renamed from: h */
    C1137f m4309h() {
        return this.f3714b;
    }

    /* JADX INFO: renamed from: i */
    byte[] m4310i() {
        byte[] bArr = new byte[34];
        this.f3718f.mo4273a(bArr, 0);
        this.f3718f = null;
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    C1145n m4311j() {
        return this.f3715c;
    }

    @Override // la.InterfaceC8232j
    public void update(byte[] bArr, int i10, int i11) {
        this.f3718f.update(bArr, i10, i11);
    }
}
