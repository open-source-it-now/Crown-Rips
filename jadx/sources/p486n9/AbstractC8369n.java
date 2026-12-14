package p486n9;

import kotlin.Unit;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.InterfaceC0338B0;
import p105I8.AbstractC0989i;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p153M8.EnumC1545e;
import p153M8.InterfaceC1543c;
import p449k9.C7920d;
import p449k9.C7922f;
import p462l8.C8206k;

/* JADX INFO: renamed from: n9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8369n {

    /* JADX INFO: renamed from: a */
    public static final a f31643a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC8369n f31644b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC8369n f31645c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC8369n f31646d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC8369n f31647e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC8369n f31648f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC8369n f31649g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC8369n f31650h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC8369n f31651i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC8369n f31652j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC8369n f31653k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC8369n f31654l;

    /* JADX INFO: renamed from: n9.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: n9.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9629a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f31655a;

            static {
                int[] iArr = new int[EnumC1395f.values().length];
                try {
                    iArr[EnumC1395f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1395f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1395f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC1395f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC1395f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC1395f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f31655a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m35977a(InterfaceC1401i classifier) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            if (classifier instanceof InterfaceC1408l0) {
                return "typealias";
            }
            if (!(classifier instanceof InterfaceC1393e)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            InterfaceC1393e interfaceC1393e = (InterfaceC1393e) classifier;
            if (interfaceC1393e.mo245z()) {
                return "companion object";
            }
            switch (C9629a.f31655a[interfaceC1393e.mo237i().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new C8206k();
            }
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC8369n m35978b(Function1 changeOptions) {
            Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
            C8381z c8381z = new C8381z();
            changeOptions.invoke(c8381z);
            c8381z.m36206q0();
            return new C8376u(c8381z);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: n9.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {

        /* JADX INFO: renamed from: n9.n$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f31656a = new a();

            private a() {
            }

            @Override // p486n9.AbstractC8369n.b
            /* JADX INFO: renamed from: a */
            public void mo35979a(InterfaceC1424t0 parameter, int i10, int i11, StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
            }

            @Override // p486n9.AbstractC8369n.b
            /* JADX INFO: renamed from: b */
            public void mo35980b(InterfaceC1424t0 parameter, int i10, int i11, StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
                if (i10 != i11 - 1) {
                    builder.append(", ");
                }
            }

            @Override // p486n9.AbstractC8369n.b
            /* JADX INFO: renamed from: c */
            public void mo35981c(int i10, StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append("(");
            }

            @Override // p486n9.AbstractC8369n.b
            /* JADX INFO: renamed from: d */
            public void mo35982d(int i10, StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append(")");
            }
        }

        /* JADX INFO: renamed from: a */
        void mo35979a(InterfaceC1424t0 interfaceC1424t0, int i10, int i11, StringBuilder sb2);

        /* JADX INFO: renamed from: b */
        void mo35980b(InterfaceC1424t0 interfaceC1424t0, int i10, int i11, StringBuilder sb2);

        /* JADX INFO: renamed from: c */
        void mo35981c(int i10, StringBuilder sb2);

        /* JADX INFO: renamed from: d */
        void mo35982d(int i10, StringBuilder sb2);
    }

    static {
        a aVar = new a(null);
        f31643a = aVar;
        f31644b = aVar.m35978b(C8358c.f31632a);
        f31645c = aVar.m35978b(C8360e.f31634a);
        f31646d = aVar.m35978b(C8361f.f31635a);
        f31647e = aVar.m35978b(C8362g.f31636a);
        f31648f = aVar.m35978b(C8363h.f31637a);
        f31649g = aVar.m35978b(C8364i.f31638a);
        f31650h = aVar.m35978b(C8365j.f31639a);
        f31651i = aVar.m35978b(C8366k.f31640a);
        f31652j = aVar.m35978b(C8367l.f31641a);
        f31653k = aVar.m35978b(C8368m.f31642a);
        f31654l = aVar.m35978b(C8359d.f31633a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Unit m35946A(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36108d(AbstractC7953V.m34364e());
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ String m35958O(AbstractC8369n abstractC8369n, InterfaceC1543c interfaceC1543c, EnumC1545e enumC1545e, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i10 & 2) != 0) {
            enumC1545e = null;
        }
        return abstractC8369n.mo35970N(interfaceC1543c, enumC1545e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m35959q(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36110e(false);
        withOptions.mo36108d(AbstractC7953V.m34364e());
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m35960r(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36110e(false);
        withOptions.mo36108d(AbstractC7953V.m34364e());
        withOptions.mo36116h(true);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m35961s(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36110e(false);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m35962t(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36108d(AbstractC7953V.m34364e());
        withOptions.mo36112f(InterfaceC8357b.b.f31630a);
        withOptions.mo36132p(EnumC8352D.ONLY_NON_SYNTHESIZED);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m35963u(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36118i(true);
        withOptions.mo36112f(InterfaceC8357b.a.f31629a);
        withOptions.mo36108d(EnumC8377v.f31671d);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m35964v(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36108d(EnumC8377v.f31670c);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Unit m35965w(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36108d(EnumC8377v.f31671d);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m35966x(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36102a(EnumC8354F.HTML);
        withOptions.mo36108d(EnumC8377v.f31671d);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final Unit m35967y(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36110e(false);
        withOptions.mo36108d(AbstractC7953V.m34364e());
        withOptions.mo36112f(InterfaceC8357b.b.f31630a);
        withOptions.mo36130o(true);
        withOptions.mo36132p(EnumC8352D.NONE);
        withOptions.mo36122k(true);
        withOptions.mo36120j(true);
        withOptions.mo36116h(true);
        withOptions.mo36106c(true);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Unit m35968z(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36112f(InterfaceC8357b.b.f31630a);
        withOptions.mo36132p(EnumC8352D.ONLY_NON_SYNTHESIZED);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: M */
    public abstract String mo35969M(InterfaceC1409m interfaceC1409m);

    /* JADX INFO: renamed from: N */
    public abstract String mo35970N(InterfaceC1543c interfaceC1543c, EnumC1545e enumC1545e);

    /* JADX INFO: renamed from: P */
    public abstract String mo35971P(String str, String str2, AbstractC0989i abstractC0989i);

    /* JADX INFO: renamed from: Q */
    public abstract String mo35972Q(C7920d c7920d);

    /* JADX INFO: renamed from: R */
    public abstract String mo35973R(C7922f c7922f, boolean z10);

    /* JADX INFO: renamed from: S */
    public abstract String mo35974S(AbstractC0367S abstractC0367S);

    /* JADX INFO: renamed from: T */
    public abstract String mo35975T(InterfaceC0338B0 interfaceC0338B0);

    /* JADX INFO: renamed from: U */
    public final AbstractC8369n m35976U(Function1 changeOptions) {
        Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
        Intrinsics.m34620e(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        C8381z c8381zM36207s = ((C8376u) this).m36085K0().m36207s();
        changeOptions.invoke(c8381zM36207s);
        c8381zM36207s.m36206q0();
        return new C8376u(c8381zM36207s);
    }
}
