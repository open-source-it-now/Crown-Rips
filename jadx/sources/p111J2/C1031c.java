package p111J2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.memory.C4370d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p039D2.C0433b;
import p134L1.InterfaceC1296h;
import p146M1.AbstractC1460a;
import p206R1.InterfaceC2128a;
import p207R2.C2141k;
import p243U2.C2495y;

/* JADX INFO: renamed from: J2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1031c implements InterfaceC2128a {

    /* JADX INFO: renamed from: c */
    public static final a f3398c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C1030b f3399a;

    /* JADX INFO: renamed from: b */
    private final C4370d f3400b;

    /* JADX INFO: renamed from: J2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final BitmapFactory.Options m3997b(int i10, Bitmap.Config config) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDither = true;
            options.inPreferredConfig = config;
            options.inPurgeable = true;
            options.inInputShareable = true;
            options.inSampleSize = i10;
            options.inMutable = true;
            return options;
        }

        private a() {
        }
    }

    public C1031c(C2495y poolFactory) {
        Intrinsics.checkNotNullParameter(poolFactory, "poolFactory");
        this.f3399a = new C1030b(poolFactory.m9622h());
        C4370d c4370dM9619d = poolFactory.m9619d();
        Intrinsics.checkNotNullExpressionValue(c4370dM9619d, "getFlexByteArrayPool(...)");
        this.f3400b = c4370dM9619d;
    }

    @Override // p206R1.InterfaceC2128a
    /* JADX INFO: renamed from: a */
    public Bitmap mo3995a(int i10, int i11, Bitmap.Config bitmapConfig) throws Throwable {
        C2141k c2141k;
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        AbstractC1460a abstractC1460aM3994a = this.f3399a.m3994a((short) i10, (short) i11);
        Intrinsics.checkNotNullExpressionValue(abstractC1460aM3994a, "generate(...)");
        try {
            c2141k = new C2141k(abstractC1460aM3994a);
            try {
                c2141k.m8200N1(C0433b.f1495b);
                BitmapFactory.Options optionsM3997b = f3398c.m3997b(c2141k.m8205U(), bitmapConfig);
                int size = ((InterfaceC1296h) abstractC1460aM3994a.m5392B()).size();
                Object objM5392B = abstractC1460aM3994a.m5392B();
                Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
                AbstractC1460a abstractC1460aM19435a = this.f3400b.m19435a(size + 2);
                Object objM5392B2 = abstractC1460aM19435a.m5392B();
                Intrinsics.checkNotNullExpressionValue(objM5392B2, "get(...)");
                byte[] bArr = (byte[]) objM5392B2;
                ((InterfaceC1296h) objM5392B).mo4856r(0, bArr, 0, size);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, size, optionsM3997b);
                if (bitmapDecodeByteArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                bitmapDecodeByteArray.setHasAlpha(true);
                bitmapDecodeByteArray.eraseColor(0);
                AbstractC1460a.m5390v(abstractC1460aM19435a);
                C2141k.m8189h(c2141k);
                AbstractC1460a.m5390v(abstractC1460aM3994a);
                return bitmapDecodeByteArray;
            } catch (Throwable th) {
                th = th;
                AbstractC1460a.m5390v(null);
                C2141k.m8189h(c2141k);
                AbstractC1460a.m5390v(abstractC1460aM3994a);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c2141k = null;
        }
    }
}
