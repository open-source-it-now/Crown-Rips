package androidx.biometric;

import android.os.Build;
import p048E.C0499a;

/* JADX INFO: renamed from: androidx.biometric.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3457a {

    /* JADX INFO: renamed from: a */
    private android.hardware.biometrics.BiometricPrompt.AuthenticationCallback f12838a;

    /* JADX INFO: renamed from: b */
    private C0499a.c f12839b;

    /* JADX INFO: renamed from: c */
    final d f12840c;

    /* JADX INFO: renamed from: androidx.biometric.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C0499a.c {
        a() {
        }

        @Override // p048E.C0499a.c
        /* JADX INFO: renamed from: a */
        public void mo2021a(int i10, CharSequence charSequence) {
            C3457a.this.f12840c.mo13869a(i10, charSequence);
        }

        @Override // p048E.C0499a.c
        /* JADX INFO: renamed from: b */
        public void mo2022b() {
            C3457a.this.f12840c.mo13870b();
        }

        @Override // p048E.C0499a.c
        /* JADX INFO: renamed from: c */
        public void mo2023c(int i10, CharSequence charSequence) {
            C3457a.this.f12840c.mo13871c(charSequence);
        }

        @Override // p048E.C0499a.c
        /* JADX INFO: renamed from: d */
        public void mo2024d(C0499a.d dVar) {
            C3457a.this.f12840c.mo13872d(new BiometricPrompt.C3454b(dVar != null ? AbstractC3464h.m14009c(dVar.m2025a()) : null, 2));
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {
        /* JADX INFO: renamed from: a */
        static int m13868a(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d {
        d() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo13869a(int i10, CharSequence charSequence);

        /* JADX INFO: renamed from: b */
        abstract void mo13870b();

        /* JADX INFO: renamed from: c */
        abstract void mo13871c(CharSequence charSequence);

        /* JADX INFO: renamed from: d */
        abstract void mo13872d(BiometricPrompt.C3454b c3454b);
    }

    C3457a(d dVar) {
        this.f12840c = dVar;
    }

    /* JADX INFO: renamed from: a */
    android.hardware.biometrics.BiometricPrompt.AuthenticationCallback m13865a() {
        if (this.f12838a == null) {
            this.f12838a = b.m13867a(this.f12840c);
        }
        return this.f12838a;
    }

    /* JADX INFO: renamed from: b */
    C0499a.c m13866b() {
        if (this.f12839b == null) {
            this.f12839b = new a();
        }
        return this.f12839b;
    }

    /* JADX INFO: renamed from: androidx.biometric.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        static android.hardware.biometrics.BiometricPrompt.AuthenticationCallback m13867a(d dVar) {
            return new a(dVar);
        }

        /* JADX INFO: renamed from: androidx.biometric.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends android.hardware.biometrics.BiometricPrompt.AuthenticationCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ d f12842a;

            a(d dVar) {
                this.f12842a = dVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f12842a.mo13869a(i10, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f12842a.mo13870b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.C3455c c3455cM14008b = authenticationResult != null ? AbstractC3464h.m14008b(authenticationResult.getCryptoObject()) : null;
                int i10 = Build.VERSION.SDK_INT;
                int iM13868a = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        iM13868a = c.m13868a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    iM13868a = 2;
                }
                this.f12842a.mo13872d(new BiometricPrompt.C3454b(c3455cM14008b, iM13868a));
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }
        }
    }
}
