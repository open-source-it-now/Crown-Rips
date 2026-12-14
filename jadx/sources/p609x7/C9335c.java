package p609x7;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;

/* JADX INFO: renamed from: x7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9335c {

    /* JADX INFO: renamed from: a */
    private final Function1 f34985a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f34986b;

    public C9335c(View view, Function1 function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f34985a = function1;
        this.f34986b = new WeakReference(view);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC9334b m39884a(View thisRef, InterfaceC8071k property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return m39885b(property);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC9334b m39885b(InterfaceC8071k property) {
        Intrinsics.checkNotNullParameter(property, "property");
        View view = (View) this.f34986b.get();
        if (view != null) {
            return new C9333a(property.getName(), view, this.f34985a);
        }
        throw new IllegalStateException("Can't send the '" + property.getName() + "' event from the view that is deallocated");
    }
}
