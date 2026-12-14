package p359d9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p141L8.AbstractC1433y;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1424t0;
import p153M8.C1544d;
import p153M8.InterfaceC1543c;
import p154M9.AbstractC1559a;
import p261V8.AbstractC2723a;
import p386f9.C6507b;
import p410h9.C6768c;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p449k9.C7922f;
import p525q9.AbstractC8814g;
import p525q9.AbstractC8819l;
import p525q9.C8803A;
import p525q9.C8804B;
import p525q9.C8805C;
import p525q9.C8806D;
import p525q9.C8808a;
import p525q9.C8811d;
import p525q9.C8813f;
import p525q9.C8816i;
import p525q9.C8818k;
import p525q9.C8821n;
import p525q9.C8826s;
import p525q9.C8827t;
import p525q9.C8830w;
import p624y9.C9446g;

/* JADX INFO: renamed from: d9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6064h extends AbstractC6060d {

    /* JADX INFO: renamed from: d */
    private final InterfaceC1367H f22959d;

    /* JADX INFO: renamed from: e */
    private final C1372M f22960e;

    /* JADX INFO: renamed from: f */
    private final C9446g f22961f;

    /* JADX INFO: renamed from: g */
    private C6768c f22962g;

    /* JADX INFO: renamed from: d9.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private abstract class a implements InterfaceC6080x.a {

        /* JADX INFO: renamed from: d9.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9590a implements InterfaceC6080x.a {

            /* JADX INFO: renamed from: a */
            private final /* synthetic */ InterfaceC6080x.a f22964a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC6080x.a f22965b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ a f22966c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ C7922f f22967d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ ArrayList f22968e;

            C9590a(InterfaceC6080x.a aVar, a aVar2, C7922f c7922f, ArrayList arrayList) {
                this.f22965b = aVar;
                this.f22966c = aVar2;
                this.f22967d = c7922f;
                this.f22968e = arrayList;
                this.f22964a = aVar;
            }

            @Override // p359d9.InterfaceC6080x.a
            /* JADX INFO: renamed from: a */
            public void mo25726a() {
                this.f22965b.mo25726a();
                this.f22966c.mo25725h(this.f22967d, new C8808a((InterfaceC1543c) CollectionsKt.m34248F0(this.f22968e)));
            }

            @Override // p359d9.InterfaceC6080x.a
            /* JADX INFO: renamed from: b */
            public void mo25719b(C7922f c7922f, C7918b enumClassId, C7922f enumEntryName) {
                Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
                Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
                this.f22964a.mo25719b(c7922f, enumClassId, enumEntryName);
            }

            @Override // p359d9.InterfaceC6080x.a
            /* JADX INFO: renamed from: c */
            public InterfaceC6080x.a mo25720c(C7922f c7922f, C7918b classId) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                return this.f22964a.mo25720c(c7922f, classId);
            }

            @Override // p359d9.InterfaceC6080x.a
            /* JADX INFO: renamed from: d */
            public void mo25721d(C7922f c7922f, Object obj) {
                this.f22964a.mo25721d(c7922f, obj);
            }

            @Override // p359d9.InterfaceC6080x.a
            /* JADX INFO: renamed from: e */
            public InterfaceC6080x.b mo25722e(C7922f c7922f) {
                return this.f22964a.mo25722e(c7922f);
            }

            @Override // p359d9.InterfaceC6080x.a
            /* JADX INFO: renamed from: f */
            public void mo25723f(C7922f c7922f, C8813f value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f22964a.mo25723f(c7922f, value);
            }
        }

        /* JADX INFO: renamed from: d9.h$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b implements InterfaceC6080x.b {

            /* JADX INFO: renamed from: a */
            private final ArrayList f22969a = new ArrayList();

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C6064h f22970b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C7922f f22971c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ a f22972d;

            /* JADX INFO: renamed from: d9.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class C9591a implements InterfaceC6080x.a {

                /* JADX INFO: renamed from: a */
                private final /* synthetic */ InterfaceC6080x.a f22973a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ InterfaceC6080x.a f22974b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ b f22975c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ ArrayList f22976d;

                C9591a(InterfaceC6080x.a aVar, b bVar, ArrayList arrayList) {
                    this.f22974b = aVar;
                    this.f22975c = bVar;
                    this.f22976d = arrayList;
                    this.f22973a = aVar;
                }

                @Override // p359d9.InterfaceC6080x.a
                /* JADX INFO: renamed from: a */
                public void mo25726a() {
                    this.f22974b.mo25726a();
                    this.f22975c.f22969a.add(new C8808a((InterfaceC1543c) CollectionsKt.m34248F0(this.f22976d)));
                }

                @Override // p359d9.InterfaceC6080x.a
                /* JADX INFO: renamed from: b */
                public void mo25719b(C7922f c7922f, C7918b enumClassId, C7922f enumEntryName) {
                    Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
                    Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
                    this.f22973a.mo25719b(c7922f, enumClassId, enumEntryName);
                }

                @Override // p359d9.InterfaceC6080x.a
                /* JADX INFO: renamed from: c */
                public InterfaceC6080x.a mo25720c(C7922f c7922f, C7918b classId) {
                    Intrinsics.checkNotNullParameter(classId, "classId");
                    return this.f22973a.mo25720c(c7922f, classId);
                }

                @Override // p359d9.InterfaceC6080x.a
                /* JADX INFO: renamed from: d */
                public void mo25721d(C7922f c7922f, Object obj) {
                    this.f22973a.mo25721d(c7922f, obj);
                }

                @Override // p359d9.InterfaceC6080x.a
                /* JADX INFO: renamed from: e */
                public InterfaceC6080x.b mo25722e(C7922f c7922f) {
                    return this.f22973a.mo25722e(c7922f);
                }

                @Override // p359d9.InterfaceC6080x.a
                /* JADX INFO: renamed from: f */
                public void mo25723f(C7922f c7922f, C8813f value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.f22973a.mo25723f(c7922f, value);
                }
            }

            b(C6064h c6064h, C7922f c7922f, a aVar) {
                this.f22970b = c6064h;
                this.f22971c = c7922f;
                this.f22972d = aVar;
            }

            @Override // p359d9.InterfaceC6080x.b
            /* JADX INFO: renamed from: a */
            public void mo25728a() {
                this.f22972d.mo25724g(this.f22971c, this.f22969a);
            }

            @Override // p359d9.InterfaceC6080x.b
            /* JADX INFO: renamed from: b */
            public void mo25729b(C8813f value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f22969a.add(new C8826s(value));
            }

            @Override // p359d9.InterfaceC6080x.b
            /* JADX INFO: renamed from: c */
            public void mo25730c(Object obj) {
                this.f22969a.add(this.f22970b.m25713O(this.f22971c, obj));
            }

            @Override // p359d9.InterfaceC6080x.b
            /* JADX INFO: renamed from: d */
            public InterfaceC6080x.a mo25731d(C7918b classId) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                ArrayList arrayList = new ArrayList();
                C6064h c6064h = this.f22970b;
                InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
                Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
                InterfaceC6080x.a aVarMo25703x = c6064h.mo25703x(classId, NO_SOURCE, arrayList);
                Intrinsics.m34619d(aVarMo25703x);
                return new C9591a(aVarMo25703x, this, arrayList);
            }

            @Override // p359d9.InterfaceC6080x.b
            /* JADX INFO: renamed from: e */
            public void mo25732e(C7918b enumClassId, C7922f enumEntryName) {
                Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
                Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
                this.f22969a.add(new C8818k(enumClassId, enumEntryName));
            }
        }

        public a() {
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: b */
        public void mo25719b(C7922f c7922f, C7918b enumClassId, C7922f enumEntryName) {
            Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
            Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
            mo25725h(c7922f, new C8818k(enumClassId, enumEntryName));
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: c */
        public InterfaceC6080x.a mo25720c(C7922f c7922f, C7918b classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            ArrayList arrayList = new ArrayList();
            C6064h c6064h = C6064h.this;
            InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            InterfaceC6080x.a aVarMo25703x = c6064h.mo25703x(classId, NO_SOURCE, arrayList);
            Intrinsics.m34619d(aVarMo25703x);
            return new C9590a(aVarMo25703x, this, c7922f, arrayList);
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: d */
        public void mo25721d(C7922f c7922f, Object obj) {
            mo25725h(c7922f, C6064h.this.m25713O(c7922f, obj));
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: e */
        public InterfaceC6080x.b mo25722e(C7922f c7922f) {
            return new b(C6064h.this, c7922f, this);
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: f */
        public void mo25723f(C7922f c7922f, C8813f value) {
            Intrinsics.checkNotNullParameter(value, "value");
            mo25725h(c7922f, new C8826s(value));
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo25724g(C7922f c7922f, ArrayList arrayList);

        /* JADX INFO: renamed from: h */
        public abstract void mo25725h(C7922f c7922f, AbstractC8814g abstractC8814g);
    }

    /* JADX INFO: renamed from: d9.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends a {

        /* JADX INFO: renamed from: b */
        private final HashMap f22977b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC1393e f22979d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C7918b f22980e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List f22981f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ InterfaceC1400h0 f22982g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC1393e interfaceC1393e, C7918b c7918b, List list, InterfaceC1400h0 interfaceC1400h0) {
            super();
            this.f22979d = interfaceC1393e;
            this.f22980e = c7918b;
            this.f22981f = list;
            this.f22982g = interfaceC1400h0;
            this.f22977b = new HashMap();
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: a */
        public void mo25726a() {
            if (C6064h.this.m25671F(this.f22980e, this.f22977b) || C6064h.this.m25702w(this.f22980e)) {
                return;
            }
            this.f22981f.add(new C1544d(this.f22979d.mo180s(), this.f22977b, this.f22982g));
        }

        @Override // p359d9.C6064h.a
        /* JADX INFO: renamed from: g */
        public void mo25724g(C7922f c7922f, ArrayList elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            if (c7922f == null) {
                return;
            }
            InterfaceC1424t0 interfaceC1424t0M10604b = AbstractC2723a.m10604b(c7922f, this.f22979d);
            if (interfaceC1424t0M10604b != null) {
                HashMap map = this.f22977b;
                C8816i c8816i = C8816i.f32987a;
                List listM5853c = AbstractC1559a.m5853c(elements);
                AbstractC0367S type = interfaceC1424t0M10604b.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                map.put(c7922f, c8816i.m37707b(listM5853c, type));
                return;
            }
            if (C6064h.this.m25702w(this.f22980e) && Intrinsics.m34617b(c7922f.m34183b(), "value")) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    if (obj instanceof C8808a) {
                        arrayList.add(obj);
                    }
                }
                List list = this.f22981f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add((InterfaceC1543c) ((C8808a) it.next()).mo37702b());
                }
            }
        }

        @Override // p359d9.C6064h.a
        /* JADX INFO: renamed from: h */
        public void mo25725h(C7922f c7922f, AbstractC8814g value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (c7922f != null) {
                this.f22977b.put(c7922f, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6064h(InterfaceC1367H module, C1372M notFoundClasses, InterfaceC0205n storageManager, InterfaceC6078v kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f22959d = module;
        this.f22960e = notFoundClasses;
        this.f22961f = new C9446g(module, notFoundClasses);
        this.f22962g = C6768c.f26844i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final AbstractC8814g m25713O(C7922f c7922f, Object obj) {
        AbstractC8814g abstractC8814gM37708e = C8816i.f32987a.m37708e(obj, this.f22959d);
        if (abstractC8814gM37708e != null) {
            return abstractC8814gM37708e;
        }
        return AbstractC8819l.f32990b.m37712a("Unsupported annotation argument: " + c7922f);
    }

    /* JADX INFO: renamed from: R */
    private final InterfaceC1393e m25714R(C7918b c7918b) {
        return AbstractC1433y.m5292d(this.f22959d, c7918b, this.f22960e);
    }

    @Override // p359d9.AbstractC6061e, p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public InterfaceC1543c mo25691g(C6507b proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        return this.f22961f.m40169a(proto, nameResolver);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p359d9.AbstractC6060d
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public AbstractC8814g mo25672I(String desc, Object initializer) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        if (StringsKt.m34864Q("ZBCS", desc, false, 2, null)) {
            int iIntValue = ((Integer) initializer).intValue();
            int iHashCode = desc.hashCode();
            if (iHashCode == 66) {
                if (desc.equals("B")) {
                    initializer = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 67) {
                if (desc.equals("C")) {
                    initializer = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 83) {
                if (desc.equals("S")) {
                    initializer = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 90 && desc.equals("Z")) {
                initializer = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(desc);
        }
        return C8816i.f32987a.m37708e(initializer, this.f22959d);
    }

    /* JADX INFO: renamed from: S */
    public void m25717S(C6768c c6768c) {
        Intrinsics.checkNotNullParameter(c6768c, "<set-?>");
        this.f22962g = c6768c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p359d9.AbstractC6060d
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public AbstractC8814g mo25673M(AbstractC8814g constant) {
        Intrinsics.checkNotNullParameter(constant, "constant");
        if (constant instanceof C8811d) {
            return new C8803A(((Number) ((C8811d) constant).mo37702b()).byteValue());
        }
        if (constant instanceof C8830w) {
            return new C8806D(((Number) ((C8830w) constant).mo37702b()).shortValue());
        }
        if (constant instanceof C8821n) {
            return new C8804B(((Number) ((C8821n) constant).mo37702b()).intValue());
        }
        return constant instanceof C8827t ? new C8805C(((Number) ((C8827t) constant).mo37702b()).longValue()) : constant;
    }

    @Override // p359d9.AbstractC6061e
    /* JADX INFO: renamed from: v */
    public C6768c mo25701v() {
        return this.f22962g;
    }

    @Override // p359d9.AbstractC6061e
    /* JADX INFO: renamed from: x */
    protected InterfaceC6080x.a mo25703x(C7918b annotationClassId, InterfaceC1400h0 source, List result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        return new b(m25714R(annotationClassId), annotationClassId, result, source);
    }
}
