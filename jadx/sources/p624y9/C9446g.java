package p624y9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p058E9.C0564l;
import p105I8.AbstractC0989i;
import p141L8.AbstractC1433y;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1424t0;
import p153M8.C1544d;
import p153M8.InterfaceC1543c;
import p386f9.C6507b;
import p410h9.AbstractC6767b;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p449k9.C7922f;
import p498o9.AbstractC8498i;
import p525q9.AbstractC8814g;
import p525q9.AbstractC8819l;
import p525q9.C8803A;
import p525q9.C8804B;
import p525q9.C8805C;
import p525q9.C8806D;
import p525q9.C8808a;
import p525q9.C8809b;
import p525q9.C8810c;
import p525q9.C8811d;
import p525q9.C8812e;
import p525q9.C8816i;
import p525q9.C8817j;
import p525q9.C8818k;
import p525q9.C8820m;
import p525q9.C8821n;
import p525q9.C8826s;
import p525q9.C8827t;
import p525q9.C8830w;
import p525q9.C8831x;

/* JADX INFO: renamed from: y9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9446g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1367H f35367a;

    /* JADX INFO: renamed from: b */
    private final C1372M f35368b;

    /* JADX INFO: renamed from: y9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f35369a;

        static {
            int[] iArr = new int[C6507b.b.c.EnumC9602c.values().length];
            try {
                iArr[C6507b.b.c.EnumC9602c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C6507b.b.c.EnumC9602c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f35369a = iArr;
        }
    }

    public C9446g(InterfaceC1367H module, C1372M notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f35367a = module;
        this.f35368b = notFoundClasses;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m40164b(AbstractC8814g abstractC8814g, AbstractC0367S abstractC0367S, C6507b.b.c cVar) {
        C6507b.b.c.EnumC9602c enumC9602cM27732T = cVar.m27732T();
        int i10 = enumC9602cM27732T == null ? -1 : a.f35369a[enumC9602cM27732T.ordinal()];
        if (i10 == 10) {
            InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
            InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
            return interfaceC1393e == null || AbstractC0989i.m3739m0(interfaceC1393e);
        }
        if (i10 != 13) {
            return Intrinsics.m34617b(abstractC8814g.mo37692a(this.f35367a), abstractC0367S);
        }
        if (!(abstractC8814g instanceof C8809b) || ((List) ((C8809b) abstractC8814g).mo37702b()).size() != cVar.m27724K().size()) {
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC8814g).toString());
        }
        AbstractC0367S abstractC0367SM3784l = m40165c().m3784l(abstractC0367S);
        if (abstractC0367SM3784l == null) {
            return false;
        }
        C8809b c8809b = (C8809b) abstractC8814g;
        Iterable iterableN = CollectionsKt.m34528n((Collection) c8809b.mo37702b());
        if ((iterableN instanceof Collection) && ((Collection) iterableN).isEmpty()) {
            return true;
        }
        Iterator it = iterableN.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC7941I) it).nextInt();
            AbstractC8814g abstractC8814g2 = (AbstractC8814g) ((List) c8809b.mo37702b()).get(iNextInt);
            C6507b.b.c cVarM27722I = cVar.m27722I(iNextInt);
            Intrinsics.checkNotNullExpressionValue(cVarM27722I, "getArrayElement(...)");
            if (!m40164b(abstractC8814g2, abstractC0367SM3784l, cVarM27722I)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private final AbstractC0989i m40165c() {
        return this.f35367a.mo2265o();
    }

    /* JADX INFO: renamed from: d */
    private final Pair m40166d(C6507b.b bVar, Map map, InterfaceC6769d interfaceC6769d) {
        InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) map.get(AbstractC9426L.m40106b(interfaceC6769d, bVar.m27686x()));
        if (interfaceC1424t0 == null) {
            return null;
        }
        C7922f c7922fM40106b = AbstractC9426L.m40106b(interfaceC6769d, bVar.m27686x());
        AbstractC0367S type = interfaceC1424t0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        C6507b.b.c cVarM27687y = bVar.m27687y();
        Intrinsics.checkNotNullExpressionValue(cVarM27687y, "getValue(...)");
        return new Pair(c7922fM40106b, m40168g(type, cVarM27687y, interfaceC6769d));
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC1393e m40167e(C7918b c7918b) {
        return AbstractC1433y.m5292d(this.f35367a, c7918b, this.f35368b);
    }

    /* JADX INFO: renamed from: g */
    private final AbstractC8814g m40168g(AbstractC0367S abstractC0367S, C6507b.b.c cVar, InterfaceC6769d interfaceC6769d) {
        AbstractC8814g abstractC8814gM40170f = m40170f(abstractC0367S, cVar, interfaceC6769d);
        if (!m40164b(abstractC8814gM40170f, abstractC0367S, cVar)) {
            abstractC8814gM40170f = null;
        }
        if (abstractC8814gM40170f != null) {
            return abstractC8814gM40170f;
        }
        return AbstractC8819l.f32990b.m37712a("Unexpected argument value: actual type " + cVar.m27732T() + " != expected type " + abstractC0367S);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1543c m40169a(C6507b proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        InterfaceC1393e interfaceC1393eM40167e = m40167e(AbstractC9426L.m40105a(nameResolver, proto.m27661B()));
        Map mapI = AbstractC7944L.m34333i();
        if (proto.m27671y() != 0 && !C0564l.m2303m(interfaceC1393eM40167e) && AbstractC8498i.m36746t(interfaceC1393eM40167e)) {
            Collection collectionMo234f = interfaceC1393eM40167e.mo234f();
            Intrinsics.checkNotNullExpressionValue(collectionMo234f, "getConstructors(...)");
            InterfaceC1391d interfaceC1391d = (InterfaceC1391d) CollectionsKt.m34249G0(collectionMo234f);
            if (interfaceC1391d != null) {
                List listMo2278h = interfaceC1391d.mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(listMo2278h, 10)), 16));
                for (Object obj : listMo2278h) {
                    linkedHashMap.put(((InterfaceC1424t0) obj).getName(), obj);
                }
                List<C6507b.b> listM27672z = proto.m27672z();
                Intrinsics.checkNotNullExpressionValue(listM27672z, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (C6507b.b bVar : listM27672z) {
                    Intrinsics.m34619d(bVar);
                    Pair pairM40166d = m40166d(bVar, linkedHashMap, nameResolver);
                    if (pairM40166d != null) {
                        arrayList.add(pairM40166d);
                    }
                }
                mapI = AbstractC7944L.m34342r(arrayList);
            }
        }
        return new C1544d(interfaceC1393eM40167e.mo180s(), mapI, InterfaceC1400h0.f4611a);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC8814g m40170f(AbstractC0367S expectedType, C6507b.b.c value, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Boolean boolMo29626d = AbstractC6767b.f26813P.mo29626d(value.m27728P());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        boolean zBooleanValue = boolMo29626d.booleanValue();
        C6507b.b.c.EnumC9602c enumC9602cM27732T = value.m27732T();
        switch (enumC9602cM27732T == null ? -1 : a.f35369a[enumC9602cM27732T.ordinal()]) {
            case 1:
                byte bM27730R = (byte) value.m27730R();
                return zBooleanValue ? new C8803A(bM27730R) : new C8811d(bM27730R);
            case 2:
                return new C8812e((char) value.m27730R());
            case 3:
                short sM27730R = (short) value.m27730R();
                return zBooleanValue ? new C8806D(sM27730R) : new C8830w(sM27730R);
            case 4:
                int iM27730R = (int) value.m27730R();
                return zBooleanValue ? new C8804B(iM27730R) : new C8821n(iM27730R);
            case 5:
                long jM27730R = value.m27730R();
                return zBooleanValue ? new C8805C(jM27730R) : new C8827t(jM27730R);
            case 6:
                return new C8820m(value.m27729Q());
            case 7:
                return new C8817j(value.m27726N());
            case 8:
                return new C8810c(value.m27730R() != 0);
            case 9:
                return new C8831x(nameResolver.getString(value.m27731S()));
            case 10:
                return new C8826s(AbstractC9426L.m40105a(nameResolver, value.m27725L()), value.m27721H());
            case 11:
                return new C8818k(AbstractC9426L.m40105a(nameResolver, value.m27725L()), AbstractC9426L.m40106b(nameResolver, value.m27727O()));
            case 12:
                C6507b c6507bM27720G = value.m27720G();
                Intrinsics.checkNotNullExpressionValue(c6507bM27720G, "getAnnotation(...)");
                return new C8808a(m40169a(c6507bM27720G, nameResolver));
            case 13:
                C8816i c8816i = C8816i.f32987a;
                List<C6507b.b.c> listM27724K = value.m27724K();
                Intrinsics.checkNotNullExpressionValue(listM27724K, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM27724K, 10));
                for (C6507b.b.c cVar : listM27724K) {
                    AbstractC0382d0 abstractC0382d0M3781i = m40165c().m3781i();
                    Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3781i, "getAnyType(...)");
                    Intrinsics.m34619d(cVar);
                    arrayList.add(m40170f(abstractC0382d0M3781i, cVar, nameResolver));
                }
                return c8816i.m37707b(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.m27732T() + " (expected " + expectedType + ')').toString());
        }
    }
}
