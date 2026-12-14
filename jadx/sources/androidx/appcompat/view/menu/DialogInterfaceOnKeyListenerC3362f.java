package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC3324b;
import p376f.AbstractC6396g;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnKeyListenerC3362f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC3366j.a {

    /* JADX INFO: renamed from: a */
    private C3361e f12171a;

    /* JADX INFO: renamed from: b */
    private DialogInterfaceC3324b f12172b;

    /* JADX INFO: renamed from: c */
    C3359c f12173c;

    /* JADX INFO: renamed from: d */
    private InterfaceC3366j.a f12174d;

    public DialogInterfaceOnKeyListenerC3362f(C3361e c3361e) {
        this.f12171a = c3361e;
    }

    /* JADX INFO: renamed from: a */
    public void m13215a() {
        DialogInterfaceC3324b dialogInterfaceC3324b = this.f12172b;
        if (dialogInterfaceC3324b != null) {
            dialogInterfaceC3324b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
    /* JADX INFO: renamed from: b */
    public void mo12935b(C3361e c3361e, boolean z10) {
        if (z10 || c3361e == this.f12171a) {
            m13215a();
        }
        InterfaceC3366j.a aVar = this.f12174d;
        if (aVar != null) {
            aVar.mo12935b(c3361e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
    /* JADX INFO: renamed from: c */
    public boolean mo12936c(C3361e c3361e) {
        InterfaceC3366j.a aVar = this.f12174d;
        if (aVar != null) {
            return aVar.mo12936c(c3361e);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m13216d(IBinder iBinder) {
        C3361e c3361e = this.f12171a;
        DialogInterfaceC3324b.a aVar = new DialogInterfaceC3324b.a(c3361e.m13209u());
        C3359c c3359c = new C3359c(aVar.m12790b(), AbstractC6396g.f24393j);
        this.f12173c = c3359c;
        c3359c.mo13117g(this);
        this.f12171a.m13191b(this.f12173c);
        aVar.m12791c(this.f12173c.m13150a(), this);
        View viewM13213y = c3361e.m13213y();
        if (viewM13213y != null) {
            aVar.m12792d(viewM13213y);
        } else {
            aVar.m12793e(c3361e.m13211w()).m12801m(c3361e.m13212x());
        }
        aVar.m12798j(this);
        DialogInterfaceC3324b dialogInterfaceC3324bM12789a = aVar.m12789a();
        this.f12172b = dialogInterfaceC3324bM12789a;
        dialogInterfaceC3324bM12789a.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f12172b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f12172b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f12171a.m13177M((C3363g) this.f12173c.m13150a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f12173c.mo13113b(this.f12171a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f12172b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f12172b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f12171a.m13196e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f12171a.performShortcut(i10, keyEvent, 0);
    }
}
