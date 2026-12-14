package p535r7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6753k;
import p409h8.InterfaceC6758p;
import p462l8.C8206k;

/* JADX INFO: renamed from: r7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8888h {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8881a m38016a(InterfaceC6758p interfaceC6758p) {
        Intrinsics.checkNotNullParameter(interfaceC6758p, "<this>");
        if (!(interfaceC6758p instanceof InterfaceC6758p.a)) {
            if (Intrinsics.m34617b(interfaceC6758p, InterfaceC6758p.b.f26761a)) {
                return InterfaceC8881a.c.f33256a;
            }
            throw new C8206k();
        }
        if (!(interfaceC6758p instanceof InterfaceC6758p.a.C9611a)) {
            InterfaceC6758p.a aVar = (InterfaceC6758p.a) interfaceC6758p;
            return new InterfaceC8881a.b(aVar.m29602b().m29600a(), aVar.m29603c(), aVar.m29601a());
        }
        InterfaceC6758p.a.C9611a c9611a = (InterfaceC6758p.a.C9611a) interfaceC6758p;
        Class clsM29600a = c9611a.m29602b().m29600a();
        boolean zM29603c = c9611a.m29603c();
        C6753k c6753kM29601a = c9611a.m29601a();
        List listM29604d = c9611a.m29604d();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM29604d, 10));
        Iterator it = listM29604d.iterator();
        while (it.hasNext()) {
            arrayList.add(m38016a((InterfaceC6758p) it.next()));
        }
        return new InterfaceC8881a.a(clsM29600a, zM29603c, c6753kM29601a, arrayList);
    }
}
