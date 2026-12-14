package p590w1;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.C4322M;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p415i1.C6810e;
import p430j3.C7754a;

/* JADX INFO: renamed from: w1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9288c {

    /* JADX INFO: renamed from: a */
    public static final C9288c f34868a = new C9288c();

    /* JADX INFO: renamed from: b */
    private static final Set f34869b = AbstractC7953V.m34369j("fb_mobile_purchase", "StartTrial", "Subscribe");

    private C9288c() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m39784c(C6810e c6810e) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return !c6810e.m29788h() || (c6810e.m29788h() && f34869b.contains(c6810e.m29786f()));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m39785d() {
        if (C7754a.m33777c(C9288c.class)) {
            return false;
        }
        try {
            return (C4322M.m18971B(C4322M.m19014m()) || C6124U.m26085b0() || !C9290e.m39794b()) ? false : true;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9288c.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m39786e(final String applicationId, final C6810e event) {
        if (C7754a.m33777c(C9288c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(event, "event");
            if (f34868a.m39784c(event)) {
                C4322M.m19022u().execute(new Runnable() { // from class: w1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        C9288c.m39787f(applicationId, event);
                    }
                });
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9288c.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m39787f(String applicationId, C6810e event) {
        if (C7754a.m33777c(C9288c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
            Intrinsics.checkNotNullParameter(event, "$event");
            C9290e.m39795c(applicationId, CollectionsKt.m34519e(event));
        } catch (Throwable th) {
            C7754a.m33776b(th, C9288c.class);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m39788g(final String str, final String str2) {
        if (C7754a.m33777c(C9288c.class)) {
            return;
        }
        try {
            final Context contextM19014m = C4322M.m19014m();
            if (contextM19014m == null || str == null || str2 == null) {
                return;
            }
            C4322M.m19022u().execute(new Runnable() { // from class: w1.b
                @Override // java.lang.Runnable
                public final void run() {
                    C9288c.m39789h(contextM19014m, str2, str);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C9288c.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m39789h(Context context, String str, String str2) {
        if (C7754a.m33777c(C9288c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String str3 = str2 + "pingForOnDevice";
            if (sharedPreferences.getLong(str3, 0L) == 0) {
                C9290e.m39797e(str2);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str3, System.currentTimeMillis());
                editorEdit.apply();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9288c.class);
        }
    }
}
