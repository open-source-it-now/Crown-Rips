package com.facebook.react.views.scroll;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.C4878z;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4929m {

    /* JADX INFO: renamed from: a */
    public static final a f19670a = new a(null);

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final void m21558d(b bVar, Object obj, ReadableArray readableArray) {
            bVar.scrollTo(obj, new c(Math.round(C4878z.m21280h(readableArray.getDouble(0))), Math.round(C4878z.m21280h(readableArray.getDouble(1))), readableArray.getBoolean(2)));
        }

        /* JADX INFO: renamed from: e */
        private final void m21559e(b bVar, Object obj, ReadableArray readableArray) {
            bVar.scrollToEnd(obj, new d(readableArray.getBoolean(0)));
        }

        /* JADX INFO: renamed from: a */
        public final Map m21560a() {
            return AbstractC7944L.m34335k(AbstractC8213r.m35247a("scrollTo", 1), AbstractC8213r.m35247a("scrollToEnd", 2), AbstractC8213r.m35247a("flashScrollIndicators", 3));
        }

        /* JADX INFO: renamed from: b */
        public final void m21561b(b viewManager, Object obj, int i10, ReadableArray readableArray) {
            Intrinsics.checkNotNullParameter(viewManager, "viewManager");
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (i10 == 1) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                m21558d(viewManager, obj, readableArray);
                return;
            }
            if (i10 == 2) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                m21559e(viewManager, obj, readableArray);
            } else {
                if (i10 == 3) {
                    viewManager.flashScrollIndicators(obj);
                    return;
                }
                throw new IllegalArgumentException("Unsupported command " + i10 + " received by " + viewManager.getClass().getSimpleName() + ".");
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m21562c(b viewManager, Object obj, String commandType, ReadableArray readableArray) {
            Intrinsics.checkNotNullParameter(viewManager, "viewManager");
            Intrinsics.checkNotNullParameter(commandType, "commandType");
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iHashCode = commandType.hashCode();
            if (iHashCode != -402165208) {
                if (iHashCode != 28425985) {
                    if (iHashCode == 2055114131 && commandType.equals("scrollToEnd")) {
                        if (readableArray == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        m21559e(viewManager, obj, readableArray);
                        return;
                    }
                } else if (commandType.equals("flashScrollIndicators")) {
                    viewManager.flashScrollIndicators(obj);
                    return;
                }
            } else if (commandType.equals("scrollTo")) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                m21558d(viewManager, obj, readableArray);
                return;
            }
            throw new IllegalArgumentException("Unsupported command " + commandType + " received by " + viewManager.getClass().getSimpleName() + ".");
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        void flashScrollIndicators(Object obj);

        void scrollTo(Object obj, c cVar);

        void scrollToEnd(Object obj, d dVar);
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f19671a;

        /* JADX INFO: renamed from: b */
        public final int f19672b;

        /* JADX INFO: renamed from: c */
        public final boolean f19673c;

        public c(int i10, int i11, boolean z10) {
            this.f19671a = i10;
            this.f19672b = i11;
            this.f19673c = z10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.m$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final boolean f19674a;

        public d(boolean z10) {
            this.f19674a = z10;
        }
    }
}
