package com.google.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5776e implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC5776e f22290b = new i(AbstractC5789q.f22391d);

    /* JADX INFO: renamed from: c */
    private static final f f22291c;

    /* JADX INFO: renamed from: d */
    private static final Comparator f22292d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private int f22293a = 0;

    /* JADX INFO: renamed from: com.google.protobuf.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends c {

        /* JADX INFO: renamed from: a */
        private int f22294a = 0;

        /* JADX INFO: renamed from: b */
        private final int f22295b;

        a() {
            this.f22295b = AbstractC5776e.this.size();
        }

        @Override // com.google.protobuf.AbstractC5776e.g
        /* JADX INFO: renamed from: a */
        public byte mo24814a() {
            int i10 = this.f22294a;
            if (i10 >= this.f22295b) {
                throw new NoSuchElementException();
            }
            this.f22294a = i10 + 1;
            return AbstractC5776e.this.mo24804l(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f22294a < this.f22295b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC5776e abstractC5776e, AbstractC5776e abstractC5776e2) {
            g gVarM24806n = abstractC5776e.m24806n();
            g gVarM24806n2 = abstractC5776e2.m24806n();
            while (gVarM24806n.hasNext() && gVarM24806n2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC5776e.m24801w(gVarM24806n.mo24814a())).compareTo(Integer.valueOf(AbstractC5776e.m24801w(gVarM24806n2.mo24814a())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC5776e.size()).compareTo(Integer.valueOf(abstractC5776e2.size()));
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo24814a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements f {
        private d() {
        }

        @Override // com.google.protobuf.AbstractC5776e.f
        /* JADX INFO: renamed from: a */
        public byte[] mo24817a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e extends i {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: f */
        private final int f22297f;

        /* JADX INFO: renamed from: i */
        private final int f22298i;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC5776e.m24797e(i10, i10 + i11, bArr.length);
            this.f22297f = i10;
            this.f22298i = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.AbstractC5776e.i
        /* JADX INFO: renamed from: G */
        protected int mo24818G() {
            return this.f22297f;
        }

        @Override // com.google.protobuf.AbstractC5776e.i, com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: b */
        public byte mo24802b(int i10) {
            AbstractC5776e.m24796d(i10, size());
            return this.f22299e[this.f22297f + i10];
        }

        @Override // com.google.protobuf.AbstractC5776e.i, com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: k */
        protected void mo24803k(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f22299e, mo24818G() + i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.AbstractC5776e.i, com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: l */
        byte mo24804l(int i10) {
            return this.f22299e[this.f22297f + i10];
        }

        @Override // com.google.protobuf.AbstractC5776e.i, com.google.protobuf.AbstractC5776e
        public int size() {
            return this.f22298i;
        }

        Object writeReplace() {
            return AbstractC5776e.m24793C(m24810u());
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo24817a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface g extends Iterator {
        /* JADX INFO: renamed from: a */
        byte mo24814a();
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class h extends AbstractC5776e {
        private static final long serialVersionUID = 1;

        h() {
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.m24806n();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i extends h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e */
        protected final byte[] f22299e;

        i(byte[] bArr) {
            bArr.getClass();
            this.f22299e = bArr;
        }

        /* JADX INFO: renamed from: E */
        final boolean m24819E(AbstractC5776e abstractC5776e, int i10, int i11) {
            if (i11 > abstractC5776e.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > abstractC5776e.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + abstractC5776e.size());
            }
            if (!(abstractC5776e instanceof i)) {
                return abstractC5776e.mo24809t(i10, i12).equals(mo24809t(0, i11));
            }
            i iVar = (i) abstractC5776e;
            byte[] bArr = this.f22299e;
            byte[] bArr2 = iVar.f22299e;
            int iMo24818G = mo24818G() + i11;
            int iMo24818G2 = mo24818G();
            int iMo24818G3 = iVar.mo24818G() + i10;
            while (iMo24818G2 < iMo24818G) {
                if (bArr[iMo24818G2] != bArr2[iMo24818G3]) {
                    return false;
                }
                iMo24818G2++;
                iMo24818G3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: G */
        protected int mo24818G() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: b */
        public byte mo24802b(int i10) {
            return this.f22299e[i10];
        }

        @Override // com.google.protobuf.AbstractC5776e
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC5776e) || size() != ((AbstractC5776e) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iM24808s = m24808s();
            int iM24808s2 = iVar.m24808s();
            if (iM24808s == 0 || iM24808s2 == 0 || iM24808s == iM24808s2) {
                return m24819E(iVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: k */
        protected void mo24803k(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f22299e, i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: l */
        byte mo24804l(int i10) {
            return this.f22299e[i10];
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: m */
        public final boolean mo24805m() {
            int iMo24818G = mo24818G();
            return AbstractC5775d0.m24764k(this.f22299e, iMo24818G, size() + iMo24818G);
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: r */
        protected final int mo24807r(int i10, int i11, int i12) {
            return AbstractC5789q.m24961h(i10, this.f22299e, mo24818G() + i11, i12);
        }

        @Override // com.google.protobuf.AbstractC5776e
        public int size() {
            return this.f22299e.length;
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: t */
        public final AbstractC5776e mo24809t(int i10, int i11) {
            int iM24797e = AbstractC5776e.m24797e(i10, i11, size());
            return iM24797e == 0 ? AbstractC5776e.f22290b : new e(this.f22299e, mo24818G() + i10, iM24797e);
        }

        @Override // com.google.protobuf.AbstractC5776e
        /* JADX INFO: renamed from: y */
        protected final String mo24812y(Charset charset) {
            return new String(this.f22299e, mo24818G(), size(), charset);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.e$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class j implements f {
        private j() {
        }

        @Override // com.google.protobuf.AbstractC5776e.f
        /* JADX INFO: renamed from: a */
        public byte[] mo24817a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f22291c = AbstractC5774d.m24753c() ? new j(aVar) : new d(aVar);
        f22292d = new b();
    }

    AbstractC5776e() {
    }

    /* JADX INFO: renamed from: A */
    private String m24792A() {
        if (size() <= 50) {
            return AbstractC5764W.m24629a(this);
        }
        return AbstractC5764W.m24629a(mo24809t(0, 47)) + "...";
    }

    /* JADX INFO: renamed from: C */
    static AbstractC5776e m24793C(byte[] bArr) {
        return new i(bArr);
    }

    /* JADX INFO: renamed from: D */
    static AbstractC5776e m24794D(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: d */
    static void m24796d(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    /* JADX INFO: renamed from: e */
    static int m24797e(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC5776e m24798f(byte[] bArr) {
        return m24799g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC5776e m24799g(byte[] bArr, int i10, int i11) {
        m24797e(i10, i10 + i11, bArr.length);
        return new i(f22291c.mo24817a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC5776e m24800i(String str) {
        return new i(str.getBytes(AbstractC5789q.f22389b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static int m24801w(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: renamed from: b */
    public abstract byte mo24802b(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo24807r = this.f22293a;
        if (iMo24807r == 0) {
            int size = size();
            iMo24807r = mo24807r(size, 0, size);
            if (iMo24807r == 0) {
                iMo24807r = 1;
            }
            this.f22293a = iMo24807r;
        }
        return iMo24807r;
    }

    /* JADX INFO: renamed from: k */
    protected abstract void mo24803k(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: l */
    abstract byte mo24804l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract boolean mo24805m();

    /* JADX INFO: renamed from: n */
    public g m24806n() {
        return new a();
    }

    /* JADX INFO: renamed from: r */
    protected abstract int mo24807r(int i10, int i11, int i12);

    /* JADX INFO: renamed from: s */
    protected final int m24808s() {
        return this.f22293a;
    }

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract AbstractC5776e mo24809t(int i10, int i11);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m24792A());
    }

    /* JADX INFO: renamed from: u */
    public final byte[] m24810u() {
        int size = size();
        if (size == 0) {
            return AbstractC5789q.f22391d;
        }
        byte[] bArr = new byte[size];
        mo24803k(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public final String m24811x(Charset charset) {
        return size() == 0 ? "" : mo24812y(charset);
    }

    /* JADX INFO: renamed from: y */
    protected abstract String mo24812y(Charset charset);

    /* JADX INFO: renamed from: z */
    public final String m24813z() {
        return m24811x(AbstractC5789q.f22389b);
    }
}
