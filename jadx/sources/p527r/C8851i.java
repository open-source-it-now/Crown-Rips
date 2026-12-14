package p527r;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: r.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8851i implements Comparable {

    /* JADX INFO: renamed from: x */
    private static int f33099x = 1;

    /* JADX INFO: renamed from: a */
    public boolean f33100a;

    /* JADX INFO: renamed from: b */
    private String f33101b;

    /* JADX INFO: renamed from: f */
    public float f33105f;

    /* JADX INFO: renamed from: p */
    a f33109p;

    /* JADX INFO: renamed from: c */
    public int f33102c = -1;

    /* JADX INFO: renamed from: d */
    int f33103d = -1;

    /* JADX INFO: renamed from: e */
    public int f33104e = 0;

    /* JADX INFO: renamed from: i */
    public boolean f33106i = false;

    /* JADX INFO: renamed from: n */
    float[] f33107n = new float[9];

    /* JADX INFO: renamed from: o */
    float[] f33108o = new float[9];

    /* JADX INFO: renamed from: q */
    C8844b[] f33110q = new C8844b[16];

    /* JADX INFO: renamed from: r */
    int f33111r = 0;

    /* JADX INFO: renamed from: s */
    public int f33112s = 0;

    /* JADX INFO: renamed from: t */
    boolean f33113t = false;

    /* JADX INFO: renamed from: u */
    int f33114u = -1;

    /* JADX INFO: renamed from: v */
    float f33115v = 0.0f;

    /* JADX INFO: renamed from: w */
    HashSet f33116w = null;

    /* JADX INFO: renamed from: r.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C8851i(a aVar, String str) {
        this.f33109p = aVar;
    }

    /* JADX INFO: renamed from: c */
    static void m37849c() {
        f33099x++;
    }

    /* JADX INFO: renamed from: a */
    public final void m37850a(C8844b c8844b) {
        int i10 = 0;
        while (true) {
            int i11 = this.f33111r;
            if (i10 >= i11) {
                C8844b[] c8844bArr = this.f33110q;
                if (i11 >= c8844bArr.length) {
                    this.f33110q = (C8844b[]) Arrays.copyOf(c8844bArr, c8844bArr.length * 2);
                }
                C8844b[] c8844bArr2 = this.f33110q;
                int i12 = this.f33111r;
                c8844bArr2[i12] = c8844b;
                this.f33111r = i12 + 1;
                return;
            }
            if (this.f33110q[i10] == c8844b) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8851i c8851i) {
        return this.f33102c - c8851i.f33102c;
    }

    /* JADX INFO: renamed from: d */
    public final void m37852d(C8844b c8844b) {
        int i10 = this.f33111r;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f33110q[i11] == c8844b) {
                while (i11 < i10 - 1) {
                    C8844b[] c8844bArr = this.f33110q;
                    int i12 = i11 + 1;
                    c8844bArr[i11] = c8844bArr[i12];
                    i11 = i12;
                }
                this.f33111r--;
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m37853e() {
        this.f33101b = null;
        this.f33109p = a.UNKNOWN;
        this.f33104e = 0;
        this.f33102c = -1;
        this.f33103d = -1;
        this.f33105f = 0.0f;
        this.f33106i = false;
        this.f33113t = false;
        this.f33114u = -1;
        this.f33115v = 0.0f;
        int i10 = this.f33111r;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33110q[i11] = null;
        }
        this.f33111r = 0;
        this.f33112s = 0;
        this.f33100a = false;
        Arrays.fill(this.f33108o, 0.0f);
    }

    /* JADX INFO: renamed from: f */
    public void m37854f(C8846d c8846d, float f10) {
        this.f33105f = f10;
        this.f33106i = true;
        this.f33113t = false;
        this.f33114u = -1;
        this.f33115v = 0.0f;
        int i10 = this.f33111r;
        this.f33103d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33110q[i11].m37779A(c8846d, this, false);
        }
        this.f33111r = 0;
    }

    /* JADX INFO: renamed from: h */
    public void m37855h(a aVar, String str) {
        this.f33109p = aVar;
    }

    /* JADX INFO: renamed from: j */
    public final void m37856j(C8846d c8846d, C8844b c8844b) {
        int i10 = this.f33111r;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33110q[i11].mo37780B(c8846d, c8844b, false);
        }
        this.f33111r = 0;
    }

    public String toString() {
        if (this.f33101b != null) {
            return "" + this.f33101b;
        }
        return "" + this.f33102c;
    }
}
