package p020B7;

import android.R;
import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.AbstractActivityC3701j;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.C8489f;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: B7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0182c {

    /* JADX INFO: renamed from: a */
    private final AbstractActivityC3701j f643a;

    /* JADX INFO: renamed from: b */
    private Executor f644b;

    /* JADX INFO: renamed from: c */
    private BiometricPrompt.C3456d f645c;

    /* JADX INFO: renamed from: B7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends BiometricPrompt.AbstractC3453a {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC8486c f647b;

        a(InterfaceC8486c interfaceC8486c) {
            this.f647b = interfaceC8486c;
        }

        @Override // androidx.biometric.BiometricPrompt.AbstractC3453a
        /* JADX INFO: renamed from: a */
        public void mo709a(int i10, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            super.mo709a(i10, errString);
            String str = C0182c.this.m707c(i10) + ". " + ((Object) errString);
            InterfaceC8486c interfaceC8486c = this.f647b;
            C8208m.a aVar = C8208m.f31136b;
            interfaceC8486c.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(new C0180a(str, null, 2, null))));
        }

        @Override // androidx.biometric.BiometricPrompt.AbstractC3453a
        /* JADX INFO: renamed from: c */
        public void mo710c(BiometricPrompt.C3454b result) {
            Intrinsics.checkNotNullParameter(result, "result");
            super.mo710c(result);
            this.f647b.resumeWith(C8208m.m35233b(result));
        }
    }

    public C0182c(AbstractActivityC3701j currentActivity, Context context, String title) {
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        this.f643a = currentActivity;
        Executor executorM40260i = AbstractC9471b.m40260i(context);
        Intrinsics.checkNotNullExpressionValue(executorM40260i, "getMainExecutor(...)");
        this.f644b = executorM40260i;
        BiometricPrompt.C3456d c3456dM13862a = new BiometricPrompt.C3456d.a().m13864c(title).m13863b(context.getString(R.string.cancel)).m13862a();
        Intrinsics.checkNotNullExpressionValue(c3456dM13862a, "build(...)");
        this.f645c = c3456dM13862a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final String m707c(int i10) {
        switch (i10) {
            case 1:
                return "Hardware unavailable";
            case 2:
                return "Unable to process";
            case 3:
                return "Timeout";
            case 4:
                return "No space";
            case 5:
            case 6:
            default:
                return "Unknown error (code: " + i10 + ")";
            case 7:
                return "Lockout";
            case 8:
                return "Vendor error";
            case 9:
                return "Lockout permanent";
            case 10:
                return "User canceled the authentication";
            case 11:
                return "No biometrics enrolled";
            case 12:
                return "Hardware not present";
            case 13:
                return "User canceled the authentication";
            case 14:
                return "No device credential";
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m708b(Cipher cipher, InterfaceC8486c interfaceC8486c) {
        C8489f c8489f = new C8489f(AbstractC8638b.m37194c(interfaceC8486c));
        new BiometricPrompt(this.f643a, this.f644b, new a(c8489f)).m13847a(this.f645c, new BiometricPrompt.C3455c(cipher));
        Object objM36674a = c8489f.m36674a();
        if (objM36674a == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM36674a;
    }
}
