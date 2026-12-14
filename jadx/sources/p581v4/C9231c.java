package p581v4;

import android.content.Context;
import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5048G;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.C5044C;
import com.facebook.soloader.C5052c;
import com.facebook.soloader.C5055f;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: v4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9231c implements InterfaceC9236h {

    /* JADX INFO: renamed from: a */
    private final Context f34734a;

    public C9231c(Context context) {
        this.f34734a = context;
    }

    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        if (!(unsatisfiedLinkError instanceof C5044C)) {
            return false;
        }
        AbstractC5065p.m22182b("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.f34734a.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            AbstractC5065p.m22182b("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC5046E abstractC5046E : abstractC5046EArr) {
            if (abstractC5046E instanceof C5052c) {
                C5052c c5052c = (C5052c) abstractC5046E;
                try {
                    for (AbstractC5048G.c cVar : c5052c.mo22096o()) {
                        if (!new File(file, cVar.f20114a).exists()) {
                            arrayList.add(cVar.f20114a);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        AbstractC5065p.m22182b("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                        c5052c.mo22084e(0);
                        break;
                    }
                    AbstractC5065p.m22182b("SoLoader", "No libraries missing from " + file);
                    return false;
                } catch (Exception e10) {
                    AbstractC5065p.m22183c("SoLoader", "Encountered an exception while recovering from /data/app failure ", e10);
                    return false;
                }
            }
        }
        for (AbstractC5046E abstractC5046E2 : abstractC5046EArr) {
            if ((abstractC5046E2 instanceof C5055f) && !(abstractC5046E2 instanceof C5052c)) {
                ((C5055f) abstractC5046E2).m22171h();
            }
        }
        AbstractC5065p.m22182b("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
