package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.ScrollingView;
import io.sentry.android.core.internal.util.AbstractC7186k;
import io.sentry.internal.gestures.C7469b;
import io.sentry.internal.gestures.InterfaceC7468a;
import io.sentry.util.C7694p;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7143a implements InterfaceC7468a {

    /* JADX INFO: renamed from: a */
    private final C7694p f28163a;

    public C7143a(C7694p c7694p) {
        this.f28163a = c7694p;
    }

    /* JADX INFO: renamed from: b */
    private C7469b m31162b(View view) {
        try {
            return new C7469b(view, AbstractC7186k.m31315a(view), AbstractC7151i.m31196b(view), null, "old_view_system");
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m31163c(View view, boolean z10) {
        if (z10) {
            return ScrollingView.class.isAssignableFrom(view.getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m31164d(View view, boolean z10) {
        return (m31163c(view, z10) || AbsListView.class.isAssignableFrom(view.getClass()) || ScrollView.class.isAssignableFrom(view.getClass())) && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m31165e(View view) {
        return view.isClickable() && view.getVisibility() == 0;
    }

    @Override // io.sentry.internal.gestures.InterfaceC7468a
    /* JADX INFO: renamed from: a */
    public C7469b mo31166a(Object obj, float f10, float f11, C7469b.a aVar) {
        if (!(obj instanceof View)) {
            return null;
        }
        View view = (View) obj;
        if (aVar == C7469b.a.CLICKABLE && m31165e(view)) {
            return m31162b(view);
        }
        if (aVar == C7469b.a.SCROLLABLE && m31164d(view, ((Boolean) this.f28163a.m33419a()).booleanValue())) {
            return m31162b(view);
        }
        return null;
    }
}
