package p486n9;

import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0364O0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0390h0;
import p034C9.C0366Q;
import p034C9.C0375a;
import p034C9.C0423y;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p058E9.C0561i;
import p058E9.C0562j;
import p058E9.C0564l;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0988h;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p130K9.AbstractC1272a;
import p141L8.AbstractC1418q0;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.C1372M;
import p141L8.C1382X;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1363D;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1380V;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1413o;
import p141L8.InterfaceC1415p;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1426u0;
import p141L8.InterfaceC1429w;
import p141L8.InterfaceC1434z;
import p153M8.EnumC1545e;
import p153M8.InterfaceC1541a;
import p153M8.InterfaceC1543c;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p449k9.C7924h;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p498o9.AbstractC8498i;
import p525q9.AbstractC8814g;
import p525q9.C8808a;
import p525q9.C8809b;
import p525q9.C8826s;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: n9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8376u extends AbstractC8369n implements InterfaceC8378w {

    /* JADX INFO: renamed from: m */
    private final C8381z f31663m;

    /* JADX INFO: renamed from: n */
    private final Lazy f31664n;

    /* JADX INFO: renamed from: n9.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a implements InterfaceC1413o {

        /* JADX INFO: renamed from: n9.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9630a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f31666a;

            static {
                int[] iArr = new int[EnumC8353E.values().length];
                try {
                    iArr[EnumC8353E.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC8353E.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC8353E.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f31666a = iArr;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: t */
        private final void m36142t(InterfaceC1383Y interfaceC1383Y, StringBuilder sb2, String str) throws IOException {
            int i10 = C9630a.f31666a[C8376u.this.m36090P0().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    m36146p(interfaceC1383Y, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new C8206k();
                    }
                    return;
                }
            }
            C8376u.this.m36067w1(interfaceC1383Y, sb2);
            sb2.append(str + " for ");
            C8376u c8376u = C8376u.this;
            InterfaceC1384Z interfaceC1384ZMo5200z0 = interfaceC1383Y.mo5200z0();
            Intrinsics.checkNotNullExpressionValue(interfaceC1384ZMo5200z0, "getCorrespondingProperty(...)");
            c8376u.m36036h2(interfaceC1384ZMo5200z0, sb2);
        }

        /* JADX INFO: renamed from: A */
        public void m36143A(InterfaceC1424t0 descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m35986B2(descriptor, true, builder, true);
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo5226a(InterfaceC1408l0 interfaceC1408l0, Object obj) {
            m36154y(interfaceC1408l0, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Object mo5227b(InterfaceC1393e interfaceC1393e, Object obj) throws IOException {
            m36144n(interfaceC1393e, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo5228c(InterfaceC1388b0 interfaceC1388b0, Object obj) throws IOException {
            m36152w(interfaceC1388b0, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ Object mo2831d(InterfaceC1407l interfaceC1407l, Object obj) throws IOException {
            m36145o(interfaceC1407l, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo2886e(InterfaceC1384Z interfaceC1384Z, Object obj) throws IOException {
            m36150u(interfaceC1384Z, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ Object mo5229f(InterfaceC1390c0 interfaceC1390c0, Object obj) {
            m36153x(interfaceC1390c0, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ Object mo5230g(InterfaceC1424t0 interfaceC1424t0, Object obj) {
            m36143A(interfaceC1424t0, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ Object mo5231h(InterfaceC1373N interfaceC1373N, Object obj) {
            m36148r(interfaceC1373N, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ Object mo2887i(InterfaceC1434z interfaceC1434z, Object obj) throws IOException {
            m36146p(interfaceC1434z, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ Object mo5232j(InterfaceC1367H interfaceC1367H, Object obj) {
            m36147q(interfaceC1367H, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo5233k(InterfaceC1380V interfaceC1380V, Object obj) {
            m36149s(interfaceC1380V, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Object mo5234l(InterfaceC1410m0 interfaceC1410m0, Object obj) {
            m36155z(interfaceC1410m0, (StringBuilder) obj);
            return Unit.f30640a;
        }

        @Override // p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ Object mo5235m(InterfaceC1386a0 interfaceC1386a0, Object obj) throws IOException {
            m36151v(interfaceC1386a0, (StringBuilder) obj);
            return Unit.f30640a;
        }

        /* JADX INFO: renamed from: n */
        public void m36144n(InterfaceC1393e descriptor, StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m35988C1(descriptor, builder);
        }

        /* JADX INFO: renamed from: o */
        public void m36145o(InterfaceC1407l constructorDescriptor, StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(constructorDescriptor, "constructorDescriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m35997H1(constructorDescriptor, builder);
        }

        /* JADX INFO: renamed from: p */
        public void m36146p(InterfaceC1434z descriptor, StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36006P1(descriptor, builder);
        }

        /* JADX INFO: renamed from: q */
        public void m36147q(InterfaceC1367H descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36020Z1(descriptor, builder, true);
        }

        /* JADX INFO: renamed from: r */
        public void m36148r(InterfaceC1373N descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36028d2(descriptor, builder);
        }

        /* JADX INFO: renamed from: s */
        public void m36149s(InterfaceC1380V descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36032f2(descriptor, builder);
        }

        /* JADX INFO: renamed from: u */
        public void m36150u(InterfaceC1384Z descriptor, StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36036h2(descriptor, builder);
        }

        /* JADX INFO: renamed from: v */
        public void m36151v(InterfaceC1386a0 descriptor, StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            m36142t(descriptor, builder, "getter");
        }

        /* JADX INFO: renamed from: w */
        public void m36152w(InterfaceC1388b0 descriptor, StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            m36142t(descriptor, builder, "setter");
        }

        /* JADX INFO: renamed from: x */
        public void m36153x(InterfaceC1390c0 descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.append(descriptor.getName());
        }

        /* JADX INFO: renamed from: y */
        public void m36154y(InterfaceC1408l0 descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36056q2(descriptor, builder);
        }

        /* JADX INFO: renamed from: z */
        public void m36155z(InterfaceC1410m0 descriptor, StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            C8376u.this.m36068w2(descriptor, builder, true);
        }
    }

    /* JADX INFO: renamed from: n9.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31667a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31668b;

        static {
            int[] iArr = new int[EnumC8354F.values().length];
            try {
                iArr[EnumC8354F.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8354F.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31667a = iArr;
            int[] iArr2 = new int[EnumC8352D.values().length];
            try {
                iArr2[EnumC8352D.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC8352D.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC8352D.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f31668b = iArr2;
        }
    }

    public C8376u(C8381z options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f31663m = options;
        options.m36205p0();
        this.f31664n = AbstractC8202g.m35228a(new C8370o(this));
    }

    /* JADX INFO: renamed from: A1 */
    static /* synthetic */ void m35983A1(C8376u c8376u, StringBuilder sb2, InterfaceC1541a interfaceC1541a, EnumC1545e enumC1545e, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            enumC1545e = null;
        }
        c8376u.m36073z1(sb2, interfaceC1541a, enumC1545e);
    }

    /* JADX INFO: renamed from: A2 */
    static /* synthetic */ void m35984A2(C8376u c8376u, InterfaceC1426u0 interfaceC1426u0, StringBuilder sb2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c8376u.m36074z2(interfaceC1426u0, sb2, z10);
    }

    /* JADX INFO: renamed from: B1 */
    private final void m35985B1(InterfaceC1401i interfaceC1401i, StringBuilder sb2) {
        List listMo243u = interfaceC1401i.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
        List parameters = interfaceC1401i.mo240k().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (m36121j1() && interfaceC1401i.mo226L() && parameters.size() > listMo243u.size()) {
            sb2.append(" /*captured type parameters: ");
            m36070x2(sb2, parameters.subList(listMo243u.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX INFO: renamed from: B2 */
    public final void m35986B2(InterfaceC1424t0 interfaceC1424t0, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(m36009S1("value-parameter"));
            sb2.append(" ");
        }
        if (m36121j1()) {
            sb2.append("/*");
            sb2.append(interfaceC1424t0.getIndex());
            sb2.append("*/ ");
        }
        m35983A1(this, sb2, interfaceC1424t0, null, 2, null);
        m36018Y1(sb2, interfaceC1424t0.mo5277X(), "crossinline");
        m36018Y1(sb2, interfaceC1424t0.mo5276V(), "noinline");
        boolean z13 = false;
        if (m36100Y0()) {
            InterfaceC1385a interfaceC1385aMo230b = interfaceC1424t0.mo230b();
            InterfaceC1391d interfaceC1391d = interfaceC1385aMo230b instanceof InterfaceC1391d ? (InterfaceC1391d) interfaceC1385aMo230b : null;
            if (interfaceC1391d == null || !interfaceC1391d.mo5224A()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            m36018Y1(sb2, m36135t0(), "actual");
        }
        m35991D2(interfaceC1424t0, z10, sb2, z11, z12);
        if (m36141z0() != null) {
            if (mo36126m() ? interfaceC1424t0.mo5280q0() : AbstractC9005e.m38588f(interfaceC1424t0)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" = ");
            Function1 function1M36141z0 = m36141z0();
            Intrinsics.m34619d(function1M36141z0);
            sb3.append((String) function1M36141z0.invoke(interfaceC1424t0));
            sb2.append(sb3.toString());
        }
    }

    /* JADX INFO: renamed from: C0 */
    private final C8376u m35987C0() {
        return (C8376u) this.f31664n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C1 */
    public final void m35988C1(InterfaceC1393e interfaceC1393e, StringBuilder sb2) throws IOException {
        InterfaceC1391d interfaceC1391dMo227O;
        boolean z10 = interfaceC1393e.mo237i() == EnumC1395f.ENUM_ENTRY;
        if (!m36109d1()) {
            List listMo221F0 = interfaceC1393e.mo221F0();
            Intrinsics.checkNotNullExpressionValue(listMo221F0, "getContextReceivers(...)");
            m36000J1(listMo221F0, sb2);
            m35983A1(this, sb2, interfaceC1393e, null, 2, null);
            if (!z10) {
                AbstractC1425u visibility = interfaceC1393e.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                m35992E2(visibility, sb2);
            }
            if ((interfaceC1393e.mo237i() != EnumC1395f.INTERFACE || interfaceC1393e.mo241l() != EnumC1364E.ABSTRACT) && (!interfaceC1393e.mo237i().m5211b() || interfaceC1393e.mo241l() != EnumC1364E.FINAL)) {
                EnumC1364E enumC1364EMo241l = interfaceC1393e.mo241l();
                Intrinsics.checkNotNullExpressionValue(enumC1364EMo241l, "getModality(...)");
                m36014W1(enumC1364EMo241l, sb2, m36058r1(interfaceC1393e));
            }
            m36011U1(interfaceC1393e, sb2);
            m36018Y1(sb2, m36083I0().contains(EnumC8377v.INNER) && interfaceC1393e.mo226L(), "inner");
            m36018Y1(sb2, m36083I0().contains(EnumC8377v.DATA) && interfaceC1393e.mo222G0(), Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            m36018Y1(sb2, m36083I0().contains(EnumC8377v.INLINE) && interfaceC1393e.isInline(), "inline");
            m36018Y1(sb2, m36083I0().contains(EnumC8377v.VALUE) && interfaceC1393e.mo242m(), "value");
            m36018Y1(sb2, m36083I0().contains(EnumC8377v.FUN) && interfaceC1393e.mo219C(), "fun");
            m35990D1(interfaceC1393e, sb2);
        }
        if (AbstractC8498i.m36750x(interfaceC1393e)) {
            m35993F1(interfaceC1393e, sb2);
        } else {
            if (!m36109d1()) {
                m36046m2(sb2);
            }
            m36020Z1(interfaceC1393e, sb2, true);
        }
        if (z10) {
            return;
        }
        List listMo243u = interfaceC1393e.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
        m36072y2(listMo243u, sb2, false);
        m35985B1(interfaceC1393e, sb2);
        if (!interfaceC1393e.mo237i().m5211b() && m36139x0() && (interfaceC1391dMo227O = interfaceC1393e.mo227O()) != null) {
            sb2.append(" ");
            m35983A1(this, sb2, interfaceC1391dMo227O, null, 2, null);
            AbstractC1425u visibility2 = interfaceC1391dMo227O.getVisibility();
            Intrinsics.checkNotNullExpressionValue(visibility2, "getVisibility(...)");
            m35992E2(visibility2, sb2);
            sb2.append(m36009S1("constructor"));
            List listMo2278h = interfaceC1391dMo227O.mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            m35989C2(listMo2278h, interfaceC1391dMo227O.mo2271F(), sb2);
        }
        m36048n2(interfaceC1393e, sb2);
        m35994F2(listMo243u, sb2);
    }

    /* JADX INFO: renamed from: C2 */
    private final void m35989C2(Collection collection, boolean z10, StringBuilder sb2) {
        boolean zM35998H2 = m35998H2(z10);
        int size = collection.size();
        m36119i1().mo35981c(size, sb2);
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) it.next();
            m36119i1().mo35979a(interfaceC1424t0, i10, size, sb2);
            m35986B2(interfaceC1424t0, zM35998H2, sb2, false);
            m36119i1().mo35980b(interfaceC1424t0, i10, size, sb2);
            i10++;
        }
        m36119i1().mo35982d(size, sb2);
    }

    /* JADX INFO: renamed from: D1 */
    private final void m35990D1(InterfaceC1393e interfaceC1393e, StringBuilder sb2) {
        sb2.append(m36009S1(AbstractC8369n.f31643a.m35977a(interfaceC1393e)));
    }

    /* JADX INFO: renamed from: D2 */
    private final void m35991D2(InterfaceC1426u0 interfaceC1426u0, boolean z10, StringBuilder sb2, boolean z11, boolean z12) {
        AbstractC0367S type = interfaceC1426u0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        InterfaceC1424t0 interfaceC1424t0 = interfaceC1426u0 instanceof InterfaceC1424t0 ? (InterfaceC1424t0) interfaceC1426u0 : null;
        AbstractC0367S abstractC0367SMo5278g0 = interfaceC1424t0 != null ? interfaceC1424t0.mo5278g0() : null;
        AbstractC0367S abstractC0367S = abstractC0367SMo5278g0 == null ? type : abstractC0367SMo5278g0;
        m36018Y1(sb2, abstractC0367SMo5278g0 != null, "vararg");
        if (z12 || (z11 && !m36109d1())) {
            m36074z2(interfaceC1426u0, sb2, z12);
        }
        if (z10) {
            m36020Z1(interfaceC1426u0, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(mo35974S(abstractC0367S));
        m36008R1(interfaceC1426u0, sb2);
        if (!m36121j1() || abstractC0367SMo5278g0 == null) {
            return;
        }
        sb2.append(" /*");
        sb2.append(mo35974S(type));
        sb2.append("*/");
    }

    /* JADX INFO: renamed from: E2 */
    private final boolean m35992E2(AbstractC1425u abstractC1425u, StringBuilder sb2) {
        if (!m36083I0().contains(EnumC8377v.VISIBILITY)) {
            return false;
        }
        if (m36084J0()) {
            abstractC1425u = abstractC1425u.mo5248f();
        }
        if (!m36099X0() && Intrinsics.m34617b(abstractC1425u, AbstractC1423t.f4630l)) {
            return false;
        }
        sb2.append(m36009S1(abstractC1425u.mo5247c()));
        sb2.append(" ");
        return true;
    }

    /* JADX INFO: renamed from: F1 */
    private final void m35993F1(InterfaceC1409m interfaceC1409m, StringBuilder sb2) {
        if (m36093S0()) {
            if (m36109d1()) {
                sb2.append("companion object");
            }
            m36046m2(sb2);
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1409m.mo230b();
            if (interfaceC1409mMo230b != null) {
                sb2.append("of ");
                C7922f name = interfaceC1409mMo230b.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sb2.append(mo35973R(name, false));
            }
        }
        if (m36121j1() || !Intrinsics.m34617b(interfaceC1409m.getName(), C7924h.f30519d)) {
            if (!m36109d1()) {
                m36046m2(sb2);
            }
            C7922f name2 = interfaceC1409m.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            sb2.append(mo35973R(name2, true));
        }
    }

    /* JADX INFO: renamed from: F2 */
    private final void m35994F2(List list, StringBuilder sb2) throws IOException {
        if (m36131o1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) it.next();
            List upperBounds = interfaceC1410m0.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            for (AbstractC0367S abstractC0367S : CollectionsKt.m34275a0(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                C7922f name = interfaceC1410m0.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sb3.append(mo35973R(name, false));
                sb3.append(" : ");
                Intrinsics.m34619d(abstractC0367S);
                sb3.append(mo35974S(abstractC0367S));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(m36009S1("where"));
        sb2.append(" ");
        CollectionsKt___CollectionsKt.m34294p0(arrayList, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
    }

    /* JADX INFO: renamed from: G1 */
    private final String m35995G1(AbstractC8814g abstractC8814g) {
        Function1 function1M36179P = this.f31663m.m36179P();
        if (function1M36179P != null) {
            return (String) function1M36179P.invoke(abstractC8814g);
        }
        if (abstractC8814g instanceof C8809b) {
            Iterable iterable = (Iterable) ((C8809b) abstractC8814g).mo37702b();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strM35995G1 = m35995G1((AbstractC8814g) it.next());
                if (strM35995G1 != null) {
                    arrayList.add(strM35995G1);
                }
            }
            return CollectionsKt.m34297s0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (abstractC8814g instanceof C8808a) {
            return StringsKt.m34915z0(AbstractC8369n.m35958O(this, (InterfaceC1543c) ((C8808a) abstractC8814g).mo37702b(), null, 2, null), "@");
        }
        if (!(abstractC8814g instanceof C8826s)) {
            return abstractC8814g.toString();
        }
        C8826s.b bVar = (C8826s.b) ((C8826s) abstractC8814g).mo37702b();
        if (bVar instanceof C8826s.b.a) {
            return ((C8826s.b.a) bVar).m37734a() + "::class";
        }
        if (!(bVar instanceof C8826s.b.C9638b)) {
            throw new C8206k();
        }
        C8826s.b.C9638b c9638b = (C8826s.b.C9638b) bVar;
        String strM34147a = c9638b.m37736b().m34135a().m34147a();
        for (int i10 = 0; i10 < c9638b.m37735a(); i10++) {
            strM34147a = "kotlin.Array<" + strM34147a + '>';
        }
        return strM34147a + "::class";
    }

    /* JADX INFO: renamed from: G2 */
    private final boolean m35996G2(AbstractC0367S abstractC0367S) {
        if (!AbstractC0988h.m3707p(abstractC0367S)) {
            return false;
        }
        List listMo1240J0 = abstractC0367S.mo1240J0();
        if (listMo1240J0 != null && listMo1240J0.isEmpty()) {
            return true;
        }
        Iterator it = listMo1240J0.iterator();
        while (it.hasNext()) {
            if (((InterfaceC0338B0) it.next()).mo1268c()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    /* JADX INFO: renamed from: H1 */
    public final void m35997H1(InterfaceC1407l interfaceC1407l, StringBuilder sb2) throws IOException {
        boolean z10;
        InterfaceC1391d interfaceC1391dMo227O;
        m35983A1(this, sb2, interfaceC1407l, null, 2, null);
        if (this.f31663m.m36187X() || interfaceC1407l.mo5225B().mo241l() != EnumC1364E.SEALED) {
            AbstractC1425u visibility = interfaceC1407l.getVisibility();
            Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
            if (m35992E2(visibility, sb2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        m36010T1(interfaceC1407l, sb2);
        boolean z11 = m36095U0() || !interfaceC1407l.mo5224A() || z10;
        if (z11) {
            sb2.append(m36009S1("constructor"));
        }
        InterfaceC1401i interfaceC1401iMo230b = interfaceC1407l.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1401iMo230b, "getContainingDeclaration(...)");
        if (m36105b1()) {
            if (z11) {
                sb2.append(" ");
            }
            m36020Z1(interfaceC1401iMo230b, sb2, true);
            List typeParameters = interfaceC1407l.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            m36072y2(typeParameters, sb2, false);
        }
        List listMo2278h = interfaceC1407l.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        m35989C2(listMo2278h, interfaceC1407l.mo2271F(), sb2);
        if (m36094T0() && !interfaceC1407l.mo5224A() && (interfaceC1401iMo230b instanceof InterfaceC1393e) && (interfaceC1391dMo227O = ((InterfaceC1393e) interfaceC1401iMo230b).mo227O()) != null) {
            List listMo2278h2 = interfaceC1391dMo227O.mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo2278h2) {
                InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) obj;
                if (!interfaceC1424t0.mo5280q0() && interfaceC1424t0.mo5278g0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" : ");
                sb2.append(m36009S1("this"));
                sb2.append(CollectionsKt.m34297s0(arrayList, ", ", "(", ")", 0, null, C8373r.f31660a, 24, null));
            }
        }
        if (m36105b1()) {
            List typeParameters2 = interfaceC1407l.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
            m35994F2(typeParameters2, sb2);
        }
    }

    /* JADX INFO: renamed from: H2 */
    private final boolean m35998H2(boolean z10) {
        int i10 = b.f31668b[m36087M0().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return !z10;
        }
        if (i10 == 3) {
            return false;
        }
        throw new C8206k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I1 */
    public static final CharSequence m35999I1(InterfaceC1424t0 interfaceC1424t0) {
        return "";
    }

    /* JADX INFO: renamed from: J1 */
    private final void m36000J1(List list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            InterfaceC1390c0 interfaceC1390c0 = (InterfaceC1390c0) it.next();
            m36073z1(sb2, interfaceC1390c0, EnumC1545e.RECEIVER);
            AbstractC0367S type = interfaceC1390c0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(m36004N1(type));
            if (i10 == CollectionsKt.m34529o(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: K1 */
    private final void m36001K1(StringBuilder sb2, AbstractC0367S abstractC0367S) {
        m35983A1(this, sb2, abstractC0367S, null, 2, null);
        C0423y c0423y = abstractC0367S instanceof C0423y ? (C0423y) abstractC0367S : null;
        if (c0423y != null) {
            c0423y.m1605X0();
        }
        if (!AbstractC0371W.m1420a(abstractC0367S)) {
            m36066v2(this, sb2, abstractC0367S, null, 2, null);
            Unit unit = Unit.f30640a;
        } else if (AbstractC0889d.m3429z(abstractC0367S) && m36089O0()) {
            sb2.append(m36002L1(C0564l.f1952a.m2315p(abstractC0367S)));
        } else {
            if (!(abstractC0367S instanceof C0561i) || m36082H0()) {
                sb2.append(abstractC0367S.mo1242L0().toString());
            } else {
                sb2.append(((C0561i) abstractC0367S).m2291U0());
            }
            sb2.append(m36133r2(abstractC0367S.mo1240J0()));
        }
        if (abstractC0367S.mo1243M0()) {
            sb2.append("?");
        }
        if (AbstractC0390h0.m1478c(abstractC0367S)) {
            sb2.append(" & Any");
        }
    }

    /* JADX INFO: renamed from: L1 */
    private final String m36002L1(String str) {
        int i10 = b.f31667a[m36111e1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new C8206k();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    /* JADX INFO: renamed from: M1 */
    private final void m36003M1(StringBuilder sb2, C0375a c0375a) {
        EnumC8354F enumC8354FM36111e1 = m36111e1();
        EnumC8354F enumC8354F = EnumC8354F.HTML;
        if (enumC8354FM36111e1 == enumC8354F) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("= ");
        m36024b2(sb2, c0375a.m1426T());
        sb2.append(" */");
        if (m36111e1() == enumC8354F) {
            sb2.append("</i></font>");
        }
    }

    /* JADX INFO: renamed from: N1 */
    private final String m36004N1(AbstractC0367S abstractC0367S) {
        String strMo35974S = mo35974S(abstractC0367S);
        if ((!m35996G2(abstractC0367S) || AbstractC0354J0.m1351l(abstractC0367S)) && !(abstractC0367S instanceof C0423y)) {
            return strMo35974S;
        }
        return '(' + strMo35974S + ')';
    }

    /* JADX INFO: renamed from: O1 */
    private final String m36005O1(List list) {
        return m36054q0(AbstractC8355G.m35936c(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public final void m36006P1(InterfaceC1434z interfaceC1434z, StringBuilder sb2) throws IOException {
        C8376u c8376u;
        InterfaceC1434z interfaceC1434z2;
        StringBuilder sb3;
        if (m36109d1()) {
            c8376u = this;
            interfaceC1434z2 = interfaceC1434z;
            sb3 = sb2;
        } else {
            if (m36107c1()) {
                c8376u = this;
                interfaceC1434z2 = interfaceC1434z;
                sb3 = sb2;
            } else {
                List listMo2283n0 = interfaceC1434z.mo2283n0();
                Intrinsics.checkNotNullExpressionValue(listMo2283n0, "getContextReceiverParameters(...)");
                m36000J1(listMo2283n0, sb2);
                c8376u = this;
                interfaceC1434z2 = interfaceC1434z;
                sb3 = sb2;
                m35983A1(c8376u, sb3, interfaceC1434z2, null, 2, null);
                AbstractC1425u visibility = interfaceC1434z2.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                c8376u.m35992E2(visibility, sb3);
                c8376u.m36016X1(interfaceC1434z2, sb3);
                if (c8376u.m36077D0()) {
                    c8376u.m36011U1(interfaceC1434z2, sb3);
                }
                c8376u.m36026c2(interfaceC1434z2, sb3);
                if (c8376u.m36077D0()) {
                    c8376u.m36069x1(interfaceC1434z2, sb3);
                } else {
                    c8376u.m36053p2(interfaceC1434z2, sb3);
                }
                c8376u.m36010T1(interfaceC1434z2, sb3);
                if (c8376u.m36121j1()) {
                    if (interfaceC1434z2.mo5297t0()) {
                        sb3.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (interfaceC1434z2.mo5295A0()) {
                        sb3.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb3.append(c8376u.m36009S1("fun"));
            sb3.append(" ");
            List typeParameters = interfaceC1434z2.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            c8376u.m36072y2(typeParameters, sb3, true);
            c8376u.m36040j2(interfaceC1434z2, sb3);
        }
        c8376u.m36020Z1(interfaceC1434z2, sb3, true);
        List listMo2278h = interfaceC1434z2.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        c8376u.m35989C2(listMo2278h, interfaceC1434z2.mo2271F(), sb3);
        c8376u.m36042k2(interfaceC1434z2, sb3);
        AbstractC0367S returnType = interfaceC1434z2.getReturnType();
        if (!c8376u.m36127m1() && (c8376u.m36117h1() || returnType == null || !AbstractC0989i.m3717D0(returnType))) {
            sb3.append(": ");
            sb3.append(returnType == null ? "[NULL]" : c8376u.mo35974S(returnType));
        }
        List typeParameters2 = interfaceC1434z2.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        c8376u.m35994F2(typeParameters2, sb3);
    }

    /* JADX INFO: renamed from: Q1 */
    private final void m36007Q1(StringBuilder sb2, AbstractC0367S abstractC0367S) {
        C7922f c7922fM3695d;
        int length = sb2.length();
        m35983A1(m35987C0(), sb2, abstractC0367S, null, 2, null);
        boolean z10 = sb2.length() != length;
        AbstractC0367S abstractC0367SM3702k = AbstractC0988h.m3702k(abstractC0367S);
        List listM3696e = AbstractC0988h.m3696e(abstractC0367S);
        boolean zM3709r = AbstractC0988h.m3709r(abstractC0367S);
        boolean zMo1243M0 = abstractC0367S.mo1243M0();
        boolean z11 = zMo1243M0 || (z10 && abstractC0367SM3702k != null);
        if (z11) {
            if (zM3709r) {
                sb2.insert(length, '(');
            } else {
                if (z10) {
                    CharsKt.m34821b(StringsKt.m35028i1(sb2));
                    if (sb2.charAt(StringsKt.m34878X(sb2) - 1) != ')') {
                        sb2.insert(StringsKt.m34878X(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listM3696e.isEmpty()) {
            sb2.append("context(");
            Iterator it = listM3696e.subList(0, CollectionsKt.m34529o(listM3696e)).iterator();
            while (it.hasNext()) {
                m36022a2(sb2, (AbstractC0367S) it.next());
                sb2.append(", ");
            }
            m36022a2(sb2, (AbstractC0367S) CollectionsKt.m34299u0(listM3696e));
            sb2.append(") ");
        }
        m36018Y1(sb2, zM3709r, "suspend");
        if (abstractC0367SM3702k != null) {
            boolean z12 = (m35996G2(abstractC0367SM3702k) && !abstractC0367SM3702k.mo1243M0()) || m36055q1(abstractC0367SM3702k) || (abstractC0367SM3702k instanceof C0423y);
            if (z12) {
                sb2.append("(");
            }
            m36022a2(sb2, abstractC0367SM3702k);
            if (z12) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!AbstractC0988h.m3705n(abstractC0367S) || abstractC0367S.mo1240J0().size() > 1) {
            int i10 = 0;
            for (InterfaceC0338B0 interfaceC0338B0 : AbstractC0988h.m3704m(abstractC0367S)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (m36088N0()) {
                    AbstractC0367S type = interfaceC0338B0.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    c7922fM3695d = AbstractC0988h.m3695d(type);
                } else {
                    c7922fM3695d = null;
                }
                if (c7922fM3695d != null) {
                    sb2.append(mo35973R(c7922fM3695d, false));
                    sb2.append(": ");
                }
                sb2.append(mo35975T(interfaceC0338B0));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        sb2.append(m36051p0());
        sb2.append(" ");
        m36022a2(sb2, AbstractC0988h.m3703l(abstractC0367S));
        if (z11) {
            sb2.append(")");
        }
        if (zMo1243M0) {
            sb2.append("?");
        }
    }

    /* JADX INFO: renamed from: R1 */
    private final void m36008R1(InterfaceC1426u0 interfaceC1426u0, StringBuilder sb2) {
        AbstractC8814g abstractC8814gMo2273U;
        String strM35995G1;
        if (!m36081G0() || (abstractC8814gMo2273U = interfaceC1426u0.mo2273U()) == null || (strM35995G1 = m35995G1(abstractC8814gMo2273U)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(m36054q0(strM35995G1));
    }

    /* JADX INFO: renamed from: S1 */
    private final String m36009S1(String str) {
        int i10 = b.f31667a[m36111e1().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new C8206k();
            }
            if (!m36138w0()) {
                return "<b>" + str + "</b>";
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: T1 */
    private final void m36010T1(InterfaceC1387b interfaceC1387b, StringBuilder sb2) {
        if (m36083I0().contains(EnumC8377v.MEMBER_KIND) && m36121j1() && interfaceC1387b.mo2280i() != InterfaceC1387b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(AbstractC1272a.m4786f(interfaceC1387b.mo2280i().name()));
            sb2.append("*/ ");
        }
    }

    /* JADX INFO: renamed from: U1 */
    private final void m36011U1(InterfaceC1363D interfaceC1363D, StringBuilder sb2) {
        m36018Y1(sb2, interfaceC1363D.isExternal(), "external");
        boolean z10 = false;
        m36018Y1(sb2, m36083I0().contains(EnumC8377v.EXPECT) && interfaceC1363D.mo225K(), "expect");
        if (m36083I0().contains(EnumC8377v.ACTUAL) && interfaceC1363D.mo220D0()) {
            z10 = true;
        }
        m36018Y1(sb2, z10, "actual");
    }

    /* JADX INFO: renamed from: W1 */
    private final void m36014W1(EnumC1364E enumC1364E, StringBuilder sb2, EnumC1364E enumC1364E2) {
        if (m36098W0() || enumC1364E != enumC1364E2) {
            m36018Y1(sb2, m36083I0().contains(EnumC8377v.MODALITY), AbstractC1272a.m4786f(enumC1364E.name()));
        }
    }

    /* JADX INFO: renamed from: X1 */
    private final void m36016X1(InterfaceC1387b interfaceC1387b, StringBuilder sb2) {
        if (AbstractC8498i.m36723J(interfaceC1387b) && interfaceC1387b.mo241l() == EnumC1364E.FINAL) {
            return;
        }
        if (m36086L0() == EnumC8351C.RENDER_OVERRIDE && interfaceC1387b.mo241l() == EnumC1364E.OPEN && m36063u1(interfaceC1387b)) {
            return;
        }
        EnumC1364E enumC1364EMo241l = interfaceC1387b.mo241l();
        Intrinsics.checkNotNullExpressionValue(enumC1364EMo241l, "getModality(...)");
        m36014W1(enumC1364EMo241l, sb2, m36058r1(interfaceC1387b));
    }

    /* JADX INFO: renamed from: Y1 */
    private final void m36018Y1(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(m36009S1(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z1 */
    public final void m36020Z1(InterfaceC1409m interfaceC1409m, StringBuilder sb2, boolean z10) {
        C7922f name = interfaceC1409m.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(mo35973R(name, z10));
    }

    /* JADX INFO: renamed from: a2 */
    private final void m36022a2(StringBuilder sb2, AbstractC0367S abstractC0367S) {
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        C0375a c0375a = abstractC0360M0Mo1379O0 instanceof C0375a ? (C0375a) abstractC0360M0Mo1379O0 : null;
        if (c0375a == null) {
            m36024b2(sb2, abstractC0367S);
            return;
        }
        if (m36101Z0()) {
            m36024b2(sb2, c0375a.m1426T());
            if (m36092R0()) {
                m36065v1(sb2, c0375a);
                return;
            }
            return;
        }
        m36024b2(sb2, c0375a.m1427X0());
        if (m36103a1()) {
            m36003M1(sb2, c0375a);
        }
    }

    /* JADX INFO: renamed from: b2 */
    private final void m36024b2(StringBuilder sb2, AbstractC0367S abstractC0367S) {
        if ((abstractC0367S instanceof AbstractC0364O0) && mo36126m() && !((AbstractC0364O0) abstractC0367S).mo1384Q0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
            sb2.append(((AbstractC0351I) abstractC0360M0Mo1379O0).mo1334V0(this, this));
        } else {
            if (!(abstractC0360M0Mo1379O0 instanceof AbstractC0382d0)) {
                throw new C8206k();
            }
            m36044l2(sb2, (AbstractC0382d0) abstractC0360M0Mo1379O0);
        }
    }

    /* JADX INFO: renamed from: c2 */
    private final void m36026c2(InterfaceC1387b interfaceC1387b, StringBuilder sb2) {
        if (m36083I0().contains(EnumC8377v.OVERRIDE) && m36063u1(interfaceC1387b) && m36086L0() != EnumC8351C.RENDER_OPEN) {
            m36018Y1(sb2, true, "override");
            if (m36121j1()) {
                sb2.append("/*");
                sb2.append(interfaceC1387b.mo2275e().size());
                sb2.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d2 */
    public final void m36028d2(InterfaceC1373N interfaceC1373N, StringBuilder sb2) {
        m36030e2(interfaceC1373N.mo5180d(), "package-fragment", sb2);
        if (mo36126m()) {
            sb2.append(" in ");
            m36020Z1(interfaceC1373N.mo230b(), sb2, false);
        }
    }

    /* JADX INFO: renamed from: e2 */
    private final void m36030e2(C7919c c7919c, String str, StringBuilder sb2) {
        sb2.append(m36009S1(str));
        String strMo35972Q = mo35972Q(c7919c.m34155i());
        if (strMo35972Q.length() > 0) {
            sb2.append(" ");
            sb2.append(strMo35972Q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f2 */
    public final void m36032f2(InterfaceC1380V interfaceC1380V, StringBuilder sb2) {
        m36030e2(interfaceC1380V.mo5193d(), "package", sb2);
        if (mo36126m()) {
            sb2.append(" in context of ");
            m36020Z1(interfaceC1380V.mo5195s0(), sb2, false);
        }
    }

    /* JADX INFO: renamed from: g2 */
    private final void m36034g2(StringBuilder sb2, C1382X c1382x) {
        C1382X c1382xM5198c = c1382x.m5198c();
        if (c1382xM5198c != null) {
            m36034g2(sb2, c1382xM5198c);
            sb2.append('.');
            C7922f name = c1382x.m5197b().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb2.append(mo35973R(name, false));
        } else {
            InterfaceC0418v0 interfaceC0418v0Mo240k = c1382x.m5197b().mo240k();
            Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
            sb2.append(m36134s2(interfaceC0418v0Mo240k));
        }
        sb2.append(m36133r2(c1382x.m5196a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h2 */
    public final void m36036h2(InterfaceC1384Z interfaceC1384Z, StringBuilder sb2) throws IOException {
        C8376u c8376u;
        InterfaceC1384Z interfaceC1384Z2;
        StringBuilder sb3;
        if (m36109d1()) {
            c8376u = this;
            interfaceC1384Z2 = interfaceC1384Z;
            sb3 = sb2;
        } else {
            if (!m36107c1()) {
                List listMo2283n0 = interfaceC1384Z.mo2283n0();
                Intrinsics.checkNotNullExpressionValue(listMo2283n0, "getContextReceiverParameters(...)");
                m36000J1(listMo2283n0, sb2);
                m36038i2(interfaceC1384Z, sb2);
                AbstractC1425u visibility = interfaceC1384Z.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                m35992E2(visibility, sb2);
                boolean z10 = false;
                m36018Y1(sb2, m36083I0().contains(EnumC8377v.CONST) && interfaceC1384Z.isConst(), "const");
                m36011U1(interfaceC1384Z, sb2);
                m36016X1(interfaceC1384Z, sb2);
                m36026c2(interfaceC1384Z, sb2);
                if (m36083I0().contains(EnumC8377v.LATEINIT) && interfaceC1384Z.mo2284o0()) {
                    z10 = true;
                }
                m36018Y1(sb2, z10, "lateinit");
                m36010T1(interfaceC1384Z, sb2);
            }
            c8376u = this;
            interfaceC1384Z2 = interfaceC1384Z;
            sb3 = sb2;
            m35984A2(c8376u, interfaceC1384Z2, sb3, false, 4, null);
            List typeParameters = interfaceC1384Z2.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            c8376u.m36072y2(typeParameters, sb3, true);
            c8376u.m36040j2(interfaceC1384Z2, sb3);
        }
        c8376u.m36020Z1(interfaceC1384Z2, sb3, true);
        sb3.append(": ");
        AbstractC0367S type = interfaceC1384Z2.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb3.append(c8376u.mo35974S(type));
        c8376u.m36042k2(interfaceC1384Z2, sb3);
        c8376u.m36008R1(interfaceC1384Z2, sb3);
        List typeParameters2 = interfaceC1384Z2.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        c8376u.m35994F2(typeParameters2, sb3);
    }

    /* JADX INFO: renamed from: i2 */
    private final void m36038i2(InterfaceC1384Z interfaceC1384Z, StringBuilder sb2) {
        if (m36083I0().contains(EnumC8377v.ANNOTATIONS)) {
            m35983A1(this, sb2, interfaceC1384Z, null, 2, null);
            InterfaceC1429w interfaceC1429wMo2282m0 = interfaceC1384Z.mo2282m0();
            if (interfaceC1429wMo2282m0 != null) {
                m36073z1(sb2, interfaceC1429wMo2282m0, EnumC1545e.FIELD);
            }
            InterfaceC1429w interfaceC1429wMo2281j0 = interfaceC1384Z.mo2281j0();
            if (interfaceC1429wMo2281j0 != null) {
                m36073z1(sb2, interfaceC1429wMo2281j0, EnumC1545e.PROPERTY_DELEGATE_FIELD);
            }
            if (m36090P0() == EnumC8353E.NONE) {
                InterfaceC1386a0 getter = interfaceC1384Z.getGetter();
                if (getter != null) {
                    m36073z1(sb2, getter, EnumC1545e.PROPERTY_GETTER);
                }
                InterfaceC1388b0 interfaceC1388b0Mo2277g = interfaceC1384Z.mo2277g();
                if (interfaceC1388b0Mo2277g != null) {
                    m36073z1(sb2, interfaceC1388b0Mo2277g, EnumC1545e.PROPERTY_SETTER);
                    List listMo2278h = interfaceC1388b0Mo2277g.mo2278h();
                    Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                    InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) CollectionsKt.m34248F0(listMo2278h);
                    Intrinsics.m34619d(interfaceC1424t0);
                    m36073z1(sb2, interfaceC1424t0, EnumC1545e.SETTER_PARAMETER);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j2 */
    private final void m36040j2(InterfaceC1385a interfaceC1385a, StringBuilder sb2) {
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1385a.mo2279h0();
        if (interfaceC1390c0Mo2279h0 != null) {
            m36073z1(sb2, interfaceC1390c0Mo2279h0, EnumC1545e.RECEIVER);
            AbstractC0367S type = interfaceC1390c0Mo2279h0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(m36004N1(type));
            sb2.append(".");
        }
    }

    /* JADX INFO: renamed from: k2 */
    private final void m36042k2(InterfaceC1385a interfaceC1385a, StringBuilder sb2) {
        InterfaceC1390c0 interfaceC1390c0Mo2279h0;
        if (m36091Q0() && (interfaceC1390c0Mo2279h0 = interfaceC1385a.mo2279h0()) != null) {
            sb2.append(" on ");
            AbstractC0367S type = interfaceC1390c0Mo2279h0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(mo35974S(type));
        }
    }

    /* JADX INFO: renamed from: l2 */
    private final void m36044l2(StringBuilder sb2, AbstractC0382d0 abstractC0382d0) {
        if (Intrinsics.m34617b(abstractC0382d0, AbstractC0354J0.f1327b) || AbstractC0354J0.m1350k(abstractC0382d0)) {
            sb2.append("???");
            return;
        }
        if (C0564l.m2305o(abstractC0382d0)) {
            if (!m36115g1()) {
                sb2.append("???");
                return;
            }
            InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0382d0.mo1242L0();
            Intrinsics.m34620e(interfaceC0418v0Mo1242L0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(m36002L1(((C0562j) interfaceC0418v0Mo1242L0).m2296d(0)));
            return;
        }
        if (AbstractC0371W.m1420a(abstractC0382d0)) {
            m36001K1(sb2, abstractC0382d0);
        } else if (m35996G2(abstractC0382d0)) {
            m36007Q1(sb2, abstractC0382d0);
        } else {
            m36001K1(sb2, abstractC0382d0);
        }
    }

    /* JADX INFO: renamed from: m0 */
    private final void m36045m0(StringBuilder sb2, InterfaceC1409m interfaceC1409m) {
        InterfaceC1409m interfaceC1409mMo230b;
        String name;
        if ((interfaceC1409m instanceof InterfaceC1373N) || (interfaceC1409m instanceof InterfaceC1380V) || (interfaceC1409mMo230b = interfaceC1409m.mo230b()) == null || (interfaceC1409mMo230b instanceof InterfaceC1367H)) {
            return;
        }
        sb2.append(" ");
        sb2.append(m36097V1("defined in"));
        sb2.append(" ");
        C7920d c7920dM36739m = AbstractC8498i.m36739m(interfaceC1409mMo230b);
        Intrinsics.checkNotNullExpressionValue(c7920dM36739m, "getFqName(...)");
        sb2.append(c7920dM36739m.m34162e() ? "root package" : mo35972Q(c7920dM36739m));
        if (m36125l1() && (interfaceC1409mMo230b instanceof InterfaceC1373N) && (interfaceC1409m instanceof InterfaceC1415p) && (name = ((InterfaceC1415p) interfaceC1409m).mo239j().mo5219a().getName()) != null) {
            sb2.append(" ");
            sb2.append(m36097V1("in file"));
            sb2.append(" ");
            sb2.append(name);
        }
    }

    /* JADX INFO: renamed from: m2 */
    private final void m36046m2(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    /* JADX INFO: renamed from: n0 */
    private final void m36047n0(StringBuilder sb2, List list) throws IOException {
        CollectionsKt___CollectionsKt.m34294p0(list, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new C8372q(this));
    }

    /* JADX INFO: renamed from: n2 */
    private final void m36048n2(InterfaceC1393e interfaceC1393e, StringBuilder sb2) throws IOException {
        if (m36129n1() || AbstractC0989i.m3741o0(interfaceC1393e.mo180s())) {
            return;
        }
        Collection collectionMo1399p = interfaceC1393e.mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        if (collectionMo1399p.isEmpty()) {
            return;
        }
        if (collectionMo1399p.size() == 1 && AbstractC0989i.m3727c0((AbstractC0367S) collectionMo1399p.iterator().next())) {
            return;
        }
        m36046m2(sb2);
        sb2.append(": ");
        CollectionsKt___CollectionsKt.m34294p0(collectionMo1399p, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new C8374s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final CharSequence m36049o0(C8376u c8376u, InterfaceC0338B0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo1268c()) {
            return "*";
        }
        AbstractC0367S type = it.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String strMo35974S = c8376u.mo35974S(type);
        if (it.mo1267b() == EnumC0362N0.INVARIANT) {
            return strMo35974S;
        }
        return it.mo1267b() + ' ' + strMo35974S;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o2 */
    public static final CharSequence m36050o2(C8376u c8376u, AbstractC0367S abstractC0367S) {
        Intrinsics.m34619d(abstractC0367S);
        return c8376u.mo35974S(abstractC0367S);
    }

    /* JADX INFO: renamed from: p0 */
    private final String m36051p0() {
        int i10 = b.f31667a[m36111e1().ordinal()];
        if (i10 == 1) {
            return m36054q0("->");
        }
        if (i10 == 2) {
            return "&rarr;";
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: p1 */
    private final String m36052p1() {
        return m36054q0(">");
    }

    /* JADX INFO: renamed from: p2 */
    private final void m36053p2(InterfaceC1434z interfaceC1434z, StringBuilder sb2) {
        m36018Y1(sb2, interfaceC1434z.isSuspend(), "suspend");
    }

    /* JADX INFO: renamed from: q0 */
    private final String m36054q0(String str) {
        return m36111e1().mo35933b(str);
    }

    /* JADX INFO: renamed from: q1 */
    private final boolean m36055q1(AbstractC0367S abstractC0367S) {
        return AbstractC0988h.m3709r(abstractC0367S) || !abstractC0367S.getAnnotations().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q2 */
    public final void m36056q2(InterfaceC1408l0 interfaceC1408l0, StringBuilder sb2) {
        m35983A1(this, sb2, interfaceC1408l0, null, 2, null);
        AbstractC1425u visibility = interfaceC1408l0.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        m35992E2(visibility, sb2);
        m36011U1(interfaceC1408l0, sb2);
        sb2.append(m36009S1("typealias"));
        sb2.append(" ");
        m36020Z1(interfaceC1408l0, sb2, true);
        List listMo243u = interfaceC1408l0.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
        m36072y2(listMo243u, sb2, false);
        m35985B1(interfaceC1408l0, sb2);
        sb2.append(" = ");
        sb2.append(mo35974S(interfaceC1408l0.mo178d0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final C8376u m36057r0(C8376u c8376u) {
        AbstractC8369n abstractC8369nM35976U = c8376u.m35976U(C8375t.f31662a);
        Intrinsics.m34620e(abstractC8369nM35976U, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (C8376u) abstractC8369nM35976U;
    }

    /* JADX INFO: renamed from: r1 */
    private final EnumC1364E m36058r1(InterfaceC1363D interfaceC1363D) {
        if (interfaceC1363D instanceof InterfaceC1393e) {
            return ((InterfaceC1393e) interfaceC1363D).mo237i() == EnumC1395f.INTERFACE ? EnumC1364E.ABSTRACT : EnumC1364E.FINAL;
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1363D.mo230b();
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e == null) {
            return EnumC1364E.FINAL;
        }
        if (!(interfaceC1363D instanceof InterfaceC1387b)) {
            return EnumC1364E.FINAL;
        }
        InterfaceC1387b interfaceC1387b = (InterfaceC1387b) interfaceC1363D;
        Collection collectionMo2275e = interfaceC1387b.mo2275e();
        Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
        if (!collectionMo2275e.isEmpty() && interfaceC1393e.mo241l() != EnumC1364E.FINAL) {
            return EnumC1364E.OPEN;
        }
        if (interfaceC1393e.mo237i() != EnumC1395f.INTERFACE || Intrinsics.m34617b(interfaceC1387b.getVisibility(), AbstractC1423t.f4619a)) {
            return EnumC1364E.FINAL;
        }
        EnumC1364E enumC1364EMo241l = interfaceC1387b.mo241l();
        EnumC1364E enumC1364E = EnumC1364E.ABSTRACT;
        return enumC1364EMo241l == enumC1364E ? enumC1364E : EnumC1364E.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final Unit m36059s0(InterfaceC8378w withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo36104b(AbstractC7953V.m34372m(withOptions.mo36124l(), CollectionsKt.m34530p(C0995o.a.f3142C, C0995o.a.f3144D)));
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: s1 */
    private final boolean m36060s1(InterfaceC1543c interfaceC1543c) {
        return Intrinsics.m34617b(interfaceC1543c.mo5825d(), C0995o.a.f3146E);
    }

    /* JADX INFO: renamed from: t1 */
    private final String m36061t1() {
        return m36054q0("<");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t2 */
    public static final Object m36062t2(AbstractC0367S it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: renamed from: u1 */
    private final boolean m36063u1(InterfaceC1387b interfaceC1387b) {
        return !interfaceC1387b.mo2275e().isEmpty();
    }

    /* JADX INFO: renamed from: u2 */
    private final void m36064u2(StringBuilder sb2, AbstractC0367S abstractC0367S, InterfaceC0418v0 interfaceC0418v0) {
        C1382X c1382xM5239d = AbstractC1418q0.m5239d(abstractC0367S);
        if (c1382xM5239d != null) {
            m36034g2(sb2, c1382xM5239d);
        } else {
            sb2.append(m36134s2(interfaceC0418v0));
            sb2.append(m36133r2(abstractC0367S.mo1240J0()));
        }
    }

    /* JADX INFO: renamed from: v1 */
    private final void m36065v1(StringBuilder sb2, C0375a c0375a) {
        EnumC8354F enumC8354FM36111e1 = m36111e1();
        EnumC8354F enumC8354F = EnumC8354F.HTML;
        if (enumC8354FM36111e1 == enumC8354F) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("from: ");
        m36024b2(sb2, c0375a.m1427X0());
        sb2.append(" */");
        if (m36111e1() == enumC8354F) {
            sb2.append("</i></font>");
        }
    }

    /* JADX INFO: renamed from: v2 */
    static /* synthetic */ void m36066v2(C8376u c8376u, StringBuilder sb2, AbstractC0367S abstractC0367S, InterfaceC0418v0 interfaceC0418v0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC0418v0 = abstractC0367S.mo1242L0();
        }
        c8376u.m36064u2(sb2, abstractC0367S, interfaceC0418v0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public final void m36067w1(InterfaceC1383Y interfaceC1383Y, StringBuilder sb2) {
        m36011U1(interfaceC1383Y, sb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w2 */
    public final void m36068w2(InterfaceC1410m0 interfaceC1410m0, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(m36061t1());
        }
        if (m36121j1()) {
            sb2.append("/*");
            sb2.append(interfaceC1410m0.getIndex());
            sb2.append("*/ ");
        }
        m36018Y1(sb2, interfaceC1410m0.mo5202E(), "reified");
        String strM1382c = interfaceC1410m0.mo5205n().m1382c();
        boolean z11 = true;
        m36018Y1(sb2, strM1382c.length() > 0, strM1382c);
        m35983A1(this, sb2, interfaceC1410m0, null, 2, null);
        m36020Z1(interfaceC1410m0, sb2, z10);
        int size = interfaceC1410m0.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            AbstractC0367S abstractC0367S = (AbstractC0367S) interfaceC1410m0.getUpperBounds().iterator().next();
            if (!AbstractC0989i.m3737k0(abstractC0367S)) {
                sb2.append(" : ");
                Intrinsics.m34619d(abstractC0367S);
                sb2.append(mo35974S(abstractC0367S));
            }
        } else if (z10) {
            for (AbstractC0367S abstractC0367S2 : interfaceC1410m0.getUpperBounds()) {
                if (!AbstractC0989i.m3737k0(abstractC0367S2)) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    Intrinsics.m34619d(abstractC0367S2);
                    sb2.append(mo35974S(abstractC0367S2));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(m36052p1());
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX INFO: renamed from: x1 */
    private final void m36069x1(InterfaceC1434z interfaceC1434z, StringBuilder sb2) {
        boolean z10;
        boolean z11 = false;
        if (interfaceC1434z.isOperator()) {
            Collection collectionMo2275e = interfaceC1434z.mo2275e();
            Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
            if (!collectionMo2275e.isEmpty()) {
                Iterator it = collectionMo2275e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1434z) it.next()).isOperator()) {
                            if (!m36136u0()) {
                                z10 = false;
                            }
                        }
                    }
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (interfaceC1434z.isInfix()) {
            Collection collectionMo2275e2 = interfaceC1434z.mo2275e();
            Intrinsics.checkNotNullExpressionValue(collectionMo2275e2, "getOverriddenDescriptors(...)");
            if (collectionMo2275e2.isEmpty()) {
                z11 = true;
            } else {
                Iterator it2 = collectionMo2275e2.iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC1434z) it2.next()).isInfix()) {
                        if (m36136u0()) {
                            break;
                        }
                    }
                }
                z11 = true;
            }
        }
        m36018Y1(sb2, interfaceC1434z.mo190N(), "tailrec");
        m36053p2(interfaceC1434z, sb2);
        m36018Y1(sb2, interfaceC1434z.isInline(), "inline");
        m36018Y1(sb2, z11, "infix");
        m36018Y1(sb2, z10, "operator");
    }

    /* JADX INFO: renamed from: x2 */
    private final void m36070x2(StringBuilder sb2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m36068w2((InterfaceC1410m0) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    /* JADX INFO: renamed from: y1 */
    private final List m36071y1(InterfaceC1543c interfaceC1543c) {
        InterfaceC1391d interfaceC1391dMo227O;
        List listMo2278h;
        Map mapMo5824a = interfaceC1543c.mo5824a();
        List listM = null;
        InterfaceC1393e interfaceC1393eM38594l = m36096V0() ? AbstractC9005e.m38594l(interfaceC1543c) : null;
        if (interfaceC1393eM38594l != null && (interfaceC1391dMo227O = interfaceC1393eM38594l.mo227O()) != null && (listMo2278h = interfaceC1391dMo227O.mo2278h()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo2278h) {
                if (((InterfaceC1424t0) obj).mo5280q0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InterfaceC1424t0) it.next()).getName());
            }
            listM = arrayList2;
        }
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM) {
            if (!mapMo5824a.containsKey((C7922f) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m34538x(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((C7922f) it2.next()).m34183b() + " = ...");
        }
        Set<Map.Entry> setEntrySet = mapMo5824a.entrySet();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.m34538x(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            C7922f c7922f = (C7922f) entry.getKey();
            AbstractC8814g abstractC8814g = (AbstractC8814g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c7922f.m34183b());
            sb2.append(" = ");
            sb2.append(!listM.contains(c7922f) ? m35995G1(abstractC8814g) : "...");
            arrayList5.add(sb2.toString());
        }
        return CollectionsKt.m34252J0(CollectionsKt.m34245C0(arrayList4, arrayList5));
    }

    /* JADX INFO: renamed from: y2 */
    private final void m36072y2(List list, StringBuilder sb2, boolean z10) {
        if (m36131o1() || list.isEmpty()) {
            return;
        }
        sb2.append(m36061t1());
        m36070x2(sb2, list);
        sb2.append(m36052p1());
        if (z10) {
            sb2.append(" ");
        }
    }

    /* JADX INFO: renamed from: z1 */
    private final void m36073z1(StringBuilder sb2, InterfaceC1541a interfaceC1541a, EnumC1545e enumC1545e) {
        if (m36083I0().contains(EnumC8377v.ANNOTATIONS)) {
            Set setMo36124l = interfaceC1541a instanceof AbstractC0367S ? mo36124l() : m36076B0();
            Function1 function1M36137v0 = m36137v0();
            for (InterfaceC1543c interfaceC1543c : interfaceC1541a.getAnnotations()) {
                if (!CollectionsKt.m34271Y(setMo36124l, interfaceC1543c.mo5825d()) && !m36060s1(interfaceC1543c) && (function1M36137v0 == null || ((Boolean) function1M36137v0.invoke(interfaceC1543c)).booleanValue())) {
                    sb2.append(mo35970N(interfaceC1543c, enumC1545e));
                    if (m36075A0()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z2 */
    private final void m36074z2(InterfaceC1426u0 interfaceC1426u0, StringBuilder sb2, boolean z10) {
        if (z10 || !(interfaceC1426u0 instanceof InterfaceC1424t0)) {
            sb2.append(m36009S1(interfaceC1426u0.mo2276f0() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m36075A0() {
        return this.f31663m.m36165B();
    }

    /* JADX INFO: renamed from: B0 */
    public Set m36076B0() {
        return this.f31663m.m36166C();
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m36077D0() {
        return this.f31663m.m36167D();
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m36078E0() {
        return this.f31663m.m36168E();
    }

    /* JADX INFO: renamed from: E1 */
    public String m36079E1(InterfaceC1399h klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        return C0564l.m2303m(klass) ? klass.mo240k().toString() : m36140y0().mo35943a(klass, this);
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m36080F0() {
        return this.f31663m.m36169F();
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m36081G0() {
        return this.f31663m.m36170G();
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m36082H0() {
        return this.f31663m.m36171H();
    }

    /* JADX INFO: renamed from: I0 */
    public Set m36083I0() {
        return this.f31663m.m36172I();
    }

    /* JADX INFO: renamed from: J0 */
    public boolean m36084J0() {
        return this.f31663m.m36173J();
    }

    /* JADX INFO: renamed from: K0 */
    public final C8381z m36085K0() {
        return this.f31663m;
    }

    /* JADX INFO: renamed from: L0 */
    public EnumC8351C m36086L0() {
        return this.f31663m.m36174K();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: M */
    public String mo35969M(InterfaceC1409m declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.mo2268r0(new a(), sb2);
        if (m36123k1()) {
            m36045m0(sb2, declarationDescriptor);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: M0 */
    public EnumC8352D m36087M0() {
        return this.f31663m.m36175L();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: N */
    public String mo35970N(InterfaceC1543c annotation, EnumC1545e enumC1545e) throws IOException {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (enumC1545e != null) {
            sb2.append(enumC1545e.m5830b() + ':');
        }
        AbstractC0367S type = annotation.getType();
        sb2.append(mo35974S(type));
        if (m36078E0()) {
            List listM36071y1 = m36071y1(annotation);
            if (m36080F0() || !listM36071y1.isEmpty()) {
                CollectionsKt___CollectionsKt.m34294p0(listM36071y1, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            }
        }
        if (m36121j1() && (AbstractC0371W.m1420a(type) || (type.mo1242L0().mo267q() instanceof C1372M.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: N0 */
    public boolean m36088N0() {
        return this.f31663m.m36176M();
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m36089O0() {
        return this.f31663m.m36177N();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: P */
    public String mo35971P(String lowerRendered, String upperRendered, AbstractC0989i builtIns) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        if (AbstractC8355G.m35939f(lowerRendered, upperRendered)) {
            if (!StringsKt.m35015K(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        InterfaceC8357b interfaceC8357bM36140y0 = m36140y0();
        InterfaceC1393e interfaceC1393eM3794x = builtIns.m3794x();
        Intrinsics.checkNotNullExpressionValue(interfaceC1393eM3794x, "getCollection(...)");
        String strZ0 = StringsKt.m34883Z0(interfaceC8357bM36140y0.mo35943a(interfaceC1393eM3794x, this), "Collection", null, 2, null);
        String strM35937d = AbstractC8355G.m35937d(lowerRendered, strZ0 + "Mutable", upperRendered, strZ0, strZ0 + "(Mutable)");
        if (strM35937d != null) {
            return strM35937d;
        }
        String strM35937d2 = AbstractC8355G.m35937d(lowerRendered, strZ0 + "MutableMap.MutableEntry", upperRendered, strZ0 + "Map.Entry", strZ0 + "(Mutable)Map.(Mutable)Entry");
        if (strM35937d2 != null) {
            return strM35937d2;
        }
        InterfaceC8357b interfaceC8357bM36140y1 = m36140y0();
        InterfaceC1393e interfaceC1393eM3782j = builtIns.m3782j();
        Intrinsics.checkNotNullExpressionValue(interfaceC1393eM3782j, "getArray(...)");
        String strZ1 = StringsKt.m34883Z0(interfaceC8357bM36140y1.mo35943a(interfaceC1393eM3782j, this), "Array", null, 2, null);
        String strM35937d3 = AbstractC8355G.m35937d(lowerRendered, strZ1 + m36054q0("Array<"), upperRendered, strZ1 + m36054q0("Array<out "), strZ1 + m36054q0("Array<(out) "));
        if (strM35937d3 != null) {
            return strM35937d3;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    /* JADX INFO: renamed from: P0 */
    public EnumC8353E m36090P0() {
        return this.f31663m.m36178O();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: Q */
    public String mo35972Q(C7920d fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return m36005O1(fqName.m34165h());
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m36091Q0() {
        return this.f31663m.m36180Q();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: R */
    public String mo35973R(C7922f name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM36054q0 = m36054q0(AbstractC8355G.m35935b(name));
        if (!m36138w0() || m36111e1() != EnumC8354F.HTML || !z10) {
            return strM36054q0;
        }
        return "<b>" + strM36054q0 + "</b>";
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m36092R0() {
        return this.f31663m.m36181R();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: S */
    public String mo35974S(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb2 = new StringBuilder();
        m36022a2(sb2, (AbstractC0367S) m36113f1().invoke(type));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: S0 */
    public boolean m36093S0() {
        return this.f31663m.m36182S();
    }

    @Override // p486n9.AbstractC8369n
    /* JADX INFO: renamed from: T */
    public String mo35975T(InterfaceC0338B0 typeProjection) throws IOException {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        m36047n0(sb2, CollectionsKt.m34519e(typeProjection));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m36094T0() {
        return this.f31663m.m36183T();
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m36095U0() {
        return this.f31663m.m36184U();
    }

    /* JADX INFO: renamed from: V0 */
    public boolean m36096V0() {
        return this.f31663m.m36185V();
    }

    /* JADX INFO: renamed from: V1 */
    public String m36097V1(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i10 = b.f31667a[m36111e1().ordinal()];
        if (i10 == 1) {
            return message;
        }
        if (i10 != 2) {
            throw new C8206k();
        }
        return "<i>" + message + "</i>";
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m36098W0() {
        return this.f31663m.m36186W();
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m36099X0() {
        return this.f31663m.m36187X();
    }

    /* JADX INFO: renamed from: Y0 */
    public boolean m36100Y0() {
        return this.f31663m.m36188Y();
    }

    /* JADX INFO: renamed from: Z0 */
    public boolean m36101Z0() {
        return this.f31663m.m36189Z();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: a */
    public void mo36102a(EnumC8354F enumC8354F) {
        Intrinsics.checkNotNullParameter(enumC8354F, "<set-?>");
        this.f31663m.mo36102a(enumC8354F);
    }

    /* JADX INFO: renamed from: a1 */
    public boolean m36103a1() {
        return this.f31663m.m36190a0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: b */
    public void mo36104b(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f31663m.mo36104b(set);
    }

    /* JADX INFO: renamed from: b1 */
    public boolean m36105b1() {
        return this.f31663m.m36191b0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: c */
    public void mo36106c(boolean z10) {
        this.f31663m.mo36106c(z10);
    }

    /* JADX INFO: renamed from: c1 */
    public boolean m36107c1() {
        return this.f31663m.m36192c0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: d */
    public void mo36108d(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f31663m.mo36108d(set);
    }

    /* JADX INFO: renamed from: d1 */
    public boolean m36109d1() {
        return this.f31663m.m36193d0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: e */
    public void mo36110e(boolean z10) {
        this.f31663m.mo36110e(z10);
    }

    /* JADX INFO: renamed from: e1 */
    public EnumC8354F m36111e1() {
        return this.f31663m.m36194e0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: f */
    public void mo36112f(InterfaceC8357b interfaceC8357b) {
        Intrinsics.checkNotNullParameter(interfaceC8357b, "<set-?>");
        this.f31663m.mo36112f(interfaceC8357b);
    }

    /* JADX INFO: renamed from: f1 */
    public Function1 m36113f1() {
        return this.f31663m.m36195f0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: g */
    public boolean mo36114g() {
        return this.f31663m.mo36114g();
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m36115g1() {
        return this.f31663m.m36196g0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: h */
    public void mo36116h(boolean z10) {
        this.f31663m.mo36116h(z10);
    }

    /* JADX INFO: renamed from: h1 */
    public boolean m36117h1() {
        return this.f31663m.m36197h0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: i */
    public void mo36118i(boolean z10) {
        this.f31663m.mo36118i(z10);
    }

    /* JADX INFO: renamed from: i1 */
    public AbstractC8369n.b m36119i1() {
        return this.f31663m.m36198i0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: j */
    public void mo36120j(boolean z10) {
        this.f31663m.mo36120j(z10);
    }

    /* JADX INFO: renamed from: j1 */
    public boolean m36121j1() {
        return this.f31663m.m36199j0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: k */
    public void mo36122k(boolean z10) {
        this.f31663m.mo36122k(z10);
    }

    /* JADX INFO: renamed from: k1 */
    public boolean m36123k1() {
        return this.f31663m.m36200k0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: l */
    public Set mo36124l() {
        return this.f31663m.mo36124l();
    }

    /* JADX INFO: renamed from: l1 */
    public boolean m36125l1() {
        return this.f31663m.m36201l0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: m */
    public boolean mo36126m() {
        return this.f31663m.mo36126m();
    }

    /* JADX INFO: renamed from: m1 */
    public boolean m36127m1() {
        return this.f31663m.m36202m0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: n */
    public EnumC8356a mo36128n() {
        return this.f31663m.mo36128n();
    }

    /* JADX INFO: renamed from: n1 */
    public boolean m36129n1() {
        return this.f31663m.m36203n0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: o */
    public void mo36130o(boolean z10) {
        this.f31663m.mo36130o(z10);
    }

    /* JADX INFO: renamed from: o1 */
    public boolean m36131o1() {
        return this.f31663m.m36204o0();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: p */
    public void mo36132p(EnumC8352D enumC8352D) {
        Intrinsics.checkNotNullParameter(enumC8352D, "<set-?>");
        this.f31663m.mo36132p(enumC8352D);
    }

    /* JADX INFO: renamed from: r2 */
    public String m36133r2(List typeArguments) throws IOException {
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m36061t1());
        m36047n0(sb2, typeArguments);
        sb2.append(m36052p1());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: s2 */
    public String m36134s2(InterfaceC0418v0 typeConstructor) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        InterfaceC1399h interfaceC1399hMo267q = typeConstructor.mo267q();
        if ((interfaceC1399hMo267q instanceof InterfaceC1410m0) || (interfaceC1399hMo267q instanceof InterfaceC1393e) || (interfaceC1399hMo267q instanceof InterfaceC1408l0)) {
            return m36079E1(interfaceC1399hMo267q);
        }
        if (interfaceC1399hMo267q == null) {
            return typeConstructor instanceof C0366Q ? ((C0366Q) typeConstructor).m1396j(C8371p.f31658a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + interfaceC1399hMo267q.getClass()).toString());
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m36135t0() {
        return this.f31663m.m36208u();
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m36136u0() {
        return this.f31663m.m36209v();
    }

    /* JADX INFO: renamed from: v0 */
    public Function1 m36137v0() {
        return this.f31663m.m36210w();
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m36138w0() {
        return this.f31663m.m36211x();
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m36139x0() {
        return this.f31663m.m36212y();
    }

    /* JADX INFO: renamed from: y0 */
    public InterfaceC8357b m36140y0() {
        return this.f31663m.m36213z();
    }

    /* JADX INFO: renamed from: z0 */
    public Function1 m36141z0() {
        return this.f31663m.m36164A();
    }
}
