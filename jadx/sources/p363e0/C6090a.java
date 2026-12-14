package p363e0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.google.android.gms.common.api.Api;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: e0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6090a {

    /* JADX INFO: renamed from: a */
    private final b f23037a;

    /* JADX INFO: renamed from: b */
    private int f23038b = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: c */
    private int f23039c = 0;

    /* JADX INFO: renamed from: e0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends b {

        /* JADX INFO: renamed from: a */
        private final EditText f23040a;

        /* JADX INFO: renamed from: b */
        private final C6096g f23041b;

        a(EditText editText, boolean z10) {
            this.f23040a = editText;
            C6096g c6096g = new C6096g(editText, z10);
            this.f23041b = c6096g;
            editText.addTextChangedListener(c6096g);
            editText.setEditableFactory(C6091b.getInstance());
        }

        @Override // p363e0.C6090a.b
        /* JADX INFO: renamed from: a */
        KeyListener mo25826a(KeyListener keyListener) {
            if (keyListener instanceof C6094e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C6094e(keyListener);
        }

        @Override // p363e0.C6090a.b
        /* JADX INFO: renamed from: b */
        InputConnection mo25827b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof C6092c ? inputConnection : new C6092c(this.f23040a, inputConnection, editorInfo);
        }

        @Override // p363e0.C6090a.b
        /* JADX INFO: renamed from: c */
        void mo25828c(boolean z10) {
            this.f23041b.m25858c(z10);
        }
    }

    /* JADX INFO: renamed from: e0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract KeyListener mo25826a(KeyListener keyListener);

        /* JADX INFO: renamed from: b */
        abstract InputConnection mo25827b(InputConnection inputConnection, EditorInfo editorInfo);

        /* JADX INFO: renamed from: c */
        abstract void mo25828c(boolean z10);
    }

    public C6090a(EditText editText, boolean z10) {
        AbstractC1455f.m5378h(editText, "editText cannot be null");
        this.f23037a = new a(editText, z10);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m25823a(KeyListener keyListener) {
        return this.f23037a.mo25826a(keyListener);
    }

    /* JADX INFO: renamed from: b */
    public InputConnection m25824b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f23037a.mo25827b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: c */
    public void m25825c(boolean z10) {
        this.f23037a.mo25828c(z10);
    }
}
