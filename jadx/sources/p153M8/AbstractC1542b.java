package p153M8;

/* JADX INFO: renamed from: M8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1542b implements InterfaceC1541a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1548h f5127a;

    public AbstractC1542b(InterfaceC1548h interfaceC1548h) {
        if (interfaceC1548h == null) {
            m5823x(0);
        }
        this.f5127a = interfaceC1548h;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m5823x(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 1 ? 3 : 2];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        InterfaceC1548h interfaceC1548h = this.f5127a;
        if (interfaceC1548h == null) {
            m5823x(1);
        }
        return interfaceC1548h;
    }
}
