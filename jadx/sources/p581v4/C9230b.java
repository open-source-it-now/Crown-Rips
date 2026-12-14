package p581v4;

import android.content.Context;
import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.C5071v;
import java.io.File;

/* JADX INFO: renamed from: v4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9230b implements InterfaceC9236h {

    /* JADX INFO: renamed from: a */
    private final Context f34732a;

    /* JADX INFO: renamed from: b */
    private final C9229a f34733b;

    public C9230b(Context context, C9229a c9229a) {
        this.f34732a = context;
        this.f34733b = c9229a;
    }

    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        String str = this.f34732a.getApplicationInfo().sourceDir;
        if (new File(str).exists()) {
            AbstractC5065p.m22187g("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
            return false;
        }
        StringBuilder sb2 = new StringBuilder("Base apk does not exist: ");
        sb2.append(str);
        sb2.append(". ");
        this.f34733b.m39642b(sb2);
        throw new C5071v(sb2.toString(), unsatisfiedLinkError);
    }
}
