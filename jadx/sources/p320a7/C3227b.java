package p320a7;

import android.os.Bundle;
import expo.modules.kotlin.exception.CodedException;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p067F6.AbstractC0618a;
import p067F6.C0621d;
import p067F6.EnumC0620c;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: a7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m34231d2 = {"La7/b;", "Lh7/c;", "<init>", "()V", "", "message", "Landroid/os/Bundle;", "o", "(Ljava/lang/String;)Landroid/os/Bundle;", "LF6/c;", "type", "", "r", "(LF6/c;Ljava/lang/String;)V", "Lh7/e;", "e", "()Lh7/e;", "Lexpo/modules/kotlin/exception/CodedException;", "codedException", "q", "(Lexpo/modules/kotlin/exception/CodedException;)V", "LF6/d;", "value", "d", "LF6/d;", "p", "()LF6/d;", "logger", "a", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C3227b extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private C0621d logger;

    /* JADX INFO: renamed from: a7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractC0618a {

        /* JADX INFO: renamed from: a */
        private final WeakReference f11496a;

        public a(C3227b module) {
            Intrinsics.checkNotNullParameter(module, "module");
            this.f11496a = new WeakReference(module);
        }

        @Override // p067F6.AbstractC0618a
        /* JADX INFO: renamed from: a */
        public void mo2538a(EnumC0620c type, String message, Throwable th) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(message, "message");
            if (th != null) {
                message = message + ". " + th.getMessage();
            }
            C3227b c3227b = (C3227b) this.f11496a.get();
            if (c3227b != null) {
                c3227b.m12540r(type, message);
            }
        }
    }

    /* JADX INFO: renamed from: a7.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m12543a() {
            a aVar = new a(C3227b.this);
            C3227b.this.logger = new C0621d(CollectionsKt.m34519e(aVar));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m12543a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: o */
    private final Bundle m12539o(String message) {
        Bundle bundle = new Bundle();
        bundle.putString("message", message);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m12540r(EnumC0620c type, String message) {
        String strM12545b = AbstractC3228c.m12545b(type);
        Bundle bundle = new Bundle();
        bundle.putString("message", message);
        Unit unit = Unit.f30640a;
        m29575i(strM12545b, bundle);
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoModulesCoreJSLogger");
            c6741d.m29944d("ExpoModulesCoreJSLogger.onNewError", "ExpoModulesCoreJSLogger.onNewWarning", "ExpoModulesCoreJSLogger.onNewDebug", "ExpoModulesCoreJSLogger.onNewInfo", "ExpoModulesCoreJSLogger.onNewTrace");
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new b()));
            return c6741d.m29564t();
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final C0621d getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: q */
    public final void m12542q(CodedException codedException) {
        Intrinsics.checkNotNullParameter(codedException, "codedException");
        String message = codedException.getMessage();
        if (message == null) {
            message = codedException.toString();
        }
        m29575i("ExpoModulesCoreJSLogger.onNewError", m12539o(message));
    }
}
