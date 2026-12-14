package androidx.loader.app;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC3728J;
import androidx.lifecycle.InterfaceC3752m;
import androidx.loader.content.AbstractC3770c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.loader.app.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3766a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        AbstractC3770c onCreateLoader(int i10, Bundle bundle);

        void onLoadFinished(AbstractC3770c abstractC3770c, Object obj);

        void onLoaderReset(AbstractC3770c abstractC3770c);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC3766a m16317b(InterfaceC3752m interfaceC3752m) {
        return new C3767b(interfaceC3752m, ((InterfaceC3728J) interfaceC3752m).getViewModelStore());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo16318a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: c */
    public abstract AbstractC3770c mo16319c(int i10, Bundle bundle, a aVar);

    /* JADX INFO: renamed from: d */
    public abstract void mo16320d();
}
