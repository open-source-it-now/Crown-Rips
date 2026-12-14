package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3357a implements InterfaceC3366j {

    /* JADX INFO: renamed from: a */
    protected Context f12080a;

    /* JADX INFO: renamed from: b */
    protected Context f12081b;

    /* JADX INFO: renamed from: c */
    protected C3361e f12082c;

    /* JADX INFO: renamed from: d */
    protected LayoutInflater f12083d;

    /* JADX INFO: renamed from: e */
    protected LayoutInflater f12084e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3366j.a f12085f;

    /* JADX INFO: renamed from: i */
    private int f12086i;

    /* JADX INFO: renamed from: n */
    private int f12087n;

    /* JADX INFO: renamed from: o */
    protected InterfaceC3367k f12088o;

    /* JADX INFO: renamed from: p */
    private int f12089p;

    public AbstractC3357a(Context context, int i10, int i11) {
        this.f12080a = context;
        this.f12083d = LayoutInflater.from(context);
        this.f12086i = i10;
        this.f12087n = i11;
    }

    /* JADX INFO: renamed from: a */
    protected void m13112a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f12088o).addView(view, i10);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: b */
    public void mo13113b(C3361e c3361e, boolean z10) {
        InterfaceC3366j.a aVar = this.f12085f;
        if (aVar != null) {
            aVar.mo12935b(c3361e, z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: c */
    public void mo13114c(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f12088o;
        if (viewGroup == null) {
            return;
        }
        C3361e c3361e = this.f12082c;
        int i10 = 0;
        if (c3361e != null) {
            c3361e.m13206r();
            ArrayList arrayListM13169E = this.f12082c.m13169E();
            int size = arrayListM13169E.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                C3363g c3363g = (C3363g) arrayListM13169E.get(i12);
                if (mo13127q(i11, c3363g)) {
                    View childAt = viewGroup.getChildAt(i11);
                    C3363g itemData = childAt instanceof InterfaceC3367k.a ? ((InterfaceC3367k.a) childAt).getItemData() : null;
                    View viewMo13124n = mo13124n(c3363g, childAt, viewGroup);
                    if (c3363g != itemData) {
                        viewMo13124n.setPressed(false);
                        viewMo13124n.jumpDrawablesToCurrentState();
                    }
                    if (viewMo13124n != childAt) {
                        m13112a(viewMo13124n, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!mo13122l(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: e */
    public boolean mo13115e(C3361e c3361e, C3363g c3363g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: f */
    public boolean mo13116f(C3361e c3361e, C3363g c3363g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: g */
    public void mo13117g(InterfaceC3366j.a aVar) {
        this.f12085f = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: h */
    public void mo13118h(Context context, C3361e c3361e) {
        this.f12081b = context;
        this.f12084e = LayoutInflater.from(context);
        this.f12082c = c3361e;
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo13119i(C3363g c3363g, InterfaceC3367k.a aVar);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: j */
    public boolean mo13120j(SubMenuC3369m subMenuC3369m) {
        InterfaceC3366j.a aVar = this.f12085f;
        C3361e c3361e = subMenuC3369m;
        if (aVar == null) {
            return false;
        }
        if (subMenuC3369m == null) {
            c3361e = this.f12082c;
        }
        return aVar.mo12936c(c3361e);
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC3367k.a m13121k(ViewGroup viewGroup) {
        return (InterfaceC3367k.a) this.f12083d.inflate(this.f12087n, viewGroup, false);
    }

    /* JADX INFO: renamed from: l */
    protected boolean mo13122l(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC3366j.a m13123m() {
        return this.f12085f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public View mo13124n(C3363g c3363g, View view, ViewGroup viewGroup) {
        InterfaceC3367k.a aVarM13121k = view instanceof InterfaceC3367k.a ? (InterfaceC3367k.a) view : m13121k(viewGroup);
        mo13119i(c3363g, aVarM13121k);
        return (View) aVarM13121k;
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC3367k mo13125o(ViewGroup viewGroup) {
        if (this.f12088o == null) {
            InterfaceC3367k interfaceC3367k = (InterfaceC3367k) this.f12083d.inflate(this.f12086i, viewGroup, false);
            this.f12088o = interfaceC3367k;
            interfaceC3367k.mo13105b(this.f12082c);
            mo13114c(true);
        }
        return this.f12088o;
    }

    /* JADX INFO: renamed from: p */
    public void m13126p(int i10) {
        this.f12089p = i10;
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo13127q(int i10, C3363g c3363g);
}
