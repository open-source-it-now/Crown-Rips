package p527r;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.Arrays;

/* JADX INFO: renamed from: r.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8852j implements C8844b.a {

    /* JADX INFO: renamed from: n */
    private static float f33123n = 0.001f;

    /* JADX INFO: renamed from: a */
    private final int f33124a = -1;

    /* JADX INFO: renamed from: b */
    private int f33125b = 16;

    /* JADX INFO: renamed from: c */
    private int f33126c = 16;

    /* JADX INFO: renamed from: d */
    int[] f33127d = new int[16];

    /* JADX INFO: renamed from: e */
    int[] f33128e = new int[16];

    /* JADX INFO: renamed from: f */
    int[] f33129f = new int[16];

    /* JADX INFO: renamed from: g */
    float[] f33130g = new float[16];

    /* JADX INFO: renamed from: h */
    int[] f33131h = new int[16];

    /* JADX INFO: renamed from: i */
    int[] f33132i = new int[16];

    /* JADX INFO: renamed from: j */
    int f33133j = 0;

    /* JADX INFO: renamed from: k */
    int f33134k = -1;

    /* JADX INFO: renamed from: l */
    private final C8844b f33135l;

    /* JADX INFO: renamed from: m */
    protected final C8845c f33136m;

    C8852j(C8844b c8844b, C8845c c8845c) {
        this.f33135l = c8844b;
        this.f33136m = c8845c;
        clear();
    }

    /* JADX INFO: renamed from: l */
    private void m37857l(C8851i c8851i, int i10) {
        int[] iArr;
        int i11 = c8851i.f33102c % this.f33126c;
        int[] iArr2 = this.f33127d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f33128e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f33128e[i10] = -1;
    }

    /* JADX INFO: renamed from: m */
    private void m37858m(int i10, C8851i c8851i, float f10) {
        this.f33129f[i10] = c8851i.f33102c;
        this.f33130g[i10] = f10;
        this.f33131h[i10] = -1;
        this.f33132i[i10] = -1;
        c8851i.m37850a(this.f33135l);
        c8851i.f33112s++;
        this.f33133j++;
    }

    /* JADX INFO: renamed from: n */
    private int m37859n() {
        for (int i10 = 0; i10 < this.f33125b; i10++) {
            if (this.f33129f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    private void m37860o() {
        int i10 = this.f33125b * 2;
        this.f33129f = Arrays.copyOf(this.f33129f, i10);
        this.f33130g = Arrays.copyOf(this.f33130g, i10);
        this.f33131h = Arrays.copyOf(this.f33131h, i10);
        this.f33132i = Arrays.copyOf(this.f33132i, i10);
        this.f33128e = Arrays.copyOf(this.f33128e, i10);
        for (int i11 = this.f33125b; i11 < i10; i11++) {
            this.f33129f[i11] = -1;
            this.f33128e[i11] = -1;
        }
        this.f33125b = i10;
    }

    /* JADX INFO: renamed from: q */
    private void m37861q(int i10, C8851i c8851i, float f10) {
        int iM37859n = m37859n();
        m37858m(iM37859n, c8851i, f10);
        if (i10 != -1) {
            this.f33131h[iM37859n] = i10;
            int[] iArr = this.f33132i;
            iArr[iM37859n] = iArr[i10];
            iArr[i10] = iM37859n;
        } else {
            this.f33131h[iM37859n] = -1;
            if (this.f33133j > 0) {
                this.f33132i[iM37859n] = this.f33134k;
                this.f33134k = iM37859n;
            } else {
                this.f33132i[iM37859n] = -1;
            }
        }
        int i11 = this.f33132i[iM37859n];
        if (i11 != -1) {
            this.f33131h[i11] = iM37859n;
        }
        m37857l(c8851i, iM37859n);
    }

    /* JADX INFO: renamed from: r */
    private void m37862r(C8851i c8851i) {
        int[] iArr;
        int i10;
        int i11 = c8851i.f33102c;
        int i12 = i11 % this.f33126c;
        int[] iArr2 = this.f33127d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f33129f[i13] == i11) {
            int[] iArr3 = this.f33128e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f33128e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f33129f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f33129f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: a */
    public float mo37766a(C8844b c8844b, boolean z10) {
        float fMo37772g = mo37772g(c8844b.f33051a);
        mo37774i(c8844b.f33051a, z10);
        C8852j c8852j = (C8852j) c8844b.f33055e;
        int iMo37767b = c8852j.mo37767b();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMo37767b) {
            int i12 = c8852j.f33129f[i11];
            if (i12 != -1) {
                mo37775j(this.f33136m.f33060d[i12], c8852j.f33130g[i11] * fMo37772g, z10);
                i10++;
            }
            i11++;
        }
        return fMo37772g;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: b */
    public int mo37767b() {
        return this.f33133j;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: c */
    public C8851i mo37768c(int i10) {
        int i11 = this.f33133j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f33134k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f33136m.f33060d[this.f33129f[i12]];
            }
            i12 = this.f33132i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p527r.C8844b.a
    public void clear() {
        int i10 = this.f33133j;
        for (int i11 = 0; i11 < i10; i11++) {
            C8851i c8851iMo37768c = mo37768c(i11);
            if (c8851iMo37768c != null) {
                c8851iMo37768c.m37852d(this.f33135l);
            }
        }
        for (int i12 = 0; i12 < this.f33125b; i12++) {
            this.f33129f[i12] = -1;
            this.f33128e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f33126c; i13++) {
            this.f33127d[i13] = -1;
        }
        this.f33133j = 0;
        this.f33134k = -1;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: d */
    public void mo37769d() {
        int i10 = this.f33133j;
        int i11 = this.f33134k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f33130g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f33132i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: e */
    public float mo37770e(int i10) {
        int i11 = this.f33133j;
        int i12 = this.f33134k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f33130g[i12];
            }
            i12 = this.f33132i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: f */
    public boolean mo37771f(C8851i c8851i) {
        return m37863p(c8851i) != -1;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: g */
    public float mo37772g(C8851i c8851i) {
        int iM37863p = m37863p(c8851i);
        if (iM37863p != -1) {
            return this.f33130g[iM37863p];
        }
        return 0.0f;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: h */
    public void mo37773h(C8851i c8851i, float f10) {
        float f11 = f33123n;
        if (f10 > (-f11) && f10 < f11) {
            mo37774i(c8851i, true);
            return;
        }
        if (this.f33133j == 0) {
            m37858m(0, c8851i, f10);
            m37857l(c8851i, 0);
            this.f33134k = 0;
            return;
        }
        int iM37863p = m37863p(c8851i);
        if (iM37863p != -1) {
            this.f33130g[iM37863p] = f10;
            return;
        }
        if (this.f33133j + 1 >= this.f33125b) {
            m37860o();
        }
        int i10 = this.f33133j;
        int i11 = this.f33134k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f33129f[i11];
            int i15 = c8851i.f33102c;
            if (i14 == i15) {
                this.f33130g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f33132i[i11];
            if (i11 == -1) {
                break;
            }
        }
        m37861q(i12, c8851i, f10);
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: i */
    public float mo37774i(C8851i c8851i, boolean z10) {
        int iM37863p = m37863p(c8851i);
        if (iM37863p == -1) {
            return 0.0f;
        }
        m37862r(c8851i);
        float f10 = this.f33130g[iM37863p];
        if (this.f33134k == iM37863p) {
            this.f33134k = this.f33132i[iM37863p];
        }
        this.f33129f[iM37863p] = -1;
        int[] iArr = this.f33131h;
        int i10 = iArr[iM37863p];
        if (i10 != -1) {
            int[] iArr2 = this.f33132i;
            iArr2[i10] = iArr2[iM37863p];
        }
        int i11 = this.f33132i[iM37863p];
        if (i11 != -1) {
            iArr[i11] = iArr[iM37863p];
        }
        this.f33133j--;
        c8851i.f33112s--;
        if (z10) {
            c8851i.m37852d(this.f33135l);
        }
        return f10;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: j */
    public void mo37775j(C8851i c8851i, float f10, boolean z10) {
        float f11 = f33123n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iM37863p = m37863p(c8851i);
            if (iM37863p == -1) {
                mo37773h(c8851i, f10);
                return;
            }
            float[] fArr = this.f33130g;
            float f12 = fArr[iM37863p] + f10;
            fArr[iM37863p] = f12;
            float f13 = f33123n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iM37863p] = 0.0f;
            mo37774i(c8851i, z10);
        }
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: k */
    public void mo37776k(float f10) {
        int i10 = this.f33133j;
        int i11 = this.f33134k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f33130g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f33132i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public int m37863p(C8851i c8851i) {
        if (this.f33133j != 0 && c8851i != null) {
            int i10 = c8851i.f33102c;
            int i11 = this.f33127d[i10 % this.f33126c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f33129f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f33128e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f33129f[i11] != i10);
            if (i11 != -1 && this.f33129f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f33133j;
        for (int i11 = 0; i11 < i10; i11++) {
            C8851i c8851iMo37768c = mo37768c(i11);
            if (c8851iMo37768c != null) {
                String str2 = str + c8851iMo37768c + " = " + mo37770e(i11) + " ";
                int iM37863p = m37863p(c8851iMo37768c);
                String str3 = str2 + "[p: ";
                String str4 = (this.f33131h[iM37863p] != -1 ? str3 + this.f33136m.f33060d[this.f33129f[this.f33131h[iM37863p]]] : str3 + DevicePublicKeyStringDef.NONE) + ", n: ";
                str = (this.f33132i[iM37863p] != -1 ? str4 + this.f33136m.f33060d[this.f33129f[this.f33132i[iM37863p]]] : str4 + DevicePublicKeyStringDef.NONE) + "]";
            }
        }
        return str + " }";
    }
}
