package com.facebook.react.views.scroll;

import android.graphics.Rect;
import com.google.android.gms.actions.SearchIntents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC8025g;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p623y8.InterfaceC9410b;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4920d implements Collection, InterfaceC9410b {

    /* JADX INFO: renamed from: a */
    private final boolean f19506a;

    /* JADX INFO: renamed from: b */
    private C4919c f19507b;

    /* JADX INFO: renamed from: c */
    private final Map f19508c = new LinkedHashMap();

    public C4920d(boolean z10) {
        this.f19506a = z10;
    }

    /* JADX INFO: renamed from: A */
    private final void m21376A(C4919c c4919c) {
        c4919c.m21370g(Math.max(m21383n(c4919c.m21366c()), m21383n(c4919c.m21368e())) + 1);
    }

    /* JADX INFO: renamed from: C */
    private final void m21377C(C4919c c4919c) {
        int iM21360a = c4919c.m21365b().m21360a();
        C4919c c4919cM21366c = c4919c.m21366c();
        int iM21367d = c4919cM21366c != null ? c4919cM21366c.m21367d() : Integer.MIN_VALUE;
        C4919c c4919cM21368e = c4919c.m21368e();
        c4919c.m21373j(Math.max(iM21360a, Math.max(iM21367d, c4919cM21368e != null ? c4919cM21368e.m21367d() : Integer.MIN_VALUE)));
    }

    /* JADX INFO: renamed from: d */
    private final C4919c m21378d(C4919c c4919c) {
        m21376A(c4919c);
        m21377C(c4919c);
        int iM21379e = m21379e(c4919c);
        if (iM21379e > 1) {
            if (m21379e(c4919c.m21366c()) < 0) {
                C4919c c4919cM21366c = c4919c.m21366c();
                if (c4919cM21366c == null) {
                    throw new IllegalArgumentException("[IntervalTree] node.left must not be null when performing left rotation around it");
                }
                c4919c.m21372i(m21389y(c4919cM21366c));
            }
            return m21390z(c4919c);
        }
        if (iM21379e >= -1) {
            return c4919c;
        }
        if (m21379e(c4919c.m21368e()) > 0) {
            C4919c c4919cM21368e = c4919c.m21368e();
            if (c4919cM21368e == null) {
                throw new IllegalArgumentException("[IntervalTree] node.right must not be null when performing right rotation around it");
            }
            c4919c.m21374k(m21390z(c4919cM21368e));
        }
        return m21389y(c4919c);
    }

    /* JADX INFO: renamed from: e */
    private final int m21379e(C4919c c4919c) {
        if (c4919c == null) {
            return 0;
        }
        return m21383n(c4919c.m21366c()) - m21383n(c4919c.m21368e());
    }

    /* JADX INFO: renamed from: f */
    private final int m21380f(C4918b c4918b, C4918b c4918b2) {
        if (c4918b.m21362c() != c4918b2.m21362c()) {
            return Intrinsics.m34621f(c4918b.m21362c(), c4918b2.m21362c());
        }
        return c4918b.m21360a() != c4918b2.m21360a() ? Intrinsics.m34621f(c4918b.m21360a(), c4918b2.m21360a()) : c4918b.m21361b().compareTo(c4918b2.m21361b());
    }

    /* JADX INFO: renamed from: i */
    private final C4919c m21381i(C4919c c4919c, C4919c c4919c2) {
        if (c4919c == null) {
            return null;
        }
        if (m21380f(c4919c2.m21365b(), c4919c.m21365b()) < 0) {
            c4919c.m21372i(m21381i(c4919c.m21366c(), c4919c2));
        } else if (m21380f(c4919c2.m21365b(), c4919c.m21365b()) > 0) {
            c4919c.m21374k(m21381i(c4919c.m21368e(), c4919c2));
        } else if (c4919c.m21366c() == null) {
            c4919c = c4919c.m21368e();
        } else if (c4919c.m21368e() == null) {
            c4919c = c4919c.m21366c();
        } else {
            C4919c c4919cM21368e = c4919c.m21368e();
            if (c4919cM21368e == null) {
                throw new IllegalArgumentException("[IntervalTree] node.right must not be null when finding node's successor");
            }
            C4919c c4919cM21382k = m21382k(c4919cM21368e);
            c4919c.m21375l(c4919cM21382k.m21369f());
            c4919c.m21371h(c4919cM21382k.m21365b());
            c4919c.m21374k(m21381i(c4919c.m21368e(), c4919cM21382k));
        }
        if (c4919c == null) {
            return null;
        }
        return m21378d(c4919c);
    }

    /* JADX INFO: renamed from: k */
    private final C4919c m21382k(C4919c c4919c) {
        C4919c c4919cM21382k;
        C4919c c4919cM21366c = c4919c.m21366c();
        return (c4919cM21366c == null || (c4919cM21382k = m21382k(c4919cM21366c)) == null) ? c4919c : c4919cM21382k;
    }

    /* JADX INFO: renamed from: n */
    private final int m21383n(C4919c c4919c) {
        if (c4919c != null) {
            return c4919c.m21364a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    private final void m21384q(C4919c c4919c, List list) {
        if (c4919c == null) {
            return;
        }
        m21384q(c4919c.m21366c(), list);
        list.add(c4919c.m21369f());
        m21384q(c4919c.m21368e(), list);
    }

    /* JADX INFO: renamed from: r */
    private final C4919c m21385r(C4919c c4919c, C4919c c4919c2) {
        if (c4919c == null) {
            return c4919c2;
        }
        if (m21380f(c4919c2.m21365b(), c4919c.m21365b()) < 0) {
            c4919c.m21372i(m21385r(c4919c.m21366c(), c4919c2));
        } else {
            c4919c.m21374k(m21385r(c4919c.m21368e(), c4919c2));
        }
        return m21378d(c4919c);
    }

    /* JADX INFO: renamed from: t */
    private final void m21386t(C4919c c4919c, C4918b c4918b, Set set) {
        InterfaceC4934r interfaceC4934rM21369f;
        InterfaceC4934r interfaceC4934rM21369f2;
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            String str = "VirtualViewContainerStateExperimental:queryHelper";
            Rect containerRelativeRect = null;
            String virtualViewID = (c4919c == null || (interfaceC4934rM21369f2 = c4919c.m21369f()) == null) ? null : interfaceC4934rM21369f2.getVirtualViewID();
            if (c4919c != null && (interfaceC4934rM21369f = c4919c.m21369f()) != null) {
                containerRelativeRect = interfaceC4934rM21369f.getContainerRelativeRect();
            }
            AbstractC1026a.m3951b(str, "Check node (" + virtualViewID + ", " + containerRelativeRect + ") against interval(" + c4918b.m21362c() + ", " + c4918b.m21360a() + ")");
        }
        if (c4919c == null || c4919c.m21367d() <= c4918b.m21362c()) {
            return;
        }
        m21386t(c4919c.m21366c(), c4918b, set);
        if (c4919c.m21365b().m21363d(c4918b)) {
            set.add(c4919c.m21369f().getVirtualViewID());
        }
        if (c4919c.m21365b().m21362c() < c4918b.m21360a()) {
            m21386t(c4919c.m21368e(), c4918b, set);
        }
    }

    /* JADX INFO: renamed from: u */
    private final C4918b m21387u(Rect rect, String str) {
        if (this.f19506a) {
            int i10 = rect.left;
            int i11 = rect.right;
            if (str == null) {
                str = "";
            }
            return new C4918b(i10, i11, str);
        }
        int i12 = rect.top;
        int i13 = rect.bottom;
        if (str == null) {
            str = "";
        }
        return new C4918b(i12, i13, str);
    }

    /* JADX INFO: renamed from: w */
    static /* synthetic */ C4918b m21388w(C4920d c4920d, Rect rect, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        return c4920d.m21387u(rect, str);
    }

    /* JADX INFO: renamed from: y */
    private final C4919c m21389y(C4919c c4919c) {
        C4919c c4919cM21368e = c4919c.m21368e();
        if (c4919cM21368e == null) {
            throw new IllegalArgumentException("[IntervalTree] AVL node's right must not be null when rotating left.");
        }
        C4919c c4919cM21366c = c4919cM21368e.m21366c();
        c4919cM21368e.m21372i(c4919c);
        c4919c.m21374k(c4919cM21366c);
        m21376A(c4919c);
        m21377C(c4919c);
        m21376A(c4919cM21368e);
        m21377C(c4919cM21368e);
        return c4919cM21368e;
    }

    /* JADX INFO: renamed from: z */
    private final C4919c m21390z(C4919c c4919c) {
        C4919c c4919cM21366c = c4919c.m21366c();
        if (c4919cM21366c == null) {
            throw new IllegalArgumentException("[IntervalTree] AVL node's left must not be null when rotating right.");
        }
        C4919c c4919cM21368e = c4919cM21366c.m21368e();
        c4919cM21366c.m21374k(c4919c);
        c4919c.m21372i(c4919cM21368e);
        m21376A(c4919c);
        m21377C(c4919c);
        m21376A(c4919cM21366c);
        m21377C(c4919cM21366c);
        return c4919cM21366c;
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(InterfaceC4934r element) {
        boolean z10;
        Intrinsics.checkNotNullParameter(element, "element");
        String virtualViewID = element.getVirtualViewID();
        C4919c c4919c = (C4919c) this.f19508c.get(virtualViewID);
        if (c4919c != null) {
            this.f19507b = m21381i(this.f19507b, c4919c);
            z10 = false;
        } else {
            z10 = true;
        }
        C4919c c4919c2 = new C4919c(m21387u(element.getContainerRelativeRect(), virtualViewID), element, 0, 0, null, null, 60, null);
        this.f19507b = m21385r(this.f19507b, c4919c2);
        this.f19508c.put(virtualViewID, c4919c2);
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:IntervalTree: add", "New VirtualView: (" + element.getVirtualViewID() + ", " + element.getContainerRelativeRect() + "). Node interval " + c4919c2.m21365b().m21361b());
        }
        return z10;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (add((InterfaceC4934r) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection
    public void clear() {
        this.f19507b = null;
        this.f19508c.clear();
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC4934r) {
            return m21392g((InterfaceC4934r) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains((InterfaceC4934r) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m21392g(InterfaceC4934r element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f19508c.containsKey(element.getVirtualViewID());
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        m21384q(this.f19507b, arrayList);
        return arrayList.iterator();
    }

    /* JADX INFO: renamed from: l */
    public int m21393l() {
        return this.f19508c.size();
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC4934r m21394m(String virtualViewID) {
        Intrinsics.checkNotNullParameter(virtualViewID, "virtualViewID");
        C4919c c4919c = (C4919c) this.f19508c.get(virtualViewID);
        if (c4919c != null) {
            return c4919c.m21369f();
        }
        return null;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC4934r) {
            return m21396x((InterfaceC4934r) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (remove((InterfaceC4934r) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new Error("IntervalTree does not support retainAll yet");
    }

    /* JADX INFO: renamed from: s */
    public final Set m21395s(Rect queryRect) {
        Intrinsics.checkNotNullParameter(queryRect, "queryRect");
        C4918b c4918bM21388w = m21388w(this, queryRect, null, 2, null);
        HashSet hashSet = new HashSet();
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:" + SearchIntents.EXTRA_QUERY, "Querying tree for rect " + queryRect);
        }
        m21386t(this.f19507b, c4918bM21388w, hashSet);
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:" + SearchIntents.EXTRA_QUERY, "Query results: " + hashSet);
        }
        return hashSet;
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m21393l();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC8025g.m34669a(this);
    }

    /* JADX INFO: renamed from: x */
    public boolean m21396x(InterfaceC4934r element) {
        Intrinsics.checkNotNullParameter(element, "element");
        C4919c c4919c = (C4919c) this.f19508c.get(element.getVirtualViewID());
        if (c4919c == null) {
            return false;
        }
        this.f19507b = m21381i(this.f19507b, c4919c);
        this.f19508c.remove(element.getVirtualViewID());
        return true;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return AbstractC8025g.m34670b(this, array);
    }
}
