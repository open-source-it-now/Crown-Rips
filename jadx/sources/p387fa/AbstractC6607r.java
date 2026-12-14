package p387fa;

import java.io.ByteArrayOutputStream;
import p575ub.InterfaceC9172c;

/* JADX INFO: renamed from: fa.r */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6607r implements InterfaceC6581e, InterfaceC9172c {
    @Override // p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public abstract AbstractC6621y mo811b();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterfaceC6581e) {
            return mo811b().m29013r(((InterfaceC6581e) obj).mo811b());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public byte[] m28973g(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mo811b().m29012n(byteArrayOutputStream, str);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // p575ub.InterfaceC9172c
    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mo811b().m29011m(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public int hashCode() {
        return mo811b().hashCode();
    }
}
