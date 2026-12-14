package p523q7;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p535r7.C8883c;
import p535r7.C8884d;
import p535r7.InterfaceC8881a;

/* JADX INFO: renamed from: q7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8778f {
    /* JADX INFO: renamed from: a */
    public static final boolean m37633a(C8884d typeDescriptor) {
        List listM;
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        Class clsMo38003b = typeDescriptor.m38010c().mo38003b();
        int i10 = 0;
        if (!Intrinsics.m34617b(clsMo38003b, boolean[].class) && !Intrinsics.m34617b(clsMo38003b, byte[].class) && !Intrinsics.m34617b(clsMo38003b, char[].class) && !Intrinsics.m34617b(clsMo38003b, short[].class) && !Intrinsics.m34617b(clsMo38003b, int[].class) && !Intrinsics.m34617b(clsMo38003b, long[].class) && !Intrinsics.m34617b(clsMo38003b, float[].class) && !Intrinsics.m34617b(clsMo38003b, double[].class)) {
            return false;
        }
        InterfaceC8881a interfaceC8881aM38010c = typeDescriptor.m38010c();
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) typeDescriptor.m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            for (Object obj : listM38005d) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(typeDescriptor, i10)));
                i10 = i11;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        return listM.isEmpty();
    }
}
