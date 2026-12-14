package expo.modules.updates;

import android.app.Application;
import android.content.Context;
import com.facebook.react.AbstractActivityC4776p;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.bridge.ReactContext;
import expo.modules.updates.UpdatesPackage;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p043D6.InterfaceC0445b;
import p043D6.InterfaceC0450g;
import p043D6.InterfaceC0451h;
import p043D6.InterfaceC0453j;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\f¨\u0006\u0012"}, m34231d2 = {"Lexpo/modules/updates/UpdatesPackage;", "LD6/g;", "<init>", "()V", "", "j", "()Z", "Landroid/content/Context;", "context", "", "LD6/j;", "a", "(Landroid/content/Context;)Ljava/util/List;", "activityContext", "LD6/h;", "e", "LD6/b;", "d", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class UpdatesPackage implements InterfaceC0450g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final String f24053b = UpdatesPackage.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static final boolean f24054c = false;

    /* JADX INFO: renamed from: d */
    private static final boolean f24055d = false;

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m27066a() {
            return UpdatesPackage.f24055d;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m27067b() {
            return UpdatesPackage.f24054c;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6354b implements InterfaceC0445b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f24057b;

        C6354b(Context context) {
            this.f24057b = context;
        }

        @Override // p043D6.InterfaceC0445b
        /* JADX INFO: renamed from: a */
        public void mo1712a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            super.mo1712a(application);
            if (UpdatesPackage.this.m27065j()) {
                C6373f.m27257c(this.f24057b, false, 2, null);
                C6373f.m27255a().mo27084b();
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6355c implements InterfaceC0451h {

        /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f24058a;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Context f24060c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ boolean f24061d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ Runnable f24062e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, boolean z10, Runnable runnable, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f24060c = context;
                this.f24061d = z10;
                this.f24062e = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return C6355c.this.new a(this.f24060c, this.f24061d, this.f24062e, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
            
                if (r6.m27072i(r1, r5) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f24058a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        AbstractC8209n.m35242b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC8209n.m35242b(obj);
                    }
                    return Unit.f30640a;
                }
                AbstractC8209n.m35242b(obj);
                C6355c c6355c = C6355c.this;
                Context context = this.f24060c;
                Intrinsics.m34619d(context);
                boolean z10 = this.f24061d;
                this.f24058a = 1;
                if (c6355c.m27073j(context, z10, this) != objE) {
                }
                return objE;
                C6355c c6355c2 = C6355c.this;
                Runnable runnable = this.f24062e;
                Intrinsics.m34619d(runnable);
                this.f24058a = 2;
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f24063a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Runnable f24064b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Runnable runnable, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f24064b = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new b(this.f24064b, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f24063a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                this.f24064b.run();
                return Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$c$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f24065a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Context f24066b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ boolean f24067c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Context context, boolean z10, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f24066b = context;
                this.f24067c = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new c(this.f24066b, this.f24067c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f24065a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                if (!UpdatesPackage.INSTANCE.m27066a()) {
                    C6373f.m27256b(this.f24066b, this.f24067c);
                    C6373f.m27255a().mo27084b();
                }
                return Unit.f30640a;
            }
        }

        C6355c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final void m27071h(C6355c c6355c, Context context, boolean z10, Runnable runnable) {
            AbstractC2007k.m7755d(AbstractC1958P.m7654a(C1995f0.m7739b()), null, null, c6355c.new a(context, z10, runnable, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public final Object m27072i(Runnable runnable, InterfaceC8486c interfaceC8486c) {
            Object objM7749g = AbstractC2003i.m7749g(C1995f0.m7740c(), new b(runnable, null), interfaceC8486c);
            return objM7749g == AbstractC8638b.m37196e() ? objM7749g : Unit.f30640a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final Object m27073j(Context context, boolean z10, InterfaceC8486c interfaceC8486c) {
            Object objM7749g = AbstractC2003i.m7749g(C1995f0.m7739b(), new c(context, z10, null), interfaceC8486c);
            return objM7749g == AbstractC8638b.m37196e() ? objM7749g : Unit.f30640a;
        }

        @Override // p043D6.InterfaceC0451h
        /* JADX INFO: renamed from: a */
        public InterfaceC0451h.a mo1720a(AbstractActivityC4776p activity, InterfaceC5016x reactHost) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(reactHost, "reactHost");
            Companion companion = UpdatesPackage.INSTANCE;
            if (companion.m27066a()) {
                return null;
            }
            final Context applicationContext = activity.getApplicationContext();
            InterfaceC0145f interfaceC0145fMo20876l = reactHost.getDevSupportManager();
            final boolean zMo599n = interfaceC0145fMo20876l != null ? interfaceC0145fMo20876l.mo599n() : false;
            if (!zMo599n || companion.m27067b()) {
                return new InterfaceC0451h.a() { // from class: M7.g
                    @Override // p043D6.InterfaceC0451h.a
                    /* JADX INFO: renamed from: a */
                    public final void mo1724a(Runnable runnable) {
                        UpdatesPackage.C6355c.m27071h(this.f5124a, applicationContext, zMo599n, runnable);
                    }
                };
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesPackage$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6356d implements InterfaceC0453j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24068a;

        C6356d(Context context) {
            this.f24068a = context;
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: d */
        public void mo1730d(InterfaceC0145f devSupportManager) {
            Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
            C6373f.m27255a().mo27086d(devSupportManager);
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: e */
        public void mo1731e(boolean z10, Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            C6373f.m27255a().mo27092j(exception);
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: f */
        public void mo1732f(boolean z10, ReactContext reactContext) {
            Intrinsics.checkNotNullParameter(reactContext, "reactContext");
            C6373f.m27255a().mo27097o(reactContext);
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: h */
        public void mo1734h(boolean z10) {
            C6373f.m27256b(this.f24068a, z10);
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: i */
        public String mo1735i(boolean z10) {
            if (C6373f.m27255a().mo27088f()) {
                return C6373f.m27255a().mo27085c();
            }
            return null;
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: j */
        public void mo1736j(Context context, InterfaceC5016x reactNativeHost) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reactNativeHost, "reactNativeHost");
            C6373f.m27255a().mo27096n(new WeakReference(reactNativeHost));
        }

        @Override // p043D6.InterfaceC0453j
        /* JADX INFO: renamed from: k */
        public String mo1737k(boolean z10) {
            if (C6373f.m27255a().mo27088f()) {
                return C6373f.m27255a().mo27084b();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final boolean m27065j() {
        try {
            Class.forName("androidx.test.espresso.Espresso");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // p043D6.InterfaceC0450g
    /* JADX INFO: renamed from: a */
    public List mo1714a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.m34519e(new C6356d(context));
    }

    @Override // p043D6.InterfaceC0450g
    /* JADX INFO: renamed from: d */
    public List mo1717d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.m34519e(new C6354b(context));
    }

    @Override // p043D6.InterfaceC0450g
    /* JADX INFO: renamed from: e */
    public List mo1718e(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        return CollectionsKt.m34519e(new C6355c());
    }
}
