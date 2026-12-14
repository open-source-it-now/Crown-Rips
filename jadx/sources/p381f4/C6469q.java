package p381f4;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.uimanager.C4824U;
import com.facebook.react.uimanager.InterfaceC4821T;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6469q {

    /* JADX INFO: renamed from: a */
    public static final C6469q f24937a = new C6469q();

    private C6469q() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m27513a(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC4821T interfaceC4821TM21052a = C4824U.m21052a(view);
        if (interfaceC4821TM21052a != null) {
            interfaceC4821TM21052a.mo11494e(view, event);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m27514b(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC4821T interfaceC4821TM21052a = C4824U.m21052a(view);
        if (interfaceC4821TM21052a != null) {
            interfaceC4821TM21052a.mo11492a(view, event);
        }
    }
}
