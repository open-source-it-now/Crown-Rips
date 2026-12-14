package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3267b;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC3303o;
import androidx.activity.InterfaceC3305q;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.AbstractC3314c;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.C3312a;
import androidx.activity.result.C3316e;
import androidx.activity.result.InterfaceC3313b;
import androidx.activity.result.InterfaceC3315d;
import androidx.core.app.C3543g;
import androidx.core.app.C3554r;
import androidx.core.app.InterfaceC3551o;
import androidx.core.app.InterfaceC3552p;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.C3727I;
import androidx.lifecycle.InterfaceC3728J;
import androidx.lifecycle.InterfaceC3752m;
import androidx.savedstate.C3874a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p144M.InterfaceC1450a;
import p156N.InterfaceC1662u;
import p156N.InterfaceC1672z;
import p362e.AbstractC6087a;
import p362e.C6088b;
import p362e.C6089c;
import p377f0.AbstractC6401b;
import p390g0.C6631c;
import p552t0.InterfaceC9022d;
import p627z.InterfaceC9473d;
import p627z.InterfaceC9474e;

/* JADX INFO: renamed from: androidx.fragment.app.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3714w {

    /* JADX INFO: renamed from: S */
    private static boolean f14759S = false;

    /* JADX INFO: renamed from: D */
    private AbstractC3314c f14763D;

    /* JADX INFO: renamed from: E */
    private AbstractC3314c f14764E;

    /* JADX INFO: renamed from: F */
    private AbstractC3314c f14765F;

    /* JADX INFO: renamed from: H */
    private boolean f14767H;

    /* JADX INFO: renamed from: I */
    private boolean f14768I;

    /* JADX INFO: renamed from: J */
    private boolean f14769J;

    /* JADX INFO: renamed from: K */
    private boolean f14770K;

    /* JADX INFO: renamed from: L */
    private boolean f14771L;

    /* JADX INFO: renamed from: M */
    private ArrayList f14772M;

    /* JADX INFO: renamed from: N */
    private ArrayList f14773N;

    /* JADX INFO: renamed from: O */
    private ArrayList f14774O;

    /* JADX INFO: renamed from: P */
    private C3717z f14775P;

    /* JADX INFO: renamed from: Q */
    private C6631c.c f14776Q;

    /* JADX INFO: renamed from: b */
    private boolean f14779b;

    /* JADX INFO: renamed from: d */
    ArrayList f14781d;

    /* JADX INFO: renamed from: e */
    private ArrayList f14782e;

    /* JADX INFO: renamed from: g */
    private OnBackPressedDispatcher f14784g;

    /* JADX INFO: renamed from: m */
    private ArrayList f14790m;

    /* JADX INFO: renamed from: v */
    private AbstractC3706o f14799v;

    /* JADX INFO: renamed from: w */
    private AbstractC3703l f14800w;

    /* JADX INFO: renamed from: x */
    private Fragment f14801x;

    /* JADX INFO: renamed from: y */
    Fragment f14802y;

    /* JADX INFO: renamed from: a */
    private final ArrayList f14778a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final C3666D f14780c = new C3666D();

    /* JADX INFO: renamed from: f */
    private final LayoutInflaterFactory2C3707p f14783f = new LayoutInflaterFactory2C3707p(this);

    /* JADX INFO: renamed from: h */
    private final AbstractC3303o f14785h = new b(false);

    /* JADX INFO: renamed from: i */
    private final AtomicInteger f14786i = new AtomicInteger();

    /* JADX INFO: renamed from: j */
    private final Map f14787j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k */
    private final Map f14788k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l */
    private final Map f14789l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n */
    private final C3708q f14791n = new C3708q(this);

    /* JADX INFO: renamed from: o */
    private final CopyOnWriteArrayList f14792o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    private final InterfaceC1450a f14793p = new InterfaceC1450a() { // from class: androidx.fragment.app.r
        @Override // p144M.InterfaceC1450a
        public final void accept(Object obj) {
            AbstractC3714w.m16019e(this.f14754a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q */
    private final InterfaceC1450a f14794q = new InterfaceC1450a() { // from class: androidx.fragment.app.s
        @Override // p144M.InterfaceC1450a
        public final void accept(Object obj) {
            AbstractC3714w.m16012a(this.f14755a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r */
    private final InterfaceC1450a f14795r = new InterfaceC1450a() { // from class: androidx.fragment.app.t
        @Override // p144M.InterfaceC1450a
        public final void accept(Object obj) {
            AbstractC3714w.m16017d(this.f14756a, (C3543g) obj);
        }
    };

    /* JADX INFO: renamed from: s */
    private final InterfaceC1450a f14796s = new InterfaceC1450a() { // from class: androidx.fragment.app.u
        @Override // p144M.InterfaceC1450a
        public final void accept(Object obj) {
            AbstractC3714w.m16016c(this.f14757a, (C3554r) obj);
        }
    };

    /* JADX INFO: renamed from: t */
    private final InterfaceC1672z f14797t = new c();

    /* JADX INFO: renamed from: u */
    int f14798u = -1;

    /* JADX INFO: renamed from: z */
    private AbstractC3705n f14803z = null;

    /* JADX INFO: renamed from: A */
    private AbstractC3705n f14760A = new d();

    /* JADX INFO: renamed from: B */
    private InterfaceC3690L f14761B = null;

    /* JADX INFO: renamed from: C */
    private InterfaceC3690L f14762C = new e();

    /* JADX INFO: renamed from: G */
    ArrayDeque f14766G = new ArrayDeque();

    /* JADX INFO: renamed from: R */
    private Runnable f14777R = new f();

    /* JADX INFO: renamed from: androidx.fragment.app.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC3313b {
        a() {
        }

        @Override // androidx.activity.result.InterfaceC3313b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo11081a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            l lVar = (l) AbstractC3714w.this.f14766G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVar.f14814a;
            int i11 = lVar.f14815b;
            Fragment fragmentM15789i = AbstractC3714w.this.f14780c.m15789i(str);
            if (fragmentM15789i != null) {
                fragmentM15789i.onRequestPermissionsResult(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC3303o {
        b(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.AbstractC3303o
        /* JADX INFO: renamed from: d */
        public void mo12703d() {
            AbstractC3714w.this.m16051E0();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC1672z {
        c() {
        }

        @Override // p156N.InterfaceC1672z
        /* JADX INFO: renamed from: a */
        public boolean mo6481a(MenuItem menuItem) {
            return AbstractC3714w.this.m16060K(menuItem);
        }

        @Override // p156N.InterfaceC1672z
        /* JADX INFO: renamed from: b */
        public void mo6482b(Menu menu) {
            AbstractC3714w.this.m16061L(menu);
        }

        @Override // p156N.InterfaceC1672z
        /* JADX INFO: renamed from: c */
        public void mo6483c(Menu menu, MenuInflater menuInflater) {
            AbstractC3714w.this.m16048D(menu, menuInflater);
        }

        @Override // p156N.InterfaceC1672z
        /* JADX INFO: renamed from: d */
        public void mo6484d(Menu menu) {
            AbstractC3714w.this.m16068P(menu);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC3705n {
        d() {
        }

        @Override // androidx.fragment.app.AbstractC3705n
        /* JADX INFO: renamed from: a */
        public Fragment mo15982a(ClassLoader classLoader, String str) {
            return AbstractC3714w.this.m16118v0().m15964b(AbstractC3714w.this.m16118v0().m15984f(), str, null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements InterfaceC3690L {
        e() {
        }

        @Override // androidx.fragment.app.InterfaceC3690L
        /* JADX INFO: renamed from: a */
        public AbstractC3689K mo15908a(ViewGroup viewGroup) {
            return new C3695d(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3714w.this.m16087b0(true);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g implements InterfaceC3663A {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Fragment f14810a;

        g(Fragment fragment) {
            this.f14810a = fragment;
        }

        @Override // androidx.fragment.app.InterfaceC3663A
        /* JADX INFO: renamed from: a */
        public void mo15753a(AbstractC3714w abstractC3714w, Fragment fragment) {
            this.f14810a.onAttachFragment(fragment);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h implements InterfaceC3313b {
        h() {
        }

        @Override // androidx.activity.result.InterfaceC3313b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo11081a(C3312a c3312a) {
            l lVar = (l) AbstractC3714w.this.f14766G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVar.f14814a;
            int i10 = lVar.f14815b;
            Fragment fragmentM15789i = AbstractC3714w.this.f14780c.m15789i(str);
            if (fragmentM15789i != null) {
                fragmentM15789i.onActivityResult(i10, c3312a.m12729b(), c3312a.m12728a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i implements InterfaceC3313b {
        i() {
        }

        @Override // androidx.activity.result.InterfaceC3313b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo11081a(C3312a c3312a) {
            l lVar = (l) AbstractC3714w.this.f14766G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVar.f14814a;
            int i10 = lVar.f14815b;
            Fragment fragmentM15789i = AbstractC3714w.this.f14780c.m15789i(str);
            if (fragmentM15789i != null) {
                fragmentM15789i.onActivityResult(i10, c3312a.m12729b(), c3312a.m12728a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class j extends AbstractC6087a {
        j() {
        }

        @Override // p362e.AbstractC6087a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo16130a(Context context, C3316e c3316e) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentM12733a = c3316e.m12733a();
            if (intentM12733a != null && (bundleExtra = intentM12733a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentM12733a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentM12733a.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    c3316e = new C3316e.a(c3316e.m12736d()).m12738b(null).m12739c(c3316e.m12735c(), c3316e.m12734b()).m12737a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c3316e);
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p362e.AbstractC6087a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C3312a mo16131c(int i10, Intent intent) {
            return new C3312a(i10, intent);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface m {
        /* JADX INFO: renamed from: a */
        boolean mo15909a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class n implements m {

        /* JADX INFO: renamed from: a */
        final String f14816a;

        /* JADX INFO: renamed from: b */
        final int f14817b;

        /* JADX INFO: renamed from: c */
        final int f14818c;

        n(String str, int i10, int i11) {
            this.f14816a = str;
            this.f14817b = i10;
            this.f14818c = i11;
        }

        @Override // androidx.fragment.app.AbstractC3714w.m
        /* JADX INFO: renamed from: a */
        public boolean mo15909a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = AbstractC3714w.this.f14802y;
            if (fragment == null || this.f14817b >= 0 || this.f14816a != null || !fragment.getChildFragmentManager().m16084Y0()) {
                return AbstractC3714w.this.m16088b1(arrayList, arrayList2, this.f14816a, this.f14817b, this.f14818c);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: C0 */
    static Fragment m16004C0(View view) {
        Object tag = view.getTag(AbstractC6401b.f24666a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public static boolean m16005I0(int i10) {
        return f14759S || Log.isLoggable("FragmentManager", i10);
    }

    /* JADX INFO: renamed from: J0 */
    private boolean m16006J0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m16114q();
    }

    /* JADX INFO: renamed from: K0 */
    private boolean m16007K0() {
        Fragment fragment = this.f14801x;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f14801x.getParentFragmentManager().m16007K0();
    }

    /* JADX INFO: renamed from: M */
    private void m16008M(Fragment fragment) {
        if (fragment == null || !fragment.equals(m16094g0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    /* JADX INFO: renamed from: T */
    private void m16009T(int i10) {
        try {
            this.f14779b = true;
            this.f14780c.m15784d(i10);
            m16076T0(i10, false);
            Iterator it = m16041u().iterator();
            while (it.hasNext()) {
                ((AbstractC3689K) it.next()).m15887j();
            }
            this.f14779b = false;
            m16087b0(true);
        } catch (Throwable th) {
            this.f14779b = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m16010W() {
        if (this.f14771L) {
            this.f14771L = false;
            m16034q1();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m16011Y() {
        Iterator it = m16041u().iterator();
        while (it.hasNext()) {
            ((AbstractC3689K) it.next()).m15887j();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m16012a(AbstractC3714w abstractC3714w, Integer num) {
        if (abstractC3714w.m16007K0() && num.intValue() == 80) {
            abstractC3714w.m16054G(false);
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m16013a0(boolean z10) {
        if (this.f14779b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f14799v == null) {
            if (!this.f14770K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f14799v.m15985g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            m16035r();
        }
        if (this.f14772M == null) {
            this.f14772M = new ArrayList();
            this.f14773N = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: a1 */
    private boolean m16014a1(String str, int i10, int i11) {
        m16087b0(false);
        m16013a0(true);
        Fragment fragment = this.f14802y;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().m16084Y0()) {
            return true;
        }
        boolean zM16088b1 = m16088b1(this.f14772M, this.f14773N, str, i10, i11);
        if (zM16088b1) {
            this.f14779b = true;
            try {
                m16021e1(this.f14772M, this.f14773N);
                m16037s();
            } catch (Throwable th) {
                m16037s();
                throw th;
            }
        }
        m16039s1();
        m16010W();
        this.f14780c.m15782b();
        return zM16088b1;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m16016c(AbstractC3714w abstractC3714w, C3554r c3554r) {
        if (abstractC3714w.m16007K0()) {
            abstractC3714w.m16066O(c3554r.m14611a(), false);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m16017d(AbstractC3714w abstractC3714w, C3543g c3543g) {
        if (abstractC3714w.m16007K0()) {
            abstractC3714w.m16056H(c3543g.m14482a(), false);
        }
    }

    /* JADX INFO: renamed from: d0 */
    private static void m16018d0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C3692a c3692a = (C3692a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                c3692a.m15910p(-1);
                c3692a.m15915u();
            } else {
                c3692a.m15910p(1);
                c3692a.m15914t();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m16019e(AbstractC3714w abstractC3714w, Configuration configuration) {
        if (abstractC3714w.m16007K0()) {
            abstractC3714w.m16043A(configuration, false);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m16020e0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        boolean z10 = ((C3692a) arrayList.get(i10)).f14538r;
        ArrayList arrayList3 = this.f14774O;
        if (arrayList3 == null) {
            this.f14774O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f14774O.addAll(this.f14780c.m15795o());
        Fragment fragmentM16126z0 = m16126z0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C3692a c3692a = (C3692a) arrayList.get(i12);
            fragmentM16126z0 = !((Boolean) arrayList2.get(i12)).booleanValue() ? c3692a.m15916v(this.f14774O, fragmentM16126z0) : c3692a.m15919y(this.f14774O, fragmentM16126z0);
            z11 = z11 || c3692a.f14529i;
        }
        this.f14774O.clear();
        if (!z10 && this.f14798u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator it = ((C3692a) arrayList.get(i13)).f14523c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = ((AbstractC3667E.a) it.next()).f14541b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f14780c.m15798r(m16119w(fragment));
                    }
                }
            }
        }
        m16018d0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
        for (int i14 = i10; i14 < i11; i14++) {
            C3692a c3692a2 = (C3692a) arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = c3692a2.f14523c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((AbstractC3667E.a) c3692a2.f14523c.get(size)).f14541b;
                    if (fragment2 != null) {
                        m16119w(fragment2).m15770m();
                    }
                }
            } else {
                Iterator it2 = c3692a2.f14523c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment3 = ((AbstractC3667E.a) it2.next()).f14541b;
                    if (fragment3 != null) {
                        m16119w(fragment3).m15770m();
                    }
                }
            }
        }
        m16076T0(this.f14798u, true);
        for (AbstractC3689K abstractC3689K : m16042v(arrayList, i10, i11)) {
            abstractC3689K.m15892r(zBooleanValue);
            abstractC3689K.m15891p();
            abstractC3689K.m15886g();
        }
        while (i10 < i11) {
            C3692a c3692a3 = (C3692a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue() && c3692a3.f14658v >= 0) {
                c3692a3.f14658v = -1;
            }
            c3692a3.m15918x();
            i10++;
        }
        if (z11) {
            m16024g1();
        }
    }

    /* JADX INFO: renamed from: e1 */
    private void m16021e1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((C3692a) arrayList.get(i10)).f14538r) {
                if (i11 != i10) {
                    m16020e0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((C3692a) arrayList.get(i11)).f14538r) {
                        i11++;
                    }
                }
                m16020e0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            m16020e0(arrayList, arrayList2, i11, size);
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m16024g1() {
        ArrayList arrayList = this.f14790m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        AbstractC3267b.m12643a(this.f14790m.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: h0 */
    private int m16026h0(String str, int i10, boolean z10) {
        ArrayList arrayList = this.f14781d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f14781d.size() - 1;
        }
        int size = this.f14781d.size() - 1;
        while (size >= 0) {
            C3692a c3692a = (C3692a) this.f14781d.get(size);
            if ((str != null && str.equals(c3692a.m15917w())) || (i10 >= 0 && i10 == c3692a.f14658v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f14781d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C3692a c3692a2 = (C3692a) this.f14781d.get(size - 1);
            if ((str == null || !str.equals(c3692a2.m15917w())) && (i10 < 0 || i10 != c3692a2.f14658v)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: i1 */
    static int m16027i1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    /* JADX INFO: renamed from: l0 */
    static AbstractC3714w m16028l0(View view) {
        AbstractActivityC3701j abstractActivityC3701j;
        Fragment fragmentM16029m0 = m16029m0(view);
        if (fragmentM16029m0 != null) {
            if (fragmentM16029m0.isAdded()) {
                return fragmentM16029m0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentM16029m0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                abstractActivityC3701j = null;
                break;
            }
            if (context instanceof AbstractActivityC3701j) {
                abstractActivityC3701j = (AbstractActivityC3701j) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (abstractActivityC3701j != null) {
            return abstractActivityC3701j.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: renamed from: m0 */
    private static Fragment m16029m0(View view) {
        while (view != null) {
            Fragment fragmentM16004C0 = m16004C0(view);
            if (fragmentM16004C0 != null) {
                return fragmentM16004C0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    private void m16030n0() {
        Iterator it = m16041u().iterator();
        while (it.hasNext()) {
            ((AbstractC3689K) it.next()).m15888k();
        }
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m16031o0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f14778a) {
            if (this.f14778a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f14778a.size();
                boolean zMo15909a = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zMo15909a |= ((m) this.f14778a.get(i10)).mo15909a(arrayList, arrayList2);
                }
                this.f14778a.clear();
                this.f14799v.m15985g().removeCallbacks(this.f14777R);
                return zMo15909a;
            } catch (Throwable th) {
                this.f14778a.clear();
                this.f14799v.m15985g().removeCallbacks(this.f14777R);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o1 */
    private void m16032o1(Fragment fragment) {
        ViewGroup viewGroupM16038s0 = m16038s0(fragment);
        if (viewGroupM16038s0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupM16038s0.getTag(AbstractC6401b.f24668c) == null) {
            viewGroupM16038s0.setTag(AbstractC6401b.f24668c, fragment);
        }
        ((Fragment) viewGroupM16038s0.getTag(AbstractC6401b.f24668c)).setPopDirection(fragment.getPopDirection());
    }

    /* JADX INFO: renamed from: q0 */
    private C3717z m16033q0(Fragment fragment) {
        return this.f14775P.m16159k(fragment);
    }

    /* JADX INFO: renamed from: q1 */
    private void m16034q1() {
        Iterator it = this.f14780c.m15791k().iterator();
        while (it.hasNext()) {
            m16081W0((C3665C) it.next());
        }
    }

    /* JADX INFO: renamed from: r */
    private void m16035r() {
        if (m16069P0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: r1 */
    private void m16036r1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C3688J("FragmentManager"));
        AbstractC3706o abstractC3706o = this.f14799v;
        if (abstractC3706o != null) {
            try {
                abstractC3706o.mo15953h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            m16082X("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: s */
    private void m16037s() {
        this.f14779b = false;
        this.f14773N.clear();
        this.f14772M.clear();
    }

    /* JADX INFO: renamed from: s0 */
    private ViewGroup m16038s0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f14800w.mo15834d()) {
            View viewMo15833c = this.f14800w.mo15833c(fragment.mContainerId);
            if (viewMo15833c instanceof ViewGroup) {
                return (ViewGroup) viewMo15833c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s1 */
    private void m16039s1() {
        synchronized (this.f14778a) {
            try {
                if (this.f14778a.isEmpty()) {
                    this.f14785h.m12709j(m16112p0() > 0 && m16065N0(this.f14801x));
                } else {
                    this.f14785h.m12709j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m16040t() {
        boolean zM16162o;
        AbstractC3706o abstractC3706o = this.f14799v;
        if (abstractC3706o instanceof InterfaceC3728J) {
            zM16162o = this.f14780c.m15796p().m16162o();
        } else {
            zM16162o = abstractC3706o.m15984f() instanceof Activity ? !((Activity) this.f14799v.m15984f()).isChangingConfigurations() : true;
        }
        if (zM16162o) {
            Iterator it = this.f14787j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C3694c) it.next()).f14674a.iterator();
                while (it2.hasNext()) {
                    this.f14780c.m15796p().m16157h((String) it2.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private Set m16041u() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f14780c.m15791k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C3665C) it.next()).m15769k().mContainer;
            if (viewGroup != null) {
                hashSet.add(AbstractC3689K.m15879o(viewGroup, m16044A0()));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: v */
    private Set m16042v(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it = ((C3692a) arrayList.get(i10)).f14523c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((AbstractC3667E.a) it.next()).f14541b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(AbstractC3689K.m15878n(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: A */
    void m16043A(Configuration configuration, boolean z10) {
        if (z10 && (this.f14799v instanceof InterfaceC9473d)) {
            m16036r1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.m16043A(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    InterfaceC3690L m16044A0() {
        InterfaceC3690L interfaceC3690L = this.f14761B;
        if (interfaceC3690L != null) {
            return interfaceC3690L;
        }
        Fragment fragment = this.f14801x;
        return fragment != null ? fragment.mFragmentManager.m16044A0() : this.f14762C;
    }

    /* JADX INFO: renamed from: B */
    boolean m16045B(MenuItem menuItem) {
        if (this.f14798u < 1) {
            return false;
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B0 */
    public C6631c.c m16046B0() {
        return this.f14776Q;
    }

    /* JADX INFO: renamed from: C */
    void m16047C() {
        this.f14768I = false;
        this.f14769J = false;
        this.f14775P.m16164q(false);
        m16009T(1);
    }

    /* JADX INFO: renamed from: D */
    boolean m16048D(Menu menu, MenuInflater menuInflater) {
        if (this.f14798u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null && m16063M0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f14782e != null) {
            for (int i10 = 0; i10 < this.f14782e.size(); i10++) {
                Fragment fragment2 = (Fragment) this.f14782e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f14782e = arrayList;
        return z10;
    }

    /* JADX INFO: renamed from: D0 */
    C3727I m16049D0(Fragment fragment) {
        return this.f14775P.m16161n(fragment);
    }

    /* JADX INFO: renamed from: E */
    void m16050E() {
        this.f14770K = true;
        m16087b0(true);
        m16011Y();
        m16040t();
        m16009T(-1);
        Object obj = this.f14799v;
        if (obj instanceof InterfaceC9474e) {
            ((InterfaceC9474e) obj).removeOnTrimMemoryListener(this.f14794q);
        }
        Object obj2 = this.f14799v;
        if (obj2 instanceof InterfaceC9473d) {
            ((InterfaceC9473d) obj2).removeOnConfigurationChangedListener(this.f14793p);
        }
        Object obj3 = this.f14799v;
        if (obj3 instanceof InterfaceC3551o) {
            ((InterfaceC3551o) obj3).removeOnMultiWindowModeChangedListener(this.f14795r);
        }
        Object obj4 = this.f14799v;
        if (obj4 instanceof InterfaceC3552p) {
            ((InterfaceC3552p) obj4).removeOnPictureInPictureModeChangedListener(this.f14796s);
        }
        Object obj5 = this.f14799v;
        if ((obj5 instanceof InterfaceC1662u) && this.f14801x == null) {
            ((InterfaceC1662u) obj5).removeMenuProvider(this.f14797t);
        }
        this.f14799v = null;
        this.f14800w = null;
        this.f14801x = null;
        if (this.f14784g != null) {
            this.f14785h.m12707h();
            this.f14784g = null;
        }
        AbstractC3314c abstractC3314c = this.f14763D;
        if (abstractC3314c != null) {
            abstractC3314c.mo12724d();
            this.f14764E.mo12724d();
            this.f14765F.mo12724d();
        }
    }

    /* JADX INFO: renamed from: E0 */
    void m16051E0() {
        m16087b0(true);
        if (this.f14785h.m12706g()) {
            m16084Y0();
        } else {
            this.f14784g.m12669k();
        }
    }

    /* JADX INFO: renamed from: F */
    void m16052F() {
        m16009T(1);
    }

    /* JADX INFO: renamed from: F0 */
    void m16053F0(Fragment fragment) {
        if (m16005I0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        m16032o1(fragment);
    }

    /* JADX INFO: renamed from: G */
    void m16054G(boolean z10) {
        if (z10 && (this.f14799v instanceof InterfaceC9474e)) {
            m16036r1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.m16054G(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    void m16055G0(Fragment fragment) {
        if (fragment.mAdded && m16006J0(fragment)) {
            this.f14767H = true;
        }
    }

    /* JADX INFO: renamed from: H */
    void m16056H(boolean z10, boolean z11) {
        if (z11 && (this.f14799v instanceof InterfaceC3551o)) {
            m16036r1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.m16056H(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m16057H0() {
        return this.f14770K;
    }

    /* JADX INFO: renamed from: I */
    void m16058I(Fragment fragment) {
        Iterator it = this.f14792o.iterator();
        while (it.hasNext()) {
            ((InterfaceC3663A) it.next()).mo15753a(this, fragment);
        }
    }

    /* JADX INFO: renamed from: J */
    void m16059J() {
        for (Fragment fragment : this.f14780c.m15792l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.m16059J();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    boolean m16060K(MenuItem menuItem) {
        if (this.f14798u < 1) {
            return false;
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    void m16061L(Menu menu) {
        if (this.f14798u < 1) {
            return;
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    boolean m16062L0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* JADX INFO: renamed from: M0 */
    boolean m16063M0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    /* JADX INFO: renamed from: N */
    void m16064N() {
        m16009T(5);
    }

    /* JADX INFO: renamed from: N0 */
    boolean m16065N0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC3714w abstractC3714w = fragment.mFragmentManager;
        return fragment.equals(abstractC3714w.m16126z0()) && m16065N0(abstractC3714w.f14801x);
    }

    /* JADX INFO: renamed from: O */
    void m16066O(boolean z10, boolean z11) {
        if (z11 && (this.f14799v instanceof InterfaceC3552p)) {
            m16036r1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.m16066O(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O0 */
    boolean m16067O0(int i10) {
        return this.f14798u >= i10;
    }

    /* JADX INFO: renamed from: P */
    boolean m16068P(Menu menu) {
        boolean z10 = false;
        if (this.f14798u < 1) {
            return false;
        }
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null && m16063M0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: P0 */
    public boolean m16069P0() {
        return this.f14768I || this.f14769J;
    }

    /* JADX INFO: renamed from: Q */
    void m16070Q() {
        m16039s1();
        m16008M(this.f14802y);
    }

    /* JADX INFO: renamed from: Q0 */
    void m16071Q0(Fragment fragment, String[] strArr, int i10) {
        if (this.f14765F == null) {
            this.f14799v.m15986k(fragment, strArr, i10);
            return;
        }
        this.f14766G.addLast(new l(fragment.mWho, i10));
        this.f14765F.m12732b(strArr);
    }

    /* JADX INFO: renamed from: R */
    void m16072R() {
        this.f14768I = false;
        this.f14769J = false;
        this.f14775P.m16164q(false);
        m16009T(7);
    }

    /* JADX INFO: renamed from: R0 */
    void m16073R0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.f14763D == null) {
            this.f14799v.m15987m(fragment, intent, i10, bundle);
            return;
        }
        this.f14766G.addLast(new l(fragment.mWho, i10));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f14763D.m12732b(intent);
    }

    /* JADX INFO: renamed from: S */
    void m16074S() {
        this.f14768I = false;
        this.f14769J = false;
        this.f14775P.m16164q(false);
        m16009T(5);
    }

    /* JADX INFO: renamed from: S0 */
    void m16075S0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (this.f14764E == null) {
            this.f14799v.m15988n(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (m16005I0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        C3316e c3316eM12737a = new C3316e.a(intentSender).m12738b(intent).m12739c(i12, i11).m12737a();
        this.f14766G.addLast(new l(fragment.mWho, i10));
        if (m16005I0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f14764E.m12732b(c3316eM12737a);
    }

    /* JADX INFO: renamed from: T0 */
    void m16076T0(int i10, boolean z10) {
        AbstractC3706o abstractC3706o;
        if (this.f14799v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f14798u) {
            this.f14798u = i10;
            this.f14780c.m15800t();
            m16034q1();
            if (this.f14767H && (abstractC3706o = this.f14799v) != null && this.f14798u == 7) {
                abstractC3706o.mo15957o();
                this.f14767H = false;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    void m16077U() {
        this.f14769J = true;
        this.f14775P.m16164q(true);
        m16009T(4);
    }

    /* JADX INFO: renamed from: U0 */
    void m16078U0() {
        if (this.f14799v == null) {
            return;
        }
        this.f14768I = false;
        this.f14769J = false;
        this.f14775P.m16164q(false);
        for (Fragment fragment : this.f14780c.m15795o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    void m16079V() {
        m16009T(2);
    }

    /* JADX INFO: renamed from: V0 */
    void m16080V0(FragmentContainerView fragmentContainerView) {
        View view;
        for (C3665C c3665c : this.f14780c.m15791k()) {
            Fragment fragmentM15769k = c3665c.m15769k();
            if (fragmentM15769k.mContainerId == fragmentContainerView.getId() && (view = fragmentM15769k.mView) != null && view.getParent() == null) {
                fragmentM15769k.mContainer = fragmentContainerView;
                c3665c.m15760b();
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    void m16081W0(C3665C c3665c) {
        Fragment fragmentM15769k = c3665c.m15769k();
        if (fragmentM15769k.mDeferStart) {
            if (this.f14779b) {
                this.f14771L = true;
            } else {
                fragmentM15769k.mDeferStart = false;
                c3665c.m15770m();
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public void m16082X(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f14780c.m15785e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f14782e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                Fragment fragment = (Fragment) this.f14782e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f14781d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                C3692a c3692a = (C3692a) this.f14781d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c3692a.toString());
                c3692a.m15912r(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f14786i.get());
        synchronized (this.f14778a) {
            try {
                int size3 = this.f14778a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        m mVar = (m) this.f14778a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(mVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f14799v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f14800w);
        if (this.f14801x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f14801x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f14798u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f14768I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f14769J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f14770K);
        if (this.f14767H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f14767H);
        }
    }

    /* JADX INFO: renamed from: X0 */
    void m16083X0(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            m16085Z(new n(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    /* JADX INFO: renamed from: Y0 */
    public boolean m16084Y0() {
        return m16014a1(null, -1, 0);
    }

    /* JADX INFO: renamed from: Z */
    void m16085Z(m mVar, boolean z10) {
        if (!z10) {
            if (this.f14799v == null) {
                if (!this.f14770K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m16035r();
        }
        synchronized (this.f14778a) {
            try {
                if (this.f14799v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f14778a.add(mVar);
                    m16103k1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public boolean m16086Z0(int i10, int i11) {
        if (i10 >= 0) {
            return m16014a1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    /* JADX INFO: renamed from: b0 */
    boolean m16087b0(boolean z10) {
        m16013a0(z10);
        boolean z11 = false;
        while (m16031o0(this.f14772M, this.f14773N)) {
            z11 = true;
            this.f14779b = true;
            try {
                m16021e1(this.f14772M, this.f14773N);
                m16037s();
            } catch (Throwable th) {
                m16037s();
                throw th;
            }
        }
        m16039s1();
        m16010W();
        this.f14780c.m15782b();
        return z11;
    }

    /* JADX INFO: renamed from: b1 */
    boolean m16088b1(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int iM16026h0 = m16026h0(str, i10, (i11 & 1) != 0);
        if (iM16026h0 < 0) {
            return false;
        }
        for (int size = this.f14781d.size() - 1; size >= iM16026h0; size--) {
            arrayList.add((C3692a) this.f14781d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    void m16089c0(m mVar, boolean z10) {
        if (z10 && (this.f14799v == null || this.f14770K)) {
            return;
        }
        m16013a0(z10);
        if (mVar.mo15909a(this.f14772M, this.f14773N)) {
            this.f14779b = true;
            try {
                m16021e1(this.f14772M, this.f14773N);
                m16037s();
            } catch (Throwable th) {
                m16037s();
                throw th;
            }
        }
        m16039s1();
        m16010W();
        this.f14780c.m15782b();
    }

    /* JADX INFO: renamed from: c1 */
    public void m16090c1(k kVar, boolean z10) {
        this.f14791n.m16003o(kVar, z10);
    }

    /* JADX INFO: renamed from: d1 */
    void m16091d1(Fragment fragment) {
        if (m16005I0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f14780c.m15801u(fragment);
        if (m16006J0(fragment)) {
            this.f14767H = true;
        }
        fragment.mRemoving = true;
        m16032o1(fragment);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m16092f0() {
        boolean zM16087b0 = m16087b0(true);
        m16030n0();
        return zM16087b0;
    }

    /* JADX INFO: renamed from: f1 */
    void m16093f1(Fragment fragment) {
        this.f14775P.m16163p(fragment);
    }

    /* JADX INFO: renamed from: g0 */
    Fragment m16094g0(String str) {
        return this.f14780c.m15786f(str);
    }

    /* JADX INFO: renamed from: h1 */
    void m16095h1(Parcelable parcelable) {
        C3665C c3665c;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f14799v.m15984f().getClassLoader());
                this.f14788k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f14799v.m15984f().getClassLoader());
                arrayList.add((C3664B) bundle.getParcelable("state"));
            }
        }
        this.f14780c.m15804x(arrayList);
        C3716y c3716y = (C3716y) bundle3.getParcelable("state");
        if (c3716y == null) {
            return;
        }
        this.f14780c.m15802v();
        Iterator it = c3716y.f14820a.iterator();
        while (it.hasNext()) {
            C3664B c3664bM15780B = this.f14780c.m15780B((String) it.next(), null);
            if (c3664bM15780B != null) {
                Fragment fragmentM16158j = this.f14775P.m16158j(c3664bM15780B.f14497b);
                if (fragmentM16158j != null) {
                    if (m16005I0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentM16158j);
                    }
                    c3665c = new C3665C(this.f14791n, this.f14780c, fragmentM16158j, c3664bM15780B);
                } else {
                    c3665c = new C3665C(this.f14791n, this.f14780c, this.f14799v.m15984f().getClassLoader(), m16116t0(), c3664bM15780B);
                }
                Fragment fragmentM15769k = c3665c.m15769k();
                fragmentM15769k.mFragmentManager = this;
                if (m16005I0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentM15769k.mWho + "): " + fragmentM15769k);
                }
                c3665c.m15772o(this.f14799v.m15984f().getClassLoader());
                this.f14780c.m15798r(c3665c);
                c3665c.m15776t(this.f14798u);
            }
        }
        for (Fragment fragment : this.f14775P.m16160m()) {
            if (!this.f14780c.m15783c(fragment.mWho)) {
                if (m16005I0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + c3716y.f14820a);
                }
                this.f14775P.m16163p(fragment);
                fragment.mFragmentManager = this;
                C3665C c3665c2 = new C3665C(this.f14791n, this.f14780c, fragment);
                c3665c2.m15776t(1);
                c3665c2.m15770m();
                fragment.mRemoving = true;
                c3665c2.m15770m();
            }
        }
        this.f14780c.m15803w(c3716y.f14821b);
        if (c3716y.f14822c != null) {
            this.f14781d = new ArrayList(c3716y.f14822c.length);
            int i10 = 0;
            while (true) {
                C3693b[] c3693bArr = c3716y.f14822c;
                if (i10 >= c3693bArr.length) {
                    break;
                }
                C3692a c3692aM15921b = c3693bArr[i10].m15921b(this);
                if (m16005I0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + c3692aM15921b.f14658v + "): " + c3692aM15921b);
                    PrintWriter printWriter = new PrintWriter(new C3688J("FragmentManager"));
                    c3692aM15921b.m15913s("  ", printWriter, false);
                    printWriter.close();
                }
                this.f14781d.add(c3692aM15921b);
                i10++;
            }
        } else {
            this.f14781d = null;
        }
        this.f14786i.set(c3716y.f14823d);
        String str3 = c3716y.f14824e;
        if (str3 != null) {
            Fragment fragmentM16094g0 = m16094g0(str3);
            this.f14802y = fragmentM16094g0;
            m16008M(fragmentM16094g0);
        }
        ArrayList arrayList2 = c3716y.f14825f;
        if (arrayList2 != null) {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                this.f14787j.put((String) arrayList2.get(i11), (C3694c) c3716y.f14826i.get(i11));
            }
        }
        this.f14766G = new ArrayDeque(c3716y.f14827n);
    }

    /* JADX INFO: renamed from: i */
    void m16096i(C3692a c3692a) {
        if (this.f14781d == null) {
            this.f14781d = new ArrayList();
        }
        this.f14781d.add(c3692a);
    }

    /* JADX INFO: renamed from: i0 */
    public Fragment m16097i0(int i10) {
        return this.f14780c.m15787g(i10);
    }

    /* JADX INFO: renamed from: j */
    C3665C m16098j(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            C6631c.m29029f(fragment, str);
        }
        if (m16005I0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        C3665C c3665cM16119w = m16119w(fragment);
        fragment.mFragmentManager = this;
        this.f14780c.m15798r(c3665cM16119w);
        if (!fragment.mDetached) {
            this.f14780c.m15781a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m16006J0(fragment)) {
                this.f14767H = true;
            }
        }
        return c3665cM16119w;
    }

    /* JADX INFO: renamed from: j0 */
    public Fragment m16099j0(String str) {
        return this.f14780c.m15788h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: j1 */
    public Bundle m16100j1() {
        C3693b[] c3693bArr;
        int size;
        Bundle bundle = new Bundle();
        m16030n0();
        m16011Y();
        m16087b0(true);
        this.f14768I = true;
        this.f14775P.m16164q(true);
        ArrayList arrayListM15805y = this.f14780c.m15805y();
        ArrayList<C3664B> arrayListM15793m = this.f14780c.m15793m();
        if (!arrayListM15793m.isEmpty()) {
            ArrayList arrayListM15806z = this.f14780c.m15806z();
            ArrayList arrayList = this.f14781d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                c3693bArr = null;
            } else {
                c3693bArr = new C3693b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c3693bArr[i10] = new C3693b((C3692a) this.f14781d.get(i10));
                    if (m16005I0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f14781d.get(i10));
                    }
                }
            }
            C3716y c3716y = new C3716y();
            c3716y.f14820a = arrayListM15805y;
            c3716y.f14821b = arrayListM15806z;
            c3716y.f14822c = c3693bArr;
            c3716y.f14823d = this.f14786i.get();
            Fragment fragment = this.f14802y;
            if (fragment != null) {
                c3716y.f14824e = fragment.mWho;
            }
            c3716y.f14825f.addAll(this.f14787j.keySet());
            c3716y.f14826i.addAll(this.f14787j.values());
            c3716y.f14827n = new ArrayList(this.f14766G);
            bundle.putParcelable("state", c3716y);
            for (String str : this.f14788k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f14788k.get(str));
            }
            for (C3664B c3664b : arrayListM15793m) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", c3664b);
                bundle.putBundle("fragment_" + c3664b.f14497b, bundle2);
            }
        } else if (m16005I0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public void m16101k(InterfaceC3663A interfaceC3663A) {
        this.f14792o.add(interfaceC3663A);
    }

    /* JADX INFO: renamed from: k0 */
    Fragment m16102k0(String str) {
        return this.f14780c.m15789i(str);
    }

    /* JADX INFO: renamed from: k1 */
    void m16103k1() {
        synchronized (this.f14778a) {
            try {
                if (this.f14778a.size() == 1) {
                    this.f14799v.m15985g().removeCallbacks(this.f14777R);
                    this.f14799v.m15985g().post(this.f14777R);
                    m16039s1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m16104l(Fragment fragment) {
        this.f14775P.m16155f(fragment);
    }

    /* JADX INFO: renamed from: l1 */
    void m16105l1(Fragment fragment, boolean z10) {
        ViewGroup viewGroupM16038s0 = m16038s0(fragment);
        if (viewGroupM16038s0 == null || !(viewGroupM16038s0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM16038s0).setDrawDisappearingViewsLast(!z10);
    }

    /* JADX INFO: renamed from: m */
    int m16106m() {
        return this.f14786i.getAndIncrement();
    }

    /* JADX INFO: renamed from: m1 */
    void m16107m1(Fragment fragment, AbstractC3745f.b bVar) {
        if (fragment.equals(m16094g0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    void m16108n(AbstractC3706o abstractC3706o, AbstractC3703l abstractC3703l, Fragment fragment) {
        String str;
        if (this.f14799v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f14799v = abstractC3706o;
        this.f14800w = abstractC3703l;
        this.f14801x = fragment;
        if (fragment != null) {
            m16101k(new g(fragment));
        } else if (abstractC3706o instanceof InterfaceC3663A) {
            m16101k((InterfaceC3663A) abstractC3706o);
        }
        if (this.f14801x != null) {
            m16039s1();
        }
        if (abstractC3706o instanceof InterfaceC3305q) {
            InterfaceC3305q interfaceC3305q = (InterfaceC3305q) abstractC3706o;
            OnBackPressedDispatcher onBackPressedDispatcher = interfaceC3305q.getOnBackPressedDispatcher();
            this.f14784g = onBackPressedDispatcher;
            InterfaceC3752m interfaceC3752m = interfaceC3305q;
            if (fragment != null) {
                interfaceC3752m = fragment;
            }
            onBackPressedDispatcher.m12667h(interfaceC3752m, this.f14785h);
        }
        if (fragment != null) {
            this.f14775P = fragment.mFragmentManager.m16033q0(fragment);
        } else if (abstractC3706o instanceof InterfaceC3728J) {
            this.f14775P = C3717z.m16153l(((InterfaceC3728J) abstractC3706o).getViewModelStore());
        } else {
            this.f14775P = new C3717z(false);
        }
        this.f14775P.m16164q(m16069P0());
        this.f14780c.m15779A(this.f14775P);
        Object obj = this.f14799v;
        if ((obj instanceof InterfaceC9022d) && fragment == null) {
            C3874a savedStateRegistry = ((InterfaceC9022d) obj).getSavedStateRegistry();
            savedStateRegistry.m17454h("android:support:fragments", new C3874a.c() { // from class: androidx.fragment.app.v
                @Override // androidx.savedstate.C3874a.c
                /* JADX INFO: renamed from: a */
                public final Bundle mo12689a() {
                    return this.f14758a.m16100j1();
                }
            });
            Bundle bundleM17449b = savedStateRegistry.m17449b("android:support:fragments");
            if (bundleM17449b != null) {
                m16095h1(bundleM17449b);
            }
        }
        Object obj2 = this.f14799v;
        if (obj2 instanceof InterfaceC3315d) {
            ActivityResultRegistry activityResultRegistry = ((InterfaceC3315d) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f14763D = activityResultRegistry.m12720j(str2 + "StartActivityForResult", new C6089c(), new h());
            this.f14764E = activityResultRegistry.m12720j(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f14765F = activityResultRegistry.m12720j(str2 + "RequestPermissions", new C6088b(), new a());
        }
        Object obj3 = this.f14799v;
        if (obj3 instanceof InterfaceC9473d) {
            ((InterfaceC9473d) obj3).addOnConfigurationChangedListener(this.f14793p);
        }
        Object obj4 = this.f14799v;
        if (obj4 instanceof InterfaceC9474e) {
            ((InterfaceC9474e) obj4).addOnTrimMemoryListener(this.f14794q);
        }
        Object obj5 = this.f14799v;
        if (obj5 instanceof InterfaceC3551o) {
            ((InterfaceC3551o) obj5).addOnMultiWindowModeChangedListener(this.f14795r);
        }
        Object obj6 = this.f14799v;
        if (obj6 instanceof InterfaceC3552p) {
            ((InterfaceC3552p) obj6).addOnPictureInPictureModeChangedListener(this.f14796s);
        }
        Object obj7 = this.f14799v;
        if ((obj7 instanceof InterfaceC1662u) && fragment == null) {
            ((InterfaceC1662u) obj7).addMenuProvider(this.f14797t);
        }
    }

    /* JADX INFO: renamed from: n1 */
    void m16109n1(Fragment fragment) {
        if (fragment == null || (fragment.equals(m16094g0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f14802y;
            this.f14802y = fragment;
            m16008M(fragment2);
            m16008M(this.f14802y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: o */
    void m16110o(Fragment fragment) {
        if (m16005I0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f14780c.m15781a(fragment);
            if (m16005I0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m16006J0(fragment)) {
                this.f14767H = true;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractC3667E m16111p() {
        return new C3692a(this);
    }

    /* JADX INFO: renamed from: p0 */
    public int m16112p0() {
        ArrayList arrayList = this.f14781d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: p1 */
    void m16113p1(Fragment fragment) {
        if (m16005I0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* JADX INFO: renamed from: q */
    boolean m16114q() {
        boolean zM16006J0 = false;
        for (Fragment fragment : this.f14780c.m15792l()) {
            if (fragment != null) {
                zM16006J0 = m16006J0(fragment);
            }
            if (zM16006J0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    AbstractC3703l m16115r0() {
        return this.f14800w;
    }

    /* JADX INFO: renamed from: t0 */
    public AbstractC3705n m16116t0() {
        AbstractC3705n abstractC3705n = this.f14803z;
        if (abstractC3705n != null) {
            return abstractC3705n;
        }
        Fragment fragment = this.f14801x;
        return fragment != null ? fragment.mFragmentManager.m16116t0() : this.f14760A;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f14801x;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f14801x)));
            sb2.append("}");
        } else {
            AbstractC3706o abstractC3706o = this.f14799v;
            if (abstractC3706o != null) {
                sb2.append(abstractC3706o.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f14799v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public List m16117u0() {
        return this.f14780c.m15795o();
    }

    /* JADX INFO: renamed from: v0 */
    public AbstractC3706o m16118v0() {
        return this.f14799v;
    }

    /* JADX INFO: renamed from: w */
    C3665C m16119w(Fragment fragment) {
        C3665C c3665cM15794n = this.f14780c.m15794n(fragment.mWho);
        if (c3665cM15794n != null) {
            return c3665cM15794n;
        }
        C3665C c3665c = new C3665C(this.f14791n, this.f14780c, fragment);
        c3665c.m15772o(this.f14799v.m15984f().getClassLoader());
        c3665c.m15776t(this.f14798u);
        return c3665c;
    }

    /* JADX INFO: renamed from: w0 */
    LayoutInflater.Factory2 m16120w0() {
        return this.f14783f;
    }

    /* JADX INFO: renamed from: x */
    void m16121x(Fragment fragment) {
        if (m16005I0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (m16005I0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f14780c.m15801u(fragment);
            if (m16006J0(fragment)) {
                this.f14767H = true;
            }
            m16032o1(fragment);
        }
    }

    /* JADX INFO: renamed from: x0 */
    C3708q m16122x0() {
        return this.f14791n;
    }

    /* JADX INFO: renamed from: y */
    void m16123y() {
        this.f14768I = false;
        this.f14769J = false;
        this.f14775P.m16164q(false);
        m16009T(4);
    }

    /* JADX INFO: renamed from: y0 */
    Fragment m16124y0() {
        return this.f14801x;
    }

    /* JADX INFO: renamed from: z */
    void m16125z() {
        this.f14768I = false;
        this.f14769J = false;
        this.f14775P.m16164q(false);
        m16009T(0);
    }

    /* JADX INFO: renamed from: z0 */
    public Fragment m16126z0() {
        return this.f14802y;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        String f14814a;

        /* JADX INFO: renamed from: b */
        int f14815b;

        /* JADX INFO: renamed from: androidx.fragment.app.w$l$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(String str, int i10) {
            this.f14814a = str;
            this.f14815b = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f14814a);
            parcel.writeInt(this.f14815b);
        }

        l(Parcel parcel) {
            this.f14814a = parcel.readString();
            this.f14815b = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class k {
        /* JADX INFO: renamed from: m */
        public abstract void mo16146m(AbstractC3714w abstractC3714w, Fragment fragment, View view, Bundle bundle);

        /* JADX INFO: renamed from: d */
        public void m16137d(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: e */
        public void m16138e(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: f */
        public void m16139f(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: i */
        public void m16142i(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: k */
        public void m16144k(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: l */
        public void m16145l(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: n */
        public void mo16147n(AbstractC3714w abstractC3714w, Fragment fragment) {
        }

        /* JADX INFO: renamed from: a */
        public void m16134a(AbstractC3714w abstractC3714w, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void m16135b(AbstractC3714w abstractC3714w, Fragment fragment, Context context) {
        }

        /* JADX INFO: renamed from: c */
        public void m16136c(AbstractC3714w abstractC3714w, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: g */
        public void m16140g(AbstractC3714w abstractC3714w, Fragment fragment, Context context) {
        }

        /* JADX INFO: renamed from: h */
        public void m16141h(AbstractC3714w abstractC3714w, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: j */
        public void m16143j(AbstractC3714w abstractC3714w, Fragment fragment, Bundle bundle) {
        }
    }
}
