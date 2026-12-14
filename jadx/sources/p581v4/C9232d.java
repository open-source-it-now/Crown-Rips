package p581v4;

import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5048G;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.C5044C;
import com.facebook.soloader.C5052c;

/* JADX INFO: renamed from: v4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9232d implements InterfaceC9236h {
    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        if (!(unsatisfiedLinkError instanceof C5044C)) {
            return false;
        }
        AbstractC5065p.m22182b("SoLoader", "Checking /data/data missing libraries.");
        boolean z10 = false;
        for (AbstractC5046E abstractC5046E : abstractC5046EArr) {
            if ((abstractC5046E instanceof AbstractC5048G) && !(abstractC5046E instanceof C5052c)) {
                AbstractC5048G abstractC5048G = (AbstractC5048G) abstractC5046E;
                try {
                    for (AbstractC5048G.c cVar : abstractC5048G.mo22096o()) {
                        if (abstractC5048G.m22169f(cVar.f20114a) == null) {
                            AbstractC5065p.m22182b("SoLoader", "Missing " + cVar.f20114a + " from " + abstractC5048G.mo22082c() + ", will force prepare.");
                            abstractC5048G.mo22084e(2);
                            z10 = true;
                            break;
                        }
                    }
                } catch (Exception e10) {
                    AbstractC5065p.m22183c("SoLoader", "Encountered an exception while recovering from /data/data failure ", e10);
                    return false;
                }
            }
        }
        if (z10) {
            AbstractC5065p.m22182b("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        AbstractC5065p.m22182b("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }
}
