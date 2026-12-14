package p331b4;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3985a implements InterfaceC3986b {

    /* JADX INFO: renamed from: c */
    private static final a f16509c = new a(null);

    /* JADX INFO: renamed from: a */
    private volatile int f16510a = -1;

    /* JADX INFO: renamed from: b */
    private ViewParent f16511b;

    /* JADX INFO: renamed from: b4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m18195c() {
        ViewParent viewParent = this.f16511b;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(false);
        }
        this.f16511b = null;
    }

    @Override // p331b4.InterfaceC3986b
    /* JADX INFO: renamed from: a */
    public boolean mo18196a(ViewGroup view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = this.f16510a;
        return (i10 == -1 || event.getAction() == 1 || view.getId() != i10) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m18197b() {
        this.f16510a = -1;
        m18195c();
    }

    /* JADX INFO: renamed from: d */
    public final void m18198d(int i10, ViewParent viewParent) {
        this.f16510a = i10;
        m18195c();
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
            this.f16511b = viewParent;
        }
    }
}
