package p090H5;

import java.util.Map;
import p102I5.C0959a;
import p126K5.C1224b;
import p150M5.C1526a;
import p174O5.C1796b;
import p174O5.C1798d;
import p174O5.C1800f;
import p174O5.C1802h;
import p174O5.C1804j;
import p174O5.C1805k;
import p174O5.C1806l;
import p174O5.C1809o;
import p174O5.C1813s;
import p186P5.C1914a;
import p210R5.C2159a;

/* JADX INFO: renamed from: H5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0869e implements InterfaceC0871g {

    /* JADX INFO: renamed from: H5.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f2800a;

        static {
            int[] iArr = new int[EnumC0865a.values().length];
            f2800a = iArr;
            try {
                iArr[EnumC0865a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2800a[EnumC0865a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2800a[EnumC0865a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2800a[EnumC0865a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2800a[EnumC0865a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2800a[EnumC0865a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2800a[EnumC0865a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2800a[EnumC0865a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2800a[EnumC0865a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2800a[EnumC0865a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2800a[EnumC0865a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2800a[EnumC0865a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2800a[EnumC0865a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        InterfaceC0871g c1805k;
        switch (a.f2800a[enumC0865a.ordinal()]) {
            case 1:
                c1805k = new C1805k();
                break;
            case 2:
                c1805k = new C1813s();
                break;
            case 3:
                c1805k = new C1804j();
                break;
            case 4:
                c1805k = new C1809o();
                break;
            case 5:
                c1805k = new C2159a();
                break;
            case 6:
                c1805k = new C1800f();
                break;
            case 7:
                c1805k = new C1802h();
                break;
            case 8:
                c1805k = new C1798d();
                break;
            case 9:
                c1805k = new C1806l();
                break;
            case 10:
                c1805k = new C1914a();
                break;
            case 11:
                c1805k = new C1796b();
                break;
            case 12:
                c1805k = new C1526a();
                break;
            case 13:
                c1805k = new C0959a();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(enumC0865a)));
        }
        return c1805k.mo3322a(str, enumC0865a, i10, i11, map);
    }
}
