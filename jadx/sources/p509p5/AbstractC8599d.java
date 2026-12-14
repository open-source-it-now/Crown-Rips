package p509p5;

import android.content.Context;

/* JADX INFO: renamed from: p5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8599d {
    /* JADX INFO: renamed from: a */
    public static InterfaceC8598c m37143a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new C8603h(new C8608m(context));
    }
}
