package p495o6;

import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: o6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8473g {

    /* JADX INFO: renamed from: a */
    private static final Set f32161a = AbstractC7953V.m34369j("KeyStoreException", "ProviderException", "StrongBoxUnavailableException", "BackendBusyException", "KeyStoreConnectException", "InvalidAlgorithmParameterException", "NoSuchAlgorithmException", "NoSuchProviderException", "CertificateException", "IOException", "IllegalStateException", "IllegalArgumentException", "ClassCastException", "NullPointerException", "SecurityException");

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m36635d(Throwable th) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        ArrayList arrayList = new ArrayList();
        for (Throwable cause = th.getCause(); cause != null && arrayList.size() < 8 && setNewSetFromMap.add(cause); cause = cause.getCause()) {
            arrayList.add(cause);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final String m36636e(Throwable th) {
        if (th == null) {
            return null;
        }
        String simpleName = th.getClass().getSimpleName();
        return f32161a.contains(simpleName) ? simpleName : "other";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C8475i m36637f(Throwable th) {
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        for (Throwable th2 : CollectionsKt.m34245C0(CollectionsKt.m34519e(th), m36635d(th))) {
            if (AbstractC8468b.m36627a(th2)) {
                return new C8475i(AbstractC8469c.m36628a(th2).getNumericErrorCode(), AbstractC8469c.m36628a(th2).isTransientFailure(), AbstractC8469c.m36628a(th2).isSystemError());
            }
        }
        return null;
    }
}
