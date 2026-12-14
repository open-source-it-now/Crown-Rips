package p474m9;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: m9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8288a implements InterfaceC8303p {

    /* JADX INFO: renamed from: a */
    protected int f31367a = 0;

    /* JADX INFO: renamed from: g */
    C8309v m35497g() {
        return new C8309v(this);
    }

    /* JADX INFO: renamed from: h */
    public void m35498h(OutputStream outputStream) throws IOException {
        int iMo27666c = mo27666c();
        C8293f c8293fM35588I = C8293f.m35588I(outputStream, C8293f.m35609t(C8293f.m35610u(iMo27666c) + iMo27666c));
        c8293fM35588I.m35646n0(iMo27666c);
        mo27669f(c8293fM35588I);
        c8293fM35588I.m35616H();
    }

    /* JADX INFO: renamed from: m9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a implements InterfaceC8303p.a {
        /* JADX INFO: renamed from: h */
        protected static C8309v m35499h(InterfaceC8303p interfaceC8303p) {
            return new C8309v(interfaceC8303p);
        }

        /* JADX INFO: renamed from: m9.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9626a extends FilterInputStream {

            /* JADX INFO: renamed from: a */
            private int f31368a;

            C9626a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f31368a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f31368a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f31368a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f31368a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f31368a));
                if (jSkip >= 0) {
                    this.f31368a = (int) (((long) this.f31368a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f31368a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f31368a -= i13;
                }
                return i13;
            }
        }
    }
}
