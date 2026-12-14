package p405h4;

import com.facebook.react.uimanager.C4858m;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4875w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p024C.AbstractC0225d;
import p462l8.C8206k;

/* JADX INFO: renamed from: h4.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6724o {

    /* JADX INFO: renamed from: a */
    public static final C6724o f26619a = new C6724o();

    /* JADX INFO: renamed from: h4.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26620a;

        static {
            int[] iArr = new int[EnumC4875w.values().length];
            try {
                iArr[EnumC4875w.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4875w.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26620a = iArr;
        }
    }

    private C6724o() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007e A[PHI: r6
  0x007e: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v1 int), (r6v5 int) binds: [B:5:0x0013, B:8:0x0018, B:11:0x003d, B:12:0x003f, B:13:0x0041, B:24:0x0099, B:21:0x0089, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    private final List m29510b(C6732w[] c6732wArr) {
        int i10;
        int i11;
        C6732w[] c6732wArr2 = c6732wArr;
        List listR0 = AbstractC7967j.m34467R0(c6732wArr2);
        int i12 = 1;
        int length = c6732wArr2.length - 1;
        int i13 = 1;
        int i14 = 0;
        while (i13 < length) {
            if (c6732wArr2[i13].m29541a() == null && (i11 = i13 + i14) >= i12) {
                int i15 = i11 - 1;
                Float fM29542b = ((C6732w) listR0.get(i15)).m29542b();
                int i16 = i11 + 1;
                Float fM29542b2 = ((C6732w) listR0.get(i16)).m29542b();
                Float fM29542b3 = ((C6732w) listR0.get(i11)).m29542b();
                if (fM29542b == null || fM29542b2 == null || fM29542b3 == null) {
                    i10 = length;
                } else {
                    float fFloatValue = fM29542b3.floatValue() - fM29542b.floatValue();
                    float fFloatValue2 = fM29542b2.floatValue() - fM29542b3.floatValue();
                    float fFloatValue3 = fM29542b2.floatValue() - fM29542b.floatValue();
                    Integer numM29541a = ((C6732w) listR0.get(i15)).m29541a();
                    Integer numM29541a2 = ((C6732w) listR0.get(i16)).m29541a();
                    if (C4858m.m21177a(fFloatValue, fFloatValue2)) {
                        listR0.remove(i11);
                        i14--;
                    } else if (C4858m.m21177a(fFloatValue, 0.0f)) {
                        ((C6732w) listR0.get(i11)).m29543c(numM29541a2);
                    } else if (C4858m.m21177a(fFloatValue2, 0.0f)) {
                        ((C6732w) listR0.get(i11)).m29543c(numM29541a);
                    } else {
                        ArrayList arrayList = new ArrayList(9);
                        if (fFloatValue > fFloatValue2) {
                            int i17 = 0;
                            while (i17 < 7) {
                                arrayList.add(new C6732w(null, Float.valueOf(fM29542b.floatValue() + (((i17 + 7.0f) / 13.0f) * fFloatValue))));
                                i17++;
                                length = length;
                            }
                            i10 = length;
                            arrayList.add(new C6732w(null, Float.valueOf(fM29542b3.floatValue() + (0.33333334f * fFloatValue2))));
                            arrayList.add(new C6732w(null, Float.valueOf(fM29542b3.floatValue() + (fFloatValue2 * 0.6666667f))));
                        } else {
                            i10 = length;
                            arrayList.add(new C6732w(null, Float.valueOf(fM29542b.floatValue() + (0.33333334f * fFloatValue))));
                            arrayList.add(new C6732w(null, Float.valueOf(fM29542b.floatValue() + (0.6666667f * fFloatValue))));
                            for (int i18 = 0; i18 < 7; i18++) {
                                arrayList.add(new C6732w(null, Float.valueOf(fM29542b3.floatValue() + ((i18 / 13.0f) * fFloatValue2))));
                            }
                        }
                        double dLog = Math.log(0.5d) / ((double) ((float) Math.log(fFloatValue / fFloatValue3)));
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            C6732w c6732w = (C6732w) next;
                            if (c6732w.m29542b() != null) {
                                float fPow = (float) Math.pow((c6732w.m29542b().floatValue() - fM29542b.floatValue()) / fFloatValue3, dLog);
                                if (Math.abs(fPow) <= Float.MAX_VALUE && !Float.isNaN(fPow) && numM29541a != null) {
                                    int iIntValue = numM29541a.intValue();
                                    if (numM29541a2 != null) {
                                        c6732w.m29543c(Integer.valueOf(AbstractC0225d.m879c(iIntValue, numM29541a2.intValue(), fPow)));
                                    }
                                }
                            }
                        }
                        listR0.remove(i11);
                        listR0.addAll(i11, arrayList);
                        i14 += 8;
                    }
                    i10 = length;
                }
            } else {
                i10 = length;
            }
            i13++;
            c6732wArr2 = c6732wArr;
            length = i10;
            i12 = 1;
        }
        return listR0;
    }

    /* JADX INFO: renamed from: c */
    private final Float m29511c(C4874v c4874v, float f10) {
        if (c4874v == null) {
            return null;
        }
        int i10 = a.f26620a[c4874v.m21244a().ordinal()];
        if (i10 == 1) {
            return Float.valueOf(C4878z.m21281i(c4874v.m21245b(0.0f)) / f10);
        }
        if (i10 == 2) {
            return Float.valueOf(c4874v.m21245b(1.0f));
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: a */
    public final List m29512a(List colorStops, float f10) {
        Intrinsics.checkNotNullParameter(colorStops, "colorStops");
        int size = colorStops.size();
        C6732w[] c6732wArr = new C6732w[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            c6732wArr[i11] = new C6732w(null, null, 3, null);
        }
        Float fM29511c = m29511c(((C6723n) colorStops.get(0)).m29509b(), f10);
        float fFloatValue = fM29511c != null ? fM29511c.floatValue() : 0.0f;
        int size2 = colorStops.size();
        int i12 = 0;
        boolean z10 = false;
        while (i12 < size2) {
            C6723n c6723n = (C6723n) colorStops.get(i12);
            Float fM29511c2 = m29511c(c6723n.m29509b(), f10);
            if (fM29511c2 == null) {
                fM29511c2 = i12 == 0 ? Float.valueOf(0.0f) : i12 == colorStops.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (fM29511c2 != null) {
                fFloatValue = Math.max(fM29511c2.floatValue(), fFloatValue);
                c6732wArr[i12] = new C6732w(c6723n.m29508a(), Float.valueOf(fFloatValue));
            } else {
                z10 = true;
            }
            i12++;
        }
        if (z10) {
            for (int i13 = 1; i13 < size; i13++) {
                Float fM29542b = c6732wArr[i13].m29542b();
                Float fM29542b2 = c6732wArr[i10].m29542b();
                int i14 = i13 - i10;
                int i15 = i14 - 1;
                if (fM29542b != null && fM29542b2 != null && i15 > 0) {
                    float fFloatValue2 = (fM29542b.floatValue() - fM29542b2.floatValue()) / i14;
                    if (1 <= i15) {
                        int i16 = 1;
                        while (true) {
                            int i17 = i10 + i16;
                            c6732wArr[i17] = new C6732w(((C6723n) colorStops.get(i17)).m29508a(), Float.valueOf(fM29542b2.floatValue() + (i16 * fFloatValue2)));
                            if (i16 == i15) {
                                break;
                            }
                            i16++;
                        }
                    }
                    i10 = i13;
                }
            }
        }
        return m29510b(c6732wArr);
    }
}
