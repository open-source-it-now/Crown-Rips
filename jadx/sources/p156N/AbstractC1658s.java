package p156N;

import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: N.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1658s {

    /* JADX INFO: renamed from: N.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6372a(View view, KeyEvent keyEvent) {
        return AbstractC1618W.m6101h(view, keyEvent);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6373b(a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        return aVar.superDispatchKeyEvent(keyEvent);
    }
}
