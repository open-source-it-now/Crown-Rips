package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.jvm.internal.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8013I {

    /* JADX INFO: renamed from: a */
    private final ArrayList f30728a;

    public C8013I(int i10) {
        this.f30728a = new ArrayList(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m34612a(Object obj) {
        this.f30728a.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m34613b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList arrayList = this.f30728a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f30728a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f30728a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f30728a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f30728a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: c */
    public int m34614c() {
        return this.f30728a.size();
    }

    /* JADX INFO: renamed from: d */
    public Object[] m34615d(Object[] objArr) {
        return this.f30728a.toArray(objArr);
    }
}
