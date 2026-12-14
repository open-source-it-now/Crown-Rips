package p229T0;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.facebook.imageutils.JfifUtil;
import p378f1.AbstractC6412j;

/* JADX INFO: renamed from: T0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2355a extends Paint {
    public C2355a() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(AbstractC6412j.m27338c(i10, 0, JfifUtil.MARKER_FIRST_BYTE));
        } else {
            setColor((AbstractC6412j.m27338c(i10, 0, JfifUtil.MARKER_FIRST_BYTE) << 24) | (getColor() & 16777215));
        }
    }

    public C2355a(int i10) {
        super(i10);
    }

    public C2355a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C2355a(int i10, PorterDuff.Mode mode) {
        super(i10);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
