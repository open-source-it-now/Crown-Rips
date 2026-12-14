package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3666D {

    /* JADX INFO: renamed from: a */
    private final ArrayList f14517a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final HashMap f14518b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashMap f14519c = new HashMap();

    /* JADX INFO: renamed from: d */
    private C3717z f14520d;

    C3666D() {
    }

    /* JADX INFO: renamed from: A */
    void m15779A(C3717z c3717z) {
        this.f14520d = c3717z;
    }

    /* JADX INFO: renamed from: B */
    C3664B m15780B(String str, C3664B c3664b) {
        return c3664b != null ? (C3664B) this.f14519c.put(str, c3664b) : (C3664B) this.f14519c.remove(str);
    }

    /* JADX INFO: renamed from: a */
    void m15781a(Fragment fragment) {
        if (this.f14517a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f14517a) {
            this.f14517a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* JADX INFO: renamed from: b */
    void m15782b() {
        this.f14518b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: c */
    boolean m15783c(String str) {
        return this.f14518b.get(str) != null;
    }

    /* JADX INFO: renamed from: d */
    void m15784d(int i10) {
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null) {
                c3665c.m15776t(i10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m15785e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f14518b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C3665C c3665c : this.f14518b.values()) {
                printWriter.print(str);
                if (c3665c != null) {
                    Fragment fragmentM15769k = c3665c.m15769k();
                    printWriter.println(fragmentM15769k);
                    fragmentM15769k.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f14517a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) this.f14517a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    Fragment m15786f(String str) {
        C3665C c3665c = (C3665C) this.f14518b.get(str);
        if (c3665c != null) {
            return c3665c.m15769k();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    Fragment m15787g(int i10) {
        for (int size = this.f14517a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f14517a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null) {
                Fragment fragmentM15769k = c3665c.m15769k();
                if (fragmentM15769k.mFragmentId == i10) {
                    return fragmentM15769k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    Fragment m15788h(String str) {
        if (str != null) {
            for (int size = this.f14517a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f14517a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null) {
                Fragment fragmentM15769k = c3665c.m15769k();
                if (str.equals(fragmentM15769k.mTag)) {
                    return fragmentM15769k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    Fragment m15789i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null && (fragmentFindFragmentByWho = c3665c.m15769k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    int m15790j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f14517a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = (Fragment) this.f14517a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f14517a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f14517a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    List m15791k() {
        ArrayList arrayList = new ArrayList();
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null) {
                arrayList.add(c3665c);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    List m15792l() {
        ArrayList arrayList = new ArrayList();
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null) {
                arrayList.add(c3665c.m15769k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    ArrayList m15793m() {
        return new ArrayList(this.f14519c.values());
    }

    /* JADX INFO: renamed from: n */
    C3665C m15794n(String str) {
        return (C3665C) this.f14518b.get(str);
    }

    /* JADX INFO: renamed from: o */
    List m15795o() {
        ArrayList arrayList;
        if (this.f14517a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f14517a) {
            arrayList = new ArrayList(this.f14517a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    C3717z m15796p() {
        return this.f14520d;
    }

    /* JADX INFO: renamed from: q */
    C3664B m15797q(String str) {
        return (C3664B) this.f14519c.get(str);
    }

    /* JADX INFO: renamed from: r */
    void m15798r(C3665C c3665c) {
        Fragment fragmentM15769k = c3665c.m15769k();
        if (m15783c(fragmentM15769k.mWho)) {
            return;
        }
        this.f14518b.put(fragmentM15769k.mWho, c3665c);
        if (fragmentM15769k.mRetainInstanceChangedWhileDetached) {
            if (fragmentM15769k.mRetainInstance) {
                this.f14520d.m16155f(fragmentM15769k);
            } else {
                this.f14520d.m16163p(fragmentM15769k);
            }
            fragmentM15769k.mRetainInstanceChangedWhileDetached = false;
        }
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentM15769k);
        }
    }

    /* JADX INFO: renamed from: s */
    void m15799s(C3665C c3665c) {
        Fragment fragmentM15769k = c3665c.m15769k();
        if (fragmentM15769k.mRetainInstance) {
            this.f14520d.m16163p(fragmentM15769k);
        }
        if (((C3665C) this.f14518b.put(fragmentM15769k.mWho, null)) != null && AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentM15769k);
        }
    }

    /* JADX INFO: renamed from: t */
    void m15800t() {
        Iterator it = this.f14517a.iterator();
        while (it.hasNext()) {
            C3665C c3665c = (C3665C) this.f14518b.get(((Fragment) it.next()).mWho);
            if (c3665c != null) {
                c3665c.m15770m();
            }
        }
        for (C3665C c3665c2 : this.f14518b.values()) {
            if (c3665c2 != null) {
                c3665c2.m15770m();
                Fragment fragmentM15769k = c3665c2.m15769k();
                if (fragmentM15769k.mRemoving && !fragmentM15769k.isInBackStack()) {
                    if (fragmentM15769k.mBeingSaved && !this.f14519c.containsKey(fragmentM15769k.mWho)) {
                        c3665c2.m15774r();
                    }
                    m15799s(c3665c2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    void m15801u(Fragment fragment) {
        synchronized (this.f14517a) {
            this.f14517a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: renamed from: v */
    void m15802v() {
        this.f14518b.clear();
    }

    /* JADX INFO: renamed from: w */
    void m15803w(List list) {
        this.f14517a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentM15786f = m15786f(str);
                if (fragmentM15786f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentM15786f);
                }
                m15781a(fragmentM15786f);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    void m15804x(ArrayList arrayList) {
        this.f14519c.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3664B c3664b = (C3664B) it.next();
            this.f14519c.put(c3664b.f14497b, c3664b);
        }
    }

    /* JADX INFO: renamed from: y */
    ArrayList m15805y() {
        ArrayList arrayList = new ArrayList(this.f14518b.size());
        for (C3665C c3665c : this.f14518b.values()) {
            if (c3665c != null) {
                Fragment fragmentM15769k = c3665c.m15769k();
                c3665c.m15774r();
                arrayList.add(fragmentM15769k.mWho);
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentM15769k + ": " + fragmentM15769k.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    ArrayList m15806z() {
        synchronized (this.f14517a) {
            try {
                if (this.f14517a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f14517a.size());
                for (Fragment fragment : this.f14517a) {
                    arrayList.add(fragment.mWho);
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
