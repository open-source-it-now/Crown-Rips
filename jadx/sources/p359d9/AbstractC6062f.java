package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p386f9.C6520o;
import p410h9.AbstractC6771f;
import p410h9.C6773h;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p436j9.AbstractC7798d;
import p436j9.C7802h;
import p474m9.AbstractC8296i;

/* JADX INFO: renamed from: d9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6062f {
    /* JADX INFO: renamed from: a */
    public static final C6047A m25708a(C6520o proto, InterfaceC6769d nameResolver, C6773h typeTable, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        AbstractC8296i.f propertySignature = AbstractC6878a.f27193d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        AbstractC6878a.d dVar = (AbstractC6878a.d) AbstractC6771f.m29646a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        if (z10) {
            AbstractC7798d.a aVarM33929c = C7802h.f30168a.m33929c(proto, nameResolver, typeTable, z12);
            if (aVarM33929c == null) {
                return null;
            }
            return C6047A.f22906b.m25620b(aVarM33929c);
        }
        if (!z11 || !dVar.m30049J()) {
            return null;
        }
        C6047A.a aVar = C6047A.f22906b;
        AbstractC6878a.c cVarM30044E = dVar.m30044E();
        Intrinsics.checkNotNullExpressionValue(cVarM30044E, "getSyntheticMethod(...)");
        return aVar.m25621c(nameResolver, cVarM30044E);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C6047A m25709b(C6520o c6520o, InterfaceC6769d interfaceC6769d, C6773h c6773h, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        if ((i10 & 32) != 0) {
            z12 = true;
        }
        return m25708a(c6520o, interfaceC6769d, c6773h, z10, z11, z12);
    }
}
