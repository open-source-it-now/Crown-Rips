package p046D9;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0409r;
import p034C9.InterfaceC0418v0;
import p082G9.InterfaceC0830i;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p449k9.C7918b;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: D9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0473g extends AbstractC0409r {

    /* JADX INFO: renamed from: D9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0473g {

        /* JADX INFO: renamed from: a */
        public static final a f1560a = new a();

        private a() {
        }

        @Override // p046D9.AbstractC0473g
        /* JADX INFO: renamed from: b */
        public InterfaceC1393e mo1868b(C7918b classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            return null;
        }

        @Override // p046D9.AbstractC0473g
        /* JADX INFO: renamed from: c */
        public InterfaceC9262k mo1869c(InterfaceC1393e classDescriptor, Function0 compute) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(compute, "compute");
            return (InterfaceC9262k) compute.invoke();
        }

        @Override // p046D9.AbstractC0473g
        /* JADX INFO: renamed from: d */
        public boolean mo1870d(InterfaceC1367H moduleDescriptor) {
            Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // p046D9.AbstractC0473g
        /* JADX INFO: renamed from: e */
        public boolean mo1871e(InterfaceC0418v0 typeConstructor) {
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // p046D9.AbstractC0473g
        /* JADX INFO: renamed from: g */
        public Collection mo1873g(InterfaceC1393e classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Collection collectionMo1399p = classDescriptor.mo240k().mo1399p();
            Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
            return collectionMo1399p;
        }

        @Override // p034C9.AbstractC0409r
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC0367S mo1549a(InterfaceC0830i type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (AbstractC0367S) type;
        }

        @Override // p046D9.AbstractC0473g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public InterfaceC1393e mo1872f(InterfaceC1409m descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC1393e mo1868b(C7918b c7918b);

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC9262k mo1869c(InterfaceC1393e interfaceC1393e, Function0 function0);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo1870d(InterfaceC1367H interfaceC1367H);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo1871e(InterfaceC0418v0 interfaceC0418v0);

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC1399h mo1872f(InterfaceC1409m interfaceC1409m);

    /* JADX INFO: renamed from: g */
    public abstract Collection mo1873g(InterfaceC1393e interfaceC1393e);

    /* JADX INFO: renamed from: h */
    public abstract AbstractC0367S mo1549a(InterfaceC0830i interfaceC0830i);
}
