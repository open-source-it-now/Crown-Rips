package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.C3503q;
import java.util.ArrayList;
import p060F.InterfaceMenuC0578a;
import p060F.InterfaceMenuItemC0579b;
import p439k.MenuC7812d;
import p439k.MenuItemC7811c;

/* JADX INFO: renamed from: androidx.appcompat.view.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3351f extends ActionMode {

    /* JADX INFO: renamed from: a */
    final Context f11991a;

    /* JADX INFO: renamed from: b */
    final AbstractC3347b f11992b;

    /* JADX INFO: renamed from: androidx.appcompat.view.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a implements AbstractC3347b.a {

        /* JADX INFO: renamed from: a */
        final ActionMode.Callback f11993a;

        /* JADX INFO: renamed from: b */
        final Context f11994b;

        /* JADX INFO: renamed from: c */
        final ArrayList f11995c = new ArrayList();

        /* JADX INFO: renamed from: d */
        final C3503q f11996d = new C3503q();

        public a(Context context, ActionMode.Callback callback) {
            this.f11994b = context;
            this.f11993a = callback;
        }

        /* JADX INFO: renamed from: f */
        private Menu m13066f(Menu menu) {
            Menu menu2 = (Menu) this.f11996d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC7812d menuC7812d = new MenuC7812d(this.f11994b, (InterfaceMenuC0578a) menu);
            this.f11996d.put(menu, menuC7812d);
            return menuC7812d;
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: a */
        public void mo12937a(AbstractC3347b abstractC3347b) {
            this.f11993a.onDestroyActionMode(m13067e(abstractC3347b));
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: b */
        public boolean mo12938b(AbstractC3347b abstractC3347b, Menu menu) {
            return this.f11993a.onCreateActionMode(m13067e(abstractC3347b), m13066f(menu));
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: c */
        public boolean mo12939c(AbstractC3347b abstractC3347b, Menu menu) {
            return this.f11993a.onPrepareActionMode(m13067e(abstractC3347b), m13066f(menu));
        }

        @Override // androidx.appcompat.view.AbstractC3347b.a
        /* JADX INFO: renamed from: d */
        public boolean mo12940d(AbstractC3347b abstractC3347b, MenuItem menuItem) {
            return this.f11993a.onActionItemClicked(m13067e(abstractC3347b), new MenuItemC7811c(this.f11994b, (InterfaceMenuItemC0579b) menuItem));
        }

        /* JADX INFO: renamed from: e */
        public ActionMode m13067e(AbstractC3347b abstractC3347b) {
            int size = this.f11995c.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3351f c3351f = (C3351f) this.f11995c.get(i10);
                if (c3351f != null && c3351f.f11992b == abstractC3347b) {
                    return c3351f;
                }
            }
            C3351f c3351f2 = new C3351f(this.f11994b, abstractC3347b);
            this.f11995c.add(c3351f2);
            return c3351f2;
        }
    }

    public C3351f(Context context, AbstractC3347b abstractC3347b) {
        this.f11991a = context;
        this.f11992b = abstractC3347b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f11992b.mo13036c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f11992b.mo13037d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC7812d(this.f11991a, (InterfaceMenuC0578a) this.f11992b.mo13038e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f11992b.mo13039f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f11992b.mo13040g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f11992b.m13057h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f11992b.mo13041i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f11992b.m13058j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f11992b.mo13042k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f11992b.mo13043l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f11992b.mo13044m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f11992b.mo13046o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f11992b.m13059p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f11992b.mo13048r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f11992b.mo13049s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f11992b.mo13045n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f11992b.mo13047q(i10);
    }
}
