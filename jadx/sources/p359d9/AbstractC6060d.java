package p359d9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p093H8.C0885a;
import p105I8.C0999s;
import p141L8.InterfaceC1400h0;
import p386f9.C6520o;
import p410h9.AbstractC6767b;
import p436j9.C7802h;
import p449k9.C7918b;
import p449k9.C7922f;
import p525q9.C8826s;
import p624y9.AbstractC9428N;
import p624y9.EnumC9443d;
import p624y9.InterfaceC9444e;

/* JADX INFO: renamed from: d9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6060d extends AbstractC6061e implements InterfaceC9444e {

    /* JADX INFO: renamed from: c */
    private final InterfaceC0198g f22936c;

    /* JADX INFO: renamed from: d9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC6080x.d {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ HashMap f22938b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC6080x f22939c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ HashMap f22940d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ HashMap f22941e;

        /* JADX INFO: renamed from: d9.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public final class C9589a extends b implements InterfaceC6080x.e {

            /* JADX INFO: renamed from: d */
            final /* synthetic */ a f22942d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9589a(a aVar, C6047A signature) {
                super(aVar, signature);
                Intrinsics.checkNotNullParameter(signature, "signature");
                this.f22942d = aVar;
            }

            @Override // p359d9.InterfaceC6080x.e
            /* JADX INFO: renamed from: c */
            public InterfaceC6080x.a mo25679c(int i10, C7918b classId, InterfaceC1400h0 source) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                Intrinsics.checkNotNullParameter(source, "source");
                C6047A c6047aM25623e = C6047A.f22906b.m25623e(m25680d(), i10);
                List arrayList = (List) this.f22942d.f22938b.get(c6047aM25623e);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f22942d.f22938b.put(c6047aM25623e, arrayList);
                }
                return AbstractC6060d.this.m25704y(classId, source, arrayList);
            }
        }

        /* JADX INFO: renamed from: d9.d$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public class b implements InterfaceC6080x.c {

            /* JADX INFO: renamed from: a */
            private final C6047A f22943a;

            /* JADX INFO: renamed from: b */
            private final ArrayList f22944b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ a f22945c;

            public b(a aVar, C6047A signature) {
                Intrinsics.checkNotNullParameter(signature, "signature");
                this.f22945c = aVar;
                this.f22943a = signature;
                this.f22944b = new ArrayList();
            }

            @Override // p359d9.InterfaceC6080x.c
            /* JADX INFO: renamed from: a */
            public void mo3396a() {
                if (this.f22944b.isEmpty()) {
                    return;
                }
                this.f22945c.f22938b.put(this.f22943a, this.f22944b);
            }

            @Override // p359d9.InterfaceC6080x.c
            /* JADX INFO: renamed from: b */
            public InterfaceC6080x.a mo3397b(C7918b classId, InterfaceC1400h0 source) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                Intrinsics.checkNotNullParameter(source, "source");
                return AbstractC6060d.this.m25704y(classId, source, this.f22944b);
            }

            /* JADX INFO: renamed from: d */
            protected final C6047A m25680d() {
                return this.f22943a;
            }
        }

        a(HashMap map, InterfaceC6080x interfaceC6080x, HashMap map2, HashMap map3) {
            this.f22938b = map;
            this.f22939c = interfaceC6080x;
            this.f22940d = map2;
            this.f22941e = map3;
        }

        @Override // p359d9.InterfaceC6080x.d
        /* JADX INFO: renamed from: a */
        public InterfaceC6080x.c mo25677a(C7922f name, String desc, Object obj) {
            Object objMo25672I;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            C6047A.a aVar = C6047A.f22906b;
            String strM34183b = name.m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            C6047A c6047aM25619a = aVar.m25619a(strM34183b, desc);
            if (obj != null && (objMo25672I = AbstractC6060d.this.mo25672I(desc, obj)) != null) {
                this.f22941e.put(c6047aM25619a, objMo25672I);
            }
            return new b(this, c6047aM25619a);
        }

        @Override // p359d9.InterfaceC6080x.d
        /* JADX INFO: renamed from: b */
        public InterfaceC6080x.e mo25678b(C7922f name, String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            C6047A.a aVar = C6047A.f22906b;
            String strM34183b = name.m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            return new C9589a(this, aVar.m25622d(strM34183b, desc));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6060d(InterfaceC0205n storageManager, InterfaceC6078v kotlinClassFinder) {
        super(kotlinClassFinder);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f22936c = storageManager.mo771h(new C6057a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Object m25665G(C6063g loadConstantFromProperty, C6047A it) {
        Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return loadConstantFromProperty.m25710b().get(it);
    }

    /* JADX INFO: renamed from: H */
    private final C6063g m25666H(InterfaceC6080x interfaceC6080x) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        interfaceC6080x.mo8081c(new a(map, interfaceC6080x, map3, map2), m25698r(interfaceC6080x));
        return new C6063g(map, map2, map3);
    }

    /* JADX INFO: renamed from: J */
    private final Object m25667J(AbstractC9428N abstractC9428N, C6520o c6520o, EnumC9443d enumC9443d, AbstractC0367S abstractC0367S, Function2 function2) {
        Object objInvoke;
        InterfaceC6080x interfaceC6080xM25697p = m25697p(abstractC9428N, AbstractC6061e.f22946b.m25706a(abstractC9428N, true, true, AbstractC6767b.f26799B.mo29626d(c6520o.m28323f0()), C7802h.m33919f(c6520o), m25700u(), mo25701v()));
        if (interfaceC6080xM25697p == null) {
            return null;
        }
        C6047A c6047aM25699s = m25699s(c6520o, abstractC9428N.m40109b(), abstractC9428N.m40111d(), enumC9443d, interfaceC6080xM25697p.mo8082d().m26558d().m29620d(C6070n.f22988b.m25762a()));
        if (c6047aM25699s == null || (objInvoke = function2.invoke(this.f22936c.invoke(interfaceC6080xM25697p), c6047aM25699s)) == null) {
            return null;
        }
        return C0999s.m3839d(abstractC0367S) ? mo25673M(objInvoke) : objInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Object m25668K(C6063g loadConstantFromProperty, C6047A it) {
        Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return loadConstantFromProperty.m25711c().get(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final C6063g m25669L(AbstractC6060d abstractC6060d, InterfaceC6080x kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        return abstractC6060d.m25666H(kotlinClass);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p359d9.AbstractC6061e
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C6063g mo25676q(InterfaceC6080x binaryClass) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        return (C6063g) this.f22936c.invoke(binaryClass);
    }

    /* JADX INFO: renamed from: F */
    protected final boolean m25671F(C7918b annotationClassId, Map arguments) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!Intrinsics.m34617b(annotationClassId, C0885a.f2843a.m3393a())) {
            return false;
        }
        Object obj = arguments.get(C7922f.m34180f("value"));
        C8826s c8826s = obj instanceof C8826s ? (C8826s) obj : null;
        if (c8826s == null) {
            return false;
        }
        Object objMo37702b = c8826s.mo37702b();
        C8826s.b.C9638b c9638b = objMo37702b instanceof C8826s.b.C9638b ? (C8826s.b.C9638b) objMo37702b : null;
        if (c9638b == null) {
            return false;
        }
        return m25702w(c9638b.m37736b());
    }

    /* JADX INFO: renamed from: I */
    protected abstract Object mo25672I(String str, Object obj);

    /* JADX INFO: renamed from: M */
    protected abstract Object mo25673M(Object obj);

    @Override // p624y9.InterfaceC9444e
    /* JADX INFO: renamed from: b */
    public Object mo25674b(AbstractC9428N container, C6520o proto, AbstractC0367S expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return m25667J(container, proto, EnumC9443d.PROPERTY, expectedType, C6059c.f22935a);
    }

    @Override // p624y9.InterfaceC9444e
    /* JADX INFO: renamed from: d */
    public Object mo25675d(AbstractC9428N container, C6520o proto, AbstractC0367S expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return m25667J(container, proto, EnumC9443d.PROPERTY_GETTER, expectedType, C6058b.f22934a);
    }
}
