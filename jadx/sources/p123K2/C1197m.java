package p123K2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p098I1.InterfaceC0925l;

/* JADX INFO: renamed from: K2.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1197m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1184D f3860a;

    /* JADX INFO: renamed from: b */
    private final LinkedHashMap f3861b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private int f3862c = 0;

    public C1197m(InterfaceC1184D interfaceC1184D) {
        this.f3860a = interfaceC1184D;
    }

    /* JADX INFO: renamed from: g */
    private int m4466g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return this.f3860a.mo4434a(obj);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m4467a(Object obj) {
        return this.f3861b.containsKey(obj);
    }

    /* JADX INFO: renamed from: b */
    public synchronized Object m4468b(Object obj) {
        return this.f3861b.get(obj);
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m4469c() {
        return this.f3861b.size();
    }

    /* JADX INFO: renamed from: d */
    public synchronized Object m4470d() {
        return this.f3861b.isEmpty() ? null : this.f3861b.keySet().iterator().next();
    }

    /* JADX INFO: renamed from: e */
    public synchronized ArrayList m4471e(InterfaceC0925l interfaceC0925l) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f3861b.entrySet().size());
            for (Map.Entry entry : this.f3861b.entrySet()) {
                if (interfaceC0925l == null || interfaceC0925l.apply(entry.getKey())) {
                    arrayList.add(entry);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m4472f() {
        return this.f3862c;
    }

    /* JADX INFO: renamed from: h */
    public synchronized Object m4473h(Object obj, Object obj2) {
        Object objRemove;
        objRemove = this.f3861b.remove(obj);
        this.f3862c -= m4466g(objRemove);
        this.f3861b.put(obj, obj2);
        this.f3862c += m4466g(obj2);
        return objRemove;
    }

    /* JADX INFO: renamed from: i */
    public synchronized Object m4474i(Object obj) {
        Object objRemove;
        objRemove = this.f3861b.remove(obj);
        this.f3862c -= m4466g(objRemove);
        return objRemove;
    }

    /* JADX INFO: renamed from: j */
    public synchronized ArrayList m4475j(InterfaceC0925l interfaceC0925l) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f3861b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (interfaceC0925l == null || interfaceC0925l.apply(entry.getKey())) {
                    arrayList.add(entry.getValue());
                    this.f3862c -= m4466g(entry.getValue());
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m4476k() {
        if (this.f3861b.isEmpty()) {
            this.f3862c = 0;
        }
    }
}
