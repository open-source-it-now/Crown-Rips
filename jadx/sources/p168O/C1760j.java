package p168O;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: O.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1760j {

    /* JADX INFO: renamed from: a */
    private final Object f5825a;

    /* JADX INFO: renamed from: O.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a */
        final C1760j f5826a;

        a(C1760j c1760j) {
            this.f5826a = c1760j;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            C1759i c1759iMo6968b = this.f5826a.mo6968b(i10);
            if (c1759iMo6968b == null) {
                return null;
            }
            return c1759iMo6968b.m6894V0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i10) {
            List listM6969c = this.f5826a.m6969c(str, i10);
            if (listM6969c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM6969c.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((C1759i) listM6969c.get(i11)).m6894V0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            C1759i c1759iMo6970d = this.f5826a.mo6970d(i10);
            if (c1759iMo6970d == null) {
                return null;
            }
            return c1759iMo6970d.m6894V0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f5826a.mo6972f(i10, i11, bundle);
        }
    }

    /* JADX INFO: renamed from: O.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends a {
        b(C1760j c1760j) {
            super(c1760j);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f5826a.m6967a(i10, C1759i.m6842W0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C1760j() {
        this.f5825a = new b(this);
    }

    /* JADX INFO: renamed from: b */
    public C1759i mo6968b(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List m6969c(String str, int i10) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public C1759i mo6970d(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m6971e() {
        return this.f5825a;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo6972f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public C1760j(Object obj) {
        this.f5825a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m6967a(int i10, C1759i c1759i, String str, Bundle bundle) {
    }
}
