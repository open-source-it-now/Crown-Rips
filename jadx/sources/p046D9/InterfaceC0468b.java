package p046D9;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0420w0;
import p034C9.C0348G0;
import p034C9.C0366Q;
import p034C9.C0370V;
import p034C9.C0388g0;
import p034C9.C0416u0;
import p034C9.C0423y;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0350H0;
import p034C9.InterfaceC0376a0;
import p034C9.InterfaceC0380c0;
import p034C9.InterfaceC0418v0;
import p082G9.AbstractC0840s;
import p082G9.EnumC0823b;
import p082G9.EnumC0843v;
import p082G9.InterfaceC0824c;
import p082G9.InterfaceC0825d;
import p082G9.InterfaceC0826e;
import p082G9.InterfaceC0827f;
import p082G9.InterfaceC0828g;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0832k;
import p082G9.InterfaceC0833l;
import p082G9.InterfaceC0834m;
import p082G9.InterfaceC0837p;
import p082G9.InterfaceC0838q;
import p082G9.InterfaceC0841t;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p105I8.EnumC0992l;
import p141L8.AbstractC1365F;
import p141L8.C1360A;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;
import p449k9.C7919c;
import p449k9.C7920d;
import p498o9.AbstractC8500k;
import p513p9.C8641a;
import p525q9.C8824q;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: D9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0468b extends InterfaceC0350H0, InterfaceC0841t {

    /* JADX INFO: renamed from: D9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: D9.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9518a extends C0416u0.c.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC0468b f1556a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C0348G0 f1557b;

            C9518a(InterfaceC0468b interfaceC0468b, C0348G0 c0348g0) {
                this.f1556a = interfaceC0468b;
                this.f1557b = c0348g0;
            }

            @Override // p034C9.C0416u0.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public InterfaceC0832k mo1592a(C0416u0 state, InterfaceC0830i type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC0468b interfaceC0468b = this.f1556a;
                C0348G0 c0348g0 = this.f1557b;
                Object objMo1921H = interfaceC0468b.mo1921H(type);
                Intrinsics.m34620e(objMo1921H, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                AbstractC0367S abstractC0367SM1314n = c0348g0.m1314n((AbstractC0367S) objMo1921H, EnumC0362N0.INVARIANT);
                Intrinsics.checkNotNullExpressionValue(abstractC0367SM1314n, "safeSubstitute(...)");
                InterfaceC0832k interfaceC0832kMo1785f = interfaceC0468b.mo1785f((InterfaceC0830i) abstractC0367SM1314n);
                Intrinsics.m34619d(interfaceC0832kMo1785f);
                return interfaceC0832kMo1785f;
            }
        }

        /* JADX INFO: renamed from: A */
        public static boolean m1789A(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver, C7919c fqName) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            if (receiver instanceof AbstractC0367S) {
                return ((AbstractC0367S) receiver).getAnnotations().mo188C0(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: B */
        public static boolean m1790B(InterfaceC0468b interfaceC0468b, InterfaceC0838q receiver, InterfaceC0837p interfaceC0837p) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof InterfaceC1410m0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
            }
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) receiver;
            if (interfaceC0837p == null ? true : interfaceC0837p instanceof InterfaceC0418v0) {
                return AbstractC0889d.m3421r(interfaceC1410m0, (InterfaceC0418v0) interfaceC0837p, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC1410m0 + ", " + C8010F.m34599b(interfaceC1410m0.getClass())).toString());
        }

        /* JADX INFO: renamed from: C */
        public static boolean m1791C(InterfaceC0468b interfaceC0468b, InterfaceC0831j a10, InterfaceC0831j b10) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(b10, "b");
            if (!(a10 instanceof AbstractC0382d0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a10 + ", " + C8010F.m34599b(a10.getClass())).toString());
            }
            if (b10 instanceof AbstractC0382d0) {
                return ((AbstractC0382d0) a10).mo1240J0() == ((AbstractC0382d0) b10).mo1240J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b10 + ", " + C8010F.m34599b(b10.getClass())).toString());
        }

        /* JADX INFO: renamed from: D */
        public static InterfaceC0830i m1792D(InterfaceC0468b interfaceC0468b, Collection types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return AbstractC0470d.m1861a(types);
        }

        /* JADX INFO: renamed from: E */
        public static boolean m1793E(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return AbstractC0989i.m3752x0((InterfaceC0418v0) receiver, C0995o.a.f3188b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: F */
        public static boolean m1794F(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return ((InterfaceC0418v0) receiver).mo267q() instanceof InterfaceC1393e;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: G */
        public static boolean m1795G(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
                return (interfaceC1393e == null || !AbstractC1365F.m5166a(interfaceC1393e) || interfaceC1393e.mo237i() == EnumC1395f.ENUM_ENTRY || interfaceC1393e.mo237i() == EnumC1395f.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: H */
        public static boolean m1796H(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return ((InterfaceC0418v0) receiver).mo268r();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: I */
        public static boolean m1797I(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return AbstractC0371W.m1420a((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: J */
        public static boolean m1798J(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
                return (interfaceC1393e != null ? interfaceC1393e.mo244x0() : null) instanceof C1360A;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: K */
        public static boolean m1799K(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return receiver instanceof C8824q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: L */
        public static boolean m1800L(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return receiver instanceof C0366Q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: M */
        public static boolean m1801M(InterfaceC0468b interfaceC0468b) {
            return false;
        }

        /* JADX INFO: renamed from: N */
        public static boolean m1802N(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return (receiver instanceof AbstractC0382d0) && ((AbstractC0382d0) receiver).mo1243M0();
        }

        /* JADX INFO: renamed from: O */
        public static boolean m1803O(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return receiver instanceof InterfaceC0376a0;
        }

        /* JADX INFO: renamed from: P */
        public static boolean m1804P(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return AbstractC0989i.m3752x0((InterfaceC0418v0) receiver, C0995o.a.f3190c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: Q */
        public static boolean m1805Q(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return AbstractC0354J0.m1351l((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: R */
        public static boolean m1806R(InterfaceC0468b interfaceC0468b, InterfaceC0825d receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return receiver instanceof C8641a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: S */
        public static boolean m1807S(InterfaceC0468b interfaceC0468b, InterfaceC0832k receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return AbstractC0989i.m3748t0((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: T */
        public static boolean m1808T(InterfaceC0468b interfaceC0468b, InterfaceC0825d receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C0475i) {
                return ((C0475i) receiver).m1881X0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: U */
        public static boolean m1809U(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return receiver instanceof InterfaceC0380c0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: V */
        public static boolean m1810V(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                if (AbstractC0371W.m1420a((AbstractC0367S) receiver)) {
                    return false;
                }
                AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) receiver;
                if (abstractC0382d0.mo1242L0().mo267q() instanceof InterfaceC1408l0) {
                    return false;
                }
                return abstractC0382d0.mo1242L0().mo267q() != null || (receiver instanceof C8641a) || (receiver instanceof C0475i) || (receiver instanceof C0423y) || (abstractC0382d0.mo1242L0() instanceof C8824q) || m1811W(interfaceC0468b, (InterfaceC0832k) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: W */
        private static boolean m1811W(InterfaceC0468b interfaceC0468b, InterfaceC0832k interfaceC0832k) {
            return (interfaceC0832k instanceof C0388g0) && interfaceC0468b.mo1784e(((C0388g0) interfaceC0832k).mo1365E0());
        }

        /* JADX INFO: renamed from: X */
        public static boolean m1812X(InterfaceC0468b interfaceC0468b, InterfaceC0834m receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0338B0) {
                return ((InterfaceC0338B0) receiver).mo1268c();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Y */
        public static boolean m1813Y(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                return AbstractC0889d.m3424u((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Z */
        public static boolean m1814Z(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                return AbstractC0889d.m3425v((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: a */
        public static boolean m1815a(InterfaceC0468b interfaceC0468b, InterfaceC0837p c10, InterfaceC0837p c11) {
            Intrinsics.checkNotNullParameter(c10, "c1");
            Intrinsics.checkNotNullParameter(c11, "c2");
            if (!(c10 instanceof InterfaceC0418v0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c10 + ", " + C8010F.m34599b(c10.getClass())).toString());
            }
            if (c11 instanceof InterfaceC0418v0) {
                return Intrinsics.m34617b(c10, c11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c11 + ", " + C8010F.m34599b(c11.getClass())).toString());
        }

        /* JADX INFO: renamed from: a0 */
        public static boolean m1816a0(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof AbstractC0360M0)) {
                return false;
            }
            ((AbstractC0360M0) receiver).mo1242L0();
            return false;
        }

        /* JADX INFO: renamed from: b */
        public static int m1817b(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return ((AbstractC0367S) receiver).mo1240J0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: b0 */
        public static boolean m1818b0(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                return interfaceC1399hMo267q != null && AbstractC0989i.m3716C0(interfaceC1399hMo267q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC0833l m1819c(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                return (InterfaceC0833l) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c0 */
        public static InterfaceC0832k m1820c0(InterfaceC0468b interfaceC0468b, InterfaceC0828g receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0351I) {
                return ((AbstractC0351I) receiver).m1332T0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC0825d m1821d(InterfaceC0468b interfaceC0468b, InterfaceC0832k receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                if (receiver instanceof C0388g0) {
                    return interfaceC0468b.mo1780a(((C0388g0) receiver).mo1365E0());
                }
                if (receiver instanceof C0475i) {
                    return (C0475i) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d0 */
        public static InterfaceC0830i m1822d0(InterfaceC0468b interfaceC0468b, InterfaceC0825d receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C0475i) {
                return ((C0475i) receiver).m1880W0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC0826e m1823e(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                if (receiver instanceof C0423y) {
                    return (C0423y) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e0 */
        public static InterfaceC0830i m1824e0(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver, boolean z10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0360M0) {
                return AbstractC0469c.m1860b((AbstractC0360M0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC0827f m1825f(InterfaceC0468b interfaceC0468b, InterfaceC0828g receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0351I) {
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f0 */
        public static C0416u0 m1826f0(InterfaceC0468b interfaceC0468b, boolean z10, boolean z11, boolean z12) {
            return AbstractC0467a.m1779b(z10, z11, interfaceC0468b, null, null, 24, null);
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC0828g m1827g(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                AbstractC0360M0 abstractC0360M0Mo1379O0 = ((AbstractC0367S) receiver).mo1379O0();
                if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
                    return (AbstractC0351I) abstractC0360M0Mo1379O0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: g0 */
        public static InterfaceC0832k m1828g0(InterfaceC0468b interfaceC0468b, InterfaceC0826e receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C0423y) {
                return ((C0423y) receiver).m1605X0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC0832k m1829h(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                AbstractC0360M0 abstractC0360M0Mo1379O0 = ((AbstractC0367S) receiver).mo1379O0();
                if (abstractC0360M0Mo1379O0 instanceof AbstractC0382d0) {
                    return (AbstractC0382d0) abstractC0360M0Mo1379O0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h0 */
        public static int m1830h0(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                return ((InterfaceC0418v0) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i */
        public static InterfaceC0834m m1831i(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return AbstractC0889d.m3407d((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i0 */
        public static Collection m1832i0(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            InterfaceC0837p interfaceC0837pMo1781b = interfaceC0468b.mo1781b(receiver);
            if (interfaceC0837pMo1781b instanceof C8824q) {
                return ((C8824q) interfaceC0837pMo1781b).m37725g();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: j */
        public static AbstractC0382d0 m1833j(InterfaceC0468b interfaceC0468b, InterfaceC0831j type, EnumC0823b status) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, "status");
            if (type instanceof AbstractC0382d0) {
                return AbstractC0481o.m1898b((AbstractC0382d0) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + C8010F.m34599b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: j0 */
        public static InterfaceC0834m m1834j0(InterfaceC0468b interfaceC0468b, InterfaceC0824c receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C0480n) {
                return ((C0480n) receiver).mo1893b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: k */
        public static EnumC0823b m1835k(InterfaceC0468b interfaceC0468b, InterfaceC0825d receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C0475i) {
                return ((C0475i) receiver).m1878U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: k0 */
        public static C0416u0.c m1836k0(InterfaceC0468b interfaceC0468b, InterfaceC0831j type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (type instanceof AbstractC0382d0) {
                return new C9518a(interfaceC0468b, AbstractC0420w0.f1456c.m1599a((AbstractC0367S) type).m1282c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + C8010F.m34599b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: l */
        public static InterfaceC0830i m1837l(InterfaceC0468b interfaceC0468b, InterfaceC0831j lowerBound, InterfaceC0831j upperBound) {
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            if (!(lowerBound instanceof AbstractC0382d0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC0468b + ", " + C8010F.m34599b(interfaceC0468b.getClass())).toString());
            }
            if (upperBound instanceof AbstractC0382d0) {
                return C0370V.m1406e((AbstractC0382d0) lowerBound, (AbstractC0382d0) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC0468b + ", " + C8010F.m34599b(interfaceC0468b.getClass())).toString());
        }

        /* JADX INFO: renamed from: l0 */
        public static Collection m1838l0(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                Collection collectionMo1399p = ((InterfaceC0418v0) receiver).mo1399p();
                Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
                return collectionMo1399p;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m */
        public static InterfaceC0834m m1839m(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver, int i10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return (InterfaceC0834m) ((AbstractC0367S) receiver).mo1240J0().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m0 */
        public static InterfaceC0824c m1840m0(InterfaceC0468b interfaceC0468b, InterfaceC0825d receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof C0475i) {
                return ((C0475i) receiver).mo1242L0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n */
        public static List m1841n(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return ((AbstractC0367S) receiver).mo1240J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n0 */
        public static InterfaceC0837p m1842n0(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                return ((AbstractC0382d0) receiver).mo1242L0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o */
        public static C7920d m1843o(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return AbstractC9005e.m38598p((InterfaceC1393e) interfaceC1399hMo267q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o0 */
        public static InterfaceC0832k m1844o0(InterfaceC0468b interfaceC0468b, InterfaceC0828g receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0351I) {
                return ((AbstractC0351I) receiver).m1333U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p */
        public static InterfaceC0838q m1845p(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver, int i10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                Object obj = ((InterfaceC0418v0) receiver).getParameters().get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                return (InterfaceC0838q) obj;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p0 */
        public static InterfaceC0830i m1846p0(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver, boolean z10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0831j) {
                return interfaceC0468b.mo1782c((InterfaceC0831j) receiver, z10);
            }
            if (!(receiver instanceof InterfaceC0828g)) {
                throw new IllegalStateException("sealed");
            }
            InterfaceC0828g interfaceC0828g = (InterfaceC0828g) receiver;
            return interfaceC0468b.mo1788t(interfaceC0468b.mo1782c((InterfaceC0831j) interfaceC0468b.mo1786g(interfaceC0828g), z10), interfaceC0468b.mo1782c((InterfaceC0831j) interfaceC0468b.mo1787h(interfaceC0828g), z10));
        }

        /* JADX INFO: renamed from: q */
        public static List m1847q(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                List parameters = ((InterfaceC0418v0) receiver).getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: q0 */
        public static InterfaceC0832k m1848q0(InterfaceC0468b interfaceC0468b, InterfaceC0831j receiver, boolean z10) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0382d0) {
                return ((AbstractC0382d0) receiver).mo1262P0(z10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: r */
        public static EnumC0992l m1849r(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return AbstractC0989i.m3720Q((InterfaceC1393e) interfaceC1399hMo267q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: s */
        public static EnumC0992l m1850s(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return AbstractC0989i.m3722T((InterfaceC1393e) interfaceC1399hMo267q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: t */
        public static InterfaceC0830i m1851t(InterfaceC0468b interfaceC0468b, InterfaceC0838q receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC1410m0) {
                return AbstractC0889d.m3418o((InterfaceC1410m0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: u */
        public static InterfaceC0830i m1852u(InterfaceC0468b interfaceC0468b, InterfaceC0834m receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (interfaceC0468b.mo1783d(receiver)) {
                return null;
            }
            if (receiver instanceof InterfaceC0338B0) {
                return ((InterfaceC0338B0) receiver).getType().mo1379O0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: v */
        public static InterfaceC0838q m1853v(InterfaceC0468b interfaceC0468b, InterfaceC0837p receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0418v0) {
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC0418v0) receiver).mo267q();
                if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
                    return (InterfaceC1410m0) interfaceC1399hMo267q;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: w */
        public static InterfaceC0830i m1854w(InterfaceC0468b interfaceC0468b, InterfaceC0830i receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof AbstractC0367S) {
                return AbstractC8500k.m36763k((AbstractC0367S) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: x */
        public static List m1855x(InterfaceC0468b interfaceC0468b, InterfaceC0838q receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC1410m0) {
                List upperBounds = ((InterfaceC1410m0) receiver).getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: y */
        public static EnumC0843v m1856y(InterfaceC0468b interfaceC0468b, InterfaceC0834m receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC0338B0) {
                EnumC0362N0 enumC0362N0Mo1267b = ((InterfaceC0338B0) receiver).mo1267b();
                Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b, "getProjectionKind(...)");
                return AbstractC0840s.m3281a(enumC0362N0Mo1267b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: z */
        public static EnumC0843v m1857z(InterfaceC0468b interfaceC0468b, InterfaceC0838q receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver instanceof InterfaceC1410m0) {
                EnumC0362N0 enumC0362N0Mo5205n = ((InterfaceC1410m0) receiver).mo5205n();
                Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo5205n, "getVariance(...)");
                return AbstractC0840s.m3281a(enumC0362N0Mo5205n);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C8010F.m34599b(receiver.getClass())).toString());
        }
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: a */
    InterfaceC0825d mo1780a(InterfaceC0832k interfaceC0832k);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: b */
    InterfaceC0837p mo1781b(InterfaceC0831j interfaceC0831j);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: c */
    InterfaceC0832k mo1782c(InterfaceC0831j interfaceC0831j, boolean z10);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: d */
    boolean mo1783d(InterfaceC0834m interfaceC0834m);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: e */
    boolean mo1784e(InterfaceC0831j interfaceC0831j);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: f */
    InterfaceC0832k mo1785f(InterfaceC0830i interfaceC0830i);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: g */
    InterfaceC0832k mo1786g(InterfaceC0828g interfaceC0828g);

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: h */
    InterfaceC0832k mo1787h(InterfaceC0828g interfaceC0828g);

    /* JADX INFO: renamed from: t */
    InterfaceC0830i mo1788t(InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2);
}
