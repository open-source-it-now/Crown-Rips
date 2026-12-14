package p366e3;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.C3478d;
import com.facebook.C4322M;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p492o3.C8424d;

/* JADX INFO: renamed from: e3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6136f {

    /* JADX INFO: renamed from: b */
    public static final a f23274b = new a(null);

    /* JADX INFO: renamed from: a */
    private Uri f23275a;

    /* JADX INFO: renamed from: e3.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public Uri m26253a(String action, Bundle bundle) {
            Intrinsics.checkNotNullParameter(action, "action");
            return C6124U.m26094g(C6120P.m26032b(), C4322M.m19025x() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    public C6136f(String action, Bundle bundle) {
        Intrinsics.checkNotNullParameter(action, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        EnumC6107C[] enumC6107CArrValues = EnumC6107C.values();
        ArrayList arrayList = new ArrayList(enumC6107CArrValues.length);
        for (EnumC6107C enumC6107C : enumC6107CArrValues) {
            arrayList.add(enumC6107C.m25924b());
        }
        this.f23275a = arrayList.contains(action) ? C6124U.m26094g(C6120P.m26037g(), "/dialog/" + action, bundle) : f23274b.m26253a(action, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26251a(Activity activity, String str) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C3478d c3478dM14072a = new C3478d.b(C8424d.f31983b.m36424b()).m14072a();
            c3478dM14072a.f12952a.setPackage(str);
            try {
                c3478dM14072a.m14068a(activity, this.f23275a);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    protected final void m26252b(Uri uri) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "<set-?>");
            this.f23275a = uri;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
