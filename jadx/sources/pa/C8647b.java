package pa;

import la.AbstractC8237o;
import la.InterfaceC8223a;

/* JADX INFO: renamed from: pa.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8647b extends AbstractC8237o implements InterfaceC8646a {

    /* JADX INFO: renamed from: b */
    private final InterfaceC8223a f32492b;

    /* JADX INFO: renamed from: c */
    private final int f32493c;

    /* JADX INFO: renamed from: d */
    private byte[] f32494d;

    /* JADX INFO: renamed from: e */
    private byte[] f32495e;

    /* JADX INFO: renamed from: f */
    private byte[] f32496f;

    /* JADX INFO: renamed from: g */
    private int f32497g;

    public C8647b(InterfaceC8223a interfaceC8223a) {
        super(interfaceC8223a);
        this.f32492b = interfaceC8223a;
        int iMo35272a = interfaceC8223a.mo35272a();
        this.f32493c = iMo35272a;
        this.f32494d = new byte[iMo35272a];
        this.f32495e = new byte[iMo35272a];
        this.f32496f = new byte[iMo35272a];
        this.f32497g = 0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8646a m37212b(InterfaceC8223a interfaceC8223a) {
        return new C8647b(interfaceC8223a);
    }

    @Override // la.InterfaceC8223a
    /* JADX INFO: renamed from: a */
    public int mo35272a() {
        return this.f32492b.mo35272a();
    }
}
