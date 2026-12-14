package p020B7;

import android.app.Activity;
import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.C3461e;
import androidx.fragment.app.AbstractActivityC3701j;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p007A6.C0030b;
import p043D6.InterfaceC0444a;
import p190P9.AbstractC1951L0;
import p190P9.AbstractC2003i;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: B7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0181b {

    /* JADX INFO: renamed from: d */
    public static final a f630d = new a(null);

    /* JADX INFO: renamed from: a */
    private final Context f631a;

    /* JADX INFO: renamed from: b */
    private final C0030b f632b;

    /* JADX INFO: renamed from: c */
    private boolean f633c;

    /* JADX INFO: renamed from: B7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: B7.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f634a;

        /* JADX INFO: renamed from: c */
        int f636c;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f634a = obj;
            this.f636c |= Integer.MIN_VALUE;
            return C0181b.this.m705c(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: B7.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f637a;

        /* JADX INFO: renamed from: c */
        int f639c;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f637a = obj;
            this.f639c |= Integer.MIN_VALUE;
            return C0181b.this.m703e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: B7.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f640a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0182c f641b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Cipher f642c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C0182c c0182c, Cipher cipher, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f641b = c0182c;
            this.f642c = cipher;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new d(this.f641b, this.f642c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C0180a {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f640a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C0182c c0182c = this.f641b;
                Cipher cipher = this.f642c;
                this.f640a = 1;
                obj = c0182c.m708b(cipher, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            BiometricPrompt.C3454b c3454b = (BiometricPrompt.C3454b) obj;
            if (c3454b != null) {
                return c3454b;
            }
            throw new C0180a("Couldn't get the authentication result", null, 2, null);
        }
    }

    public C0181b(Context context, C0030b moduleRegistry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleRegistry, "moduleRegistry");
        this.f631a = context;
        this.f632b = moduleRegistry;
    }

    /* JADX INFO: renamed from: d */
    private final Activity m702d() {
        Object objM114b = this.f632b.m114b(InterfaceC0444a.class);
        Intrinsics.checkNotNullExpressionValue(objM114b, "getModule(...)");
        return ((InterfaceC0444a) objM114b).mo1711a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m703e(Cipher cipher, String str, InterfaceC8486c interfaceC8486c) throws C0180a {
        c cVar;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f639c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f639c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC8486c);
            }
        } else {
            cVar = new c(interfaceC8486c);
        }
        Object objM7749g = cVar.f637a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar.f639c;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM7749g);
                if (this.f633c) {
                    throw new C0180a("Authentication is already in progress", null, 2, null);
                }
                this.f633c = true;
                m704b();
                Activity activityM702d = m702d();
                AbstractActivityC3701j abstractActivityC3701j = activityM702d instanceof AbstractActivityC3701j ? (AbstractActivityC3701j) activityM702d : null;
                if (abstractActivityC3701j == null) {
                    throw new C0180a("Cannot display biometric prompt when the app is not in the foreground", null, 2, null);
                }
                C0182c c0182c = new C0182c(abstractActivityC3701j, this.f631a, str);
                AbstractC1951L0 abstractC1951L0Mo7648k1 = C1995f0.m7740c().mo7648k1();
                d dVar = new d(c0182c, cipher, null);
                cVar.f639c = 1;
                objM7749g = AbstractC2003i.m7749g(abstractC1951L0Mo7648k1, dVar, cVar);
                if (objM7749g == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objM7749g);
            }
            this.f633c = false;
            return objM7749g;
        } catch (Throwable th) {
            this.f633c = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m704b() throws C0180a {
        C3461e c3461eM13937g = C3461e.m13937g(this.f631a);
        Intrinsics.checkNotNullExpressionValue(c3461eM13937g, "from(...)");
        int iM13938a = c3461eM13937g.m13938a(15);
        if (iM13938a == -2) {
            throw new C0180a("Biometric authentication is unsupported", null, 2, null);
        }
        if (iM13938a == -1) {
            throw new C0180a("Biometric authentication status is unknown", null, 2, null);
        }
        if (iM13938a != 1) {
            if (iM13938a == 15) {
                throw new C0180a("An update is required before the biometrics can be used", null, 2, null);
            }
            if (iM13938a == 11) {
                throw new C0180a("No biometrics are currently enrolled", null, 2, null);
            }
            if (iM13938a != 12) {
                return;
            }
        }
        throw new C0180a("No hardware available for biometric authentication. Use expo-local-authentication to check if the device supports it", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m705c(Cipher cipher, boolean z10, String str, InterfaceC8486c interfaceC8486c) throws C0180a {
        b bVar;
        Cipher cipherM13851a;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f636c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f636c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object objM703e = bVar.f634a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f636c;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM703e);
            if (!z10) {
                return cipher;
            }
            bVar.f636c = 1;
            objM703e = m703e(cipher, str, bVar);
            if (objM703e == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(objM703e);
        }
        BiometricPrompt.C3455c c3455cM13850b = ((BiometricPrompt.C3454b) objM703e).m13850b();
        if (c3455cM13850b == null || (cipherM13851a = c3455cM13850b.m13851a()) == null) {
            throw new C0180a("Couldn't get cipher from authentication result", null, 2, null);
        }
        return cipherM13851a;
    }
}
