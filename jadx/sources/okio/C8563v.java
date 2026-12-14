package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractC7961d;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8563v extends AbstractC7961d implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final a f32308d = new a(null);

    /* JADX INFO: renamed from: b */
    private final C8552k[] f32309b;

    /* JADX INFO: renamed from: c */
    private final int[] f32310c;

    /* JADX INFO: renamed from: okio.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final void m37066a(long j10, C8549h c8549h, int i10, List list, int i11, int i12, List list2) {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (((C8552k) list.get(i17)).m37013x() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C8552k c8552k = (C8552k) list.get(i11);
            C8552k c8552k2 = (C8552k) list.get(i12 - 1);
            if (i16 == c8552k.m37013x()) {
                int iIntValue = ((Number) list2.get(i11)).intValue();
                int i18 = i11 + 1;
                C8552k c8552k3 = (C8552k) list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                c8552k = c8552k3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (c8552k.m37004f(i16) == c8552k2.m37004f(i16)) {
                int iMin = Math.min(c8552k.m37013x(), c8552k2.m37013x());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && c8552k.m37004f(i20) == c8552k2.m37004f(i20); i20++) {
                    i19++;
                }
                long jM37068c = j10 + m37068c(c8549h) + ((long) 2) + ((long) i19) + 1;
                c8549h.writeInt(-i19);
                c8549h.writeInt(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    c8549h.writeInt(c8552k.m37004f(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((C8552k) list.get(i13)).m37013x()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c8549h.writeInt(((Number) list2.get(i13)).intValue());
                    return;
                } else {
                    C8549h c8549h2 = new C8549h();
                    c8549h.writeInt(((int) (m37068c(c8549h2) + jM37068c)) * (-1));
                    m37066a(jM37068c, c8549h2, i21, list, i13, i12, list2);
                    c8549h.mo36961P0(c8549h2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((C8552k) list.get(i23 - 1)).m37004f(i16) != ((C8552k) list.get(i23)).m37004f(i16)) {
                    i22++;
                }
            }
            long jM37068c2 = j10 + m37068c(c8549h) + ((long) 2) + ((long) (i22 * 2));
            c8549h.writeInt(i22);
            c8549h.writeInt(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte bM37004f = ((C8552k) list.get(i24)).m37004f(i16);
                if (i24 == i13 || bM37004f != ((C8552k) list.get(i24 - 1)).m37004f(i16)) {
                    c8549h.writeInt(bM37004f & 255);
                }
            }
            C8549h c8549h3 = new C8549h();
            while (i13 < i12) {
                byte bM37004f2 = ((C8552k) list.get(i13)).m37004f(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (bM37004f2 != ((C8552k) list.get(i26)).m37004f(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == ((C8552k) list.get(i13)).m37013x()) {
                    c8549h.writeInt(((Number) list2.get(i13)).intValue());
                    j11 = jM37068c2;
                } else {
                    c8549h.writeInt(((int) (m37068c(c8549h3) + jM37068c2)) * (-1));
                    j11 = jM37068c2;
                    m37066a(j11, c8549h3, i16 + 1, list, i13, i15, list2);
                }
                jM37068c2 = j11;
                i13 = i15;
            }
            c8549h.mo36961P0(c8549h3);
        }

        /* JADX INFO: renamed from: b */
        static /* synthetic */ void m37067b(a aVar, long j10, C8549h c8549h, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            aVar.m37066a(j10, c8549h, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        /* JADX INFO: renamed from: c */
        private final long m37068c(C8549h c8549h) {
            return c8549h.size() / ((long) 4);
        }

        /* JADX INFO: renamed from: d */
        public final C8563v m37069d(C8552k... byteStrings) {
            Intrinsics.checkNotNullParameter(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new C8563v(new C8552k[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listR0 = AbstractC7967j.m34467R0(byteStrings);
            CollectionsKt.m34541A(listR0);
            int size = listR0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(CollectionsKt.m34526l(listR0, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((C8552k) listR0.get(0)).m37013x() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listR0.size()) {
                C8552k c8552k = (C8552k) listR0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listR0.size()) {
                    C8552k c8552k2 = (C8552k) listR0.get(i15);
                    if (!c8552k2.m37014y(c8552k)) {
                        break;
                    }
                    if (c8552k2.m37013x() == c8552k.m37013x()) {
                        throw new IllegalArgumentException(("duplicate option: " + c8552k2).toString());
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        listR0.remove(i15);
                        ((Number) arrayList.remove(i15)).intValue();
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C8549h c8549h = new C8549h();
            m37067b(this, 0L, c8549h, 0, listR0, 0, 0, arrayList, 53, null);
            int iM37068c = (int) m37068c(c8549h);
            int[] iArr = new int[iM37068c];
            for (int i16 = 0; i16 < iM37068c; i16++) {
                iArr[i16] = c8549h.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            return new C8563v((C8552k[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ C8563v(C8552k[] c8552kArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(c8552kArr, iArr);
    }

    /* JADX INFO: renamed from: n */
    public static final C8563v m37059n(C8552k... c8552kArr) {
        return f32308d.m37069d(c8552kArr);
    }

    @Override // kotlin.collections.AbstractC7959b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C8552k) {
            return m37060f((C8552k) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC7959b
    /* JADX INFO: renamed from: d */
    public int mo34352d() {
        return this.f32309b.length;
    }

    /* JADX INFO: renamed from: f */
    public /* bridge */ boolean m37060f(C8552k c8552k) {
        return super.contains(c8552k);
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C8552k get(int i10) {
        return this.f32309b[i10];
    }

    /* JADX INFO: renamed from: i */
    public final C8552k[] m37062i() {
        return this.f32309b;
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C8552k) {
            return m37064l((C8552k) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public final int[] m37063k() {
        return this.f32310c;
    }

    /* JADX INFO: renamed from: l */
    public /* bridge */ int m37064l(C8552k c8552k) {
        return super.indexOf(c8552k);
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C8552k) {
            return m37065m((C8552k) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public /* bridge */ int m37065m(C8552k c8552k) {
        return super.lastIndexOf(c8552k);
    }

    private C8563v(C8552k[] c8552kArr, int[] iArr) {
        this.f32309b = c8552kArr;
        this.f32310c = iArr;
    }
}
