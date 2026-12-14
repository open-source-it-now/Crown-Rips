package p527r;

import java.util.Arrays;

/* JADX INFO: renamed from: r.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8843a implements C8844b.a {

    /* JADX INFO: renamed from: l */
    private static float f33039l = 0.001f;

    /* JADX INFO: renamed from: b */
    private final C8844b f33041b;

    /* JADX INFO: renamed from: c */
    protected final C8845c f33042c;

    /* JADX INFO: renamed from: a */
    int f33040a = 0;

    /* JADX INFO: renamed from: d */
    private int f33043d = 8;

    /* JADX INFO: renamed from: e */
    private C8851i f33044e = null;

    /* JADX INFO: renamed from: f */
    private int[] f33045f = new int[8];

    /* JADX INFO: renamed from: g */
    private int[] f33046g = new int[8];

    /* JADX INFO: renamed from: h */
    private float[] f33047h = new float[8];

    /* JADX INFO: renamed from: i */
    private int f33048i = -1;

    /* JADX INFO: renamed from: j */
    private int f33049j = -1;

    /* JADX INFO: renamed from: k */
    private boolean f33050k = false;

    C8843a(C8844b c8844b, C8845c c8845c) {
        this.f33041b = c8844b;
        this.f33042c = c8845c;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: a */
    public float mo37766a(C8844b c8844b, boolean z10) {
        float fMo37772g = mo37772g(c8844b.f33051a);
        mo37774i(c8844b.f33051a, z10);
        C8844b.a aVar = c8844b.f33055e;
        int iMo37767b = aVar.mo37767b();
        for (int i10 = 0; i10 < iMo37767b; i10++) {
            C8851i c8851iMo37768c = aVar.mo37768c(i10);
            mo37775j(c8851iMo37768c, aVar.mo37772g(c8851iMo37768c) * fMo37772g, z10);
        }
        return fMo37772g;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: b */
    public int mo37767b() {
        return this.f33040a;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: c */
    public C8851i mo37768c(int i10) {
        int i11 = this.f33048i;
        for (int i12 = 0; i11 != -1 && i12 < this.f33040a; i12++) {
            if (i12 == i10) {
                return this.f33042c.f33060d[this.f33045f[i11]];
            }
            i11 = this.f33046g[i11];
        }
        return null;
    }

    @Override // p527r.C8844b.a
    public final void clear() {
        int i10 = this.f33048i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33040a; i11++) {
            C8851i c8851i = this.f33042c.f33060d[this.f33045f[i10]];
            if (c8851i != null) {
                c8851i.m37852d(this.f33041b);
            }
            i10 = this.f33046g[i10];
        }
        this.f33048i = -1;
        this.f33049j = -1;
        this.f33050k = false;
        this.f33040a = 0;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: d */
    public void mo37769d() {
        int i10 = this.f33048i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33040a; i11++) {
            float[] fArr = this.f33047h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f33046g[i10];
        }
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: e */
    public float mo37770e(int i10) {
        int i11 = this.f33048i;
        for (int i12 = 0; i11 != -1 && i12 < this.f33040a; i12++) {
            if (i12 == i10) {
                return this.f33047h[i11];
            }
            i11 = this.f33046g[i11];
        }
        return 0.0f;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: f */
    public boolean mo37771f(C8851i c8851i) {
        int i10 = this.f33048i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f33040a; i11++) {
            if (this.f33045f[i10] == c8851i.f33102c) {
                return true;
            }
            i10 = this.f33046g[i10];
        }
        return false;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: g */
    public final float mo37772g(C8851i c8851i) {
        int i10 = this.f33048i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33040a; i11++) {
            if (this.f33045f[i10] == c8851i.f33102c) {
                return this.f33047h[i10];
            }
            i10 = this.f33046g[i10];
        }
        return 0.0f;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: h */
    public final void mo37773h(C8851i c8851i, float f10) {
        if (f10 == 0.0f) {
            mo37774i(c8851i, true);
            return;
        }
        int i10 = this.f33048i;
        if (i10 == -1) {
            this.f33048i = 0;
            this.f33047h[0] = f10;
            this.f33045f[0] = c8851i.f33102c;
            this.f33046g[0] = -1;
            c8851i.f33112s++;
            c8851i.m37850a(this.f33041b);
            this.f33040a++;
            if (this.f33050k) {
                return;
            }
            int i11 = this.f33049j + 1;
            this.f33049j = i11;
            int[] iArr = this.f33045f;
            if (i11 >= iArr.length) {
                this.f33050k = true;
                this.f33049j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f33040a; i13++) {
            int i14 = this.f33045f[i10];
            int i15 = c8851i.f33102c;
            if (i14 == i15) {
                this.f33047h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f33046g[i10];
        }
        int length = this.f33049j;
        int i16 = length + 1;
        if (this.f33050k) {
            int[] iArr2 = this.f33045f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f33045f;
        if (length >= iArr3.length && this.f33040a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f33045f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f33045f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f33043d * 2;
            this.f33043d = i18;
            this.f33050k = false;
            this.f33049j = length - 1;
            this.f33047h = Arrays.copyOf(this.f33047h, i18);
            this.f33045f = Arrays.copyOf(this.f33045f, this.f33043d);
            this.f33046g = Arrays.copyOf(this.f33046g, this.f33043d);
        }
        this.f33045f[length] = c8851i.f33102c;
        this.f33047h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f33046g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f33046g[length] = this.f33048i;
            this.f33048i = length;
        }
        c8851i.f33112s++;
        c8851i.m37850a(this.f33041b);
        int i19 = this.f33040a + 1;
        this.f33040a = i19;
        if (!this.f33050k) {
            this.f33049j++;
        }
        int[] iArr7 = this.f33045f;
        if (i19 >= iArr7.length) {
            this.f33050k = true;
        }
        if (this.f33049j >= iArr7.length) {
            this.f33050k = true;
            this.f33049j = iArr7.length - 1;
        }
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: i */
    public final float mo37774i(C8851i c8851i, boolean z10) {
        if (this.f33044e == c8851i) {
            this.f33044e = null;
        }
        int i10 = this.f33048i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f33040a) {
            if (this.f33045f[i10] == c8851i.f33102c) {
                if (i10 == this.f33048i) {
                    this.f33048i = this.f33046g[i10];
                } else {
                    int[] iArr = this.f33046g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    c8851i.m37852d(this.f33041b);
                }
                c8851i.f33112s--;
                this.f33040a--;
                this.f33045f[i10] = -1;
                if (this.f33050k) {
                    this.f33049j = i10;
                }
                return this.f33047h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f33046g[i10];
        }
        return 0.0f;
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: j */
    public void mo37775j(C8851i c8851i, float f10, boolean z10) {
        float f11 = f33039l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f33048i;
            if (i10 == -1) {
                this.f33048i = 0;
                this.f33047h[0] = f10;
                this.f33045f[0] = c8851i.f33102c;
                this.f33046g[0] = -1;
                c8851i.f33112s++;
                c8851i.m37850a(this.f33041b);
                this.f33040a++;
                if (this.f33050k) {
                    return;
                }
                int i11 = this.f33049j + 1;
                this.f33049j = i11;
                int[] iArr = this.f33045f;
                if (i11 >= iArr.length) {
                    this.f33050k = true;
                    this.f33049j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f33040a; i13++) {
                int i14 = this.f33045f[i10];
                int i15 = c8851i.f33102c;
                if (i14 == i15) {
                    float[] fArr = this.f33047h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f33039l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f33048i) {
                            this.f33048i = this.f33046g[i10];
                        } else {
                            int[] iArr2 = this.f33046g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            c8851i.m37852d(this.f33041b);
                        }
                        if (this.f33050k) {
                            this.f33049j = i10;
                        }
                        c8851i.f33112s--;
                        this.f33040a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f33046g[i10];
            }
            int length = this.f33049j;
            int i16 = length + 1;
            if (this.f33050k) {
                int[] iArr3 = this.f33045f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f33045f;
            if (length >= iArr4.length && this.f33040a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f33045f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f33045f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f33043d * 2;
                this.f33043d = i18;
                this.f33050k = false;
                this.f33049j = length - 1;
                this.f33047h = Arrays.copyOf(this.f33047h, i18);
                this.f33045f = Arrays.copyOf(this.f33045f, this.f33043d);
                this.f33046g = Arrays.copyOf(this.f33046g, this.f33043d);
            }
            this.f33045f[length] = c8851i.f33102c;
            this.f33047h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f33046g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f33046g[length] = this.f33048i;
                this.f33048i = length;
            }
            c8851i.f33112s++;
            c8851i.m37850a(this.f33041b);
            this.f33040a++;
            if (!this.f33050k) {
                this.f33049j++;
            }
            int i19 = this.f33049j;
            int[] iArr8 = this.f33045f;
            if (i19 >= iArr8.length) {
                this.f33050k = true;
                this.f33049j = iArr8.length - 1;
            }
        }
    }

    @Override // p527r.C8844b.a
    /* JADX INFO: renamed from: k */
    public void mo37776k(float f10) {
        int i10 = this.f33048i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33040a; i11++) {
            float[] fArr = this.f33047h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f33046g[i10];
        }
    }

    public String toString() {
        int i10 = this.f33048i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f33040a; i11++) {
            str = ((str + " -> ") + this.f33047h[i10] + " : ") + this.f33042c.f33060d[this.f33045f[i10]];
            i10 = this.f33046g[i10];
        }
        return str;
    }
}
