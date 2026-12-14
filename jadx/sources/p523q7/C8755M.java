package p523q7;

import expo.modules.kotlin.types.InterfaceC6298b;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p357d7.C6038s;
import p535r7.C8884d;

/* JADX INFO: renamed from: q7.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8755M implements InterfaceC8764W {

    /* JADX INFO: renamed from: a */
    private final List f32808a;

    public C8755M(List providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.f32808a = providers;
    }

    @Override // p523q7.InterfaceC8764W
    /* JADX INFO: renamed from: a */
    public InterfaceC6298b mo37518a(C8884d typeDescriptor) throws C6038s {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        Iterator it = this.f32808a.iterator();
        while (it.hasNext()) {
            try {
                return ((InterfaceC8764W) it.next()).mo37518a(typeDescriptor);
            } catch (C6038s unused) {
            }
        }
        throw new C6038s(typeDescriptor);
    }
}
