package p464m;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: m.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8243a extends C8244b {

    /* JADX INFO: renamed from: e */
    private final HashMap f31196e = new HashMap();

    @Override // p464m.C8244b
    /* JADX INFO: renamed from: b */
    protected C8244b.c mo35286b(Object obj) {
        return (C8244b.c) this.f31196e.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f31196e.containsKey(obj);
    }

    @Override // p464m.C8244b
    /* JADX INFO: renamed from: g */
    public Object mo35287g(Object obj, Object obj2) {
        C8244b.c cVarMo35286b = mo35286b(obj);
        if (cVarMo35286b != null) {
            return cVarMo35286b.f31202b;
        }
        this.f31196e.put(obj, m35293f(obj, obj2));
        return null;
    }

    @Override // p464m.C8244b
    /* JADX INFO: renamed from: i */
    public Object mo35288i(Object obj) {
        Object objMo35288i = super.mo35288i(obj);
        this.f31196e.remove(obj);
        return objMo35288i;
    }

    /* JADX INFO: renamed from: k */
    public Map.Entry m35289k(Object obj) {
        if (contains(obj)) {
            return ((C8244b.c) this.f31196e.get(obj)).f31204d;
        }
        return null;
    }
}
