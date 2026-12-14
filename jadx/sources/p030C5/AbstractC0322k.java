package p030C5;

import com.google.gson.AbstractC5674g;
import com.google.gson.internal.bind.TypeAdapters;
import java.io.IOException;
import java.io.Writer;
import p078G5.C0801c;

/* JADX INFO: renamed from: C5.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0322k {
    /* JADX INFO: renamed from: a */
    public static void m1223a(AbstractC5674g abstractC5674g, C0801c c0801c) {
        TypeAdapters.f22118U.mo24342d(c0801c, abstractC5674g);
    }

    /* JADX INFO: renamed from: b */
    public static Writer m1224b(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* JADX INFO: renamed from: C5.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends Writer {

        /* JADX INFO: renamed from: a */
        private final Appendable f1256a;

        /* JADX INFO: renamed from: b */
        private final C9514a f1257b = new C9514a();

        /* JADX INFO: renamed from: C5.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class C9514a implements CharSequence {

            /* JADX INFO: renamed from: a */
            char[] f1258a;

            C9514a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i10) {
                return this.f1258a[i10];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f1258a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i10, int i11) {
                return new String(this.f1258a, i10, i11 - i10);
            }
        }

        a(Appendable appendable) {
            this.f1256a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            C9514a c9514a = this.f1257b;
            c9514a.f1258a = cArr;
            this.f1256a.append(c9514a, i10, i11 + i10);
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.f1256a.append((char) i10);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
