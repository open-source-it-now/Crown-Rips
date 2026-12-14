package p034C9;

import p046D9.AbstractC0473g;

/* JADX INFO: renamed from: C9.D0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0342D0 extends AbstractC0340C0 {

    /* JADX INFO: renamed from: a */
    private final EnumC0362N0 f1302a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0367S f1303b;

    public C0342D0(EnumC0362N0 enumC0362N0, AbstractC0367S abstractC0367S) {
        if (enumC0362N0 == null) {
            m1280d(0);
        }
        if (abstractC0367S == null) {
            m1280d(1);
        }
        this.f1302a = enumC0362N0;
        this.f1303b = abstractC0367S;
    }

    /* JADX INFO: renamed from: d */
    private static /* synthetic */ void m1280d(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: a */
    public InterfaceC0338B0 mo1266a(AbstractC0473g abstractC0473g) {
        if (abstractC0473g == null) {
            m1280d(6);
        }
        return new C0342D0(this.f1302a, abstractC0473g.mo1549a(this.f1303b));
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: b */
    public EnumC0362N0 mo1267b() {
        EnumC0362N0 enumC0362N0 = this.f1302a;
        if (enumC0362N0 == null) {
            m1280d(4);
        }
        return enumC0362N0;
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: c */
    public boolean mo1268c() {
        return false;
    }

    @Override // p034C9.InterfaceC0338B0
    public AbstractC0367S getType() {
        AbstractC0367S abstractC0367S = this.f1303b;
        if (abstractC0367S == null) {
            m1280d(5);
        }
        return abstractC0367S;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0342D0(AbstractC0367S abstractC0367S) {
        this(EnumC0362N0.INVARIANT, abstractC0367S);
        if (abstractC0367S == null) {
            m1280d(2);
        }
    }
}
