package p186P5;

import android.support.v4.media.session.AbstractC3267b;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p090H5.C0872h;
import p090H5.EnumC0865a;
import p090H5.EnumC0867c;
import p090H5.InterfaceC0871g;
import p126K5.C1224b;
import p198Q5.C2072d;
import p198Q5.EnumC2071c;

/* JADX INFO: renamed from: P5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1914a implements InterfaceC0871g {
    /* JADX INFO: renamed from: b */
    private static C1224b m7400b(byte[][] bArr, int i10) {
        int i11 = i10 * 2;
        C1224b c1224b = new C1224b(bArr[0].length + i11, bArr.length + i11);
        c1224b.m4586b();
        int iM4589e = (c1224b.m4589e() - i10) - 1;
        int i12 = 0;
        while (i12 < bArr.length) {
            byte[] bArr2 = bArr[i12];
            for (int i13 = 0; i13 < bArr[0].length; i13++) {
                if (bArr2[i13] == 1) {
                    c1224b.m4591h(i13 + i10, iM4589e);
                }
            }
            i12++;
            iM4589e--;
        }
        return c1224b;
    }

    /* JADX INFO: renamed from: c */
    private static C1224b m7401c(C2072d c2072d, String str, int i10, int i11, int i12, int i13) throws C0872h {
        boolean z10;
        c2072d.m7961e(str, i10);
        byte[][] bArrM7951b = c2072d.m7962f().m7951b(1, 4);
        if ((i12 > i11) != (bArrM7951b[0].length < bArrM7951b.length)) {
            bArrM7951b = m7402d(bArrM7951b);
            z10 = true;
        } else {
            z10 = false;
        }
        int length = i11 / bArrM7951b[0].length;
        int length2 = i12 / bArrM7951b.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return m7400b(bArrM7951b, i13);
        }
        byte[][] bArrM7951b2 = c2072d.m7962f().m7951b(length, length << 2);
        if (z10) {
            bArrM7951b2 = m7402d(bArrM7951b2);
        }
        return m7400b(bArrM7951b2, i13);
    }

    /* JADX INFO: renamed from: d */
    private static byte[][] m7402d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a != EnumC0865a.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(enumC0865a)));
        }
        C2072d c2072d = new C2072d();
        int i12 = 30;
        int i13 = 2;
        if (map != null) {
            EnumC0867c enumC0867c = EnumC0867c.PDF417_COMPACT;
            if (map.containsKey(enumC0867c)) {
                c2072d.m7963h(Boolean.valueOf(map.get(enumC0867c).toString()).booleanValue());
            }
            EnumC0867c enumC0867c2 = EnumC0867c.PDF417_COMPACTION;
            if (map.containsKey(enumC0867c2)) {
                c2072d.m7964i(EnumC2071c.valueOf(map.get(enumC0867c2).toString()));
            }
            EnumC0867c enumC0867c3 = EnumC0867c.PDF417_DIMENSIONS;
            if (map.containsKey(enumC0867c3)) {
                AbstractC3267b.m12643a(map.get(enumC0867c3));
                throw null;
            }
            EnumC0867c enumC0867c4 = EnumC0867c.MARGIN;
            i12 = map.containsKey(enumC0867c4) ? Integer.parseInt(map.get(enumC0867c4).toString()) : 30;
            EnumC0867c enumC0867c5 = EnumC0867c.ERROR_CORRECTION;
            i13 = map.containsKey(enumC0867c5) ? Integer.parseInt(map.get(enumC0867c5).toString()) : 2;
            EnumC0867c enumC0867c6 = EnumC0867c.CHARACTER_SET;
            if (map.containsKey(enumC0867c6)) {
                c2072d.m7965j(Charset.forName(map.get(enumC0867c6).toString()));
            }
        }
        return m7401c(c2072d, str, i13, i10, i11, i12);
    }
}
