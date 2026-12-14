package p366e3;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.InterfaceC3315d;
import com.facebook.C4322M;
import com.facebook.C5106z;
import com.facebook.InterfaceC4473r;
import com.facebook.InterfaceC5078v;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6141k {

    /* JADX INFO: renamed from: f */
    public static final a f23282f = new a(null);

    /* JADX INFO: renamed from: g */
    public static final Object f23283g = new Object();

    /* JADX INFO: renamed from: a */
    private final Activity f23284a;

    /* JADX INFO: renamed from: b */
    private final C6106B f23285b;

    /* JADX INFO: renamed from: c */
    private List f23286c;

    /* JADX INFO: renamed from: d */
    private int f23287d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4473r f23288e;

    /* JADX INFO: renamed from: e3.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: e3.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public abstract class b {

        /* JADX INFO: renamed from: a */
        private Object f23289a = AbstractC6141k.f23283g;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo22042a(Object obj, boolean z10);

        /* JADX INFO: renamed from: b */
        public abstract C6130a mo22043b(Object obj);

        /* JADX INFO: renamed from: c */
        public Object mo22055c() {
            return this.f23289a;
        }
    }

    protected AbstractC6141k(Activity activity, int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f23284a = activity;
        this.f23285b = null;
        this.f23287d = i10;
        this.f23288e = null;
    }

    /* JADX INFO: renamed from: a */
    private final List m26276a() {
        if (this.f23286c == null) {
            this.f23286c = mo22038g();
        }
        List list = this.f23286c;
        Intrinsics.m34620e(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
        return list;
    }

    /* JADX INFO: renamed from: d */
    private final C6130a m26277d(Object obj, Object obj2) {
        C6130a c6130aMo22043b;
        boolean z10 = obj2 == f23283g;
        Iterator it = m26276a().iterator();
        while (true) {
            if (!it.hasNext()) {
                c6130aMo22043b = null;
                break;
            }
            b bVar = (b) it.next();
            if (z10 || C6124U.m26090e(bVar.mo22055c(), obj2)) {
                if (bVar.mo22042a(obj, true)) {
                    try {
                        c6130aMo22043b = bVar.mo22043b(obj);
                        break;
                    } catch (C5106z e10) {
                        C6130a c6130aMo22037e = mo22037e();
                        C6140j.m26270l(c6130aMo22037e, e10);
                        c6130aMo22043b = c6130aMo22037e;
                    }
                }
            }
        }
        if (c6130aMo22043b != null) {
            return c6130aMo22043b;
        }
        C6130a c6130aMo22037e2 = mo22037e();
        C6140j.m26266h(c6130aMo22037e2);
        return c6130aMo22037e2;
    }

    /* JADX INFO: renamed from: i */
    private final void m26278i(InterfaceC4473r interfaceC4473r) {
        InterfaceC4473r interfaceC4473r2 = this.f23288e;
        if (interfaceC4473r2 == null) {
            this.f23288e = interfaceC4473r;
        } else if (interfaceC4473r2 != interfaceC4473r) {
            Log.w("FacebookDialog", "You're registering a callback on a Facebook dialog with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m26279b(Object obj) {
        return m26280c(obj, f23283g);
    }

    /* JADX INFO: renamed from: c */
    protected boolean m26280c(Object obj, Object mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        boolean z10 = mode == f23283g;
        for (b bVar : m26276a()) {
            if (z10 || C6124U.m26090e(bVar.mo22055c(), mode)) {
                if (bVar.mo22042a(obj, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    protected abstract C6130a mo22037e();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: f */
    public final Activity m26281f() {
        Activity activity = this.f23284a;
        if (activity != null) {
            return activity;
        }
        C6106B c6106b = this.f23285b;
        if (c6106b != null) {
            return c6106b.m25919a();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected abstract List mo22038g();

    /* JADX INFO: renamed from: h */
    public final int m26282h() {
        return this.f23287d;
    }

    /* JADX INFO: renamed from: j */
    public void m26283j(InterfaceC4473r callbackManager, InterfaceC5078v callback) {
        Intrinsics.checkNotNullParameter(callbackManager, "callbackManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!(callbackManager instanceof C6135e)) {
            throw new C5106z("Unexpected CallbackManager, please use the provided Factory.");
        }
        m26278i(callbackManager);
        mo22039k((C6135e) callbackManager, callback);
    }

    /* JADX INFO: renamed from: k */
    protected abstract void mo22039k(C6135e c6135e, InterfaceC5078v interfaceC5078v);

    /* JADX INFO: renamed from: l */
    public final void m26284l(InterfaceC4473r interfaceC4473r) {
        this.f23288e = interfaceC4473r;
    }

    /* JADX INFO: renamed from: m */
    public void m26285m(Object obj) {
        mo26286n(obj, f23283g);
    }

    /* JADX INFO: renamed from: n */
    protected void mo26286n(Object obj, Object mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        C6130a c6130aM26277d = m26277d(obj, mode);
        if (c6130aM26277d == null) {
            Log.e("FacebookDialog", "No code path should ever result in a null appCall");
            if (C4322M.m18976G()) {
                throw new IllegalStateException("No code path should ever result in a null appCall");
            }
            return;
        }
        if (m26281f() instanceof InterfaceC3315d) {
            ComponentCallbacks2 componentCallbacks2M26281f = m26281f();
            Intrinsics.m34620e(componentCallbacks2M26281f, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
            ActivityResultRegistry activityResultRegistry = ((InterfaceC3315d) componentCallbacks2M26281f).getActivityResultRegistry();
            Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "registryOwner.activityResultRegistry");
            C6140j.m26264f(c6130aM26277d, activityResultRegistry, this.f23288e);
            c6130aM26277d.m26205f();
            return;
        }
        C6106B c6106b = this.f23285b;
        if (c6106b != null) {
            C6140j.m26265g(c6130aM26277d, c6106b);
            return;
        }
        Activity activity = this.f23284a;
        if (activity != null) {
            C6140j.m26263e(c6130aM26277d, activity);
        }
    }

    protected AbstractC6141k(C6106B fragmentWrapper, int i10) {
        Intrinsics.checkNotNullParameter(fragmentWrapper, "fragmentWrapper");
        this.f23285b = fragmentWrapper;
        this.f23284a = null;
        this.f23287d = i10;
        if (fragmentWrapper.m25919a() == null) {
            throw new IllegalArgumentException("Cannot use a fragment that is not attached to an activity");
        }
    }
}
