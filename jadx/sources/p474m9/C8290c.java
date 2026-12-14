package p474m9;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: m9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C8290c extends C8302o {

    /* JADX INFO: renamed from: d */
    private final int f31370d;

    /* JADX INFO: renamed from: e */
    private final int f31371e;

    /* JADX INFO: renamed from: m9.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements AbstractC8291d.a {

        /* JADX INFO: renamed from: a */
        private int f31372a;

        /* JADX INFO: renamed from: b */
        private final int f31373b;

        @Override // p474m9.AbstractC8291d.a
        /* JADX INFO: renamed from: a */
        public byte mo35511a() {
            int i10 = this.f31372a;
            if (i10 >= this.f31373b) {
                throw new NoSuchElementException();
            }
            byte[] bArr = C8290c.this.f31436b;
            this.f31372a = i10 + 1;
            return bArr[i10];
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo35511a());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31372a < this.f31373b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int iMo35508C = C8290c.this.mo35508C();
            this.f31372a = iMo35508C;
            this.f31373b = iMo35508C + C8290c.this.size();
        }
    }

    C8290c(byte[] bArr, int i10, int i11) {
        super(bArr);
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Offset too small: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(29);
            sb3.append("Length too small: ");
            sb3.append(i10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (((long) i10) + ((long) i11) <= bArr.length) {
            this.f31370d = i10;
            this.f31371e = i11;
            return;
        }
        StringBuilder sb4 = new StringBuilder(48);
        sb4.append("Offset+Length too large: ");
        sb4.append(i10);
        sb4.append("+");
        sb4.append(i11);
        throw new IllegalArgumentException(sb4.toString());
    }

    @Override // p474m9.C8302o
    /* JADX INFO: renamed from: C */
    protected int mo35508C() {
        return this.f31370d;
    }

    @Override // p474m9.C8302o, java.lang.Iterable
    /* JADX INFO: renamed from: E */
    public AbstractC8291d.a iterator() {
        return new b();
    }

    @Override // p474m9.C8302o, p474m9.AbstractC8291d
    /* JADX INFO: renamed from: k */
    protected void mo35510k(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f31436b, mo35508C() + i10, bArr, i11, i12);
    }

    @Override // p474m9.C8302o, p474m9.AbstractC8291d
    public int size() {
        return this.f31371e;
    }
}
