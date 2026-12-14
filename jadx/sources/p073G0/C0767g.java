package p073G0;

import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.AbstractC3962v;
import androidx.work.AbstractC3965y;
import androidx.work.EnumC3928g;
import androidx.work.InterfaceC3956p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p169O0.RunnableC1764b;

/* JADX INFO: renamed from: G0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0767g extends AbstractC3962v {

    /* JADX INFO: renamed from: j */
    private static final String f2469j = AbstractC3953m.m17986f("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    private final C0769i f2470a;

    /* JADX INFO: renamed from: b */
    private final String f2471b;

    /* JADX INFO: renamed from: c */
    private final EnumC3928g f2472c;

    /* JADX INFO: renamed from: d */
    private final List f2473d;

    /* JADX INFO: renamed from: e */
    private final List f2474e;

    /* JADX INFO: renamed from: f */
    private final List f2475f;

    /* JADX INFO: renamed from: g */
    private final List f2476g;

    /* JADX INFO: renamed from: h */
    private boolean f2477h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3956p f2478i;

    public C0767g(C0769i c0769i, List list) {
        this(c0769i, null, EnumC3928g.KEEP, list, null);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m3022i(C0767g c0767g, Set set) {
        set.addAll(c0767g.m3026c());
        Set setM3023l = m3023l(c0767g);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setM3023l.contains((String) it.next())) {
                return true;
            }
        }
        List listM3028e = c0767g.m3028e();
        if (listM3028e != null && !listM3028e.isEmpty()) {
            Iterator it2 = listM3028e.iterator();
            while (it2.hasNext()) {
                if (m3022i((C0767g) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(c0767g.m3026c());
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static Set m3023l(C0767g c0767g) {
        HashSet hashSet = new HashSet();
        List listM3028e = c0767g.m3028e();
        if (listM3028e != null && !listM3028e.isEmpty()) {
            Iterator it = listM3028e.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((C0767g) it.next()).m3026c());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC3956p m3024a() {
        if (this.f2477h) {
            AbstractC3953m.m17984c().mo17991h(f2469j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f2474e)), new Throwable[0]);
        } else {
            RunnableC1764b runnableC1764b = new RunnableC1764b(this);
            this.f2470a.m3059t().mo7360b(runnableC1764b);
            this.f2478i = runnableC1764b.m6988d();
        }
        return this.f2478i;
    }

    /* JADX INFO: renamed from: b */
    public EnumC3928g m3025b() {
        return this.f2472c;
    }

    /* JADX INFO: renamed from: c */
    public List m3026c() {
        return this.f2474e;
    }

    /* JADX INFO: renamed from: d */
    public String m3027d() {
        return this.f2471b;
    }

    /* JADX INFO: renamed from: e */
    public List m3028e() {
        return this.f2476g;
    }

    /* JADX INFO: renamed from: f */
    public List m3029f() {
        return this.f2473d;
    }

    /* JADX INFO: renamed from: g */
    public C0769i m3030g() {
        return this.f2470a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m3031h() {
        return m3022i(this, new HashSet());
    }

    /* JADX INFO: renamed from: j */
    public boolean m3032j() {
        return this.f2477h;
    }

    /* JADX INFO: renamed from: k */
    public void m3033k() {
        this.f2477h = true;
    }

    public C0767g(C0769i c0769i, String str, EnumC3928g enumC3928g, List list) {
        this(c0769i, str, enumC3928g, list, null);
    }

    public C0767g(C0769i c0769i, String str, EnumC3928g enumC3928g, List list, List list2) {
        this.f2470a = c0769i;
        this.f2471b = str;
        this.f2472c = enumC3928g;
        this.f2473d = list;
        this.f2476g = list2;
        this.f2474e = new ArrayList(list.size());
        this.f2475f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f2475f.addAll(((C0767g) it.next()).f2475f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String strM18005a = ((AbstractC3965y) list.get(i10)).m18005a();
            this.f2474e.add(strM18005a);
            this.f2475f.add(strM18005a);
        }
    }
}
