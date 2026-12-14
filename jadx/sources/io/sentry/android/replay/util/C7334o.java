package io.sentry.android.replay.util;

import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7334o {

    /* JADX INFO: renamed from: a */
    private final Color f28855a;

    /* JADX INFO: renamed from: b */
    private final boolean f28856b;

    public /* synthetic */ C7334o(Color color, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(color, z10);
    }

    /* JADX INFO: renamed from: a */
    public final Color m31801a() {
        return this.f28855a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31802b() {
        return this.f28856b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7334o)) {
            return false;
        }
        C7334o c7334o = (C7334o) obj;
        return Intrinsics.m34617b(this.f28855a, c7334o.f28855a) && this.f28856b == c7334o.f28856b;
    }

    public int hashCode() {
        Color color = this.f28855a;
        return ((color == null ? 0 : Color.hashCode-impl(color.unbox-impl())) * 31) + Boolean.hashCode(this.f28856b);
    }

    public String toString() {
        return "TextAttributes(color=" + this.f28855a + ", hasFillModifier=" + this.f28856b + ')';
    }

    private C7334o(Color color, boolean z10) {
        this.f28855a = color;
        this.f28856b = z10;
    }
}
