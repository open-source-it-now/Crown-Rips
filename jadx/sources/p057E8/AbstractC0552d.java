package p057E8;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8067g;
import p069F8.AbstractC0719j1;
import p069F8.C0715i0;
import p069F8.C0720k;
import p141L8.InterfaceC1398g0;
import p386f9.C6515j;
import p386f9.C6526u;
import p410h9.C6768c;
import p410h9.C6773h;
import p436j9.C7799e;
import p436j9.C7802h;
import p624y9.C9425K;

/* JADX INFO: renamed from: E8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0552d {

    /* JADX INFO: renamed from: E8.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f1820a = new a();

        a() {
            super(2, C9425K.class, "loadFunction", "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1398g0 invoke(C9425K p10, C6515j p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return p10.m40102s(p11);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8067g m2228a(Function function) {
        Intrinsics.checkNotNullParameter(function, "<this>");
        Metadata metadata = (Metadata) function.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrM34230d1 = metadata.m34230d1();
        if (strArrM34230d1.length == 0) {
            strArrM34230d1 = null;
        }
        if (strArrM34230d1 == null) {
            return null;
        }
        Pair pairM33923j = C7802h.m33923j(strArrM34230d1, metadata.m34231d2());
        C7799e c7799e = (C7799e) pairM33923j.getFirst();
        C6515j c6515j = (C6515j) pairM33923j.getSecond();
        C6768c c6768c = new C6768c(metadata.m34233mv(), (metadata.m34235xi() & 8) != 0);
        Class<?> cls = function.getClass();
        C6526u c6526uM28166r0 = c6515j.m28166r0();
        Intrinsics.checkNotNullExpressionValue(c6526uM28166r0, "getTypeTable(...)");
        return new C0715i0(C0720k.f2334d, (InterfaceC1398g0) AbstractC0719j1.m2897h(cls, c6515j, c7799e, new C6773h(c6526uM28166r0), c6768c, a.f1820a));
    }
}
