package io.sentry.cache.tape;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.sentry.cache.tape.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7384d implements Closeable, Iterable {

    /* JADX INFO: renamed from: s */
    private static final byte[] f29012s = new byte[4096];

    /* JADX INFO: renamed from: a */
    RandomAccessFile f29013a;

    /* JADX INFO: renamed from: b */
    final File f29014b;

    /* JADX INFO: renamed from: d */
    long f29016d;

    /* JADX INFO: renamed from: e */
    int f29017e;

    /* JADX INFO: renamed from: f */
    b f29018f;

    /* JADX INFO: renamed from: i */
    private b f29019i;

    /* JADX INFO: renamed from: p */
    private final boolean f29022p;

    /* JADX INFO: renamed from: q */
    private final int f29023q;

    /* JADX INFO: renamed from: r */
    boolean f29024r;

    /* JADX INFO: renamed from: c */
    final int f29015c = 32;

    /* JADX INFO: renamed from: n */
    private final byte[] f29020n = new byte[32];

    /* JADX INFO: renamed from: o */
    int f29021o = 0;

    /* JADX INFO: renamed from: io.sentry.cache.tape.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final File f29025a;

        /* JADX INFO: renamed from: b */
        boolean f29026b = true;

        /* JADX INFO: renamed from: c */
        int f29027c = -1;

        public a(File file) {
            if (file == null) {
                throw new NullPointerException("file == null");
            }
            this.f29025a = file;
        }

        /* JADX INFO: renamed from: a */
        public C7384d m32005a() throws IOException {
            RandomAccessFile randomAccessFileM31997m1 = C7384d.m31997m1(this.f29025a);
            try {
                return new C7384d(this.f29025a, randomAccessFileM31997m1, this.f29026b, this.f29027c);
            } catch (Throwable th) {
                randomAccessFileM31997m1.close();
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public a m32006b(int i10) {
            this.f29027c = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: io.sentry.cache.tape.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: c */
        static final b f29028c = new b(0, 0);

        /* JADX INFO: renamed from: a */
        final long f29029a;

        /* JADX INFO: renamed from: b */
        final int f29030b;

        b(long j10, int i10) {
            this.f29029a = j10;
            this.f29030b = i10;
        }

        public String toString() {
            return b.class.getSimpleName() + "[position=" + this.f29029a + ", length=" + this.f29030b + "]";
        }
    }

    /* JADX INFO: renamed from: io.sentry.cache.tape.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class c implements Iterator {

        /* JADX INFO: renamed from: a */
        int f29031a = 0;

        /* JADX INFO: renamed from: b */
        private long f29032b;

        /* JADX INFO: renamed from: c */
        int f29033c;

        c() {
            this.f29032b = C7384d.this.f29018f.f29029a;
            this.f29033c = C7384d.this.f29021o;
        }

        /* JADX INFO: renamed from: b */
        private void m32007b() {
            if (C7384d.this.f29021o != this.f29033c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] next() {
            if (C7384d.this.f29024r) {
                throw new IllegalStateException("closed");
            }
            m32007b();
            if (C7384d.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f29031a;
            C7384d c7384d = C7384d.this;
            if (i10 >= c7384d.f29017e) {
                throw new NoSuchElementException();
            }
            try {
                try {
                    b bVarM31999I1 = c7384d.m31999I1(this.f29032b);
                    byte[] bArr = new byte[bVarM31999I1.f29030b];
                    long jM32003V1 = C7384d.this.m32003V1(bVarM31999I1.f29029a + 4);
                    this.f29032b = jM32003V1;
                    if (!C7384d.this.m32002R1(jM32003V1, bArr, 0, bVarM31999I1.f29030b)) {
                        this.f29031a = C7384d.this.f29017e;
                        return C7384d.f29012s;
                    }
                    this.f29032b = C7384d.this.m32003V1(bVarM31999I1.f29029a + 4 + ((long) bVarM31999I1.f29030b));
                    this.f29031a++;
                    return bArr;
                } catch (IOException e10) {
                    throw ((Error) C7384d.m31996k1(e10));
                }
            } catch (IOException e11) {
                throw ((Error) C7384d.m31996k1(e11));
            } catch (OutOfMemoryError unused) {
                C7384d.this.m31985P1();
                this.f29031a = C7384d.this.f29017e;
                return C7384d.f29012s;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (C7384d.this.f29024r) {
                throw new IllegalStateException("closed");
            }
            m32007b();
            return this.f29031a != C7384d.this.f29017e;
        }

        @Override // java.util.Iterator
        public void remove() {
            m32007b();
            if (C7384d.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            if (this.f29031a != 1) {
                throw new UnsupportedOperationException("Removal is only permitted from the head.");
            }
            try {
                C7384d.this.m32000N1();
                this.f29033c = C7384d.this.f29021o;
                this.f29031a--;
            } catch (IOException e10) {
                throw ((Error) C7384d.m31996k1(e10));
            }
        }
    }

    C7384d(File file, RandomAccessFile randomAccessFile, boolean z10, int i10) throws IOException {
        this.f29014b = file;
        this.f29013a = randomAccessFile;
        this.f29022p = z10;
        this.f29023q = i10;
        m31981J1();
    }

    /* JADX INFO: renamed from: H1 */
    private static RandomAccessFile m31980H1(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    /* JADX INFO: renamed from: J1 */
    private void m31981J1() throws IOException {
        this.f29013a.seek(0L);
        this.f29013a.readFully(this.f29020n);
        this.f29016d = m31983L1(this.f29020n, 4);
        this.f29017e = m31982K1(this.f29020n, 12);
        long jM31983L1 = m31983L1(this.f29020n, 16);
        long jM31983L2 = m31983L1(this.f29020n, 24);
        if (this.f29016d > this.f29013a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f29016d + ", Actual length: " + this.f29013a.length());
        }
        if (this.f29016d > 32) {
            this.f29018f = m31999I1(jM31983L1);
            this.f29019i = m31999I1(jM31983L2);
        } else {
            throw new IOException("File is corrupt; length stored in header (" + this.f29016d + ") is invalid.");
        }
    }

    /* JADX INFO: renamed from: K1 */
    private static int m31982K1(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    /* JADX INFO: renamed from: L1 */
    private static long m31983L1(byte[] bArr, int i10) {
        return ((((long) bArr[i10]) & 255) << 56) + ((((long) bArr[i10 + 1]) & 255) << 48) + ((((long) bArr[i10 + 2]) & 255) << 40) + ((((long) bArr[i10 + 3]) & 255) << 32) + ((((long) bArr[i10 + 4]) & 255) << 24) + ((((long) bArr[i10 + 5]) & 255) << 16) + ((((long) bArr[i10 + 6]) & 255) << 8) + (((long) bArr[i10 + 7]) & 255);
    }

    /* JADX INFO: renamed from: M1 */
    private long m31984M1() {
        return this.f29016d - m31989U1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public void m31985P1() throws IOException {
        this.f29013a.close();
        this.f29014b.delete();
        this.f29013a = m31997m1(this.f29014b);
        m31981J1();
    }

    /* JADX INFO: renamed from: Q1 */
    private void m31986Q1(long j10, long j11) throws IOException {
        long j12 = j10;
        while (j11 > 0) {
            byte[] bArr = f29012s;
            int iMin = (int) Math.min(j11, bArr.length);
            C7384d c7384d = this;
            c7384d.m31987S1(j12, bArr, 0, iMin);
            long j13 = iMin;
            j11 -= j13;
            j12 += j13;
            this = c7384d;
        }
    }

    /* JADX INFO: renamed from: S1 */
    private void m31987S1(long j10, byte[] bArr, int i10, int i11) throws IOException {
        long jM32003V1 = m32003V1(j10);
        long j11 = ((long) i11) + jM32003V1;
        long j12 = this.f29016d;
        if (j11 <= j12) {
            this.f29013a.seek(jM32003V1);
            this.f29013a.write(bArr, i10, i11);
            return;
        }
        int i12 = (int) (j12 - jM32003V1);
        this.f29013a.seek(jM32003V1);
        this.f29013a.write(bArr, i10, i12);
        this.f29013a.seek(32L);
        this.f29013a.write(bArr, i10 + i12, i11 - i12);
    }

    /* JADX INFO: renamed from: T1 */
    private void m31988T1(long j10) throws IOException {
        this.f29013a.setLength(j10);
        this.f29013a.getChannel().force(true);
    }

    /* JADX INFO: renamed from: U1 */
    private long m31989U1() {
        if (this.f29017e == 0) {
            return 32L;
        }
        b bVar = this.f29019i;
        long j10 = bVar.f29029a;
        long j11 = this.f29018f.f29029a;
        return j10 >= j11 ? (j10 - j11) + 4 + ((long) bVar.f29030b) + 32 : (((j10 + 4) + ((long) bVar.f29030b)) + this.f29016d) - j11;
    }

    /* JADX INFO: renamed from: W1 */
    private void m31990W1(long j10, int i10, long j11, long j12) throws IOException {
        this.f29013a.seek(0L);
        m31991X1(this.f29020n, 0, -2147483647);
        m31993Y1(this.f29020n, 4, j10);
        m31991X1(this.f29020n, 12, i10);
        m31993Y1(this.f29020n, 16, j11);
        m31993Y1(this.f29020n, 24, j12);
        this.f29013a.write(this.f29020n, 0, 32);
    }

    /* JADX INFO: renamed from: X1 */
    private static void m31991X1(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    /* JADX INFO: renamed from: Y0 */
    private void m31992Y0(long j10) throws IOException {
        long j11;
        long j12;
        long j13 = j10 + 4;
        long jM31984M1 = m31984M1();
        if (jM31984M1 >= j13) {
            return;
        }
        long j14 = this.f29016d;
        do {
            jM31984M1 += j14;
            j14 <<= 1;
        } while (jM31984M1 < j13);
        m31988T1(j14);
        b bVar = this.f29019i;
        long jM32003V1 = m32003V1(bVar.f29029a + 4 + ((long) bVar.f29030b));
        if (jM32003V1 <= this.f29018f.f29029a) {
            FileChannel channel = this.f29013a.getChannel();
            channel.position(this.f29016d);
            j11 = jM32003V1 - 32;
            if (channel.transferTo(32L, j11, channel) != j11) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        } else {
            j11 = 0;
        }
        long j15 = this.f29019i.f29029a;
        long j16 = this.f29018f.f29029a;
        if (j15 < j16) {
            long j17 = (this.f29016d + j15) - 32;
            m31990W1(j14, this.f29017e, j16, j17);
            this.f29019i = new b(j17, this.f29019i.f29030b);
            j12 = j14;
        } else {
            m31990W1(j14, this.f29017e, j16, j15);
            j12 = j14;
        }
        this.f29016d = j12;
        if (this.f29022p) {
            m31986Q1(32L, j11);
        }
    }

    /* JADX INFO: renamed from: Y1 */
    private static void m31993Y1(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 >> 56);
        bArr[i10 + 1] = (byte) (j10 >> 48);
        bArr[i10 + 2] = (byte) (j10 >> 40);
        bArr[i10 + 3] = (byte) (j10 >> 32);
        bArr[i10 + 4] = (byte) (j10 >> 24);
        bArr[i10 + 5] = (byte) (j10 >> 16);
        bArr[i10 + 6] = (byte) (j10 >> 8);
        bArr[i10 + 7] = (byte) j10;
    }

    /* JADX INFO: renamed from: m1 */
    static RandomAccessFile m31997m1(File file) throws IOException {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFileM31980H1 = m31980H1(file2);
            try {
                randomAccessFileM31980H1.setLength(4096L);
                randomAccessFileM31980H1.seek(0L);
                randomAccessFileM31980H1.writeInt(-2147483647);
                randomAccessFileM31980H1.writeLong(4096L);
                randomAccessFileM31980H1.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFileM31980H1.close();
                throw th;
            }
        }
        return m31980H1(file);
    }

    /* JADX INFO: renamed from: A */
    public void m31998A(byte[] bArr, int i10, int i11) throws IOException {
        long jM32003V1;
        if (bArr == null) {
            throw new NullPointerException("data == null");
        }
        if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f29024r) {
            throw new IllegalStateException("closed");
        }
        if (m32004v1()) {
            m32000N1();
        }
        m31992Y0(i11);
        boolean zIsEmpty = isEmpty();
        if (zIsEmpty) {
            jM32003V1 = 32;
        } else {
            b bVar = this.f29019i;
            jM32003V1 = m32003V1(bVar.f29029a + 4 + ((long) bVar.f29030b));
        }
        b bVar2 = new b(jM32003V1, i11);
        m31991X1(this.f29020n, 0, i11);
        m31987S1(bVar2.f29029a, this.f29020n, 0, 4);
        m31987S1(bVar2.f29029a + 4, bArr, i10, i11);
        m31990W1(this.f29016d, this.f29017e + 1, zIsEmpty ? bVar2.f29029a : this.f29018f.f29029a, bVar2.f29029a);
        this.f29019i = bVar2;
        this.f29017e++;
        this.f29021o++;
        if (zIsEmpty) {
            this.f29018f = bVar2;
        }
    }

    /* JADX INFO: renamed from: I1 */
    b m31999I1(long j10) {
        if (j10 == 0) {
            return b.f29028c;
        }
        return !m32002R1(j10, this.f29020n, 0, 4) ? b.f29028c : new b(j10, m31982K1(this.f29020n, 0));
    }

    /* JADX INFO: renamed from: N1 */
    public void m32000N1() throws IOException {
        m32001O1(1);
    }

    /* JADX INFO: renamed from: O1 */
    public void m32001O1(int i10) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("Cannot remove negative (" + i10 + ") number of elements.");
        }
        if (i10 == 0) {
            return;
        }
        if (i10 == this.f29017e) {
            clear();
            return;
        }
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        if (i10 > this.f29017e) {
            throw new IllegalArgumentException("Cannot remove more elements (" + i10 + ") than present in queue (" + this.f29017e + ").");
        }
        b bVar = this.f29018f;
        long j10 = bVar.f29029a;
        int iM31982K1 = bVar.f29030b;
        long j11 = 0;
        int i11 = 0;
        long j12 = j10;
        while (i11 < i10) {
            j11 += (long) (iM31982K1 + 4);
            long jM32003V1 = m32003V1(j12 + 4 + ((long) iM31982K1));
            if (!m32002R1(jM32003V1, this.f29020n, 0, 4)) {
                return;
            }
            iM31982K1 = m31982K1(this.f29020n, 0);
            i11++;
            j12 = jM32003V1;
        }
        m31990W1(this.f29016d, this.f29017e - i10, j12, this.f29019i.f29029a);
        this.f29017e -= i10;
        this.f29021o++;
        this.f29018f = new b(j12, iM31982K1);
        if (this.f29022p) {
            m31986Q1(j10, j11);
        }
    }

    /* JADX INFO: renamed from: R1 */
    boolean m32002R1(long j10, byte[] bArr, int i10, int i11) throws IOException {
        try {
            long jM32003V1 = m32003V1(j10);
            long j11 = ((long) i11) + jM32003V1;
            long j12 = this.f29016d;
            if (j11 <= j12) {
                this.f29013a.seek(jM32003V1);
                this.f29013a.readFully(bArr, i10, i11);
                return true;
            }
            int i12 = (int) (j12 - jM32003V1);
            this.f29013a.seek(jM32003V1);
            this.f29013a.readFully(bArr, i10, i12);
            this.f29013a.seek(32L);
            this.f29013a.readFully(bArr, i10 + i12, i11 - i12);
            return true;
        } catch (EOFException unused) {
            m31985P1();
            return false;
        } catch (IOException e10) {
            throw e10;
        } catch (Throwable unused2) {
            m31985P1();
            return false;
        }
    }

    /* JADX INFO: renamed from: V1 */
    long m32003V1(long j10) {
        long j11 = this.f29016d;
        return j10 < j11 ? j10 : (j10 + 32) - j11;
    }

    public void clear() throws IOException {
        if (this.f29024r) {
            throw new IllegalStateException("closed");
        }
        m31990W1(4096L, 0, 0L, 0L);
        if (this.f29022p) {
            this.f29013a.seek(32L);
            this.f29013a.write(f29012s, 0, 4064);
        }
        this.f29017e = 0;
        b bVar = b.f29028c;
        this.f29018f = bVar;
        this.f29019i = bVar;
        if (this.f29016d > 4096) {
            m31988T1(4096L);
        }
        this.f29016d = 4096L;
        this.f29021o++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f29024r = true;
        this.f29013a.close();
    }

    public boolean isEmpty() {
        return this.f29017e == 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new c();
    }

    public int size() {
        return this.f29017e;
    }

    public String toString() {
        return "QueueFile{file=" + this.f29014b + ", zero=" + this.f29022p + ", length=" + this.f29016d + ", size=" + this.f29017e + ", first=" + this.f29018f + ", last=" + this.f29019i + '}';
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m32004v1() {
        return this.f29023q != -1 && size() == this.f29023q;
    }

    /* JADX INFO: renamed from: k1 */
    static Throwable m31996k1(Throwable th) throws Throwable {
        throw th;
    }
}
