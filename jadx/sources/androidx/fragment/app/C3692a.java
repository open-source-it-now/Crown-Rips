package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3692a extends AbstractC3667E implements AbstractC3714w.m {

    /* JADX INFO: renamed from: t */
    final AbstractC3714w f14656t;

    /* JADX INFO: renamed from: u */
    boolean f14657u;

    /* JADX INFO: renamed from: v */
    int f14658v;

    /* JADX INFO: renamed from: w */
    boolean f14659w;

    C3692a(AbstractC3714w abstractC3714w) {
        super(abstractC3714w.m16116t0(), abstractC3714w.m16118v0() != null ? abstractC3714w.m16118v0().m15984f().getClassLoader() : null);
        this.f14658v = -1;
        this.f14659w = false;
        this.f14656t = abstractC3714w;
    }

    @Override // androidx.fragment.app.AbstractC3714w.m
    /* JADX INFO: renamed from: a */
    public boolean mo15909a(ArrayList arrayList, ArrayList arrayList2) {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f14529i) {
            return true;
        }
        this.f14656t.m16096i(this);
        return true;
    }

    @Override // androidx.fragment.app.AbstractC3667E
    /* JADX INFO: renamed from: f */
    public int mo15811f() {
        return m15911q(false);
    }

    @Override // androidx.fragment.app.AbstractC3667E
    /* JADX INFO: renamed from: g */
    public int mo15812g() {
        return m15911q(true);
    }

    @Override // androidx.fragment.app.AbstractC3667E
    /* JADX INFO: renamed from: h */
    public void mo15813h() {
        m15815j();
        this.f14656t.m16089c0(this, false);
    }

    @Override // androidx.fragment.app.AbstractC3667E
    /* JADX INFO: renamed from: i */
    public void mo15814i() {
        m15815j();
        this.f14656t.m16089c0(this, true);
    }

    @Override // androidx.fragment.app.AbstractC3667E
    /* JADX INFO: renamed from: k */
    void mo15816k(int i10, Fragment fragment, String str, int i11) {
        super.mo15816k(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f14656t;
    }

    @Override // androidx.fragment.app.AbstractC3667E
    /* JADX INFO: renamed from: l */
    public AbstractC3667E mo15817l(Fragment fragment) {
        AbstractC3714w abstractC3714w = fragment.mFragmentManager;
        if (abstractC3714w == null || abstractC3714w == this.f14656t) {
            return super.mo15817l(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: renamed from: p */
    void m15910p(int i10) {
        if (this.f14529i) {
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f14523c.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC3667E.a aVar = (AbstractC3667E.a) this.f14523c.get(i11);
                Fragment fragment = aVar.f14541b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f14541b + " to " + aVar.f14541b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    int m15911q(boolean z10) {
        if (this.f14657u) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C3688J("FragmentManager"));
            m15912r("  ", printWriter);
            printWriter.close();
        }
        this.f14657u = true;
        if (this.f14529i) {
            this.f14658v = this.f14656t.m16106m();
        } else {
            this.f14658v = -1;
        }
        this.f14656t.m16085Z(this, z10);
        return this.f14658v;
    }

    /* JADX INFO: renamed from: r */
    public void m15912r(String str, PrintWriter printWriter) {
        m15913s(str, printWriter, true);
    }

    /* JADX INFO: renamed from: s */
    public void m15913s(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f14531k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f14658v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f14657u);
            if (this.f14528h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f14528h));
            }
            if (this.f14524d != 0 || this.f14525e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f14524d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f14525e));
            }
            if (this.f14526f != 0 || this.f14527g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f14526f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f14527g));
            }
            if (this.f14532l != 0 || this.f14533m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f14532l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f14533m);
            }
            if (this.f14534n != 0 || this.f14535o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f14534n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f14535o);
            }
        }
        if (this.f14523c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f14523c.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC3667E.a aVar = (AbstractC3667E.a) this.f14523c.get(i10);
            switch (aVar.f14540a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f14540a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f14541b);
            if (z10) {
                if (aVar.f14543d != 0 || aVar.f14544e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f14543d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f14544e));
                }
                if (aVar.f14545f != 0 || aVar.f14546g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f14545f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f14546g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    void m15914t() {
        int size = this.f14523c.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC3667E.a aVar = (AbstractC3667E.a) this.f14523c.get(i10);
            Fragment fragment = aVar.f14541b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f14659w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f14528h);
                fragment.setSharedElementNames(this.f14536p, this.f14537q);
            }
            switch (aVar.f14540a) {
                case 1:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16105l1(fragment, false);
                    this.f14656t.m16098j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f14540a);
                case 3:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16091d1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16053F0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16105l1(fragment, false);
                    this.f14656t.m16113p1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16121x(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16105l1(fragment, false);
                    this.f14656t.m16110o(fragment);
                    break;
                case 8:
                    this.f14656t.m16109n1(fragment);
                    break;
                case 9:
                    this.f14656t.m16109n1(null);
                    break;
                case 10:
                    this.f14656t.m16107m1(fragment, aVar.f14548i);
                    break;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f14658v >= 0) {
            sb2.append(" #");
            sb2.append(this.f14658v);
        }
        if (this.f14531k != null) {
            sb2.append(" ");
            sb2.append(this.f14531k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    void m15915u() {
        for (int size = this.f14523c.size() - 1; size >= 0; size--) {
            AbstractC3667E.a aVar = (AbstractC3667E.a) this.f14523c.get(size);
            Fragment fragment = aVar.f14541b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f14659w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(AbstractC3714w.m16027i1(this.f14528h));
                fragment.setSharedElementNames(this.f14537q, this.f14536p);
            }
            switch (aVar.f14540a) {
                case 1:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16105l1(fragment, true);
                    this.f14656t.m16091d1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f14540a);
                case 3:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16098j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16113p1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16105l1(fragment, true);
                    this.f14656t.m16053F0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16110o(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f14543d, aVar.f14544e, aVar.f14545f, aVar.f14546g);
                    this.f14656t.m16105l1(fragment, true);
                    this.f14656t.m16121x(fragment);
                    break;
                case 8:
                    this.f14656t.m16109n1(null);
                    break;
                case 9:
                    this.f14656t.m16109n1(fragment);
                    break;
                case 10:
                    this.f14656t.m16107m1(fragment, aVar.f14547h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX INFO: renamed from: v */
    Fragment m15916v(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f14523c.size()) {
            AbstractC3667E.a aVar = (AbstractC3667E.a) this.f14523c.get(i10);
            int i11 = aVar.f14540a;
            if (i11 == 1) {
                arrayList.add(aVar.f14541b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f14541b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f14523c.add(i10, new AbstractC3667E.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            AbstractC3667E.a aVar2 = new AbstractC3667E.a(3, fragment4, true);
                            aVar2.f14543d = aVar.f14543d;
                            aVar2.f14545f = aVar.f14545f;
                            aVar2.f14544e = aVar.f14544e;
                            aVar2.f14546g = aVar.f14546g;
                            this.f14523c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f14523c.remove(i10);
                    i10--;
                } else {
                    aVar.f14540a = 1;
                    aVar.f14542c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f14541b);
                Fragment fragment5 = aVar.f14541b;
                if (fragment5 == fragment2) {
                    this.f14523c.add(i10, new AbstractC3667E.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f14541b);
            } else if (i11 == 8) {
                this.f14523c.add(i10, new AbstractC3667E.a(9, fragment2, true));
                aVar.f14542c = true;
                i10++;
                fragment2 = aVar.f14541b;
            }
            i10++;
        }
        return fragment2;
    }

    /* JADX INFO: renamed from: w */
    public String m15917w() {
        return this.f14531k;
    }

    /* JADX INFO: renamed from: x */
    public void m15918x() {
        if (this.f14539s != null) {
            for (int i10 = 0; i10 < this.f14539s.size(); i10++) {
                ((Runnable) this.f14539s.get(i10)).run();
            }
            this.f14539s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: y */
    Fragment m15919y(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f14523c.size() - 1; size >= 0; size--) {
            AbstractC3667E.a aVar = (AbstractC3667E.a) this.f14523c.get(size);
            int i10 = aVar.f14540a;
            if (i10 == 1) {
                arrayList.remove(aVar.f14541b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f14541b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f14541b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f14541b;
                        break;
                    case 10:
                        aVar.f14548i = aVar.f14547h;
                        break;
                }
            } else {
                arrayList.add(aVar.f14541b);
            }
        }
        return fragment;
    }
}
