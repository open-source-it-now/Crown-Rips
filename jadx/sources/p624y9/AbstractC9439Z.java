package p624y9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0831j;
import p141L8.AbstractC1420r0;
import p141L8.C1360A;
import p141L8.C1368I;
import p386f9.C6508c;
import p386f9.C6523r;
import p410h9.AbstractC6772g;
import p410h9.C6773h;
import p410h9.InterfaceC6769d;
import p449k9.C7922f;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: y9.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9439Z {
    /* JADX INFO: renamed from: a */
    public static final Pair m40151a(C6508c c6508c, InterfaceC6769d nameResolver, C6773h typeTable) {
        List listM27850W0;
        Intrinsics.checkNotNullParameter(c6508c, "<this>");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<Integer> listM27845R0 = c6508c.m27845R0();
        Intrinsics.checkNotNullExpressionValue(listM27845R0, "getMultiFieldValueClassUnderlyingNameList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM27845R0, 10));
        for (Integer num : listM27845R0) {
            Intrinsics.m34619d(num);
            arrayList.add(AbstractC9426L.m40106b(nameResolver, num.intValue()));
        }
        Pair pairM35247a = AbstractC8213r.m35247a(Integer.valueOf(c6508c.m27848U0()), Integer.valueOf(c6508c.m27847T0()));
        if (Intrinsics.m34617b(pairM35247a, AbstractC8213r.m35247a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> listM27849V0 = c6508c.m27849V0();
            Intrinsics.checkNotNullExpressionValue(listM27849V0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            listM27850W0 = new ArrayList(CollectionsKt.m34538x(listM27849V0, 10));
            for (Integer num2 : listM27849V0) {
                Intrinsics.m34619d(num2);
                listM27850W0.add(typeTable.m29668a(num2.intValue()));
            }
        } else {
            if (!Intrinsics.m34617b(pairM35247a, AbstractC8213r.m35247a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + AbstractC9426L.m40106b(nameResolver, c6508c.m27837J0()) + " has illegal multi-field value class representation").toString());
            }
            listM27850W0 = c6508c.m27850W0();
        }
        return AbstractC8213r.m35247a(arrayList, listM27850W0);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC1420r0 m40152b(C6508c c6508c, InterfaceC6769d nameResolver, C6773h typeTable, Function1 typeDeserializer, Function1 typeOfPublicProperty) {
        InterfaceC0831j interfaceC0831j;
        Intrinsics.checkNotNullParameter(c6508c, "<this>");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
        Intrinsics.checkNotNullParameter(typeOfPublicProperty, "typeOfPublicProperty");
        if (c6508c.m27844Q0() > 0) {
            Pair pairM40151a = m40151a(c6508c, nameResolver, typeTable);
            List list = (List) pairM40151a.getFirst();
            List list2 = (List) pairM40151a.getSecond();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(typeDeserializer.invoke(it.next()));
            }
            return new C1368I(CollectionsKt.m34282d1(list, arrayList));
        }
        if (!c6508c.m27873s1()) {
            return null;
        }
        C7922f c7922fM40106b = AbstractC9426L.m40106b(nameResolver, c6508c.m27841N0());
        C6523r c6523rM29656i = AbstractC6772g.m29656i(c6508c, typeTable);
        if ((c6523rM29656i != null && (interfaceC0831j = (InterfaceC0831j) typeDeserializer.invoke(c6523rM29656i)) != null) || (interfaceC0831j = (InterfaceC0831j) typeOfPublicProperty.invoke(c7922fM40106b)) != null) {
            return new C1360A(c7922fM40106b, interfaceC0831j);
        }
        throw new IllegalStateException(("cannot determine underlying type for value class " + AbstractC9426L.m40106b(nameResolver, c6508c.m27837J0()) + " with property " + c7922fM40106b).toString());
    }
}
