package p102I5;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import p090H5.EnumC0865a;
import p090H5.EnumC0867c;
import p090H5.InterfaceC0871g;
import p114J5.AbstractC1087c;
import p114J5.C1085a;
import p126K5.C1224b;

/* JADX INFO: renamed from: I5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0959a implements InterfaceC0871g {
    /* JADX INFO: renamed from: b */
    private static C1224b m3584b(String str, EnumC0865a enumC0865a, int i10, int i11, Charset charset, int i12, int i13) {
        if (enumC0865a == EnumC0865a.AZTEC) {
            return m3585c(AbstractC1087c.m4130d(str.getBytes(charset), i12, i13), i10, i11);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(enumC0865a)));
    }

    /* JADX INFO: renamed from: c */
    private static C1224b m3585c(C1085a c1085a, int i10, int i11) {
        C1224b c1224bM4120a = c1085a.m4120a();
        if (c1224bM4120a == null) {
            throw new IllegalStateException();
        }
        int iM4590f = c1224bM4120a.m4590f();
        int iM4589e = c1224bM4120a.m4589e();
        int iMax = Math.max(i10, iM4590f);
        int iMax2 = Math.max(i11, iM4589e);
        int iMin = Math.min(iMax / iM4590f, iMax2 / iM4589e);
        int i12 = (iMax - (iM4590f * iMin)) / 2;
        int i13 = (iMax2 - (iM4589e * iMin)) / 2;
        C1224b c1224b = new C1224b(iMax, iMax2);
        int i14 = 0;
        while (i14 < iM4589e) {
            int i15 = 0;
            int i16 = i12;
            while (i15 < iM4590f) {
                if (c1224bM4120a.m4588d(i15, i14)) {
                    c1224b.m4592j(i16, i13, iMin, iMin);
                }
                i15++;
                i16 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return c1224b;
    }

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i12 = 33;
        int i13 = 0;
        if (map != null) {
            EnumC0867c enumC0867c = EnumC0867c.CHARACTER_SET;
            if (map.containsKey(enumC0867c)) {
                charsetForName = Charset.forName(map.get(enumC0867c).toString());
            }
            EnumC0867c enumC0867c2 = EnumC0867c.ERROR_CORRECTION;
            i12 = map.containsKey(enumC0867c2) ? Integer.parseInt(map.get(enumC0867c2).toString()) : 33;
            EnumC0867c enumC0867c3 = EnumC0867c.AZTEC_LAYERS;
            if (map.containsKey(enumC0867c3)) {
                i13 = Integer.parseInt(map.get(enumC0867c3).toString());
            }
        }
        return m3584b(str, enumC0865a, i10, i11, charsetForName, i12, i13);
    }
}
