package p156N;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p168O.C1759i;
import p168O.C1760j;
import p614y.AbstractC9374b;

/* JADX INFO: renamed from: N.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1622a {

    /* JADX INFO: renamed from: c */
    private static final View.AccessibilityDelegate f5371c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    private final View.AccessibilityDelegate f5372a;

    /* JADX INFO: renamed from: b */
    private final View.AccessibilityDelegate f5373b;

    /* JADX INFO: renamed from: N.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        final C1622a f5374a;

        a(C1622a c1622a) {
            this.f5374a = c1622a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f5374a.mo6219a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C1760j c1760jMo6220b = this.f5374a.mo6220b(view);
            if (c1760jMo6220b != null) {
                return (AccessibilityNodeProvider) c1760jMo6220b.m6971e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5374a.mo6222f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C1759i c1759iM6842W0 = C1759i.m6842W0(accessibilityNodeInfo);
            c1759iM6842W0.m6870J0(AbstractC1618W.m6077Q(view));
            c1759iM6842W0.m6939y0(AbstractC1618W.m6073M(view));
            c1759iM6842W0.m6861E0(AbstractC1618W.m6109l(view));
            c1759iM6842W0.m6882P0(AbstractC1618W.m6065E(view));
            this.f5374a.mo6223g(view, c1759iM6842W0);
            c1759iM6842W0.m6907e(accessibilityNodeInfo.getText(), view);
            List listM6216c = C1622a.m6216c(view);
            for (int i10 = 0; i10 < listM6216c.size(); i10++) {
                c1759iM6842W0.m6901b((C1759i.a) listM6216c.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f5374a.mo6224h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f5374a.mo6225i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f5374a.mo6226j(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i10) {
            this.f5374a.mo6227l(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f5374a.mo6228m(view, accessibilityEvent);
        }
    }

    public C1622a() {
        this(f5371c);
    }

    /* JADX INFO: renamed from: c */
    static List m6216c(View view) {
        List list = (List) view.getTag(AbstractC9374b.f35107H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: e */
    private boolean m6217e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM6850r = C1759i.m6850r(view.createAccessibilityNodeInfo().getText());
            for (int i10 = 0; clickableSpanArrM6850r != null && i10 < clickableSpanArrM6850r.length; i10++) {
                if (clickableSpan.equals(clickableSpanArrM6850r[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private boolean m6218k(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(AbstractC9374b.f35108I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m6217e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo6219a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5372a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public C1760j mo6220b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f5372a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C1760j(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    View.AccessibilityDelegate m6221d() {
        return this.f5373b;
    }

    /* JADX INFO: renamed from: f */
    public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
        this.f5372a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public void mo6223g(View view, C1759i c1759i) {
        this.f5372a.onInitializeAccessibilityNodeInfo(view, c1759i.m6894V0());
    }

    /* JADX INFO: renamed from: h */
    public void mo6224h(View view, AccessibilityEvent accessibilityEvent) {
        this.f5372a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo6225i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5372a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo6226j(View view, int i10, Bundle bundle) {
        List listM6216c = m6216c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i11 = 0; i11 < listM6216c.size(); i11++) {
            C1759i.a aVar = (C1759i.a) listM6216c.get(i11);
            if (aVar.m6943b() == i10) {
                zPerformAccessibilityAction = aVar.m6945d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f5372a.performAccessibilityAction(view, i10, bundle);
        }
        return (zPerformAccessibilityAction || i10 != AbstractC9374b.f35118a || bundle == null) ? zPerformAccessibilityAction : m6218k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: l */
    public void mo6227l(View view, int i10) {
        this.f5372a.sendAccessibilityEvent(view, i10);
    }

    /* JADX INFO: renamed from: m */
    public void mo6228m(View view, AccessibilityEvent accessibilityEvent) {
        this.f5372a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1622a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f5372a = accessibilityDelegate;
        this.f5373b = new a(this);
    }
}
