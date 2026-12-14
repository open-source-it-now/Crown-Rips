package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: renamed from: androidx.fragment.app.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3688J extends Writer {

    /* JADX INFO: renamed from: a */
    private final String f14625a;

    /* JADX INFO: renamed from: b */
    private StringBuilder f14626b = new StringBuilder(128);

    C3688J(String str) {
        this.f14625a = str;
    }

    /* JADX INFO: renamed from: c */
    private void m15874c() {
        if (this.f14626b.length() > 0) {
            Log.d(this.f14625a, this.f14626b.toString());
            StringBuilder sb2 = this.f14626b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m15874c();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m15874c();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                m15874c();
            } else {
                this.f14626b.append(c10);
            }
        }
    }
}
