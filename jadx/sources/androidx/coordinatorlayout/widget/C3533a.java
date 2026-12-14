package androidx.coordinatorlayout.widget;

import androidx.collection.C3503q;
import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p144M.InterfaceC1453d;

/* JADX INFO: renamed from: androidx.coordinatorlayout.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3533a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1453d f13865a = new Pools$SimplePool(10);

    /* JADX INFO: renamed from: b */
    private final C3503q f13866b = new C3503q();

    /* JADX INFO: renamed from: c */
    private final ArrayList f13867c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final HashSet f13868d = new HashSet();

    /* JADX INFO: renamed from: e */
    private void m14424e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f13866b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                m14424e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: f */
    private ArrayList m14425f() {
        ArrayList arrayList = (ArrayList) this.f13865a.mo4847b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: j */
    private void m14426j(ArrayList arrayList) {
        arrayList.clear();
        this.f13865a.mo4846a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m14427a(Object obj, Object obj2) {
        if (!this.f13866b.containsKey(obj) || !this.f13866b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListM14425f = (ArrayList) this.f13866b.get(obj);
        if (arrayListM14425f == null) {
            arrayListM14425f = m14425f();
            this.f13866b.put(obj, arrayListM14425f);
        }
        arrayListM14425f.add(obj2);
    }

    /* JADX INFO: renamed from: b */
    public void m14428b(Object obj) {
        if (this.f13866b.containsKey(obj)) {
            return;
        }
        this.f13866b.put(obj, null);
    }

    /* JADX INFO: renamed from: c */
    public void m14429c() {
        int size = this.f13866b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f13866b.m14200k(i10);
            if (arrayList != null) {
                m14426j(arrayList);
            }
        }
        this.f13866b.clear();
    }

    /* JADX INFO: renamed from: d */
    public boolean m14430d(Object obj) {
        return this.f13866b.containsKey(obj);
    }

    /* JADX INFO: renamed from: g */
    public List m14431g(Object obj) {
        int size = this.f13866b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f13866b.m14200k(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f13866b.m14196g(i10));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public ArrayList m14432h() {
        this.f13867c.clear();
        this.f13868d.clear();
        int size = this.f13866b.size();
        for (int i10 = 0; i10 < size; i10++) {
            m14424e(this.f13866b.m14196g(i10), this.f13867c, this.f13868d);
        }
        return this.f13867c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m14433i(Object obj) {
        int size = this.f13866b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f13866b.m14200k(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
