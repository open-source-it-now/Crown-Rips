package p395g5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: g5.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6673j implements InterfaceC6667d {

    /* JADX INFO: renamed from: a */
    private final float f26066a;

    public C6673j(float f10) {
        this.f26066a = f10;
    }

    /* JADX INFO: renamed from: b */
    private static float m29276b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // p395g5.InterfaceC6667d
    /* JADX INFO: renamed from: a */
    public float mo29192a(RectF rectF) {
        return this.f26066a * m29276b(rectF);
    }

    /* JADX INFO: renamed from: c */
    public float m29277c() {
        return this.f26066a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6673j) && this.f26066a == ((C6673j) obj).f26066a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f26066a)});
    }

    public String toString() {
        return ((int) (m29277c() * 100.0f)) + "%";
    }
}
