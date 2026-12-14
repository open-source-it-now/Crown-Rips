package p119Ja;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8232j;
import na.C8385d;
import na.C8389h;
import p387fa.C6611t;
import p411ha.InterfaceC6776a;

/* JADX INFO: renamed from: Ja.b */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1133b {

    /* JADX INFO: renamed from: Ja.b$a */
    static class a implements InterfaceC8232j {

        /* JADX INFO: renamed from: a */
        private final InterfaceC8232j f3671a;

        /* JADX INFO: renamed from: b */
        private final int f3672b;

        a(InterfaceC8232j interfaceC8232j, int i10) {
            this.f3671a = interfaceC8232j;
            this.f3672b = i10;
        }

        @Override // la.InterfaceC8232j
        /* JADX INFO: renamed from: a */
        public int mo4273a(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[this.f3671a.mo4276e()];
            this.f3671a.mo4273a(bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, i10, this.f3672b);
            return this.f3672b;
        }

        @Override // la.InterfaceC8232j
        /* JADX INFO: renamed from: b */
        public void mo4274b(byte b10) {
            this.f3671a.mo4274b(b10);
        }

        @Override // la.InterfaceC8232j
        /* JADX INFO: renamed from: d */
        public String mo4275d() {
            return this.f3671a.mo4275d() + "/" + (this.f3672b * 8);
        }

        @Override // la.InterfaceC8232j
        /* JADX INFO: renamed from: e */
        public int mo4276e() {
            return this.f3672b;
        }

        @Override // la.InterfaceC8232j
        public void update(byte[] bArr, int i10, int i11) {
            this.f3671a.update(bArr, i10, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC8232j m4269a(C6611t c6611t) {
        if (c6611t.m29013r(InterfaceC6776a.f26911c)) {
            return new C8385d();
        }
        if (c6611t.m29013r(InterfaceC6776a.f26945t)) {
            return new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + c6611t);
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC8232j m4270b(C6611t c6611t, int i10) {
        InterfaceC8232j interfaceC8232jM4269a = m4269a(c6611t);
        return (InterfaceC6776a.f26945t.m29013r(c6611t) || interfaceC8232jM4269a.mo4276e() != i10) ? new a(interfaceC8232jM4269a, i10) : interfaceC8232jM4269a;
    }

    /* JADX INFO: renamed from: c */
    static InterfaceC8232j m4271c(C1136e c1136e) {
        return m4270b(c1136e.m4292b(), c1136e.m4294d());
    }

    /* JADX INFO: renamed from: d */
    static InterfaceC8232j m4272d(C1145n c1145n) {
        return m4270b(c1145n.m4332b(), c1145n.m4334d());
    }
}
