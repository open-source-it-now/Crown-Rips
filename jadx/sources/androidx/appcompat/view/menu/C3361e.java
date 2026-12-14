package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.http2.Settings;
import p060F.InterfaceMenuC0578a;
import p156N.AbstractC1621Z;
import p156N.AbstractC1624b;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3361e implements InterfaceMenuC0578a {

    /* JADX INFO: renamed from: A */
    private static final int[] f12144A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    private final Context f12145a;

    /* JADX INFO: renamed from: b */
    private final Resources f12146b;

    /* JADX INFO: renamed from: c */
    private boolean f12147c;

    /* JADX INFO: renamed from: d */
    private boolean f12148d;

    /* JADX INFO: renamed from: e */
    private a f12149e;

    /* JADX INFO: renamed from: m */
    private ContextMenu.ContextMenuInfo f12157m;

    /* JADX INFO: renamed from: n */
    CharSequence f12158n;

    /* JADX INFO: renamed from: o */
    Drawable f12159o;

    /* JADX INFO: renamed from: p */
    View f12160p;

    /* JADX INFO: renamed from: x */
    private C3363g f12168x;

    /* JADX INFO: renamed from: z */
    private boolean f12170z;

    /* JADX INFO: renamed from: l */
    private int f12156l = 0;

    /* JADX INFO: renamed from: q */
    private boolean f12161q = false;

    /* JADX INFO: renamed from: r */
    private boolean f12162r = false;

    /* JADX INFO: renamed from: s */
    private boolean f12163s = false;

    /* JADX INFO: renamed from: t */
    private boolean f12164t = false;

    /* JADX INFO: renamed from: u */
    private boolean f12165u = false;

    /* JADX INFO: renamed from: v */
    private ArrayList f12166v = new ArrayList();

    /* JADX INFO: renamed from: w */
    private CopyOnWriteArrayList f12167w = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: y */
    private boolean f12169y = false;

    /* JADX INFO: renamed from: f */
    private ArrayList f12150f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private ArrayList f12151g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private boolean f12152h = true;

    /* JADX INFO: renamed from: i */
    private ArrayList f12153i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private ArrayList f12154j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private boolean f12155k = true;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo12917a(C3361e c3361e, MenuItem menuItem);

        /* JADX INFO: renamed from: b */
        void mo12919b(C3361e c3361e);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo13104a(C3363g c3363g);
    }

    public C3361e(Context context) {
        this.f12145a = context;
        this.f12146b = context.getResources();
        m13161c0(true);
    }

    /* JADX INFO: renamed from: B */
    private static int m13158B(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = f12144A;
            if (i11 < iArr.length) {
                return (i10 & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: renamed from: O */
    private void m13159O(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f12150f.size()) {
            return;
        }
        this.f12150f.remove(i10);
        if (z10) {
            m13176L(true);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m13160X(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesM13167C = m13167C();
        if (view != null) {
            this.f12160p = view;
            this.f12158n = null;
            this.f12159o = null;
        } else {
            if (i10 > 0) {
                this.f12158n = resourcesM13167C.getText(i10);
            } else if (charSequence != null) {
                this.f12158n = charSequence;
            }
            if (i11 > 0) {
                this.f12159o = AbstractC9471b.m40257f(m13209u(), i11);
            } else if (drawable != null) {
                this.f12159o = drawable;
            }
            this.f12160p = null;
        }
        m13176L(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: c0 */
    private void m13161c0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f12146b.getConfiguration().keyboard != 1 && AbstractC1621Z.m6210j(ViewConfiguration.get(this.f12145a), this.f12145a);
        }
        this.f12148d = z11;
    }

    /* JADX INFO: renamed from: g */
    private C3363g m13162g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new C3363g(this, i10, i11, i12, i13, charSequence, i14);
    }

    /* JADX INFO: renamed from: i */
    private void m13163i(boolean z10) {
        if (this.f12167w.isEmpty()) {
            return;
        }
        m13197e0();
        for (WeakReference weakReference : this.f12167w) {
            InterfaceC3366j interfaceC3366j = (InterfaceC3366j) weakReference.get();
            if (interfaceC3366j == null) {
                this.f12167w.remove(weakReference);
            } else {
                interfaceC3366j.mo13114c(z10);
            }
        }
        m13195d0();
    }

    /* JADX INFO: renamed from: j */
    private boolean m13164j(SubMenuC3369m subMenuC3369m, InterfaceC3366j interfaceC3366j) {
        if (this.f12167w.isEmpty()) {
            return false;
        }
        boolean zMo13120j = interfaceC3366j != null ? interfaceC3366j.mo13120j(subMenuC3369m) : false;
        for (WeakReference weakReference : this.f12167w) {
            InterfaceC3366j interfaceC3366j2 = (InterfaceC3366j) weakReference.get();
            if (interfaceC3366j2 == null) {
                this.f12167w.remove(weakReference);
            } else if (!zMo13120j) {
                zMo13120j = interfaceC3366j2.mo13120j(subMenuC3369m);
            }
        }
        return zMo13120j;
    }

    /* JADX INFO: renamed from: n */
    private static int m13165n(ArrayList arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((C3363g) arrayList.get(size)).m13222f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    boolean m13166A() {
        return this.f12164t;
    }

    /* JADX INFO: renamed from: C */
    Resources m13167C() {
        return this.f12146b;
    }

    /* JADX INFO: renamed from: E */
    public ArrayList m13169E() {
        if (!this.f12152h) {
            return this.f12151g;
        }
        this.f12151g.clear();
        int size = this.f12150f.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3363g c3363g = (C3363g) this.f12150f.get(i10);
            if (c3363g.isVisible()) {
                this.f12151g.add(c3363g);
            }
        }
        this.f12152h = false;
        this.f12155k = true;
        return this.f12151g;
    }

    /* JADX INFO: renamed from: F */
    public boolean m13170F() {
        return !this.f12161q;
    }

    /* JADX INFO: renamed from: G */
    public boolean mo13171G() {
        return this.f12169y;
    }

    /* JADX INFO: renamed from: H */
    boolean mo13172H() {
        return this.f12147c;
    }

    /* JADX INFO: renamed from: I */
    public boolean mo13173I() {
        return this.f12148d;
    }

    /* JADX INFO: renamed from: J */
    void m13174J(C3363g c3363g) {
        this.f12155k = true;
        m13176L(true);
    }

    /* JADX INFO: renamed from: K */
    void m13175K(C3363g c3363g) {
        this.f12152h = true;
        m13176L(true);
    }

    /* JADX INFO: renamed from: L */
    public void m13176L(boolean z10) {
        if (this.f12161q) {
            this.f12162r = true;
            if (z10) {
                this.f12163s = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f12152h = true;
            this.f12155k = true;
        }
        m13163i(z10);
    }

    /* JADX INFO: renamed from: M */
    public boolean m13177M(MenuItem menuItem, int i10) {
        return m13178N(menuItem, null, i10);
    }

    /* JADX INFO: renamed from: N */
    public boolean m13178N(MenuItem menuItem, InterfaceC3366j interfaceC3366j, int i10) {
        C3363g c3363g = (C3363g) menuItem;
        if (c3363g == null || !c3363g.isEnabled()) {
            return false;
        }
        boolean zM13227k = c3363g.m13227k();
        AbstractC1624b abstractC1624bMo2351b = c3363g.mo2351b();
        boolean z10 = abstractC1624bMo2351b != null && abstractC1624bMo2351b.mo6229a();
        if (c3363g.m13226j()) {
            boolean zExpandActionView = c3363g.expandActionView() | zM13227k;
            if (zExpandActionView) {
                m13196e(true);
            }
            return zExpandActionView;
        }
        if (!c3363g.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                m13196e(true);
            }
            return zM13227k;
        }
        if ((i10 & 4) == 0) {
            m13196e(false);
        }
        if (!c3363g.hasSubMenu()) {
            c3363g.m13240x(new SubMenuC3369m(m13209u(), this, c3363g));
        }
        SubMenuC3369m subMenuC3369m = (SubMenuC3369m) c3363g.getSubMenu();
        if (z10) {
            abstractC1624bMo2351b.mo6233e(subMenuC3369m);
        }
        boolean zM13164j = m13164j(subMenuC3369m, interfaceC3366j) | zM13227k;
        if (!zM13164j) {
            m13196e(true);
        }
        return zM13164j;
    }

    /* JADX INFO: renamed from: P */
    public void m13179P(InterfaceC3366j interfaceC3366j) {
        for (WeakReference weakReference : this.f12167w) {
            InterfaceC3366j interfaceC3366j2 = (InterfaceC3366j) weakReference.get();
            if (interfaceC3366j2 == null || interfaceC3366j2 == interfaceC3366j) {
                this.f12167w.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m13180Q(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo13208t());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC3369m) item.getSubMenu()).m13180Q(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: R */
    public void m13181R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC3369m) item.getSubMenu()).m13181R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo13208t(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: S */
    public void mo13182S(a aVar) {
        this.f12149e = aVar;
    }

    /* JADX INFO: renamed from: T */
    public C3361e m13183T(int i10) {
        this.f12156l = i10;
        return this;
    }

    /* JADX INFO: renamed from: U */
    void m13184U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f12150f.size();
        m13197e0();
        for (int i10 = 0; i10 < size; i10++) {
            C3363g c3363g = (C3363g) this.f12150f.get(i10);
            if (c3363g.getGroupId() == groupId && c3363g.m13229m() && c3363g.isCheckable()) {
                c3363g.m13235s(c3363g == menuItem);
            }
        }
        m13195d0();
    }

    /* JADX INFO: renamed from: V */
    protected C3361e m13185V(int i10) {
        m13160X(0, null, i10, null, null);
        return this;
    }

    /* JADX INFO: renamed from: W */
    protected C3361e m13186W(Drawable drawable) {
        m13160X(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: renamed from: Y */
    protected C3361e m13187Y(int i10) {
        m13160X(i10, null, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    protected C3361e m13188Z(CharSequence charSequence) {
        m13160X(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected MenuItem m13189a(int i10, int i11, int i12, CharSequence charSequence) {
        int iM13158B = m13158B(i12);
        C3363g c3363gM13162g = m13162g(i10, i11, i12, iM13158B, charSequence, this.f12156l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f12157m;
        if (contextMenuInfo != null) {
            c3363gM13162g.m13238v(contextMenuInfo);
        }
        ArrayList arrayList = this.f12150f;
        arrayList.add(m13165n(arrayList, iM13158B), c3363gM13162g);
        m13176L(true);
        return c3363gM13162g;
    }

    /* JADX INFO: renamed from: a0 */
    protected C3361e m13190a0(View view) {
        m13160X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m13189a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f12145a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public void m13191b(InterfaceC3366j interfaceC3366j) {
        m13193c(interfaceC3366j, this.f12145a);
    }

    /* JADX INFO: renamed from: b0 */
    public void m13192b0(boolean z10) {
        this.f12170z = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m13193c(InterfaceC3366j interfaceC3366j, Context context) {
        this.f12167w.add(new WeakReference(interfaceC3366j));
        interfaceC3366j.mo13118h(context, this);
        this.f12155k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        C3363g c3363g = this.f12168x;
        if (c3363g != null) {
            mo13198f(c3363g);
        }
        this.f12150f.clear();
        m13176L(true);
    }

    public void clearHeader() {
        this.f12159o = null;
        this.f12158n = null;
        this.f12160p = null;
        m13176L(false);
    }

    @Override // android.view.Menu
    public void close() {
        m13196e(true);
    }

    /* JADX INFO: renamed from: d */
    public void m13194d() {
        a aVar = this.f12149e;
        if (aVar != null) {
            aVar.mo12919b(this);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m13195d0() {
        this.f12161q = false;
        if (this.f12162r) {
            this.f12162r = false;
            m13176L(this.f12163s);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13196e(boolean z10) {
        if (this.f12165u) {
            return;
        }
        this.f12165u = true;
        for (WeakReference weakReference : this.f12167w) {
            InterfaceC3366j interfaceC3366j = (InterfaceC3366j) weakReference.get();
            if (interfaceC3366j == null) {
                this.f12167w.remove(weakReference);
            } else {
                interfaceC3366j.mo13113b(this, z10);
            }
        }
        this.f12165u = false;
    }

    /* JADX INFO: renamed from: e0 */
    public void m13197e0() {
        if (this.f12161q) {
            return;
        }
        this.f12161q = true;
        this.f12162r = false;
        this.f12163s = false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo13198f(C3363g c3363g) {
        boolean zMo13115e = false;
        if (!this.f12167w.isEmpty() && this.f12168x == c3363g) {
            m13197e0();
            for (WeakReference weakReference : this.f12167w) {
                InterfaceC3366j interfaceC3366j = (InterfaceC3366j) weakReference.get();
                if (interfaceC3366j != null) {
                    zMo13115e = interfaceC3366j.mo13115e(this, c3363g);
                    if (zMo13115e) {
                        break;
                    }
                } else {
                    this.f12167w.remove(weakReference);
                }
            }
            m13195d0();
            if (zMo13115e) {
                this.f12168x = null;
            }
        }
        return zMo13115e;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            C3363g c3363g = (C3363g) this.f12150f.get(i11);
            if (c3363g.getItemId() == i10) {
                return c3363g;
            }
            if (c3363g.hasSubMenu() && (menuItemFindItem = c3363g.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return (MenuItem) this.f12150f.get(i10);
    }

    /* JADX INFO: renamed from: h */
    boolean mo13199h(C3361e c3361e, MenuItem menuItem) {
        a aVar = this.f12149e;
        return aVar != null && aVar.mo12917a(c3361e, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f12170z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C3363g) this.f12150f.get(i10)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return m13204p(i10, keyEvent) != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo13200k(C3363g c3363g) {
        boolean zMo13116f = false;
        if (this.f12167w.isEmpty()) {
            return false;
        }
        m13197e0();
        for (WeakReference weakReference : this.f12167w) {
            InterfaceC3366j interfaceC3366j = (InterfaceC3366j) weakReference.get();
            if (interfaceC3366j != null) {
                zMo13116f = interfaceC3366j.mo13116f(this, c3363g);
                if (zMo13116f) {
                    break;
                }
            } else {
                this.f12167w.remove(weakReference);
            }
        }
        m13195d0();
        if (zMo13116f) {
            this.f12168x = c3363g;
        }
        return zMo13116f;
    }

    /* JADX INFO: renamed from: l */
    public int m13201l(int i10) {
        return m13202m(i10, 0);
    }

    /* JADX INFO: renamed from: m */
    public int m13202m(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (((C3363g) this.f12150f.get(i11)).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public int m13203o(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C3363g) this.f12150f.get(i11)).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    C3363g m13204p(int i10, KeyEvent keyEvent) {
        ArrayList arrayList = this.f12166v;
        arrayList.clear();
        m13205q(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C3363g) arrayList.get(0);
        }
        boolean zMo13172H = mo13172H();
        for (int i11 = 0; i11 < size; i11++) {
            C3363g c3363g = (C3363g) arrayList.get(i11);
            char alphabeticShortcut = zMo13172H ? c3363g.getAlphabeticShortcut() : c3363g.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo13172H && alphabeticShortcut == '\b' && i10 == 67))) {
                return c3363g;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return m13177M(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        C3363g c3363gM13204p = m13204p(i10, keyEvent);
        boolean zM13177M = c3363gM13204p != null ? m13177M(c3363gM13204p, i11) : false;
        if ((i11 & 2) != 0) {
            m13196e(true);
        }
        return zM13177M;
    }

    /* JADX INFO: renamed from: q */
    void m13205q(List list, int i10, KeyEvent keyEvent) {
        boolean zMo13172H = mo13172H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f12150f.size();
            for (int i11 = 0; i11 < size; i11++) {
                C3363g c3363g = (C3363g) this.f12150f.get(i11);
                if (c3363g.hasSubMenu()) {
                    ((C3361e) c3363g.getSubMenu()).m13205q(list, i10, keyEvent);
                }
                char alphabeticShortcut = zMo13172H ? c3363g.getAlphabeticShortcut() : c3363g.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo13172H ? c3363g.getAlphabeticModifiers() : c3363g.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo13172H && alphabeticShortcut == '\b' && i10 == 67)) && c3363g.isEnabled()) {
                        list.add(c3363g);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m13206r() {
        ArrayList arrayListM13169E = m13169E();
        if (this.f12155k) {
            boolean zMo13136d = false;
            for (WeakReference weakReference : this.f12167w) {
                InterfaceC3366j interfaceC3366j = (InterfaceC3366j) weakReference.get();
                if (interfaceC3366j == null) {
                    this.f12167w.remove(weakReference);
                } else {
                    zMo13136d |= interfaceC3366j.mo13136d();
                }
            }
            if (zMo13136d) {
                this.f12153i.clear();
                this.f12154j.clear();
                int size = arrayListM13169E.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C3363g c3363g = (C3363g) arrayListM13169E.get(i10);
                    if (c3363g.m13228l()) {
                        this.f12153i.add(c3363g);
                    } else {
                        this.f12154j.add(c3363g);
                    }
                }
            } else {
                this.f12153i.clear();
                this.f12154j.clear();
                this.f12154j.addAll(m13169E());
            }
            this.f12155k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iM13201l = m13201l(i10);
        if (iM13201l >= 0) {
            int size = this.f12150f.size() - iM13201l;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || ((C3363g) this.f12150f.get(iM13201l)).getGroupId() != i10) {
                    break;
                }
                m13159O(iM13201l, false);
                i11 = i12;
            }
            m13176L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        m13159O(m13203o(i10), true);
    }

    /* JADX INFO: renamed from: s */
    public ArrayList m13207s() {
        m13206r();
        return this.f12153i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f12150f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3363g c3363g = (C3363g) this.f12150f.get(i11);
            if (c3363g.getGroupId() == i10) {
                c3363g.m13236t(z11);
                c3363g.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f12169y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f12150f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3363g c3363g = (C3363g) this.f12150f.get(i11);
            if (c3363g.getGroupId() == i10) {
                c3363g.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f12150f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C3363g c3363g = (C3363g) this.f12150f.get(i11);
            if (c3363g.getGroupId() == i10 && c3363g.m13241y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            m13176L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f12147c = z10;
        m13176L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f12150f.size();
    }

    /* JADX INFO: renamed from: t */
    protected String mo13208t() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: u */
    public Context m13209u() {
        return this.f12145a;
    }

    /* JADX INFO: renamed from: v */
    public C3363g m13210v() {
        return this.f12168x;
    }

    /* JADX INFO: renamed from: w */
    public Drawable m13211w() {
        return this.f12159o;
    }

    /* JADX INFO: renamed from: x */
    public CharSequence m13212x() {
        return this.f12158n;
    }

    /* JADX INFO: renamed from: y */
    public View m13213y() {
        return this.f12160p;
    }

    /* JADX INFO: renamed from: z */
    public ArrayList m13214z() {
        m13206r();
        return this.f12154j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return m13189a(0, 0, 0, this.f12146b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f12146b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m13189a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        C3363g c3363g = (C3363g) m13189a(i10, i11, i12, charSequence);
        SubMenuC3369m subMenuC3369m = new SubMenuC3369m(this.f12145a, this, c3363g);
        c3363g.m13240x(subMenuC3369m);
        return subMenuC3369m;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return m13189a(i10, i11, i12, this.f12146b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f12146b.getString(i13));
    }

    /* JADX INFO: renamed from: D */
    public C3361e mo13168D() {
        return this;
    }
}
