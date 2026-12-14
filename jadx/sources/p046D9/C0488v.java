package p046D9;

import p034C9.InterfaceC0418v0;

/* JADX INFO: renamed from: D9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C0488v implements InterfaceC0490x {
    C0488v() {
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ void m1982b(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i10) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p046D9.InterfaceC0490x
    /* JADX INFO: renamed from: a */
    public boolean mo1983a(InterfaceC0418v0 interfaceC0418v0, InterfaceC0418v0 interfaceC0418v1) {
        if (interfaceC0418v0 == null) {
            m1982b(3);
        }
        if (interfaceC0418v1 == null) {
            m1982b(4);
        }
        return interfaceC0418v0.equals(interfaceC0418v1);
    }
}
