package p351d1;

import android.graphics.Color;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p314a1.C3182d;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6405c;
import p378f1.AbstractC6412j;

/* JADX INFO: renamed from: d1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5994o implements InterfaceC5979N {

    /* JADX INFO: renamed from: a */
    private int f22808a;

    public C5994o(int i10) {
        this.f22808a = i10;
    }

    /* JADX INFO: renamed from: b */
    private C3182d m25486b(C3182d c3182d, List list) {
        int i10 = this.f22808a * 4;
        if (list.size() <= i10) {
            return c3182d;
        }
        float[] fArrM12358e = c3182d.m12358e();
        int[] iArrM12357d = c3182d.m12357d();
        int size = (list.size() - i10) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                fArr[i11] = ((Float) list.get(i10)).floatValue();
            } else {
                fArr2[i11] = ((Float) list.get(i10)).floatValue();
                i11++;
            }
            i10++;
        }
        float[] fArrM25488e = m25488e(c3182d.m12358e(), fArr);
        int length = fArrM25488e.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = fArrM25488e[i12];
            int iBinarySearch = Arrays.binarySearch(fArrM12358e, f10);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f10);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i12] = m25489c(f10, fArr2[iBinarySearch2], fArrM12358e, iArrM12357d);
            } else {
                iArr[i12] = m25487d(f10, iArrM12357d[iBinarySearch], fArr, fArr2);
            }
        }
        return new C3182d(fArrM25488e, iArr);
    }

    /* JADX INFO: renamed from: d */
    private int m25487d(float f10, int i10, float[] fArr, float[] fArr2) {
        float fM27344i;
        if (fArr2.length < 2 || f10 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 >= f10 || i11 == fArr.length - 1) {
                if (f11 <= f10) {
                    fM27344i = fArr2[i11];
                } else {
                    int i12 = i11 - 1;
                    float f12 = fArr[i12];
                    fM27344i = AbstractC6412j.m27344i(fArr2[i12], fArr2[i11], (f10 - f12) / (f11 - f12));
                }
                return Color.argb((int) (fM27344i * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: e */
    protected static float[] m25488e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            float f10 = i11 < fArr.length ? fArr[i11] : Float.NaN;
            float f11 = i12 < fArr2.length ? fArr2[i12] : Float.NaN;
            if (Float.isNaN(f11) || f10 < f11) {
                fArr3[i13] = f10;
                i11++;
            } else if (Float.isNaN(f10) || f11 < f10) {
                fArr3[i13] = f11;
                i12++;
            } else {
                fArr3[i13] = f10;
                i11++;
                i12++;
                i10++;
            }
        }
        return i10 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i10);
    }

    /* JADX INFO: renamed from: c */
    int m25489c(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f10 == fArr[0]) {
            return iArr[0];
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f12 = fArr[i10];
            if (f12 >= f10 || i10 == fArr.length - 1) {
                if (i10 == fArr.length - 1 && f10 >= f12) {
                    return Color.argb((int) (f11 * 255.0f), Color.red(iArr[i10]), Color.green(iArr[i10]), Color.blue(iArr[i10]));
                }
                int i11 = i10 - 1;
                float f13 = fArr[i11];
                int iM27302c = AbstractC6405c.m27302c((f10 - f13) / (f12 - f13), iArr[i11], iArr[i10]);
                return Color.argb((int) (f11 * 255.0f), Color.red(iM27302c), Color.green(iM27302c), Color.blue(iM27302c));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // p351d1.InterfaceC5979N
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C3182d mo25432a(AbstractC6100c abstractC6100c, float f10) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC6100c.mo25875z();
        }
        while (abstractC6100c.hasNext()) {
            arrayList.add(Float.valueOf((float) abstractC6100c.nextDouble()));
        }
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f22808a = 2;
        }
        if (z10) {
            abstractC6100c.mo25874w();
        }
        if (this.f22808a == -1) {
            this.f22808a = arrayList.size() / 4;
        }
        int i10 = this.f22808a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f22808a * 4; i13++) {
            int i14 = i13 / 4;
            double dFloatValue = ((Float) arrayList.get(i13)).floatValue();
            int i15 = i13 % 4;
            if (i15 != 0) {
                if (i15 == 1) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i14] = Color.argb(JfifUtil.MARKER_FIRST_BYTE, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i14 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i14 - 1] >= f11) {
                    fArr[i14] = f11 + 0.01f;
                } else {
                    fArr[i14] = (float) dFloatValue;
                }
            } else {
                fArr[i14] = (float) dFloatValue;
            }
        }
        return m25486b(new C3182d(fArr, iArr), arrayList);
    }
}
