package p261V8;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collections;
import java.util.List;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p336b9.InterfaceC4030r;

/* JADX INFO: renamed from: V8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2737o {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2737o f9759a = new a();

    /* JADX INFO: renamed from: V8.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC2737o {
        a() {
        }

        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m10643c(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = FirebaseAnalytics.Param.METHOD;
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i10 == 5 || i10 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p261V8.InterfaceC2737o
        /* JADX INFO: renamed from: a */
        public b mo10641a(InterfaceC4030r interfaceC4030r, InterfaceC1393e interfaceC1393e, AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, List list, List list2) {
            if (interfaceC4030r == null) {
                m10643c(0);
            }
            if (interfaceC1393e == null) {
                m10643c(1);
            }
            if (abstractC0367S == null) {
                m10643c(2);
            }
            if (list == null) {
                m10643c(3);
            }
            if (list2 == null) {
                m10643c(4);
            }
            return new b(abstractC0367S, abstractC0367S2, list, list2, Collections.EMPTY_LIST, false);
        }

        @Override // p261V8.InterfaceC2737o
        /* JADX INFO: renamed from: b */
        public void mo10642b(InterfaceC1387b interfaceC1387b, List list) {
            if (interfaceC1387b == null) {
                m10643c(5);
            }
            if (list == null) {
                m10643c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }
    }

    /* JADX INFO: renamed from: V8.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC0367S f9760a;

        /* JADX INFO: renamed from: b */
        private final AbstractC0367S f9761b;

        /* JADX INFO: renamed from: c */
        private final List f9762c;

        /* JADX INFO: renamed from: d */
        private final List f9763d;

        /* JADX INFO: renamed from: e */
        private final List f9764e;

        /* JADX INFO: renamed from: f */
        private final boolean f9765f;

        public b(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, List list, List list2, List list3, boolean z10) {
            if (abstractC0367S == null) {
                m10644a(0);
            }
            if (list == null) {
                m10644a(1);
            }
            if (list2 == null) {
                m10644a(2);
            }
            if (list3 == null) {
                m10644a(3);
            }
            this.f9760a = abstractC0367S;
            this.f9761b = abstractC0367S2;
            this.f9762c = list;
            this.f9763d = list2;
            this.f9764e = list3;
            this.f9765f = z10;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m10644a(int i10) {
            String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
            switch (i10) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i10 == 4) {
                objArr[1] = "getReturnType";
            } else if (i10 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i10 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i10 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: b */
        public List m10645b() {
            List list = this.f9764e;
            if (list == null) {
                m10644a(7);
            }
            return list;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC0367S m10646c() {
            return this.f9761b;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC0367S m10647d() {
            AbstractC0367S abstractC0367S = this.f9760a;
            if (abstractC0367S == null) {
                m10644a(4);
            }
            return abstractC0367S;
        }

        /* JADX INFO: renamed from: e */
        public List m10648e() {
            List list = this.f9763d;
            if (list == null) {
                m10644a(6);
            }
            return list;
        }

        /* JADX INFO: renamed from: f */
        public List m10649f() {
            List list = this.f9762c;
            if (list == null) {
                m10644a(5);
            }
            return list;
        }

        /* JADX INFO: renamed from: g */
        public boolean m10650g() {
            return this.f9765f;
        }
    }

    /* JADX INFO: renamed from: a */
    b mo10641a(InterfaceC4030r interfaceC4030r, InterfaceC1393e interfaceC1393e, AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, List list, List list2);

    /* JADX INFO: renamed from: b */
    void mo10642b(InterfaceC1387b interfaceC1387b, List list);
}
