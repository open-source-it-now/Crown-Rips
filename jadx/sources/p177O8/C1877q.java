package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p034C9.C0415u;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p141L8.AbstractC1420r0;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p153M8.InterfaceC1548h;
import p237T8.EnumC2380d;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p498o9.AbstractC8502m;
import p498o9.C8504o;
import p586v9.AbstractC9263l;
import p586v9.C9255d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1877q extends AbstractC1870j {

    /* JADX INFO: renamed from: o */
    private final InterfaceC0418v0 f6679o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC9262k f6680p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0200i f6681q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC1548h f6682r;

    /* JADX INFO: renamed from: O8.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC9263l {

        /* JADX INFO: renamed from: b */
        private final InterfaceC0198g f6683b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC0198g f6684c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0200i f6685d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C1877q f6686e;

        /* JADX INFO: renamed from: O8.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9530a implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C1877q f6687a;

            C9530a(C1877q c1877q) {
                this.f6687a = c1877q;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection invoke(C7922f c7922f) {
                return a.this.m7269m(c7922f);
            }
        }

        /* JADX INFO: renamed from: O8.q$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C1877q f6689a;

            b(C1877q c1877q) {
                this.f6689a = c1877q;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection invoke(C7922f c7922f) {
                return a.this.m7270n(c7922f);
            }
        }

        /* JADX INFO: renamed from: O8.q$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class c implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C1877q f6691a;

            c(C1877q c1877q) {
                this.f6691a = c1877q;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection invoke() {
                return a.this.m7268l();
            }
        }

        /* JADX INFO: renamed from: O8.q$a$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class d extends AbstractC8502m {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Set f6693a;

            d(Set set) {
                this.f6693a = set;
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m7276f(int i10) {
                Object[] objArr = new Object[3];
                if (i10 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i10 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i10 == 1 || i10 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // p498o9.AbstractC8503n
            /* JADX INFO: renamed from: a */
            public void mo260a(InterfaceC1387b interfaceC1387b) {
                if (interfaceC1387b == null) {
                    m7276f(0);
                }
                C8504o.m36776K(interfaceC1387b, null);
                this.f6693a.add(interfaceC1387b);
            }

            @Override // p498o9.AbstractC8502m
            /* JADX INFO: renamed from: e */
            protected void mo261e(InterfaceC1387b interfaceC1387b, InterfaceC1387b interfaceC1387b2) {
                if (interfaceC1387b == null) {
                    m7276f(1);
                }
                if (interfaceC1387b2 == null) {
                    m7276f(2);
                }
            }
        }

        public a(C1877q c1877q, InterfaceC0205n interfaceC0205n) {
            if (interfaceC0205n == null) {
                m7264h(0);
            }
            this.f6686e = c1877q;
            this.f6683b = interfaceC0205n.mo771h(new C9530a(c1877q));
            this.f6684c = interfaceC0205n.mo771h(new b(c1877q));
            this.f6685d = interfaceC0205n.mo767d(new c(c1877q));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        /* JADX INFO: renamed from: h */
        private static /* synthetic */ void m7264h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    case 19:
                        str = "@NotNull method %s.%s must not return null";
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    case 19:
                        i11 = 2;
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            } else {
                i11 = 2;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                    break;
                case 2:
                case 6:
                    objArr[0] = FirebaseAnalytics.Param.LOCATION;
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public Collection m7268l() {
            HashSet hashSet = new HashSet();
            for (C7922f c7922f : (Set) this.f6686e.f6681q.invoke()) {
                EnumC2380d enumC2380d = EnumC2380d.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(mo257c(c7922f, enumC2380d));
                hashSet.addAll(mo256a(c7922f, enumC2380d));
            }
            return hashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public Collection m7269m(C7922f c7922f) {
            if (c7922f == null) {
                m7264h(8);
            }
            return m7272p(c7922f, m7271o().mo257c(c7922f, EnumC2380d.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public Collection m7270n(C7922f c7922f) {
            if (c7922f == null) {
                m7264h(4);
            }
            return m7272p(c7922f, m7271o().mo256a(c7922f, EnumC2380d.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: renamed from: o */
        private InterfaceC9262k m7271o() {
            InterfaceC9262k interfaceC9262kMo1249p = ((AbstractC0367S) this.f6686e.mo240k().mo1399p().iterator().next()).mo1249p();
            if (interfaceC9262kMo1249p == null) {
                m7264h(9);
            }
            return interfaceC9262kMo1249p;
        }

        /* JADX INFO: renamed from: p */
        private Collection m7272p(C7922f c7922f, Collection collection) {
            if (c7922f == null) {
                m7264h(10);
            }
            if (collection == null) {
                m7264h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C8504o.f32204f.m36806v(c7922f, collection, Collections.EMPTY_SET, this.f6686e, new d(linkedHashSet));
            return linkedHashSet;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: a */
        public Collection mo256a(C7922f c7922f, InterfaceC2378b interfaceC2378b) {
            if (c7922f == null) {
                m7264h(1);
            }
            if (interfaceC2378b == null) {
                m7264h(2);
            }
            Collection collection = (Collection) this.f6684c.invoke(c7922f);
            if (collection == null) {
                m7264h(3);
            }
            return collection;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: b */
        public Set mo292b() {
            Set set = (Set) this.f6686e.f6681q.invoke();
            if (set == null) {
                m7264h(17);
            }
            return set;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: c */
        public Collection mo257c(C7922f c7922f, InterfaceC2378b interfaceC2378b) {
            if (c7922f == null) {
                m7264h(5);
            }
            if (interfaceC2378b == null) {
                m7264h(6);
            }
            Collection collection = (Collection) this.f6683b.invoke(c7922f);
            if (collection == null) {
                m7264h(7);
            }
            return collection;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: d */
        public Set mo293d() {
            Set set = (Set) this.f6686e.f6681q.invoke();
            if (set == null) {
                m7264h(19);
            }
            return set;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
        /* JADX INFO: renamed from: f */
        public Collection mo154f(C9255d c9255d, Function1 function1) {
            if (c9255d == null) {
                m7264h(13);
            }
            if (function1 == null) {
                m7264h(14);
            }
            Collection collection = (Collection) this.f6685d.invoke();
            if (collection == null) {
                m7264h(15);
            }
            return collection;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: g */
        public Set mo294g() {
            Set set = Collections.EMPTY_SET;
            if (set == null) {
                m7264h(18);
            }
            return set;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C1877q(InterfaceC0205n interfaceC0205n, InterfaceC1393e interfaceC1393e, AbstractC0367S abstractC0367S, C7922f c7922f, InterfaceC0200i interfaceC0200i, InterfaceC1548h interfaceC1548h, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC0205n, interfaceC1393e, c7922f, interfaceC1400h0, false);
        if (interfaceC0205n == null) {
            m7263y0(6);
        }
        if (interfaceC1393e == null) {
            m7263y0(7);
        }
        if (abstractC0367S == null) {
            m7263y0(8);
        }
        if (c7922f == null) {
            m7263y0(9);
        }
        if (interfaceC0200i == null) {
            m7263y0(10);
        }
        if (interfaceC1548h == null) {
            m7263y0(11);
        }
        if (interfaceC1400h0 == null) {
            m7263y0(12);
        }
        this.f6682r = interfaceC1548h;
        this.f6679o = new C0415u(this, Collections.EMPTY_LIST, Collections.singleton(abstractC0367S), interfaceC0205n);
        this.f6680p = new a(this, interfaceC0205n);
        this.f6681q = interfaceC0200i;
    }

    /* JADX INFO: renamed from: J0 */
    public static C1877q m7262J0(InterfaceC0205n interfaceC0205n, InterfaceC1393e interfaceC1393e, C7922f c7922f, InterfaceC0200i interfaceC0200i, InterfaceC1548h interfaceC1548h, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC0205n == null) {
            m7263y0(0);
        }
        if (interfaceC1393e == null) {
            m7263y0(1);
        }
        if (c7922f == null) {
            m7263y0(2);
        }
        if (interfaceC0200i == null) {
            m7263y0(3);
        }
        if (interfaceC1548h == null) {
            m7263y0(4);
        }
        if (interfaceC1400h0 == null) {
            m7263y0(5);
        }
        return new C1877q(interfaceC0205n, interfaceC1393e, interfaceC1393e.mo180s(), c7922f, interfaceC0200i, interfaceC1548h, interfaceC1400h0);
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m7263y0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: C */
    public boolean mo219C() {
        return false;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return false;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: G0 */
    public boolean mo222G0() {
        return false;
    }

    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: H */
    public InterfaceC9262k mo223H(AbstractC0473g abstractC0473g) {
        if (abstractC0473g == null) {
            m7263y0(13);
        }
        InterfaceC9262k interfaceC9262k = this.f6680p;
        if (interfaceC9262k == null) {
            m7263y0(14);
        }
        return interfaceC9262k;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: J */
    public Collection mo224J() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7263y0(23);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return false;
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: L */
    public boolean mo226L() {
        return false;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: O */
    public InterfaceC1391d mo227O() {
        return null;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: P */
    public InterfaceC9262k mo228P() {
        InterfaceC9262k.b bVar = InterfaceC9262k.b.f34826b;
        if (bVar == null) {
            m7263y0(15);
        }
        return bVar;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: R */
    public InterfaceC1393e mo229R() {
        return null;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: f */
    public Collection mo234f() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7263y0(16);
        }
        return list;
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        InterfaceC1548h interfaceC1548h = this.f6682r;
        if (interfaceC1548h == null) {
            m7263y0(21);
        }
        return interfaceC1548h;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D, p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u abstractC1425u = AbstractC1423t.f4623e;
        if (abstractC1425u == null) {
            m7263y0(20);
        }
        return abstractC1425u;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: i */
    public EnumC1395f mo237i() {
        EnumC1395f enumC1395f = EnumC1395f.ENUM_ENTRY;
        if (enumC1395f == null) {
            m7263y0(18);
        }
        return enumC1395f;
    }

    @Override // p141L8.InterfaceC1393e
    public boolean isInline() {
        return false;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        InterfaceC0418v0 interfaceC0418v0 = this.f6679o;
        if (interfaceC0418v0 == null) {
            m7263y0(17);
        }
        return interfaceC0418v0;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        EnumC1364E enumC1364E = EnumC1364E.FINAL;
        if (enumC1364E == null) {
            m7263y0(19);
        }
        return enumC1364E;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: m */
    public boolean mo242m() {
        return false;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: u */
    public List mo243u() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7263y0(22);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: x0 */
    public AbstractC1420r0 mo244x0() {
        return null;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: z */
    public boolean mo245z() {
        return false;
    }
}
