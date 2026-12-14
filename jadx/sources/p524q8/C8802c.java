package p524q8;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8802c implements Serializable {

    /* JADX INFO: renamed from: b */
    private static final a f32980b = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    private final Class f32981a;

    /* JADX INFO: renamed from: q8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8802c(Enum[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Class<?> componentType = entries.getClass().getComponentType();
        Intrinsics.m34619d(componentType);
        this.f32981a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f32981a.getEnumConstants();
        Intrinsics.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
        return AbstractC8800a.m37687a((Enum[]) enumConstants);
    }
}
