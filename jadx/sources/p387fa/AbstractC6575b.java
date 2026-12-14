package p387fa;

import com.facebook.imageutils.JfifUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6575b extends AbstractC6621y implements InterfaceC6577c {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25805b = new a(AbstractC6575b.class, 3);

    /* JADX INFO: renamed from: c */
    private static final char[] f25806c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    final byte[] f25807a;

    /* JADX INFO: renamed from: fa.b$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: c */
        AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
            return abstractC6533B.mo28816C();
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6575b.m28908w(c6600n0.m28992z());
        }
    }

    AbstractC6575b(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f25807a = AbstractC9170a.m39388v(bArr, (byte) i10);
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6575b m28908w(byte[] bArr) {
        int length = bArr.length;
        if (length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i10 = bArr[0] & 255;
        if (i10 > 0) {
            if (i10 > 7 || length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            byte b10 = bArr[length - 1];
            if (b10 != ((byte) ((JfifUtil.MARKER_FIRST_BYTE << i10) & b10))) {
                return new C6624z0(bArr, false);
            }
        }
        return new C6582e0(bArr, false);
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC6575b m28909y(AbstractC6543G abstractC6543G, boolean z10) {
        return (AbstractC6575b) f25805b.m28878e(abstractC6543G, z10);
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC6575b m28910z(Object obj) {
        if (obj == null || (obj instanceof AbstractC6575b)) {
            return (AbstractC6575b) obj;
        }
        if (obj instanceof InterfaceC6581e) {
            AbstractC6621y abstractC6621yMo811b = ((InterfaceC6581e) obj).mo811b();
            if (abstractC6621yMo811b instanceof AbstractC6575b) {
                return (AbstractC6575b) abstractC6621yMo811b;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC6575b) f25805b.m28877b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct BIT STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: A */
    public byte[] m28911A() {
        byte[] bArr = this.f25807a;
        if (bArr[0] == 0) {
            return AbstractC9170a.m39379m(bArr, 1, bArr.length);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    /* JADX INFO: renamed from: C */
    public String m28912C() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i10 = 0; i10 != encoded.length; i10++) {
                byte b10 = encoded[i10];
                char[] cArr = f25806c;
                stringBuffer.append(cArr[(b10 >>> 4) & 15]);
                stringBuffer.append(cArr[b10 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new C6619x("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // p387fa.InterfaceC6577c
    /* JADX INFO: renamed from: d */
    public InputStream mo28811d() {
        byte[] bArr = this.f25807a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // p387fa.InterfaceC6577c
    /* JADX INFO: renamed from: e */
    public int mo28812e() {
        return this.f25807a[0] & 255;
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return mo811b();
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        byte[] bArr = this.f25807a;
        if (bArr.length < 2) {
            return 1;
        }
        int i10 = bArr[0] & 255;
        int length = bArr.length - 1;
        return (AbstractC9170a.m39384r(bArr, 0, length) * 257) ^ ((byte) ((JfifUtil.MARKER_FIRST_BYTE << i10) & bArr[length]));
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (!(abstractC6621y instanceof AbstractC6575b)) {
            return false;
        }
        byte[] bArr = this.f25807a;
        byte[] bArr2 = ((AbstractC6575b) abstractC6621y).f25807a;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i10 = length - 1;
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        int i12 = bArr[0] & 255;
        byte b10 = bArr[i10];
        int i13 = JfifUtil.MARKER_FIRST_BYTE << i12;
        return ((byte) (b10 & i13)) == ((byte) (bArr2[i10] & i13));
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return new C6582e0(this.f25807a, false);
    }

    public String toString() {
        return m28912C();
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return new C6624z0(this.f25807a, false);
    }

    /* JADX INFO: renamed from: x */
    public byte[] m28913x() {
        byte[] bArr = this.f25807a;
        if (bArr.length == 1) {
            return AbstractC6613u.f25868c;
        }
        int i10 = bArr[0] & 255;
        byte[] bArrM39379m = AbstractC9170a.m39379m(bArr, 1, bArr.length);
        int length = bArrM39379m.length - 1;
        bArrM39379m[length] = (byte) (((byte) (JfifUtil.MARKER_FIRST_BYTE << i10)) & bArrM39379m[length]);
        return bArrM39379m;
    }

    AbstractC6575b(byte[] bArr, boolean z10) {
        if (z10) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            }
            if (bArr.length < 1) {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
            int i10 = bArr[0] & 255;
            if (i10 > 0) {
                if (bArr.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if (i10 > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.f25807a = bArr;
    }
}
