package p581v4;

import android.content.Context;
import com.facebook.soloader.AbstractC5046E;
import com.facebook.soloader.AbstractC5065p;
import com.facebook.soloader.InterfaceC5072w;
import java.io.File;

/* JADX INFO: renamed from: v4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9235g implements InterfaceC9236h {

    /* JADX INFO: renamed from: a */
    private final Context f34740a;

    /* JADX INFO: renamed from: b */
    private final C9229a f34741b;

    /* JADX INFO: renamed from: c */
    private final int f34742c;

    public C9235g(Context context, C9229a c9229a) {
        this.f34740a = context;
        this.f34741b = c9229a;
        this.f34742c = c9229a.m39643c();
    }

    /* JADX INFO: renamed from: b */
    private boolean m39645b() {
        String strM39646c = m39646c();
        return new File(strM39646c).exists() && this.f34741b.m39641a(strM39646c);
    }

    /* JADX INFO: renamed from: c */
    private String m39646c() {
        return this.f34740a.getApplicationInfo().sourceDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private void m39647d(AbstractC5046E[] abstractC5046EArr) {
        for (int i10 = 0; i10 < abstractC5046EArr.length; i10++) {
            Object[] objArr = abstractC5046EArr[i10];
            if (objArr instanceof InterfaceC5072w) {
                abstractC5046EArr[i10] = ((InterfaceC5072w) objArr).mo22150b(this.f34740a);
            }
        }
    }

    @Override // p581v4.InterfaceC9236h
    /* JADX INFO: renamed from: a */
    public boolean mo39644a(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC5046E[] abstractC5046EArr) {
        if (m39645b()) {
            m39647d(abstractC5046EArr);
            return true;
        }
        if (this.f34742c == this.f34741b.m39643c()) {
            return false;
        }
        AbstractC5065p.m22187g("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }
}
