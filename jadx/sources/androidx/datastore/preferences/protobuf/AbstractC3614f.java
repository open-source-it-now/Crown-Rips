package androidx.datastore.preferences.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3614f implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC3614f f14159b = new i(AbstractC3636u.f14375d);

    /* JADX INFO: renamed from: c */
    private static final f f14160c;

    /* JADX INFO: renamed from: d */
    private static final Comparator f14161d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private int f14162a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends c {

        /* JADX INFO: renamed from: a */
        private int f14163a = 0;

        /* JADX INFO: renamed from: b */
        private final int f14164b;

        a() {
            this.f14164b = AbstractC3614f.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.g
        /* JADX INFO: renamed from: a */
        public byte mo15100a() {
            int i10 = this.f14163a;
            if (i10 >= this.f14164b) {
                throw new NoSuchElementException();
            }
            this.f14163a = i10 + 1;
            return AbstractC3614f.this.mo15093l(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14163a < this.f14164b;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC3614f abstractC3614f, AbstractC3614f abstractC3614f2) {
            g gVarM15094m = abstractC3614f.m15094m();
            g gVarM15094m2 = abstractC3614f2.m15094m();
            while (gVarM15094m.hasNext() && gVarM15094m2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC3614f.m15087u(gVarM15094m.mo15100a())).compareTo(Integer.valueOf(AbstractC3614f.m15087u(gVarM15094m2.mo15100a())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC3614f.size()).compareTo(Integer.valueOf(abstractC3614f2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo15100a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.f
        /* JADX INFO: renamed from: a */
        public byte[] mo15103a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e extends i {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: f */
        private final int f14166f;

        /* JADX INFO: renamed from: i */
        private final int f14167i;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC3614f.m15083e(i10, i10 + i11, bArr.length);
            this.f14166f = i10;
            this.f14167i = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.i
        /* JADX INFO: renamed from: C */
        protected int mo15104C() {
            return this.f14166f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.i, androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: b */
        public byte mo15091b(int i10) {
            AbstractC3614f.m15082d(i10, size());
            return this.f14168e[this.f14166f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.i, androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: k */
        protected void mo15092k(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f14168e, mo15104C() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.i, androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: l */
        byte mo15093l(int i10) {
            return this.f14168e[this.f14166f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.i, androidx.datastore.preferences.protobuf.AbstractC3614f
        public int size() {
            return this.f14167i;
        }

        Object writeReplace() {
            return AbstractC3614f.m15089x(m15098t());
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo15103a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface g extends Iterator {
        /* JADX INFO: renamed from: a */
        byte mo15100a();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class h extends AbstractC3614f {
        private static final long serialVersionUID = 1;

        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.m15094m();
        }

        private h() {
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i extends h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e */
        protected final byte[] f14168e;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f14168e = bArr;
        }

        /* JADX INFO: renamed from: A */
        final boolean m15105A(AbstractC3614f abstractC3614f, int i10, int i11) {
            if (i11 > abstractC3614f.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > abstractC3614f.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + abstractC3614f.size());
            }
            if (!(abstractC3614f instanceof i)) {
                return abstractC3614f.mo15097s(i10, i12).equals(mo15097s(0, i11));
            }
            i iVar = (i) abstractC3614f;
            byte[] bArr = this.f14168e;
            byte[] bArr2 = iVar.f14168e;
            int iMo15104C = mo15104C() + i11;
            int iMo15104C2 = mo15104C();
            int iMo15104C3 = iVar.mo15104C() + i10;
            while (iMo15104C2 < iMo15104C) {
                if (bArr[iMo15104C2] != bArr2[iMo15104C3]) {
                    return false;
                }
                iMo15104C2++;
                iMo15104C3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: C */
        protected int mo15104C() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: b */
        public byte mo15091b(int i10) {
            return this.f14168e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC3614f) || size() != ((AbstractC3614f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iM15096r = m15096r();
            int iM15096r2 = iVar.m15096r();
            if (iM15096r == 0 || iM15096r2 == 0 || iM15096r == iM15096r2) {
                return m15105A(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: k */
        protected void mo15092k(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f14168e, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: l */
        byte mo15093l(int i10) {
            return this.f14168e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: n */
        protected final int mo15095n(int i10, int i11, int i12) {
            return AbstractC3636u.m15586g(i10, this.f14168e, mo15104C() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: s */
        public final AbstractC3614f mo15097s(int i10, int i11) {
            int iM15083e = AbstractC3614f.m15083e(i10, i11, size());
            return iM15083e == 0 ? AbstractC3614f.f14159b : new e(this.f14168e, mo15104C() + i10, iM15083e);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        public int size() {
            return this.f14168e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f
        /* JADX INFO: renamed from: z */
        final void mo15099z(AbstractC3612e abstractC3612e) {
            abstractC3612e.mo15079a(this.f14168e, mo15104C(), size());
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class j implements f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3614f.f
        /* JADX INFO: renamed from: a */
        public byte[] mo15103a(byte[] bArr, int i10, int i11) {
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
        f14160c = AbstractC3610d.m15074c() ? new j(aVar) : new d(aVar);
        f14161d = new b();
    }

    AbstractC3614f() {
    }

    /* JADX INFO: renamed from: d */
    static void m15082d(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    /* JADX INFO: renamed from: e */
    static int m15083e(int i10, int i11, int i12) {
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
    public static AbstractC3614f m15084f(byte[] bArr) {
        return m15085g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC3614f m15085g(byte[] bArr, int i10, int i11) {
        m15083e(i10, i10 + i11, bArr.length);
        return new i(f14160c.mo15103a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC3614f m15086i(String str) {
        return new i(str.getBytes(AbstractC3636u.f14373b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static int m15087u(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: renamed from: w */
    private String m15088w() {
        if (size() <= 50) {
            return AbstractC3611d0.m15075a(this);
        }
        return AbstractC3611d0.m15075a(mo15097s(0, 47)) + "...";
    }

    /* JADX INFO: renamed from: x */
    static AbstractC3614f m15089x(byte[] bArr) {
        return new i(bArr);
    }

    /* JADX INFO: renamed from: y */
    static AbstractC3614f m15090y(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public abstract byte mo15091b(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo15095n = this.f14162a;
        if (iMo15095n == 0) {
            int size = size();
            iMo15095n = mo15095n(size, 0, size);
            if (iMo15095n == 0) {
                iMo15095n = 1;
            }
            this.f14162a = iMo15095n;
        }
        return iMo15095n;
    }

    /* JADX INFO: renamed from: k */
    protected abstract void mo15092k(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: l */
    abstract byte mo15093l(int i10);

    /* JADX INFO: renamed from: m */
    public g m15094m() {
        return new a();
    }

    /* JADX INFO: renamed from: n */
    protected abstract int mo15095n(int i10, int i11, int i12);

    /* JADX INFO: renamed from: r */
    protected final int m15096r() {
        return this.f14162a;
    }

    /* JADX INFO: renamed from: s */
    public abstract AbstractC3614f mo15097s(int i10, int i11);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public final byte[] m15098t() {
        int size = size();
        if (size == 0) {
            return AbstractC3636u.f14375d;
        }
        byte[] bArr = new byte[size];
        mo15092k(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m15088w());
    }

    /* JADX INFO: renamed from: z */
    abstract void mo15099z(AbstractC3612e abstractC3612e);
}
