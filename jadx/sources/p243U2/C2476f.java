package p243U2;

import android.util.SparseArray;
import java.util.LinkedList;

/* JADX INFO: renamed from: U2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2476f {

    /* JADX INFO: renamed from: a */
    protected final SparseArray f8706a = new SparseArray();

    /* JADX INFO: renamed from: b */
    a f8707b;

    /* JADX INFO: renamed from: c */
    a f8708c;

    /* JADX INFO: renamed from: U2.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        a f8709a;

        /* JADX INFO: renamed from: b */
        int f8710b;

        /* JADX INFO: renamed from: c */
        LinkedList f8711c;

        /* JADX INFO: renamed from: d */
        a f8712d;

        public String toString() {
            return "LinkedEntry(key: " + this.f8710b + ")";
        }

        private a(a aVar, int i10, LinkedList linkedList, a aVar2) {
            this.f8709a = aVar;
            this.f8710b = i10;
            this.f8711c = linkedList;
            this.f8712d = aVar2;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m9554b(a aVar) {
        if (aVar == null || !aVar.f8711c.isEmpty()) {
            return;
        }
        m9556d(aVar);
        this.f8706a.remove(aVar.f8710b);
    }

    /* JADX INFO: renamed from: c */
    private void m9555c(a aVar) {
        if (this.f8707b == aVar) {
            return;
        }
        m9556d(aVar);
        a aVar2 = this.f8707b;
        if (aVar2 == null) {
            this.f8707b = aVar;
            this.f8708c = aVar;
        } else {
            aVar.f8712d = aVar2;
            aVar2.f8709a = aVar;
            this.f8707b = aVar;
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m9556d(a aVar) {
        try {
            a aVar2 = aVar.f8709a;
            a aVar3 = aVar.f8712d;
            if (aVar2 != null) {
                aVar2.f8712d = aVar3;
            }
            if (aVar3 != null) {
                aVar3.f8709a = aVar2;
            }
            aVar.f8709a = null;
            aVar.f8712d = null;
            if (aVar == this.f8707b) {
                this.f8707b = aVar3;
            }
            if (aVar == this.f8708c) {
                this.f8708c = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized Object m9557a(int i10) {
        a aVar = (a) this.f8706a.get(i10);
        if (aVar == null) {
            return null;
        }
        Object objPollFirst = aVar.f8711c.pollFirst();
        m9555c(aVar);
        return objPollFirst;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m9558e(int i10, Object obj) {
        try {
            a aVar = (a) this.f8706a.get(i10);
            if (aVar == null) {
                a aVar2 = new a(null, i10, new LinkedList(), null);
                this.f8706a.put(i10, aVar2);
                aVar = aVar2;
            }
            aVar.f8711c.addLast(obj);
            m9555c(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized Object m9559f() {
        a aVar = this.f8708c;
        if (aVar == null) {
            return null;
        }
        Object objPollLast = aVar.f8711c.pollLast();
        m9554b(aVar);
        return objPollLast;
    }
}
