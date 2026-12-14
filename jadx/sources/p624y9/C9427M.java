package p624y9;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p141L8.InterfaceC1400h0;
import p386f9.C6508c;
import p386f9.C6519n;
import p410h9.AbstractC6766a;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;

/* JADX INFO: renamed from: y9.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9427M implements InterfaceC9449j {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6769d f35310a;

    /* JADX INFO: renamed from: b */
    private final AbstractC6766a f35311b;

    /* JADX INFO: renamed from: c */
    private final Function1 f35312c;

    /* JADX INFO: renamed from: d */
    private final Map f35313d;

    public C9427M(C6519n proto, InterfaceC6769d nameResolver, AbstractC6766a metadataVersion, Function1 classSource) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(classSource, "classSource");
        this.f35310a = nameResolver;
        this.f35311b = metadataVersion;
        this.f35312c = classSource;
        List listM28262K = proto.m28262K();
        Intrinsics.checkNotNullExpressionValue(listM28262K, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(listM28262K, 10)), 16));
        for (Object obj : listM28262K) {
            linkedHashMap.put(AbstractC9426L.m40105a(this.f35310a, ((C6508c) obj).m27837J0()), obj);
        }
        this.f35313d = linkedHashMap;
    }

    @Override // p624y9.InterfaceC9449j
    /* JADX INFO: renamed from: a */
    public C9448i mo25763a(C7918b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        C6508c c6508c = (C6508c) this.f35313d.get(classId);
        if (c6508c == null) {
            return null;
        }
        return new C9448i(this.f35310a, c6508c, this.f35311b, (InterfaceC1400h0) this.f35312c.invoke(classId));
    }

    /* JADX INFO: renamed from: b */
    public final Collection m40107b() {
        return this.f35313d.keySet();
    }
}
