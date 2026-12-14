package p314a1;

import java.util.Arrays;
import p378f1.AbstractC6405c;
import p378f1.AbstractC6412j;

/* JADX INFO: renamed from: a1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3182d {

    /* JADX INFO: renamed from: a */
    private final float[] f11322a;

    /* JADX INFO: renamed from: b */
    private final int[] f11323b;

    public C3182d(float[] fArr, int[] iArr) {
        this.f11322a = fArr;
        this.f11323b = iArr;
    }

    /* JADX INFO: renamed from: a */
    private void m12354a(C3182d c3182d) {
        int i10 = 0;
        while (true) {
            int[] iArr = c3182d.f11323b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f11322a[i10] = c3182d.f11322a[i10];
            this.f11323b[i10] = iArr[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m12355c(float f10) {
        int iBinarySearch = Arrays.binarySearch(this.f11322a, f10);
        if (iBinarySearch >= 0) {
            return this.f11323b[iBinarySearch];
        }
        int i10 = -(iBinarySearch + 1);
        if (i10 == 0) {
            return this.f11323b[0];
        }
        int[] iArr = this.f11323b;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f11322a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return AbstractC6405c.m27302c((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    /* JADX INFO: renamed from: b */
    public C3182d m12356b(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = m12355c(fArr[i10]);
        }
        return new C3182d(fArr, iArr);
    }

    /* JADX INFO: renamed from: d */
    public int[] m12357d() {
        return this.f11323b;
    }

    /* JADX INFO: renamed from: e */
    public float[] m12358e() {
        return this.f11322a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3182d c3182d = (C3182d) obj;
            if (Arrays.equals(this.f11322a, c3182d.f11322a) && Arrays.equals(this.f11323b, c3182d.f11323b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m12359f() {
        return this.f11323b.length;
    }

    /* JADX INFO: renamed from: g */
    public void m12360g(C3182d c3182d, C3182d c3182d2, float f10) {
        int[] iArr;
        if (c3182d.equals(c3182d2)) {
            m12354a(c3182d);
            return;
        }
        if (f10 <= 0.0f) {
            m12354a(c3182d);
            return;
        }
        if (f10 >= 1.0f) {
            m12354a(c3182d2);
            return;
        }
        if (c3182d.f11323b.length != c3182d2.f11323b.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c3182d.f11323b.length + " vs " + c3182d2.f11323b.length + ")");
        }
        int i10 = 0;
        while (true) {
            iArr = c3182d.f11323b;
            if (i10 >= iArr.length) {
                break;
            }
            this.f11322a[i10] = AbstractC6412j.m27344i(c3182d.f11322a[i10], c3182d2.f11322a[i10], f10);
            this.f11323b[i10] = AbstractC6405c.m27302c(f10, c3182d.f11323b[i10], c3182d2.f11323b[i10]);
            i10++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f11322a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = c3182d.f11323b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f11323b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f11322a) * 31) + Arrays.hashCode(this.f11323b);
    }
}
