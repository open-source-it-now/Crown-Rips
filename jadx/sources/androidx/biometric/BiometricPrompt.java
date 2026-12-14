package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.AbstractC3714w;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.InterfaceC3751l;
import androidx.lifecycle.InterfaceC3760u;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class BiometricPrompt {

    /* JADX INFO: renamed from: a */
    private AbstractC3714w f12816a;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class ResetCallbackObserver implements InterfaceC3751l {

        /* JADX INFO: renamed from: a */
        private final WeakReference f12817a;

        @InterfaceC3760u(AbstractC3745f.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f12817a.get() != null) {
                ((C3462f) this.f12817a.get()).m13957I();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.BiometricPrompt$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3454b {

        /* JADX INFO: renamed from: a */
        private final C3455c f12818a;

        /* JADX INFO: renamed from: b */
        private final int f12819b;

        C3454b(C3455c c3455c, int i10) {
            this.f12818a = c3455c;
            this.f12819b = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m13849a() {
            return this.f12819b;
        }

        /* JADX INFO: renamed from: b */
        public C3455c m13850b() {
            return this.f12818a;
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.BiometricPrompt$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3456d {

        /* JADX INFO: renamed from: a */
        private final CharSequence f12824a;

        /* JADX INFO: renamed from: b */
        private final CharSequence f12825b;

        /* JADX INFO: renamed from: c */
        private final CharSequence f12826c;

        /* JADX INFO: renamed from: d */
        private final CharSequence f12827d;

        /* JADX INFO: renamed from: e */
        private final boolean f12828e;

        /* JADX INFO: renamed from: f */
        private final boolean f12829f;

        /* JADX INFO: renamed from: g */
        private final int f12830g;

        /* JADX INFO: renamed from: androidx.biometric.BiometricPrompt$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private CharSequence f12831a = null;

            /* JADX INFO: renamed from: b */
            private CharSequence f12832b = null;

            /* JADX INFO: renamed from: c */
            private CharSequence f12833c = null;

            /* JADX INFO: renamed from: d */
            private CharSequence f12834d = null;

            /* JADX INFO: renamed from: e */
            private boolean f12835e = true;

            /* JADX INFO: renamed from: f */
            private boolean f12836f = false;

            /* JADX INFO: renamed from: g */
            private int f12837g = 0;

            /* JADX INFO: renamed from: a */
            public C3456d m13862a() {
                if (TextUtils.isEmpty(this.f12831a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!AbstractC3458b.m13877e(this.f12837g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + AbstractC3458b.m13873a(this.f12837g));
                }
                int i10 = this.f12837g;
                boolean zM13875c = i10 != 0 ? AbstractC3458b.m13875c(i10) : this.f12836f;
                if (TextUtils.isEmpty(this.f12834d) && !zM13875c) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f12834d) || !zM13875c) {
                    return new C3456d(this.f12831a, this.f12832b, this.f12833c, this.f12834d, this.f12835e, this.f12836f, this.f12837g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            /* JADX INFO: renamed from: b */
            public a m13863b(CharSequence charSequence) {
                this.f12834d = charSequence;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m13864c(CharSequence charSequence) {
                this.f12831a = charSequence;
                return this;
            }
        }

        C3456d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f12824a = charSequence;
            this.f12825b = charSequence2;
            this.f12826c = charSequence3;
            this.f12827d = charSequence4;
            this.f12828e = z10;
            this.f12829f = z11;
            this.f12830g = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m13855a() {
            return this.f12830g;
        }

        /* JADX INFO: renamed from: b */
        public CharSequence m13856b() {
            return this.f12826c;
        }

        /* JADX INFO: renamed from: c */
        public CharSequence m13857c() {
            CharSequence charSequence = this.f12827d;
            return charSequence != null ? charSequence : "";
        }

        /* JADX INFO: renamed from: d */
        public CharSequence m13858d() {
            return this.f12825b;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m13859e() {
            return this.f12824a;
        }

        /* JADX INFO: renamed from: f */
        public boolean m13860f() {
            return this.f12828e;
        }

        /* JADX INFO: renamed from: g */
        public boolean m13861g() {
            return this.f12829f;
        }
    }

    public BiometricPrompt(AbstractActivityC3701j abstractActivityC3701j, Executor executor, AbstractC3453a abstractC3453a) {
        if (abstractActivityC3701j == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (abstractC3453a == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        m13846f(abstractActivityC3701j.getSupportFragmentManager(), m13845e(abstractActivityC3701j), executor, abstractC3453a);
    }

    /* JADX INFO: renamed from: b */
    private void m13842b(C3456d c3456d, C3455c c3455c) {
        AbstractC3714w abstractC3714w = this.f12816a;
        if (abstractC3714w == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (abstractC3714w.m16069P0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            m13844d(this.f12816a).m13904h(c3456d, c3455c);
        }
    }

    /* JADX INFO: renamed from: c */
    private static C3460d m13843c(AbstractC3714w abstractC3714w) {
        return (C3460d) abstractC3714w.m16099j0("androidx.biometric.BiometricFragment");
    }

    /* JADX INFO: renamed from: d */
    private static C3460d m13844d(AbstractC3714w abstractC3714w) {
        C3460d c3460dM13843c = m13843c(abstractC3714w);
        if (c3460dM13843c != null) {
            return c3460dM13843c;
        }
        C3460d c3460dM13899v = C3460d.m13899v();
        abstractC3714w.m16111p().m15809d(c3460dM13899v, "androidx.biometric.BiometricFragment").mo15812g();
        abstractC3714w.m16092f0();
        return c3460dM13899v;
    }

    /* JADX INFO: renamed from: e */
    private static C3462f m13845e(AbstractActivityC3701j abstractActivityC3701j) {
        if (abstractActivityC3701j != null) {
            return (C3462f) new C3725G(abstractActivityC3701j).m16189a(C3462f.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private void m13846f(AbstractC3714w abstractC3714w, C3462f c3462f, Executor executor, AbstractC3453a abstractC3453a) {
        this.f12816a = abstractC3714w;
        if (c3462f != null) {
            if (executor != null) {
                c3462f.m13965Q(executor);
            }
            c3462f.m13964P(abstractC3453a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13847a(C3456d c3456d, C3455c c3455c) {
        if (c3456d == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        if (c3455c == null) {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
        int iM13874b = AbstractC3458b.m13874b(c3456d, c3455c);
        if (AbstractC3458b.m13878f(iM13874b)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        if (Build.VERSION.SDK_INT < 30 && AbstractC3458b.m13875c(iM13874b)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
        }
        m13842b(c3456d, c3455c);
    }

    /* JADX INFO: renamed from: androidx.biometric.BiometricPrompt$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3455c {

        /* JADX INFO: renamed from: a */
        private final Signature f12820a;

        /* JADX INFO: renamed from: b */
        private final Cipher f12821b;

        /* JADX INFO: renamed from: c */
        private final Mac f12822c;

        /* JADX INFO: renamed from: d */
        private final IdentityCredential f12823d;

        public C3455c(Signature signature) {
            this.f12820a = signature;
            this.f12821b = null;
            this.f12822c = null;
            this.f12823d = null;
        }

        /* JADX INFO: renamed from: a */
        public Cipher m13851a() {
            return this.f12821b;
        }

        /* JADX INFO: renamed from: b */
        public IdentityCredential m13852b() {
            return this.f12823d;
        }

        /* JADX INFO: renamed from: c */
        public Mac m13853c() {
            return this.f12822c;
        }

        /* JADX INFO: renamed from: d */
        public Signature m13854d() {
            return this.f12820a;
        }

        public C3455c(Cipher cipher) {
            this.f12820a = null;
            this.f12821b = cipher;
            this.f12822c = null;
            this.f12823d = null;
        }

        public C3455c(Mac mac) {
            this.f12820a = null;
            this.f12821b = null;
            this.f12822c = mac;
            this.f12823d = null;
        }

        public C3455c(IdentityCredential identityCredential) {
            this.f12820a = null;
            this.f12821b = null;
            this.f12822c = null;
            this.f12823d = identityCredential;
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.BiometricPrompt$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3453a {
        /* JADX INFO: renamed from: a */
        public void mo709a(int i10, CharSequence charSequence) {
        }

        /* JADX INFO: renamed from: c */
        public void mo710c(C3454b c3454b) {
        }

        /* JADX INFO: renamed from: b */
        public void m13848b() {
        }
    }
}
