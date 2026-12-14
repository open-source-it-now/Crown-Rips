package p474m9;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: m9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8291d implements Iterable {

    /* JADX INFO: renamed from: a */
    public static final AbstractC8291d f31375a = new C8302o(new byte[0]);

    /* JADX INFO: renamed from: m9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a extends Iterator {
        /* JADX INFO: renamed from: a */
        byte mo35511a();
    }

    AbstractC8291d() {
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC8291d m35513a(Iterator it, int i10) {
        if (i10 == 1) {
            return (AbstractC8291d) it.next();
        }
        int i11 = i10 >>> 1;
        return m35513a(it, i11).m35519b(m35513a(it, i10 - i11));
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC8291d m35514d(Iterable iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add((AbstractC8291d) it.next());
            }
        }
        return arrayList.isEmpty() ? f31375a : m35513a(arrayList.iterator(), arrayList.size());
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC8291d m35515e(byte[] bArr) {
        return m35516f(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC8291d m35516f(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C8302o(bArr2);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC8291d m35517g(String str) {
        try {
            return new C8302o(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public static b m35518q() {
        return new b(128);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC8291d m35519b(AbstractC8291d abstractC8291d) {
        int size = size();
        int size2 = abstractC8291d.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return C8307t.m35755E(this, abstractC8291d);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: i */
    public void m35520i(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i12 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i13);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i14 = i11 + i12;
        if (i14 <= bArr.length) {
            if (i12 > 0) {
                mo35510k(bArr, i10, i11, i12);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i14);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: k */
    protected abstract void mo35510k(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: l */
    protected abstract int mo35521l();

    /* JADX INFO: renamed from: m */
    protected abstract boolean mo35522m();

    /* JADX INFO: renamed from: n */
    public abstract boolean mo35523n();

    /* JADX INFO: renamed from: r */
    protected abstract int mo35524r(int i10, int i11, int i12);

    /* JADX INFO: renamed from: s */
    protected abstract int mo35525s(int i10, int i11, int i12);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    protected abstract int mo35526t();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: u */
    public byte[] m35527u() {
        int size = size();
        if (size == 0) {
            return AbstractC8297j.f31430a;
        }
        byte[] bArr = new byte[size];
        mo35510k(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: w */
    public abstract String mo35528w(String str);

    /* JADX INFO: renamed from: x */
    public String m35529x() {
        try {
            return mo35528w("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    /* JADX INFO: renamed from: y */
    void m35530y(OutputStream outputStream, int i10, int i11) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i12 = i10 + i11;
        if (i12 <= size()) {
            if (i11 > 0) {
                mo35531z(outputStream, i10, i11);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    /* JADX INFO: renamed from: z */
    abstract void mo35531z(OutputStream outputStream, int i10, int i11);

    /* JADX INFO: renamed from: m9.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f */
        private static final byte[] f31376f = new byte[0];

        /* JADX INFO: renamed from: a */
        private final int f31377a;

        /* JADX INFO: renamed from: b */
        private final ArrayList f31378b;

        /* JADX INFO: renamed from: c */
        private int f31379c;

        /* JADX INFO: renamed from: d */
        private byte[] f31380d;

        /* JADX INFO: renamed from: e */
        private int f31381e;

        b(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f31377a = i10;
            this.f31378b = new ArrayList();
            this.f31380d = new byte[i10];
        }

        /* JADX INFO: renamed from: c */
        private byte[] m35532c(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        /* JADX INFO: renamed from: g */
        private void m35533g(int i10) {
            this.f31378b.add(new C8302o(this.f31380d));
            int length = this.f31379c + this.f31380d.length;
            this.f31379c = length;
            this.f31380d = new byte[Math.max(this.f31377a, Math.max(i10, length >>> 1))];
            this.f31381e = 0;
        }

        /* JADX INFO: renamed from: h */
        private void m35534h() {
            int i10 = this.f31381e;
            byte[] bArr = this.f31380d;
            if (i10 >= bArr.length) {
                this.f31378b.add(new C8302o(this.f31380d));
                this.f31380d = f31376f;
            } else if (i10 > 0) {
                this.f31378b.add(new C8302o(m35532c(bArr, i10)));
            }
            this.f31379c += this.f31381e;
            this.f31381e = 0;
        }

        /* JADX INFO: renamed from: i */
        public synchronized AbstractC8291d m35535i() {
            m35534h();
            return AbstractC8291d.m35514d(this.f31378b);
        }

        public synchronized int size() {
            return this.f31379c + this.f31381e;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.f31381e == this.f31380d.length) {
                    m35533g(1);
                }
                byte[] bArr = this.f31380d;
                int i11 = this.f31381e;
                this.f31381e = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f31380d;
                int length = bArr2.length;
                int i12 = this.f31381e;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f31381e += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    m35533g(i13);
                    System.arraycopy(bArr, i10 + length2, this.f31380d, 0, i13);
                    this.f31381e = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
