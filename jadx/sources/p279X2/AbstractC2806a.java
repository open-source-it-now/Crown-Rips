package p279X2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p014B1.InterfaceC0123d;
import p111J2.AbstractC1032d;
import p146M1.AbstractC1460a;
import p147M2.AbstractC1516z;

/* JADX INFO: renamed from: X2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2806a implements InterfaceC2809d {

    /* JADX INFO: renamed from: a */
    public static final Bitmap.Config f10016a = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: b */
    private static Method f10017b;

    /* JADX INFO: renamed from: c */
    private static void m10911c(Bitmap bitmap, Bitmap bitmap2) {
        if (!AbstractC1516z.m5754a() || bitmap.getConfig() != bitmap2.getConfig()) {
            new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            return;
        }
        try {
            if (f10017b == null) {
                int i10 = Bitmaps.f17678a;
                f10017b = Bitmaps.class.getDeclaredMethod("copyBitmap", Bitmap.class, Bitmap.class);
            }
            f10017b.invoke(null, bitmap, bitmap2);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("Wrong Native code setup, reflection failed.", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Wrong Native code setup, reflection failed.", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Wrong Native code setup, reflection failed.", e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException("Wrong Native code setup, reflection failed.", e13);
        }
    }

    @Override // p279X2.InterfaceC2809d
    /* JADX INFO: renamed from: a */
    public AbstractC1460a mo10912a(Bitmap bitmap, AbstractC1032d abstractC1032d) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = f10016a;
        }
        AbstractC1460a abstractC1460aMo3993d = abstractC1032d.mo3993d(width, height, config);
        try {
            m10913e((Bitmap) abstractC1460aMo3993d.m5392B(), bitmap);
            return abstractC1460aMo3993d.clone();
        } finally {
            AbstractC1460a.m5390v(abstractC1460aMo3993d);
        }
    }

    @Override // p279X2.InterfaceC2809d
    /* JADX INFO: renamed from: b */
    public InterfaceC0123d mo10679b() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m10913e(Bitmap bitmap, Bitmap bitmap2) {
        m10911c(bitmap, bitmap2);
        mo10680d(bitmap);
    }

    @Override // p279X2.InterfaceC2809d
    public String getName() {
        return "Unknown postprocessor";
    }

    /* JADX INFO: renamed from: d */
    public void mo10680d(Bitmap bitmap) {
    }
}
