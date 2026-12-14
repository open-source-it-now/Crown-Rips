package p153M8;

import java.util.Map;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1400h0;
import p449k9.C7919c;
import p486n9.AbstractC8369n;

/* JADX INFO: renamed from: M8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1544d implements InterfaceC1543c {

    /* JADX INFO: renamed from: a */
    private final AbstractC0367S f5128a;

    /* JADX INFO: renamed from: b */
    private final Map f5129b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1400h0 f5130c;

    public C1544d(AbstractC0367S abstractC0367S, Map map, InterfaceC1400h0 interfaceC1400h0) {
        if (abstractC0367S == null) {
            m5828b(0);
        }
        if (map == null) {
            m5828b(1);
        }
        if (interfaceC1400h0 == null) {
            m5828b(2);
        }
        this.f5128a = abstractC0367S;
        this.f5129b = map;
        this.f5130c = interfaceC1400h0;
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ void m5828b(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        Map map = this.f5129b;
        if (map == null) {
            m5828b(4);
        }
        return map;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: d */
    public C7919c mo5825d() {
        return InterfaceC1543c.a.m5827a(this);
    }

    @Override // p153M8.InterfaceC1543c
    public AbstractC0367S getType() {
        AbstractC0367S abstractC0367S = this.f5128a;
        if (abstractC0367S == null) {
            m5828b(3);
        }
        return abstractC0367S;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo5826j() {
        InterfaceC1400h0 interfaceC1400h0 = this.f5130c;
        if (interfaceC1400h0 == null) {
            m5828b(5);
        }
        return interfaceC1400h0;
    }

    public String toString() {
        return AbstractC8369n.f31650h.mo35970N(this, null);
    }
}
