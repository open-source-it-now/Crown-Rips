package androidx.lifecycle;

import android.content.Context;
import androidx.startup.C3875a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p602x0.InterfaceC9319a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34231d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lx0/a;", "Landroidx/lifecycle/m;", "<init>", "()V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)Landroidx/lifecycle/m;", "", "Ljava/lang/Class;", "a", "()Ljava/util/List;", "lifecycle-process_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class ProcessLifecycleInitializer implements InterfaceC9319a {
    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: a */
    public List mo15607a() {
        return CollectionsKt.m34527m();
    }

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC3752m mo15608b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C3875a c3875aM17457e = C3875a.m17457e(context);
        Intrinsics.checkNotNullExpressionValue(c3875aM17457e, "getInstance(context)");
        if (!c3875aM17457e.m17462g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C3747h.m16271a(context);
        ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.INSTANCE;
        companion.m16246b(context);
        return companion.m16245a();
    }
}
