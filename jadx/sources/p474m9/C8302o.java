package p474m9;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: m9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C8302o extends AbstractC8291d {

    /* JADX INFO: renamed from: b */
    protected final byte[] f31436b;

    /* JADX INFO: renamed from: c */
    private int f31437c = 0;

    /* JADX INFO: renamed from: m9.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements AbstractC8291d.a {

        /* JADX INFO: renamed from: a */
        private int f31438a;

        /* JADX INFO: renamed from: b */
        private final int f31439b;

        @Override // p474m9.AbstractC8291d.a
        /* JADX INFO: renamed from: a */
        public byte mo35511a() {
            try {
                byte[] bArr = C8302o.this.f31436b;
                int i10 = this.f31438a;
                this.f31438a = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo35511a());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31438a < this.f31439b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f31438a = 0;
            this.f31439b = C8302o.this.size();
        }
    }

    C8302o(byte[] bArr) {
        this.f31436b = bArr;
    }

    /* JADX INFO: renamed from: D */
    static int m35749D(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    /* JADX INFO: renamed from: A */
    boolean m35750A(C8302o c8302o, int i10, int i11) {
        if (i11 > c8302o.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 + i11 > c8302o.size()) {
            int size2 = c8302o.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(size2);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f31436b;
        byte[] bArr2 = c8302o.f31436b;
        int iMo35508C = mo35508C() + i11;
        int iMo35508C2 = mo35508C();
        int iMo35508C3 = c8302o.mo35508C() + i10;
        while (iMo35508C2 < iMo35508C) {
            if (bArr[iMo35508C2] != bArr2[iMo35508C3]) {
                return false;
            }
            iMo35508C2++;
            iMo35508C3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    protected int mo35508C() {
        return 0;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AbstractC8291d.a iterator() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC8291d) || size() != ((AbstractC8291d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C8302o) {
            return m35750A((C8302o) obj, 0, size());
        }
        if (obj instanceof C8307t) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        int iMo35524r = this.f31437c;
        if (iMo35524r == 0) {
            int size = size();
            iMo35524r = mo35524r(size, 0, size);
            if (iMo35524r == 0) {
                iMo35524r = 1;
            }
            this.f31437c = iMo35524r;
        }
        return iMo35524r;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: k */
    protected void mo35510k(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f31436b, i10, bArr, i11, i12);
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: l */
    protected int mo35521l() {
        return 0;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: m */
    protected boolean mo35522m() {
        return true;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: n */
    public boolean mo35523n() {
        int iMo35508C = mo35508C();
        return AbstractC8311x.m35805f(this.f31436b, iMo35508C, size() + iMo35508C);
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: r */
    protected int mo35524r(int i10, int i11, int i12) {
        return m35749D(i10, this.f31436b, mo35508C() + i11, i12);
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: s */
    protected int mo35525s(int i10, int i11, int i12) {
        int iMo35508C = mo35508C() + i11;
        return AbstractC8311x.m35806g(i10, this.f31436b, iMo35508C, i12 + iMo35508C);
    }

    @Override // p474m9.AbstractC8291d
    public int size() {
        return this.f31436b.length;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: t */
    protected int mo35526t() {
        return this.f31437c;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: w */
    public String mo35528w(String str) {
        return new String(this.f31436b, mo35508C(), size(), str);
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: z */
    void mo35531z(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f31436b, mo35508C() + i10, i11);
    }
}
