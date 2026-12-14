package p527r;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: r.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8850h extends C8844b {

    /* JADX INFO: renamed from: g */
    private int f33089g;

    /* JADX INFO: renamed from: h */
    private C8851i[] f33090h;

    /* JADX INFO: renamed from: i */
    private C8851i[] f33091i;

    /* JADX INFO: renamed from: j */
    private int f33092j;

    /* JADX INFO: renamed from: k */
    b f33093k;

    /* JADX INFO: renamed from: l */
    C8845c f33094l;

    /* JADX INFO: renamed from: r.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C8851i c8851i, C8851i c8851i2) {
            return c8851i.f33102c - c8851i2.f33102c;
        }
    }

    /* JADX INFO: renamed from: r.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b {

        /* JADX INFO: renamed from: a */
        C8851i f33096a;

        /* JADX INFO: renamed from: b */
        C8850h f33097b;

        public b(C8850h c8850h) {
            this.f33097b = c8850h;
        }

        /* JADX INFO: renamed from: a */
        public boolean m37844a(C8851i c8851i, float f10) {
            boolean z10 = true;
            if (!this.f33096a.f33100a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = c8851i.f33108o[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f33096a.f33108o[i10] = f12;
                    } else {
                        this.f33096a.f33108o[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f33096a.f33108o;
                float f13 = fArr[i11] + (c8851i.f33108o[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f33096a.f33108o[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                C8850h.this.m37842G(this.f33096a);
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m37845b(C8851i c8851i) {
            this.f33096a = c8851i;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m37846c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f33096a.f33108o[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m37847d(C8851i c8851i) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = c8851i.f33108o[i10];
                float f11 = this.f33096a.f33108o[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m37848e() {
            Arrays.fill(this.f33096a.f33108o, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f33096a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f33096a.f33108o[i10] + " ";
                }
            }
            return str + "] " + this.f33096a;
        }
    }

    public C8850h(C8845c c8845c) {
        super(c8845c);
        this.f33089g = 128;
        this.f33090h = new C8851i[128];
        this.f33091i = new C8851i[128];
        this.f33092j = 0;
        this.f33093k = new b(this);
        this.f33094l = c8845c;
    }

    /* JADX INFO: renamed from: F */
    private final void m37841F(C8851i c8851i) {
        int i10;
        int i11 = this.f33092j + 1;
        C8851i[] c8851iArr = this.f33090h;
        if (i11 > c8851iArr.length) {
            C8851i[] c8851iArr2 = (C8851i[]) Arrays.copyOf(c8851iArr, c8851iArr.length * 2);
            this.f33090h = c8851iArr2;
            this.f33091i = (C8851i[]) Arrays.copyOf(c8851iArr2, c8851iArr2.length * 2);
        }
        C8851i[] c8851iArr3 = this.f33090h;
        int i12 = this.f33092j;
        c8851iArr3[i12] = c8851i;
        int i13 = i12 + 1;
        this.f33092j = i13;
        if (i13 > 1 && c8851iArr3[i12].f33102c > c8851i.f33102c) {
            int i14 = 0;
            while (true) {
                i10 = this.f33092j;
                if (i14 >= i10) {
                    break;
                }
                this.f33091i[i14] = this.f33090h[i14];
                i14++;
            }
            Arrays.sort(this.f33091i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f33092j; i15++) {
                this.f33090h[i15] = this.f33091i[i15];
            }
        }
        c8851i.f33100a = true;
        c8851i.m37850a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m37842G(C8851i c8851i) {
        int i10 = 0;
        while (i10 < this.f33092j) {
            if (this.f33090h[i10] == c8851i) {
                while (true) {
                    int i11 = this.f33092j;
                    if (i10 >= i11 - 1) {
                        this.f33092j = i11 - 1;
                        c8851i.f33100a = false;
                        return;
                    } else {
                        C8851i[] c8851iArr = this.f33090h;
                        int i12 = i10 + 1;
                        c8851iArr[i10] = c8851iArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // p527r.C8844b
    /* JADX INFO: renamed from: B */
    public void mo37780B(C8846d c8846d, C8844b c8844b, boolean z10) {
        C8851i c8851i = c8844b.f33051a;
        if (c8851i == null) {
            return;
        }
        C8844b.a aVar = c8844b.f33055e;
        int iMo37767b = aVar.mo37767b();
        for (int i10 = 0; i10 < iMo37767b; i10++) {
            C8851i c8851iMo37768c = aVar.mo37768c(i10);
            float fMo37770e = aVar.mo37770e(i10);
            this.f33093k.m37845b(c8851iMo37768c);
            if (this.f33093k.m37844a(c8851i, fMo37770e)) {
                m37841F(c8851iMo37768c);
            }
            this.f33052b += c8844b.f33052b * fMo37770e;
        }
        m37842G(c8851i);
    }

    @Override // p527r.C8844b, p527r.C8846d.a
    /* JADX INFO: renamed from: b */
    public void mo37784b(C8851i c8851i) {
        this.f33093k.m37845b(c8851i);
        this.f33093k.m37848e();
        c8851i.f33108o[c8851i.f33104e] = 1.0f;
        m37841F(c8851i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // p527r.C8844b, p527r.C8846d.a
    /* JADX INFO: renamed from: c */
    public C8851i mo37785c(C8846d c8846d, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f33092j; i11++) {
            C8851i c8851i = this.f33090h[i11];
            if (!zArr[c8851i.f33102c]) {
                this.f33093k.m37845b(c8851i);
                if (i10 == -1) {
                    if (this.f33093k.m37846c()) {
                        i10 = i11;
                    }
                } else if (this.f33093k.m37847d(this.f33090h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f33090h[i10];
    }

    @Override // p527r.C8844b, p527r.C8846d.a
    public void clear() {
        this.f33092j = 0;
        this.f33052b = 0.0f;
    }

    @Override // p527r.C8844b, p527r.C8846d.a
    public boolean isEmpty() {
        return this.f33092j == 0;
    }

    @Override // p527r.C8844b
    public String toString() {
        String str = " goal -> (" + this.f33052b + ") : ";
        for (int i10 = 0; i10 < this.f33092j; i10++) {
            this.f33093k.m37845b(this.f33090h[i10]);
            str = str + this.f33093k + " ";
        }
        return str;
    }
}
