package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.AbstractC3714w;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.InterfaceC3759t;
import com.facebook.imageutils.JfifUtil;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p048E.C0499a;

/* JADX INFO: renamed from: androidx.biometric.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3460d extends Fragment {

    /* JADX INFO: renamed from: a */
    Handler f12845a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    C3462f f12846b;

    /* JADX INFO: renamed from: androidx.biometric.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f12847a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CharSequence f12848b;

        a(int i10, CharSequence charSequence) {
            this.f12847a = i10;
            this.f12848b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3460d.this.f12846b.m13986m().mo709a(this.f12847a, this.f12848b);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3460d.this.f12846b.m13986m().m13848b();
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC3759t {
        c() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(BiometricPrompt.C3454b c3454b) {
            if (c3454b != null) {
                C3460d.this.m13912z(c3454b);
                C3460d.this.f12846b.m13961M(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements InterfaceC3759t {
        d() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(C3459c c3459c) {
            if (c3459c != null) {
                C3460d.this.m13909w(c3459c.m13881b(), c3459c.m13882c());
                C3460d.this.f12846b.m13958J(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements InterfaceC3759t {
        e() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(CharSequence charSequence) {
            if (charSequence != null) {
                C3460d.this.m13911y(charSequence);
                C3460d.this.f12846b.m13958J(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f implements InterfaceC3759t {
        f() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(Boolean bool) {
            if (bool.booleanValue()) {
                C3460d.this.m13910x();
                C3460d.this.f12846b.m13959K(false);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g implements InterfaceC3759t {
        g() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(Boolean bool) {
            if (bool.booleanValue()) {
                if (C3460d.this.m13908s()) {
                    C3460d.this.m13901B();
                } else {
                    C3460d.this.m13900A();
                }
                C3460d.this.f12846b.m13975a0(false);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h implements InterfaceC3759t {
        h() {
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo13913a(Boolean bool) {
            if (bool.booleanValue()) {
                C3460d.this.m13907k(1);
                C3460d.this.dismiss();
                C3460d.this.f12846b.m13969U(false);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3460d.this.f12846b.m13970V(false);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f12858a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CharSequence f12859b;

        j(int i10, CharSequence charSequence) {
            this.f12858a = i10;
            this.f12859b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3460d.this.m13902C(this.f12858a, this.f12859b);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BiometricPrompt.C3454b f12861a;

        k(BiometricPrompt.C3454b c3454b) {
            this.f12861a = c3454b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3460d.this.f12846b.m13986m().mo710c(this.f12861a);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class l {
        /* JADX INFO: renamed from: a */
        static Intent m13920a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class m {
        /* JADX INFO: renamed from: a */
        static void m13921a(android.hardware.biometrics.BiometricPrompt biometricPrompt, android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, android.hardware.biometrics.BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        /* JADX INFO: renamed from: b */
        static void m13922b(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, android.hardware.biometrics.BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        /* JADX INFO: renamed from: c */
        static android.hardware.biometrics.BiometricPrompt m13923c(android.hardware.biometrics.BiometricPrompt.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: d */
        static android.hardware.biometrics.BiometricPrompt.Builder m13924d(Context context) {
            return new android.hardware.biometrics.BiometricPrompt.Builder(context);
        }

        /* JADX INFO: renamed from: e */
        static void m13925e(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        /* JADX INFO: renamed from: f */
        static void m13926f(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        /* JADX INFO: renamed from: g */
        static void m13927g(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        /* JADX INFO: renamed from: h */
        static void m13928h(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class n {
        /* JADX INFO: renamed from: a */
        static void m13929a(android.hardware.biometrics.BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }

        /* JADX INFO: renamed from: b */
        static void m13930b(android.hardware.biometrics.BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class o {
        /* JADX INFO: renamed from: a */
        static void m13931a(android.hardware.biometrics.BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class p implements Executor {

        /* JADX INFO: renamed from: a */
        private final Handler f12863a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f12863a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class q implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WeakReference f12864a;

        q(C3460d c3460d) {
            this.f12864a = new WeakReference(c3460d);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12864a.get() != null) {
                ((C3460d) this.f12864a.get()).m13903K();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class r implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WeakReference f12865a;

        r(C3462f c3462f) {
            this.f12865a = new WeakReference(c3462f);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12865a.get() != null) {
                ((C3462f) this.f12865a.get()).m13968T(false);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class s implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WeakReference f12866a;

        s(C3462f c3462f) {
            this.f12866a = new WeakReference(c3462f);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12866a.get() != null) {
                ((C3462f) this.f12866a.get()).m13974Z(false);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private void m13883D(int i10, CharSequence charSequence) {
        if (this.f12846b.m13950B()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f12846b.m13999z()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f12846b.m13962N(false);
            this.f12846b.m13987n().execute(new a(i10, charSequence));
        }
    }

    /* JADX INFO: renamed from: E */
    private void m13884E() {
        if (this.f12846b.m13999z()) {
            this.f12846b.m13987n().execute(new b());
        } else {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        }
    }

    /* JADX INFO: renamed from: F */
    private void m13885F(BiometricPrompt.C3454b c3454b) {
        m13886G(c3454b);
        dismiss();
    }

    /* JADX INFO: renamed from: G */
    private void m13886G(BiometricPrompt.C3454b c3454b) {
        if (!this.f12846b.m13999z()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            this.f12846b.m13962N(false);
            this.f12846b.m13987n().execute(new k(c3454b));
        }
    }

    /* JADX INFO: renamed from: H */
    private void m13887H() {
        android.hardware.biometrics.BiometricPrompt.Builder builderM13924d = m.m13924d(requireContext().getApplicationContext());
        CharSequence charSequenceM13997x = this.f12846b.m13997x();
        CharSequence charSequenceM13996w = this.f12846b.m13996w();
        CharSequence charSequenceM13989p = this.f12846b.m13989p();
        if (charSequenceM13997x != null) {
            m.m13928h(builderM13924d, charSequenceM13997x);
        }
        if (charSequenceM13996w != null) {
            m.m13927g(builderM13924d, charSequenceM13996w);
        }
        if (charSequenceM13989p != null) {
            m.m13925e(builderM13924d, charSequenceM13989p);
        }
        CharSequence charSequenceM13995v = this.f12846b.m13995v();
        if (!TextUtils.isEmpty(charSequenceM13995v)) {
            m.m13926f(builderM13924d, charSequenceM13995v, this.f12846b.m13987n(), this.f12846b.m13994u());
        }
        int i10 = Build.VERSION.SDK_INT;
        n.m13929a(builderM13924d, this.f12846b.m13949A());
        int iM13979f = this.f12846b.m13979f();
        if (i10 >= 30) {
            o.m13931a(builderM13924d, iM13979f);
        } else {
            n.m13930b(builderM13924d, AbstractC3458b.m13875c(iM13979f));
        }
        m13905i(m.m13923c(builderM13924d), getContext());
    }

    /* JADX INFO: renamed from: I */
    private void m13888I() {
        Context applicationContext = requireContext().getApplicationContext();
        C0499a c0499aM2005c = C0499a.m2005c(applicationContext);
        int iM13890l = m13890l(c0499aM2005c);
        if (iM13890l != 0) {
            m13902C(iM13890l, AbstractC3466j.m14030a(applicationContext, iM13890l));
            return;
        }
        if (isAdded()) {
            this.f12846b.m13970V(true);
            if (!AbstractC3465i.m14028d(applicationContext, Build.MODEL)) {
                this.f12845a.postDelayed(new i(), 500L);
                C3467k.m14035m().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f12846b.m13963O(0);
            m13906j(c0499aM2005c, applicationContext);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m13889J(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(AbstractC3474r.f12925b);
        }
        this.f12846b.m13973Y(2);
        this.f12846b.m13971W(charSequence);
    }

    /* JADX INFO: renamed from: l */
    private static int m13890l(C0499a c0499a) {
        if (c0499a.m2013f()) {
            return !c0499a.m2012e() ? 11 : 0;
        }
        return 12;
    }

    /* JADX INFO: renamed from: m */
    private void m13891m() {
        if (getActivity() == null) {
            return;
        }
        C3462f c3462f = (C3462f) new C3725G(getActivity()).m16189a(C3462f.class);
        this.f12846b = c3462f;
        c3462f.m13983j().m16218h(this, new c());
        this.f12846b.m13981h().m16218h(this, new d());
        this.f12846b.m13982i().m16218h(this, new e());
        this.f12846b.m13998y().m16218h(this, new f());
        this.f12846b.m13955G().m16218h(this, new g());
        this.f12846b.m13952D().m16218h(this, new h());
    }

    /* JADX INFO: renamed from: n */
    private void m13892n() {
        this.f12846b.m13978d0(false);
        if (isAdded()) {
            AbstractC3714w parentFragmentManager = getParentFragmentManager();
            C3467k c3467k = (C3467k) parentFragmentManager.m16099j0("androidx.biometric.FingerprintDialogFragment");
            if (c3467k != null) {
                if (c3467k.isAdded()) {
                    c3467k.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.m16111p().mo15817l(c3467k).mo15812g();
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private int m13893o() {
        Context context = getContext();
        return (context == null || !AbstractC3465i.m14028d(context, Build.MODEL)) ? 2000 : 0;
    }

    /* JADX INFO: renamed from: p */
    private void m13894p(int i10) {
        if (i10 == -1) {
            m13885F(new BiometricPrompt.C3454b(null, 1));
        } else {
            m13902C(10, getString(AbstractC3474r.f12935l));
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m13895q() {
        AbstractActivityC3701j activity = getActivity();
        return (activity == null || this.f12846b.m13988o() == null || !AbstractC3465i.m14029e(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    private boolean m13896r() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    private boolean m13897t() {
        return m13895q() || m13896r();
    }

    /* JADX INFO: renamed from: u */
    private void m13898u() {
        AbstractActivityC3701j activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManagerM14045a = AbstractC3468l.m14045a(activity);
        if (keyguardManagerM14045a == null) {
            m13902C(12, getString(AbstractC3474r.f12934k));
            return;
        }
        CharSequence charSequenceM13997x = this.f12846b.m13997x();
        CharSequence charSequenceM13996w = this.f12846b.m13996w();
        CharSequence charSequenceM13989p = this.f12846b.m13989p();
        if (charSequenceM13996w == null) {
            charSequenceM13996w = charSequenceM13989p;
        }
        Intent intentM13920a = l.m13920a(keyguardManagerM14045a, charSequenceM13997x, charSequenceM13996w);
        if (intentM13920a == null) {
            m13902C(14, getString(AbstractC3474r.f12933j));
            return;
        }
        this.f12846b.m13966R(true);
        if (m13897t()) {
            m13892n();
        }
        intentM13920a.setFlags(134742016);
        startActivityForResult(intentM13920a, 1);
    }

    /* JADX INFO: renamed from: v */
    static C3460d m13899v() {
        return new C3460d();
    }

    /* JADX INFO: renamed from: A */
    void m13900A() {
        CharSequence charSequenceM13995v = this.f12846b.m13995v();
        if (charSequenceM13995v == null) {
            charSequenceM13995v = getString(AbstractC3474r.f12925b);
        }
        m13902C(13, charSequenceM13995v);
        m13907k(2);
    }

    /* JADX INFO: renamed from: B */
    void m13901B() {
        m13898u();
    }

    /* JADX INFO: renamed from: C */
    void m13902C(int i10, CharSequence charSequence) {
        m13883D(i10, charSequence);
        dismiss();
    }

    /* JADX INFO: renamed from: K */
    void m13903K() {
        if (this.f12846b.m13956H()) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        this.f12846b.m13978d0(true);
        this.f12846b.m13962N(true);
        if (m13897t()) {
            m13888I();
        } else {
            m13887H();
        }
    }

    void dismiss() {
        this.f12846b.m13978d0(false);
        m13892n();
        if (!this.f12846b.m13950B() && isAdded()) {
            getParentFragmentManager().m16111p().mo15817l(this).mo15812g();
        }
        Context context = getContext();
        if (context == null || !AbstractC3465i.m14027c(context, Build.MODEL)) {
            return;
        }
        this.f12846b.m13968T(true);
        this.f12845a.postDelayed(new r(this.f12846b), 600L);
    }

    /* JADX INFO: renamed from: h */
    void m13904h(BiometricPrompt.C3456d c3456d, BiometricPrompt.C3455c c3455c) {
        AbstractActivityC3701j activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f12846b.m13977c0(c3456d);
        int iM13874b = AbstractC3458b.m13874b(c3456d, c3455c);
        if (Build.VERSION.SDK_INT < 30 && iM13874b == 15 && c3455c == null) {
            this.f12846b.m13967S(AbstractC3464h.m14007a());
        } else {
            this.f12846b.m13967S(c3455c);
        }
        if (m13908s()) {
            this.f12846b.m13976b0(getString(AbstractC3474r.f12924a));
        } else {
            this.f12846b.m13976b0(null);
        }
        if (m13908s() && C3461e.m13937g(activity).m13938a(JfifUtil.MARKER_FIRST_BYTE) != 0) {
            this.f12846b.m13962N(true);
            m13898u();
        } else if (this.f12846b.m13951C()) {
            this.f12845a.postDelayed(new q(this), 600L);
        } else {
            m13903K();
        }
    }

    /* JADX INFO: renamed from: i */
    void m13905i(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObjectM14010d = AbstractC3464h.m14010d(this.f12846b.m13988o());
        CancellationSignal cancellationSignalM14001b = this.f12846b.m13985l().m14001b();
        p pVar = new p();
        android.hardware.biometrics.BiometricPrompt.AuthenticationCallback authenticationCallbackM13865a = this.f12846b.m13980g().m13865a();
        try {
            if (cryptoObjectM14010d == null) {
                m.m13922b(biometricPrompt, cancellationSignalM14001b, pVar, authenticationCallbackM13865a);
            } else {
                m.m13921a(biometricPrompt, cryptoObjectM14010d, cancellationSignalM14001b, pVar, authenticationCallbackM13865a);
            }
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
            m13902C(1, context != null ? context.getString(AbstractC3474r.f12925b) : "");
        }
    }

    /* JADX INFO: renamed from: j */
    void m13906j(C0499a c0499a, Context context) {
        try {
            c0499a.m2010a(AbstractC3464h.m14011e(this.f12846b.m13988o()), 0, this.f12846b.m13985l().m14002c(), this.f12846b.m13980g().m13866b(), null);
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
            m13902C(1, AbstractC3466j.m14030a(context, 1));
        }
    }

    /* JADX INFO: renamed from: k */
    void m13907k(int i10) {
        if (i10 == 3 || !this.f12846b.m13954F()) {
            if (m13897t()) {
                this.f12846b.m13963O(i10);
                if (i10 == 1) {
                    m13883D(10, AbstractC3466j.m14030a(getContext(), 10));
                }
            }
            this.f12846b.m13985l().m14000a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f12846b.m13966R(false);
            m13894p(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m13891m();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && AbstractC3458b.m13875c(this.f12846b.m13979f())) {
            this.f12846b.m13974Z(true);
            this.f12845a.postDelayed(new s(this.f12846b), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* JADX INFO: renamed from: s */
    boolean m13908s() {
        return false;
    }

    /* JADX INFO: renamed from: w */
    void m13909w(int i10, CharSequence charSequence) {
        if (!AbstractC3466j.m14031b(i10)) {
            i10 = 8;
        }
        getContext();
        if (!m13897t()) {
            if (charSequence == null) {
                charSequence = getString(AbstractC3474r.f12925b) + " " + i10;
            }
            m13902C(i10, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = AbstractC3466j.m14030a(getContext(), i10);
        }
        if (i10 == 5) {
            int iM13984k = this.f12846b.m13984k();
            if (iM13984k == 0 || iM13984k == 3) {
                m13883D(i10, charSequence);
            }
            dismiss();
            return;
        }
        if (this.f12846b.m13953E()) {
            m13902C(i10, charSequence);
        } else {
            m13889J(charSequence);
            this.f12845a.postDelayed(new j(i10, charSequence), m13893o());
        }
        this.f12846b.m13970V(true);
    }

    /* JADX INFO: renamed from: x */
    void m13910x() {
        if (m13897t()) {
            m13889J(getString(AbstractC3474r.f12932i));
        }
        m13884E();
    }

    /* JADX INFO: renamed from: y */
    void m13911y(CharSequence charSequence) {
        if (m13897t()) {
            m13889J(charSequence);
        }
    }

    /* JADX INFO: renamed from: z */
    void m13912z(BiometricPrompt.C3454b c3454b) {
        m13885F(c3454b);
    }
}
