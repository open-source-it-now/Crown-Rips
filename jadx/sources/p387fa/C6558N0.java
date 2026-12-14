package p387fa;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: fa.N0 */
/* JADX INFO: loaded from: classes3.dex */
class C6558N0 implements Enumeration {

    /* JADX INFO: renamed from: a */
    private C6599n f25780a;

    /* JADX INFO: renamed from: b */
    private Object f25781b = m28888a();

    public C6558N0(byte[] bArr) {
        this.f25780a = new C6599n(bArr, true);
    }

    /* JADX INFO: renamed from: a */
    private Object m28888a() {
        try {
            return this.f25780a.m28948A();
        } catch (IOException e10) {
            throw new C6619x("malformed ASN.1: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f25781b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f25781b;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f25781b = m28888a();
        return obj;
    }
}
