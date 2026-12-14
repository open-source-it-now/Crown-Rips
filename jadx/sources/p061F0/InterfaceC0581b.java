package p061F0;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0581b {

    /* JADX INFO: renamed from: a */
    public static final a f2006a = a.f2007a;

    /* JADX INFO: renamed from: F0.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f2007a = new a();

        /* JADX INFO: renamed from: b */
        private static final String f2008b;

        static {
            String simpleName = InterfaceC0581b.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            f2008b = simpleName;
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0581b m2354a() {
            return Build.VERSION.SDK_INT >= 30 ? C0584e.f2011b : C0583d.f2010b;
        }

        /* JADX INFO: renamed from: b */
        public final String m2355b() {
            return f2008b;
        }
    }

    /* JADX INFO: renamed from: a */
    Rect mo2353a(Activity activity);
}
