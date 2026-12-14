package p486n9;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8036r;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8071k;
import kotlin.text.StringsKt;
import p009A8.AbstractC0040b;
import p009A8.C0039a;
import p009A8.InterfaceC0042d;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1424t0;

/* JADX INFO: renamed from: n9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8381z implements InterfaceC8378w {

    /* JADX INFO: renamed from: Z */
    static final /* synthetic */ InterfaceC8071k[] f31691Z = {C8010F.m34601d(new C8036r(C8381z.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "withDefinedIn", "getWithDefinedIn()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "modifiers", "getModifiers()Ljava/util/Set;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "startFromName", "getStartFromName()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "debugMode", "getDebugMode()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "verbose", "getVerbose()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "unitReturnType", "getUnitReturnType()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "withoutReturnType", "getWithoutReturnType()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "enhancedTypes", "getEnhancedTypes()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "receiverAfterName", "getReceiverAfterName()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0)), C8010F.m34601d(new C8036r(C8381z.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0)), C8010F.m34601d(new C8036r(C8381z.class, "informativeErrorType", "getInformativeErrorType()Z", 0))};

    /* JADX INFO: renamed from: A */
    private final InterfaceC0042d f31692A;

    /* JADX INFO: renamed from: B */
    private final InterfaceC0042d f31693B;

    /* JADX INFO: renamed from: C */
    private final InterfaceC0042d f31694C;

    /* JADX INFO: renamed from: D */
    private final InterfaceC0042d f31695D;

    /* JADX INFO: renamed from: E */
    private final InterfaceC0042d f31696E;

    /* JADX INFO: renamed from: F */
    private final InterfaceC0042d f31697F;

    /* JADX INFO: renamed from: G */
    private final InterfaceC0042d f31698G;

    /* JADX INFO: renamed from: H */
    private final InterfaceC0042d f31699H;

    /* JADX INFO: renamed from: I */
    private final InterfaceC0042d f31700I;

    /* JADX INFO: renamed from: J */
    private final InterfaceC0042d f31701J;

    /* JADX INFO: renamed from: K */
    private final InterfaceC0042d f31702K;

    /* JADX INFO: renamed from: L */
    private final InterfaceC0042d f31703L;

    /* JADX INFO: renamed from: M */
    private final InterfaceC0042d f31704M;

    /* JADX INFO: renamed from: N */
    private final InterfaceC0042d f31705N;

    /* JADX INFO: renamed from: O */
    private final InterfaceC0042d f31706O;

    /* JADX INFO: renamed from: P */
    private final InterfaceC0042d f31707P;

    /* JADX INFO: renamed from: Q */
    private final InterfaceC0042d f31708Q;

    /* JADX INFO: renamed from: R */
    private final InterfaceC0042d f31709R;

    /* JADX INFO: renamed from: S */
    private final InterfaceC0042d f31710S;

    /* JADX INFO: renamed from: T */
    private final InterfaceC0042d f31711T;

    /* JADX INFO: renamed from: U */
    private final InterfaceC0042d f31712U;

    /* JADX INFO: renamed from: V */
    private final InterfaceC0042d f31713V;

    /* JADX INFO: renamed from: W */
    private final InterfaceC0042d f31714W;

    /* JADX INFO: renamed from: X */
    private final InterfaceC0042d f31715X;

    /* JADX INFO: renamed from: Y */
    private final InterfaceC0042d f31716Y;

    /* JADX INFO: renamed from: a */
    private boolean f31717a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0042d f31718b = m36161r0(InterfaceC8357b.c.f31631a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC0042d f31719c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0042d f31720d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0042d f31721e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0042d f31722f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0042d f31723g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC0042d f31724h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC0042d f31725i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0042d f31726j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC0042d f31727k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0042d f31728l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC0042d f31729m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC0042d f31730n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC0042d f31731o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC0042d f31732p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0042d f31733q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC0042d f31734r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC0042d f31735s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC0042d f31736t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC0042d f31737u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC0042d f31738v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC0042d f31739w;

    /* JADX INFO: renamed from: x */
    private final InterfaceC0042d f31740x;

    /* JADX INFO: renamed from: y */
    private final InterfaceC0042d f31741y;

    /* JADX INFO: renamed from: z */
    private final InterfaceC0042d f31742z;

    /* JADX INFO: renamed from: n9.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0040b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8381z f31743b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, C8381z c8381z) {
            super(obj);
            this.f31743b = c8381z;
        }

        @Override // p009A8.AbstractC0040b
        /* JADX INFO: renamed from: d */
        protected boolean mo150d(InterfaceC8071k property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            if (this.f31743b.m36205p0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    public C8381z() {
        Boolean bool = Boolean.TRUE;
        this.f31719c = m36161r0(bool);
        this.f31720d = m36161r0(bool);
        this.f31721e = m36161r0(EnumC8377v.f31670c);
        Boolean bool2 = Boolean.FALSE;
        this.f31722f = m36161r0(bool2);
        this.f31723g = m36161r0(bool2);
        this.f31724h = m36161r0(bool2);
        this.f31725i = m36161r0(bool2);
        this.f31726j = m36161r0(bool2);
        this.f31727k = m36161r0(bool);
        this.f31728l = m36161r0(bool2);
        this.f31729m = m36161r0(bool2);
        this.f31730n = m36161r0(bool2);
        this.f31731o = m36161r0(bool);
        this.f31732p = m36161r0(bool);
        this.f31733q = m36161r0(bool2);
        this.f31734r = m36161r0(bool2);
        this.f31735s = m36161r0(bool2);
        this.f31736t = m36161r0(bool2);
        this.f31737u = m36161r0(bool2);
        this.f31738v = m36161r0(null);
        this.f31739w = m36161r0(bool2);
        this.f31740x = m36161r0(bool2);
        this.f31741y = m36161r0(C8379x.f31689a);
        this.f31742z = m36161r0(C8380y.f31690a);
        this.f31692A = m36161r0(bool);
        this.f31693B = m36161r0(EnumC8351C.RENDER_OPEN);
        this.f31694C = m36161r0(AbstractC8369n.b.a.f31656a);
        this.f31695D = m36161r0(EnumC8354F.PLAIN);
        this.f31696E = m36161r0(EnumC8352D.ALL);
        this.f31697F = m36161r0(bool2);
        this.f31698G = m36161r0(bool2);
        this.f31699H = m36161r0(EnumC8353E.DEBUG);
        this.f31700I = m36161r0(bool2);
        this.f31701J = m36161r0(bool2);
        this.f31702K = m36161r0(AbstractC7953V.m34364e());
        this.f31703L = m36161r0(C8349A.f31600a.m35928a());
        this.f31704M = m36161r0(null);
        this.f31705N = m36161r0(EnumC8356a.NO_ARGUMENTS);
        this.f31706O = m36161r0(bool2);
        this.f31707P = m36161r0(bool);
        this.f31708Q = m36161r0(bool);
        this.f31709R = m36161r0(bool2);
        this.f31710S = m36161r0(bool2);
        this.f31711T = m36161r0(bool);
        this.f31712U = m36161r0(bool);
        this.f31713V = m36161r0(bool2);
        this.f31714W = m36161r0(bool2);
        this.f31715X = m36161r0(bool2);
        this.f31716Y = m36161r0(bool);
    }

    /* JADX INFO: renamed from: r0 */
    private final InterfaceC0042d m36161r0(Object obj) {
        C0039a c0039a = C0039a.f256a;
        return new a(obj, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final AbstractC0367S m36162s0(AbstractC0367S it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final String m36163t(InterfaceC1424t0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "...";
    }

    /* JADX INFO: renamed from: A */
    public Function1 m36164A() {
        return (Function1) this.f31742z.mo147a(this, f31691Z[24]);
    }

    /* JADX INFO: renamed from: B */
    public boolean m36165B() {
        return ((Boolean) this.f31701J.mo147a(this, f31691Z[34])).booleanValue();
    }

    /* JADX INFO: renamed from: C */
    public Set m36166C() {
        return (Set) this.f31702K.mo147a(this, f31691Z[35]);
    }

    /* JADX INFO: renamed from: D */
    public boolean m36167D() {
        return ((Boolean) this.f31711T.mo147a(this, f31691Z[44])).booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public boolean m36168E() {
        return InterfaceC8378w.a.m36157a(this);
    }

    /* JADX INFO: renamed from: F */
    public boolean m36169F() {
        return InterfaceC8378w.a.m36158b(this);
    }

    /* JADX INFO: renamed from: G */
    public boolean m36170G() {
        return ((Boolean) this.f31737u.mo147a(this, f31691Z[19])).booleanValue();
    }

    /* JADX INFO: renamed from: H */
    public boolean m36171H() {
        return ((Boolean) this.f31716Y.mo147a(this, f31691Z[49])).booleanValue();
    }

    /* JADX INFO: renamed from: I */
    public Set m36172I() {
        return (Set) this.f31721e.mo147a(this, f31691Z[3]);
    }

    /* JADX INFO: renamed from: J */
    public boolean m36173J() {
        return ((Boolean) this.f31730n.mo147a(this, f31691Z[12])).booleanValue();
    }

    /* JADX INFO: renamed from: K */
    public EnumC8351C m36174K() {
        return (EnumC8351C) this.f31693B.mo147a(this, f31691Z[26]);
    }

    /* JADX INFO: renamed from: L */
    public EnumC8352D m36175L() {
        return (EnumC8352D) this.f31696E.mo147a(this, f31691Z[29]);
    }

    /* JADX INFO: renamed from: M */
    public boolean m36176M() {
        return ((Boolean) this.f31712U.mo147a(this, f31691Z[45])).booleanValue();
    }

    /* JADX INFO: renamed from: N */
    public boolean m36177N() {
        return ((Boolean) this.f31714W.mo147a(this, f31691Z[47])).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public EnumC8353E m36178O() {
        return (EnumC8353E) this.f31699H.mo147a(this, f31691Z[32]);
    }

    /* JADX INFO: renamed from: P */
    public Function1 m36179P() {
        return (Function1) this.f31738v.mo147a(this, f31691Z[20]);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m36180Q() {
        return ((Boolean) this.f31697F.mo147a(this, f31691Z[30])).booleanValue();
    }

    /* JADX INFO: renamed from: R */
    public boolean m36181R() {
        return ((Boolean) this.f31710S.mo147a(this, f31691Z[43])).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    public boolean m36182S() {
        return ((Boolean) this.f31698G.mo147a(this, f31691Z[31])).booleanValue();
    }

    /* JADX INFO: renamed from: T */
    public boolean m36183T() {
        return ((Boolean) this.f31733q.mo147a(this, f31691Z[15])).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public boolean m36184U() {
        return ((Boolean) this.f31707P.mo147a(this, f31691Z[40])).booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public boolean m36185V() {
        return ((Boolean) this.f31700I.mo147a(this, f31691Z[33])).booleanValue();
    }

    /* JADX INFO: renamed from: W */
    public boolean m36186W() {
        return ((Boolean) this.f31732p.mo147a(this, f31691Z[14])).booleanValue();
    }

    /* JADX INFO: renamed from: X */
    public boolean m36187X() {
        return ((Boolean) this.f31731o.mo147a(this, f31691Z[13])).booleanValue();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m36188Y() {
        return ((Boolean) this.f31734r.mo147a(this, f31691Z[16])).booleanValue();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m36189Z() {
        return ((Boolean) this.f31709R.mo147a(this, f31691Z[42])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: a */
    public void mo36102a(EnumC8354F enumC8354F) {
        Intrinsics.checkNotNullParameter(enumC8354F, "<set-?>");
        this.f31695D.mo148b(this, f31691Z[28], enumC8354F);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m36190a0() {
        return ((Boolean) this.f31708Q.mo147a(this, f31691Z[41])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: b */
    public void mo36104b(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f31703L.mo148b(this, f31691Z[36], set);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m36191b0() {
        return ((Boolean) this.f31692A.mo147a(this, f31691Z[25])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: c */
    public void mo36106c(boolean z10) {
        this.f31722f.mo148b(this, f31691Z[4], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m36192c0() {
        return ((Boolean) this.f31723g.mo147a(this, f31691Z[5])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: d */
    public void mo36108d(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f31721e.mo148b(this, f31691Z[3], set);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m36193d0() {
        return ((Boolean) this.f31722f.mo147a(this, f31691Z[4])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: e */
    public void mo36110e(boolean z10) {
        this.f31719c.mo148b(this, f31691Z[1], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: e0 */
    public EnumC8354F m36194e0() {
        return (EnumC8354F) this.f31695D.mo147a(this, f31691Z[28]);
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: f */
    public void mo36112f(InterfaceC8357b interfaceC8357b) {
        Intrinsics.checkNotNullParameter(interfaceC8357b, "<set-?>");
        this.f31718b.mo148b(this, f31691Z[0], interfaceC8357b);
    }

    /* JADX INFO: renamed from: f0 */
    public Function1 m36195f0() {
        return (Function1) this.f31741y.mo147a(this, f31691Z[23]);
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: g */
    public boolean mo36114g() {
        return ((Boolean) this.f31729m.mo147a(this, f31691Z[11])).booleanValue();
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m36196g0() {
        return ((Boolean) this.f31736t.mo147a(this, f31691Z[18])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: h */
    public void mo36116h(boolean z10) {
        this.f31740x.mo148b(this, f31691Z[22], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m36197h0() {
        return ((Boolean) this.f31727k.mo147a(this, f31691Z[9])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: i */
    public void mo36118i(boolean z10) {
        this.f31724h.mo148b(this, f31691Z[6], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: i0 */
    public AbstractC8369n.b m36198i0() {
        return (AbstractC8369n.b) this.f31694C.mo147a(this, f31691Z[27]);
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: j */
    public void mo36120j(boolean z10) {
        this.f31698G.mo148b(this, f31691Z[31], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m36199j0() {
        return ((Boolean) this.f31726j.mo147a(this, f31691Z[8])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: k */
    public void mo36122k(boolean z10) {
        this.f31697F.mo148b(this, f31691Z[30], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m36200k0() {
        return ((Boolean) this.f31719c.mo147a(this, f31691Z[1])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: l */
    public Set mo36124l() {
        return (Set) this.f31703L.mo147a(this, f31691Z[36]);
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m36201l0() {
        return ((Boolean) this.f31720d.mo147a(this, f31691Z[2])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: m */
    public boolean mo36126m() {
        return ((Boolean) this.f31724h.mo147a(this, f31691Z[6])).booleanValue();
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m36202m0() {
        return ((Boolean) this.f31728l.mo147a(this, f31691Z[10])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: n */
    public EnumC8356a mo36128n() {
        return (EnumC8356a) this.f31705N.mo147a(this, f31691Z[38]);
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m36203n0() {
        return ((Boolean) this.f31740x.mo147a(this, f31691Z[22])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: o */
    public void mo36130o(boolean z10) {
        this.f31739w.mo148b(this, f31691Z[21], Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m36204o0() {
        return ((Boolean) this.f31739w.mo147a(this, f31691Z[21])).booleanValue();
    }

    @Override // p486n9.InterfaceC8378w
    /* JADX INFO: renamed from: p */
    public void mo36132p(EnumC8352D enumC8352D) {
        Intrinsics.checkNotNullParameter(enumC8352D, "<set-?>");
        this.f31696E.mo148b(this, f31691Z[29], enumC8352D);
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m36205p0() {
        return this.f31717a;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m36206q0() {
        this.f31717a = true;
    }

    /* JADX INFO: renamed from: s */
    public final C8381z m36207s() {
        C8381z c8381z = new C8381z();
        Iterator itM34660a = AbstractC8021c.m34660a(C8381z.class.getDeclaredFields());
        while (itM34660a.hasNext()) {
            Field field = (Field) itM34660a.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                AbstractC0040b abstractC0040b = obj instanceof AbstractC0040b ? (AbstractC0040b) obj : null;
                if (abstractC0040b != null) {
                    String name = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    StringsKt.m35015K(name, "is", false, 2, null);
                    InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(C8381z.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    String name3 = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    field.set(c8381z, c8381z.m36161r0(abstractC0040b.mo147a(this, new C8042x(interfaceC8064dM34599b, name2, sb2.toString()))));
                }
            }
        }
        return c8381z;
    }

    /* JADX INFO: renamed from: u */
    public boolean m36208u() {
        return ((Boolean) this.f31735s.mo147a(this, f31691Z[17])).booleanValue();
    }

    /* JADX INFO: renamed from: v */
    public boolean m36209v() {
        return ((Boolean) this.f31706O.mo147a(this, f31691Z[39])).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public Function1 m36210w() {
        return (Function1) this.f31704M.mo147a(this, f31691Z[37]);
    }

    /* JADX INFO: renamed from: x */
    public boolean m36211x() {
        return ((Boolean) this.f31715X.mo147a(this, f31691Z[48])).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public boolean m36212y() {
        return ((Boolean) this.f31725i.mo147a(this, f31691Z[7])).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC8357b m36213z() {
        return (InterfaceC8357b) this.f31718b.mo147a(this, f31691Z[0]);
    }
}
