package p535r7;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p462l8.C8206k;

/* JADX INFO: renamed from: r7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8884d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8881a f33262a;

    /* JADX INFO: renamed from: b */
    private final Function0 f33263b;

    /* JADX INFO: renamed from: c */
    private InterfaceC8075o f33264c;

    public C8884d(InterfaceC8881a typeInfo, Function0 kTypeProvider) {
        Intrinsics.checkNotNullParameter(typeInfo, "typeInfo");
        Intrinsics.checkNotNullParameter(kTypeProvider, "kTypeProvider");
        this.f33262a = typeInfo;
        this.f33263b = kTypeProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final CharSequence m38008d(C8884d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8075o m38009b() {
        if (this.f33264c == null) {
            this.f33264c = (InterfaceC8075o) this.f33263b.invoke();
        }
        InterfaceC8075o interfaceC8075o = this.f33264c;
        Intrinsics.m34619d(interfaceC8075o);
        return interfaceC8075o;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8881a m38010c() {
        return this.f33262a;
    }

    public String toString() {
        List listM;
        String strS0;
        List listM2;
        List list;
        InterfaceC8881a interfaceC8881aM38010c = m38010c();
        int i10 = 0;
        if (interfaceC8881aM38010c instanceof InterfaceC8881a.b) {
            listM = CollectionsKt.m34527m();
        } else if (interfaceC8881aM38010c instanceof InterfaceC8881a.a) {
            List listM38005d = ((InterfaceC8881a.a) m38010c()).m38005d();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM38005d, 10));
            int i11 = 0;
            for (Object obj : listM38005d) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.m34537w();
                }
                arrayList.add(new C8884d((InterfaceC8881a) obj, new C8883c(this, i11)));
                i11 = i12;
            }
            listM = arrayList;
        } else {
            if (!Intrinsics.m34617b(interfaceC8881aM38010c, InterfaceC8881a.c.f33256a)) {
                throw new C8206k();
            }
            listM = CollectionsKt.m34527m();
        }
        if (listM.isEmpty()) {
            strS0 = "";
        } else {
            InterfaceC8881a interfaceC8881aM38010c2 = m38010c();
            if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.b) {
                listM2 = CollectionsKt.m34527m();
            } else {
                if (interfaceC8881aM38010c2 instanceof InterfaceC8881a.a) {
                    List listM38005d2 = ((InterfaceC8881a.a) m38010c()).m38005d();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM38005d2, 10));
                    for (Object obj2 : listM38005d2) {
                        int i13 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.m34537w();
                        }
                        arrayList2.add(new C8884d((InterfaceC8881a) obj2, new C8883c(this, i10)));
                        i10 = i13;
                    }
                    list = arrayList2;
                } else {
                    if (!Intrinsics.m34617b(interfaceC8881aM38010c2, InterfaceC8881a.c.f33256a)) {
                        throw new C8206k();
                    }
                    listM2 = CollectionsKt.m34527m();
                }
                strS0 = CollectionsKt.m34297s0(list, ", ", "<", ">", 0, null, new Function1() { // from class: r7.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return C8884d.m38008d((C8884d) obj3);
                    }
                }, 24, null);
            }
            list = listM2;
            strS0 = CollectionsKt.m34297s0(list, ", ", "<", ">", 0, null, new Function1() { // from class: r7.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return C8884d.m38008d((C8884d) obj3);
                }
            }, 24, null);
        }
        return m38010c().mo38003b() + strS0 + (m38010c().mo38002a() ? "?" : "");
    }
}
