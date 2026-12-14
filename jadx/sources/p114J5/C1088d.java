package p114J5;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.internal.p502ws.WebSocketProtocol;
import p126K5.C1223a;

/* JADX INFO: renamed from: J5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1088d {

    /* JADX INFO: renamed from: b */
    static final String[] f3492b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: c */
    static final int[][] f3493c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: d */
    private static final int[][] f3494d;

    /* JADX INFO: renamed from: e */
    static final int[][] f3495e;

    /* JADX INFO: renamed from: a */
    private final byte[] f3496a;

    /* JADX INFO: renamed from: J5.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1090f c1090f, C1090f c1090f2) {
            return c1090f.m4146d() - c1090f2.m4146d();
        }
    }

    static {
        int[] iArr = {5, UserVerificationMethods.USER_VERIFY_HANDPRINT};
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iArr);
        f3494d = iArr2;
        iArr2[0][32] = 1;
        for (int i10 = 65; i10 <= 90; i10++) {
            f3494d[0][i10] = i10 - 63;
        }
        f3494d[1][32] = 1;
        for (int i11 = 97; i11 <= 122; i11++) {
            f3494d[1][i11] = i11 - 95;
        }
        f3494d[2][32] = 1;
        for (int i12 = 48; i12 <= 57; i12++) {
            f3494d[2][i12] = i12 - 46;
        }
        int[] iArr3 = f3494d[2];
        iArr3[44] = 12;
        iArr3[46] = 13;
        int[] iArr4 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, WebSocketProtocol.PAYLOAD_SHORT, 127};
        for (int i13 = 0; i13 < 28; i13++) {
            f3494d[3][iArr4[i13]] = i13;
        }
        int[] iArr5 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i14 = 0; i14 < 31; i14++) {
            int i15 = iArr5[i14];
            if (i15 > 0) {
                f3494d[4][i15] = i14;
            }
        }
        int[][] iArr6 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f3495e = iArr6;
        for (int[] iArr7 : iArr6) {
            Arrays.fill(iArr7, -1);
        }
        int[][] iArr8 = f3495e;
        iArr8[0][4] = 0;
        int[] iArr9 = iArr8[1];
        iArr9[4] = 0;
        iArr9[0] = 28;
        iArr8[3][4] = 0;
        int[] iArr10 = iArr8[2];
        iArr10[4] = 0;
        iArr10[0] = 15;
    }

    public C1088d(byte[] bArr) {
        this.f3496a = bArr;
    }

    /* JADX INFO: renamed from: b */
    private static Collection m4136b(Iterable iterable) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C1090f c1090f = (C1090f) it.next();
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    linkedList.add(c1090f);
                    break;
                }
                C1090f c1090f2 = (C1090f) it2.next();
                if (c1090f2.m4148f(c1090f)) {
                    break;
                }
                if (c1090f.m4148f(c1090f2)) {
                    it2.remove();
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: c */
    private void m4137c(C1090f c1090f, int i10, Collection collection) {
        char c10 = (char) (this.f3496a[i10] & 255);
        boolean z10 = f3494d[c1090f.m4147e()][c10] > 0;
        C1090f c1090fM4144b = null;
        for (int i11 = 0; i11 <= 4; i11++) {
            int i12 = f3494d[i11][c10];
            if (i12 > 0) {
                if (c1090fM4144b == null) {
                    c1090fM4144b = c1090f.m4144b(i10);
                }
                if (!z10 || i11 == c1090f.m4147e() || i11 == 2) {
                    collection.add(c1090fM4144b.m4149g(i11, i12));
                }
                if (!z10 && f3495e[c1090f.m4147e()][i11] >= 0) {
                    collection.add(c1090fM4144b.m4150h(i11, i12));
                }
            }
        }
        if (c1090f.m4145c() > 0 || f3494d[c1090f.m4147e()][c10] == 0) {
            collection.add(c1090f.m4143a(i10));
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m4138d(C1090f c1090f, int i10, int i11, Collection collection) {
        C1090f c1090fM4144b = c1090f.m4144b(i10);
        collection.add(c1090fM4144b.m4149g(4, i11));
        if (c1090f.m4147e() != 4) {
            collection.add(c1090fM4144b.m4150h(4, i11));
        }
        if (i11 == 3 || i11 == 4) {
            collection.add(c1090fM4144b.m4149g(2, 16 - i11).m4149g(2, 1));
        }
        if (c1090f.m4145c() > 0) {
            collection.add(c1090f.m4143a(i10).m4143a(i10 + 1));
        }
    }

    /* JADX INFO: renamed from: e */
    private Collection m4139e(Iterable iterable, int i10) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m4137c((C1090f) it.next(), i10, linkedList);
        }
        return m4136b(linkedList);
    }

    /* JADX INFO: renamed from: f */
    private static Collection m4140f(Iterable iterable, int i10, int i11) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m4138d((C1090f) it.next(), i10, i11, linkedList);
        }
        return m4136b(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    /* JADX INFO: renamed from: a */
    public C1223a m4141a() {
        int i10;
        Collection collectionSingletonList = Collections.singletonList(C1090f.f3500e);
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f3496a;
            if (i11 >= bArr.length) {
                return ((C1090f) Collections.min(collectionSingletonList, new a())).m4151i(this.f3496a);
            }
            int i12 = i11 + 1;
            byte b10 = i12 < bArr.length ? bArr[i12] : (byte) 0;
            byte b11 = bArr[i11];
            if (b11 != 13) {
                if (b11 != 44) {
                    if (b11 != 46) {
                        if (b11 == 58 && b10 == 32) {
                            i10 = 5;
                        } else {
                            i10 = 0;
                        }
                    } else if (b10 == 32) {
                        i10 = 3;
                    } else {
                        i10 = 0;
                    }
                } else if (b10 == 32) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
            } else if (b10 == 10) {
                i10 = 2;
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                collectionSingletonList = m4140f(collectionSingletonList, i11, i10);
                i11 = i12;
            } else {
                collectionSingletonList = m4139e(collectionSingletonList, i11);
            }
            i11++;
        }
    }
}
