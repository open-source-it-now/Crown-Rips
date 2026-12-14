package p363e0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.C3650e;

/* JADX INFO: renamed from: e0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C6094e implements KeyListener {

    /* JADX INFO: renamed from: a */
    private final KeyListener f23051a;

    /* JADX INFO: renamed from: b */
    private final a f23052b;

    /* JADX INFO: renamed from: e0.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m25835a(Editable editable, int i10, KeyEvent keyEvent) {
            return C3650e.m15639g(editable, i10, keyEvent);
        }
    }

    C6094e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f23051a.clearMetaKeyState(view, editable, i10);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f23051a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f23052b.m25835a(editable, i10, keyEvent) || this.f23051a.onKeyDown(view, editable, i10, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f23051a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f23051a.onKeyUp(view, editable, i10, keyEvent);
    }

    C6094e(KeyListener keyListener, a aVar) {
        this.f23051a = keyListener;
        this.f23052b = aVar;
    }
}
