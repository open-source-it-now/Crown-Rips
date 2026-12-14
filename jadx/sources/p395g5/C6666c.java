package p395g5;

import android.graphics.RectF;
import java.util.Arrays;
import p072G.AbstractC0760a;

/* JADX INFO: renamed from: g5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6666c implements InterfaceC6667d {

    /* JADX INFO: renamed from: a */
    private final float f26003a;

    public C6666c(float f10) {
        this.f26003a = f10;
    }

    /* JADX INFO: renamed from: b */
    private static float m29194b(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // p395g5.InterfaceC6667d
    /* JADX INFO: renamed from: a */
    public float mo29192a(RectF rectF) {
        return AbstractC0760a.m2997a(this.f26003a, 0.0f, m29194b(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6666c) && this.f26003a == ((C6666c) obj).f26003a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f26003a)});
    }
}
