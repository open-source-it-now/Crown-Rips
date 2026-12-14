package androidx.collection;

import java.util.Arrays;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p515q.AbstractC8655a;

/* JADX INFO: renamed from: androidx.collection.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3495i implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f13023a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long[] f13024b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f13025c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f13026d;

    public C3495i() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void m14151a() {
        int i10 = this.f13026d;
        Object[] objArr = this.f13025c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f13026d = 0;
        this.f13023a = false;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3495i clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m34620e(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C3495i c3495i = (C3495i) objClone;
        c3495i.f13024b = (long[]) this.f13024b.clone();
        c3495i.f13025c = (Object[]) this.f13025c.clone();
        return c3495i;
    }

    /* JADX INFO: renamed from: c */
    public boolean m14153c(long j10) {
        return m14155e(j10) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public Object m14154d(long j10) {
        int iM37219b = AbstractC8655a.m37219b(this.f13024b, this.f13026d, j10);
        if (iM37219b < 0 || this.f13025c[iM37219b] == AbstractC3496j.f13027a) {
            return null;
        }
        return this.f13025c[iM37219b];
    }

    /* JADX INFO: renamed from: e */
    public int m14155e(long j10) {
        if (this.f13023a) {
            int i10 = this.f13026d;
            long[] jArr = this.f13024b;
            Object[] objArr = this.f13025c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC3496j.f13027a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f13023a = false;
            this.f13026d = i11;
        }
        return AbstractC8655a.m37219b(this.f13024b, this.f13026d, j10);
    }

    /* JADX INFO: renamed from: f */
    public long m14156f(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f13026d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (this.f13023a) {
            long[] jArr = this.f13024b;
            Object[] objArr = this.f13025c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC3496j.f13027a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f13023a = false;
            this.f13026d = i12;
        }
        return this.f13024b[i10];
    }

    /* JADX INFO: renamed from: h */
    public void m14157h(long j10, Object obj) {
        int iM37219b = AbstractC8655a.m37219b(this.f13024b, this.f13026d, j10);
        if (iM37219b >= 0) {
            this.f13025c[iM37219b] = obj;
            return;
        }
        int i10 = ~iM37219b;
        if (i10 < this.f13026d && this.f13025c[i10] == AbstractC3496j.f13027a) {
            this.f13024b[i10] = j10;
            this.f13025c[i10] = obj;
            return;
        }
        if (this.f13023a) {
            int i11 = this.f13026d;
            long[] jArr = this.f13024b;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f13025c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != AbstractC3496j.f13027a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f13023a = false;
                this.f13026d = i12;
                i10 = ~AbstractC8655a.m37219b(this.f13024b, i12, j10);
            }
        }
        int i14 = this.f13026d;
        if (i14 >= this.f13024b.length) {
            int iM37223f = AbstractC8655a.m37223f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f13024b, iM37223f);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.f13024b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f13025c, iM37223f);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f13025c = objArrCopyOf;
        }
        int i15 = this.f13026d;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f13024b;
            int i16 = i10 + 1;
            AbstractC7967j.m34411g(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f13025c;
            AbstractC7967j.m34412h(objArr2, objArr2, i16, i10, this.f13026d);
        }
        this.f13024b[i10] = j10;
        this.f13025c[i10] = obj;
        this.f13026d++;
    }

    /* JADX INFO: renamed from: j */
    public void m14158j(long j10) {
        int iM37219b = AbstractC8655a.m37219b(this.f13024b, this.f13026d, j10);
        if (iM37219b < 0 || this.f13025c[iM37219b] == AbstractC3496j.f13027a) {
            return;
        }
        this.f13025c[iM37219b] = AbstractC3496j.f13027a;
        this.f13023a = true;
    }

    /* JADX INFO: renamed from: k */
    public void m14159k(int i10) {
        if (this.f13025c[i10] != AbstractC3496j.f13027a) {
            this.f13025c[i10] = AbstractC3496j.f13027a;
            this.f13023a = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public int m14160l() {
        if (this.f13023a) {
            int i10 = this.f13026d;
            long[] jArr = this.f13024b;
            Object[] objArr = this.f13025c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC3496j.f13027a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f13023a = false;
            this.f13026d = i11;
        }
        return this.f13026d;
    }

    /* JADX INFO: renamed from: m */
    public Object m14161m(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f13026d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (this.f13023a) {
            long[] jArr = this.f13024b;
            Object[] objArr = this.f13025c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC3496j.f13027a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f13023a = false;
            this.f13026d = i12;
        }
        return this.f13025c[i10];
    }

    public String toString() {
        if (m14160l() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f13026d * 28);
        sb2.append('{');
        int i10 = this.f13026d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m14156f(i11));
            sb2.append('=');
            Object objM14161m = m14161m(i11);
            if (objM14161m != sb2) {
                sb2.append(objM14161m);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C3495i(int i10) {
        if (i10 == 0) {
            this.f13024b = AbstractC8655a.f32509b;
            this.f13025c = AbstractC8655a.f32510c;
        } else {
            int iM37223f = AbstractC8655a.m37223f(i10);
            this.f13024b = new long[iM37223f];
            this.f13025c = new Object[iM37223f];
        }
    }

    public /* synthetic */ C3495i(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
