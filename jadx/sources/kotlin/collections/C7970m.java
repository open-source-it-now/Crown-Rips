package kotlin.collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7970m extends C7969l {

    /* JADX INFO: renamed from: kotlin.collections.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7961d implements RandomAccess {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int[] f30696b;

        a(int[] iArr) {
            this.f30696b = iArr;
        }

        @Override // kotlin.collections.AbstractC7959b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return m34431p(((Number) obj).intValue());
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC7959b
        /* JADX INFO: renamed from: d */
        public int mo34352d() {
            return this.f30696b.length;
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer get(int i10) {
            return Integer.valueOf(this.f30696b[i10]);
        }

        /* JADX INFO: renamed from: g */
        public int m34429g(int i10) {
            return C7972o.m34464Q(this.f30696b, i10);
        }

        /* JADX INFO: renamed from: i */
        public int m34430i(int i10) {
            return C7972o.m34500p0(this.f30696b, i10);
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return m34429g(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC7959b, java.util.Collection
        public boolean isEmpty() {
            return this.f30696b.length == 0;
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return m34430i(((Number) obj).intValue());
            }
            return -1;
        }

        /* JADX INFO: renamed from: p */
        public boolean m34431p(int i10) {
            return C7972o.m34434B(this.f30696b, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m34407c(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new a(iArr);
    }

    /* JADX INFO: renamed from: d */
    public static List m34408d(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        List listM34514a = AbstractC7973p.m34514a(objArr);
        Intrinsics.checkNotNullExpressionValue(listM34514a, "asList(...)");
        return listM34514a;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m34409e(byte[] bArr, byte[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    /* JADX INFO: renamed from: f */
    public static int[] m34410f(int[] iArr, int[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(iArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    /* JADX INFO: renamed from: g */
    public static long[] m34411g(long[] jArr, long[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(jArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    /* JADX INFO: renamed from: h */
    public static Object[] m34412h(Object[] objArr, Object[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(objArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ byte[] m34413i(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        return m34409e(bArr, bArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int[] m34414j(int[] iArr, int[] iArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = iArr.length;
        }
        return m34410f(iArr, iArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object[] m34415k(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return m34412h(objArr, objArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m34416l(byte[] bArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        C7968k.m34406b(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: m */
    public static Object[] m34417m(Object[] objArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        C7968k.m34406b(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: n */
    public static final void m34418n(int[] iArr, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Arrays.fill(iArr, i11, i12, i10);
    }

    /* JADX INFO: renamed from: o */
    public static final void m34419o(long[] jArr, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        Arrays.fill(jArr, i10, i11, j10);
    }

    /* JADX INFO: renamed from: p */
    public static void m34420p(Object[] objArr, Object obj, int i10, int i11) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, obj);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m34421q(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = iArr.length;
        }
        m34418n(iArr, i10, i11, i12);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m34422r(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = jArr.length;
        }
        m34419o(jArr, j10, i10, i11);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m34423s(Object[] objArr, Object obj, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = objArr.length;
        }
        m34420p(objArr, obj, i10, i11);
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m34424t(byte[] bArr, byte[] elements) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        Intrinsics.m34619d(bArrCopyOf);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: u */
    public static Object[] m34425u(Object[] objArr, Object[] elements) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int length = objArr.length;
        int length2 = elements.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(elements, 0, objArrCopyOf, length, length2);
        Intrinsics.m34619d(objArrCopyOf);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: v */
    public static void m34426v(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m34427w(Object[] objArr, Comparator comparator) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }
}
