package p025C0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0261q {

    /* JADX INFO: renamed from: C0.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        static final C0244F f1034a = new C0244F(AbstractC0261q.m982d().getWebkitToCompatConverter());
    }

    /* JADX INFO: renamed from: C0.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: a */
        static final InterfaceC0263s f1035a = AbstractC0261q.m979a();
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC0263s m979a() {
        try {
            return new C0239A((WebViewProviderFactoryBoundaryInterface) AbstractC9469a.m40245a(WebViewProviderFactoryBoundaryInterface.class, m980b()));
        } catch (ClassNotFoundException unused) {
            return new C0250f();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    private static InvocationHandler m980b() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, m983e()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* JADX INFO: renamed from: c */
    public static C0244F m981c() {
        return a.f1034a;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC0263s m982d() {
        return b.f1035a;
    }

    /* JADX INFO: renamed from: e */
    public static ClassLoader m983e() {
        return AbstractC0247c.m966a();
    }
}
