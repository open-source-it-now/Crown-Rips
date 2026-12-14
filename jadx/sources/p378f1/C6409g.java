package p378f1;

import p096I.AbstractC0909n;

/* JADX INFO: renamed from: f1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6409g {

    /* JADX INFO: renamed from: a */
    private final String[] f24690a = new String[5];

    /* JADX INFO: renamed from: b */
    private final long[] f24691b = new long[5];

    /* JADX INFO: renamed from: c */
    private int f24692c = 0;

    /* JADX INFO: renamed from: d */
    private int f24693d = 0;

    /* JADX INFO: renamed from: a */
    public void m27308a(String str) {
        int i10 = this.f24692c;
        if (i10 == 5) {
            this.f24693d++;
            return;
        }
        this.f24690a[i10] = str;
        this.f24691b[i10] = System.nanoTime();
        AbstractC0909n.m3462a(str);
        this.f24692c++;
    }

    /* JADX INFO: renamed from: b */
    public float m27309b(String str) {
        int i10 = this.f24693d;
        if (i10 > 0) {
            this.f24693d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f24692c - 1;
        this.f24692c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f24690a[i11])) {
            AbstractC0909n.m3463b();
            return (System.nanoTime() - this.f24691b[this.f24692c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f24690a[this.f24692c] + ".");
    }
}
