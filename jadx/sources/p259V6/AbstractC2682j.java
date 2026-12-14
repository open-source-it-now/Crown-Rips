package p259V6;

import android.util.Log;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p571u6.C9131d;

/* JADX INFO: renamed from: V6.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2682j {

    /* JADX INFO: renamed from: a */
    public static final a f9483a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final Lazy f9484b = AbstractC8202g.m35228a(new Function0() { // from class: V6.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC2682j.m10383c();
        }
    });

    /* JADX INFO: renamed from: V6.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2690r m10384a() {
            return (InterfaceC2690r) AbstractC2682j.f9484b.getValue();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC2690r m10383c() {
        try {
            C9131d.a aVar = C9131d.Companion;
            Object objNewInstance = C9131d.class.getConstructor(null).newInstance(null);
            Intrinsics.m34620e(objNewInstance, "null cannot be cast to non-null type expo.modules.kotlin.ModulesProvider");
            return (InterfaceC2690r) objNewInstance;
        } catch (Exception e10) {
            Log.e("ExpoModulesHelper", "Couldn't get expo modules list.", e10);
            return null;
        }
    }
}
