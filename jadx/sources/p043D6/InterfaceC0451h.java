package p043D6;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.facebook.react.AbstractActivityC4776p;
import com.facebook.react.C4797s;
import com.facebook.react.InterfaceC5016x;

/* JADX INFO: renamed from: D6.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0451h {

    /* JADX INFO: renamed from: D6.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo1724a(Runnable runnable);
    }

    /* JADX INFO: renamed from: a */
    a mo1720a(AbstractActivityC4776p abstractActivityC4776p, InterfaceC5016x interfaceC5016x);

    /* JADX INFO: renamed from: b */
    default C4797s m1721b(AbstractActivityC4776p abstractActivityC4776p, C4797s c4797s) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    default ViewGroup m1723d(Activity activity) {
        return null;
    }

    default boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return false;
    }

    default boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        return false;
    }

    default boolean onKeyUp(int i10, KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    default void m1722c(AbstractActivityC4776p abstractActivityC4776p, C4797s c4797s) {
    }
}
