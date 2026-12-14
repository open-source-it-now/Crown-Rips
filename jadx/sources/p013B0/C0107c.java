package p013B0;

import java.util.Objects;

/* JADX INFO: renamed from: B0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0107c {

    /* JADX INFO: renamed from: a */
    private final AbstractC0108d[] f449a;

    /* JADX INFO: renamed from: b */
    private final String f450b;

    /* JADX INFO: renamed from: c */
    private final byte[] f451c;

    /* JADX INFO: renamed from: d */
    private final int f452d;

    public C0107c(String str, AbstractC0108d[] abstractC0108dArr) {
        this.f450b = str;
        this.f451c = null;
        this.f449a = abstractC0108dArr;
        this.f452d = 0;
    }

    /* JADX INFO: renamed from: a */
    private void m479a(int i10) {
        if (i10 == this.f452d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + m480c(this.f452d) + " expected, but got " + m480c(i10));
    }

    /* JADX INFO: renamed from: c */
    private String m480c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    /* JADX INFO: renamed from: b */
    public String m481b() {
        m479a(0);
        return this.f450b;
    }

    public C0107c(byte[] bArr, AbstractC0108d[] abstractC0108dArr) {
        Objects.requireNonNull(bArr);
        this.f451c = bArr;
        this.f450b = null;
        this.f449a = abstractC0108dArr;
        this.f452d = 1;
    }
}
