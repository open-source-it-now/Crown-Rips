package p261V8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1424t0;
import p449k9.C7922f;
import p498o9.AbstractC8502m;
import p498o9.C8504o;
import p624y9.InterfaceC9462w;

/* JADX INFO: renamed from: V8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2723a {

    /* JADX INFO: renamed from: V8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8502m {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC9462w f9727a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Set f9728b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f9729c;

        /* JADX INFO: renamed from: V8.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9544a implements Function1 {
            C9544a() {
            }

            /* JADX INFO: renamed from: a */
            private static /* synthetic */ void m10610a(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Unit invoke(InterfaceC1387b interfaceC1387b) {
                if (interfaceC1387b == null) {
                    m10610a(0);
                }
                a.this.f9727a.mo8093a(interfaceC1387b);
                return Unit.f30640a;
            }
        }

        a(InterfaceC9462w interfaceC9462w, Set set, boolean z10) {
            this.f9727a = interfaceC9462w;
            this.f9728b = set;
            this.f9729c = z10;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m10608f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "fromSuper";
            } else if (i10 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i10 == 3) {
                objArr[0] = "member";
            } else if (i10 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p498o9.AbstractC8503n
        /* JADX INFO: renamed from: a */
        public void mo260a(InterfaceC1387b interfaceC1387b) {
            if (interfaceC1387b == null) {
                m10608f(0);
            }
            C8504o.m36776K(interfaceC1387b, new C9544a());
            this.f9728b.add(interfaceC1387b);
        }

        @Override // p498o9.AbstractC8503n
        /* JADX INFO: renamed from: d */
        public void mo10609d(InterfaceC1387b interfaceC1387b, Collection collection) {
            if (interfaceC1387b == null) {
                m10608f(3);
            }
            if (collection == null) {
                m10608f(4);
            }
            if (!this.f9729c || interfaceC1387b.mo2280i() == InterfaceC1387b.a.FAKE_OVERRIDE) {
                super.mo10609d(interfaceC1387b, collection);
            }
        }

        @Override // p498o9.AbstractC8502m
        /* JADX INFO: renamed from: e */
        public void mo261e(InterfaceC1387b interfaceC1387b, InterfaceC1387b interfaceC1387b2) {
            if (interfaceC1387b == null) {
                m10608f(1);
            }
            if (interfaceC1387b2 == null) {
                m10608f(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m10603a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1424t0 m10604b(C7922f c7922f, InterfaceC1393e interfaceC1393e) {
        if (c7922f == null) {
            m10603a(19);
        }
        if (interfaceC1393e == null) {
            m10603a(20);
        }
        Collection collectionMo234f = interfaceC1393e.mo234f();
        if (collectionMo234f.size() != 1) {
            return null;
        }
        for (InterfaceC1424t0 interfaceC1424t0 : ((InterfaceC1391d) collectionMo234f.iterator().next()).mo2278h()) {
            if (interfaceC1424t0.getName().equals(c7922f)) {
                return interfaceC1424t0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static Collection m10605c(C7922f c7922f, Collection collection, Collection collection2, InterfaceC1393e interfaceC1393e, InterfaceC9462w interfaceC9462w, C8504o c8504o, boolean z10) {
        if (c7922f == null) {
            m10603a(12);
        }
        if (collection == null) {
            m10603a(13);
        }
        if (collection2 == null) {
            m10603a(14);
        }
        if (interfaceC1393e == null) {
            m10603a(15);
        }
        if (interfaceC9462w == null) {
            m10603a(16);
        }
        if (c8504o == null) {
            m10603a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c8504o.m36806v(c7922f, collection, collection2, interfaceC1393e, new a(interfaceC9462w, linkedHashSet, z10));
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: d */
    public static Collection m10606d(C7922f c7922f, Collection collection, Collection collection2, InterfaceC1393e interfaceC1393e, InterfaceC9462w interfaceC9462w, C8504o c8504o) {
        if (c7922f == null) {
            m10603a(0);
        }
        if (collection == null) {
            m10603a(1);
        }
        if (collection2 == null) {
            m10603a(2);
        }
        if (interfaceC1393e == null) {
            m10603a(3);
        }
        if (interfaceC9462w == null) {
            m10603a(4);
        }
        if (c8504o == null) {
            m10603a(5);
        }
        return m10605c(c7922f, collection, collection2, interfaceC1393e, interfaceC9462w, c8504o, false);
    }

    /* JADX INFO: renamed from: e */
    public static Collection m10607e(C7922f c7922f, Collection collection, Collection collection2, InterfaceC1393e interfaceC1393e, InterfaceC9462w interfaceC9462w, C8504o c8504o) {
        if (c7922f == null) {
            m10603a(6);
        }
        if (collection == null) {
            m10603a(7);
        }
        if (collection2 == null) {
            m10603a(8);
        }
        if (interfaceC1393e == null) {
            m10603a(9);
        }
        if (interfaceC9462w == null) {
            m10603a(10);
        }
        if (c8504o == null) {
            m10603a(11);
        }
        return m10605c(c7922f, collection, collection2, interfaceC1393e, interfaceC9462w, c8504o, true);
    }
}
