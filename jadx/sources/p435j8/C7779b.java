package p435j8;

import java.util.HashMap;

/* JADX INFO: renamed from: j8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7779b {

    /* JADX INFO: renamed from: a */
    private final Object f30109a = new Object();

    /* JADX INFO: renamed from: b */
    private final HashMap f30110b = new HashMap();

    /* JADX INFO: renamed from: a */
    public Object m33824a(Object obj) {
        Object obj2;
        synchronized (this.f30109a) {
            obj2 = this.f30110b.get(obj);
        }
        return obj2;
    }

    /* JADX INFO: renamed from: b */
    public Object m33825b(Object obj, Object obj2) {
        Object objPut;
        synchronized (this.f30109a) {
            objPut = this.f30110b.put(obj, obj2);
        }
        return objPut;
    }

    /* JADX INFO: renamed from: c */
    public Object m33826c(Object obj) {
        Object objRemove;
        synchronized (this.f30109a) {
            objRemove = this.f30110b.remove(obj);
        }
        return objRemove;
    }
}
