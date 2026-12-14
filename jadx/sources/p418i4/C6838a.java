package p418i4;

import android.support.v4.media.session.AbstractC3267b;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.AbstractC4683k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6838a {

    /* JADX INFO: renamed from: a */
    public static final C6838a f27096a = new C6838a();

    /* JADX INFO: renamed from: b */
    private static final List f27097b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private static final Map f27098c = new HashMap();

    private C6838a() {
    }

    /* JADX INFO: renamed from: a */
    public static final View m29914a(View root, String nativeId) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(nativeId, "nativeId");
        if (Intrinsics.m34617b(f27096a.m29915b(root), nativeId)) {
            return root;
        }
        if (!(root instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) root;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            View viewM29914a = m29914a(childAt, nativeId);
            if (viewM29914a != null) {
                return viewM29914a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final String m29915b(View view) {
        Object tag = view.getTag(AbstractC4683k.f18788J);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m29916c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String strM29915b = f27096a.m29915b(view);
        if (strM29915b == null) {
            return;
        }
        Iterator it = f27097b.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
        for (Map.Entry entry : f27098c.entrySet()) {
            AbstractC3267b.m12643a(entry.getKey());
            if (((Set) entry.getValue()).contains(strM29915b)) {
                throw null;
            }
        }
    }
}
