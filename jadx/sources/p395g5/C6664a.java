package p395g5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: g5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6664a implements InterfaceC6667d {

    /* JADX INFO: renamed from: a */
    private final float f26000a;

    public C6664a(float f10) {
        this.f26000a = f10;
    }

    @Override // p395g5.InterfaceC6667d
    /* JADX INFO: renamed from: a */
    public float mo29192a(RectF rectF) {
        return this.f26000a;
    }

    /* JADX INFO: renamed from: b */
    public float m29193b() {
        return this.f26000a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6664a) && this.f26000a == ((C6664a) obj).f26000a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f26000a)});
    }

    public String toString() {
        return m29193b() + "px";
    }
}
