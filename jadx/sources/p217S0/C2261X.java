package p217S0;

import android.support.v4.media.session.AbstractC3267b;
import androidx.collection.C3488b;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p144M.C1452c;
import p378f1.C6411i;

/* JADX INFO: renamed from: S0.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2261X {

    /* JADX INFO: renamed from: a */
    private boolean f7709a = false;

    /* JADX INFO: renamed from: b */
    private final Set f7710b = new C3488b();

    /* JADX INFO: renamed from: c */
    private final Map f7711c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Comparator f7712d = new a();

    /* JADX INFO: renamed from: S0.X$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1452c c1452c, C1452c c1452c2) {
            float fFloatValue = ((Float) c1452c.f4708b).floatValue();
            float fFloatValue2 = ((Float) c1452c2.f4708b).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8831a(String str, float f10) {
        if (this.f7709a) {
            C6411i c6411i = (C6411i) this.f7711c.get(str);
            if (c6411i == null) {
                c6411i = new C6411i();
                this.f7711c.put(str, c6411i);
            }
            c6411i.m27335a(f10);
            if (str.equals("__container")) {
                Iterator it = this.f7710b.iterator();
                if (it.hasNext()) {
                    AbstractC3267b.m12643a(it.next());
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m8832b(boolean z10) {
        this.f7709a = z10;
    }
}
