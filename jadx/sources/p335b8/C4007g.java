package p335b8;

import android.support.v4.media.session.AbstractC3267b;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import expo.modules.updates.C6358b;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Settings;
import p190P9.InterfaceC1956O;
import p236T7.InterfaceC2374a;
import p272W7.C2766g;
import p296Y7.AbstractC3001j;
import p296Y7.C3002k;
import p358d8.C6045a;
import p358d8.InterfaceC6046b;
import p462l8.AbstractC8213r;
import p462l8.C8206k;

/* JADX INFO: renamed from: b8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4007g {

    /* JADX INFO: renamed from: g */
    public static final a f16594g = new a(null);

    /* JADX INFO: renamed from: h */
    private static final Map f16595h;

    /* JADX INFO: renamed from: i */
    private static final Map f16596i;

    /* JADX INFO: renamed from: a */
    private final C2766g f16597a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2374a f16598b;

    /* JADX INFO: renamed from: c */
    private final Set f16599c;

    /* JADX INFO: renamed from: d */
    private final C3002k f16600d;

    /* JADX INFO: renamed from: e */
    private EnumC4008h f16601e;

    /* JADX INFO: renamed from: f */
    private C4002b f16602f;

    /* JADX INFO: renamed from: b8.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final C4002b m18260b(C4002b c4002b, AbstractC4005e abstractC4005e) {
            if (abstractC4005e instanceof AbstractC4005e.n) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : true, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.l) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.a) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : true, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.b) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : new Date(), (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.c) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : true, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : new C4003c(((AbstractC4005e.c) abstractC4005e).m18243b()), (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : new Date(), (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.d) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : true, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : ((AbstractC4005e.d) abstractC4005e).m18244b(), (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : new Date(), (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.e) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : ((AbstractC4005e.e) abstractC4005e).m18245b(), (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : new Date(), (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.f) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : true, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : new Date(), (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.k) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : ((AbstractC4005e.k) abstractC4005e).m18248b(), (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.g) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 1.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.h) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : true, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 1.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.i) {
                AbstractC4005e.i iVar = (AbstractC4005e.i) abstractC4005e;
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : true, (65534 & 4) != 0 ? c4002b.f16556c : true, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 1.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : iVar.m18246b(), (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : iVar.m18246b(), (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : new Date());
            }
            if (abstractC4005e instanceof AbstractC4005e.j) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : false, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : ((AbstractC4005e.j) abstractC4005e).m18247b(), (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            if (abstractC4005e instanceof AbstractC4005e.m) {
                return c4002b.m18232d((65534 & 1) != 0 ? c4002b.f16554a : false, (65534 & 2) != 0 ? c4002b.f16555b : false, (65534 & 4) != 0 ? c4002b.f16556c : false, (65534 & 8) != 0 ? c4002b.f16557d : false, (65534 & 16) != 0 ? c4002b.f16558e : false, (65534 & 32) != 0 ? c4002b.f16566m : 0.0d, (65534 & 64) != 0 ? c4002b.f16559f : true, (65534 & 128) != 0 ? c4002b.f16560g : 0, (65534 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? c4002b.f16561h : null, (65534 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? c4002b.f16562i : null, (65534 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? c4002b.f16563j : null, (65534 & 2048) != 0 ? c4002b.f16564k : null, (65534 & 4096) != 0 ? c4002b.f16565l : null, (65534 & 8192) != 0 ? c4002b.f16567n : null, (65534 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c4002b.f16569p : null, (65534 & 32768) != 0 ? c4002b.f16570q : null);
            }
            throw new C8206k();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b8.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements AbstractC3001j.b {
        b() {
        }

        @Override // p296Y7.AbstractC3001j.b
        /* JADX INFO: renamed from: a */
        public EnumC4008h mo11605a() {
            return C4007g.this.f16601e;
        }

        @Override // p296Y7.AbstractC3001j.b
        /* JADX INFO: renamed from: b */
        public void mo11606b(AbstractC4005e event) {
            Intrinsics.checkNotNullParameter(event, "event");
            C4007g.this.m18253e(event);
        }

        @Override // p296Y7.AbstractC3001j.b
        /* JADX INFO: renamed from: c */
        public void mo11607c() {
            C4007g.this.m18254g();
        }
    }

    static {
        EnumC4008h enumC4008h = EnumC4008h.Idle;
        EnumC4006f enumC4006f = EnumC4006f.StartStartup;
        EnumC4006f enumC4006f2 = EnumC4006f.EndStartup;
        EnumC4006f enumC4006f3 = EnumC4006f.Check;
        EnumC4006f enumC4006f4 = EnumC4006f.Download;
        EnumC4006f enumC4006f5 = EnumC4006f.Restart;
        Pair pairM35247a = AbstractC8213r.m35247a(enumC4008h, AbstractC7953V.m34369j(enumC4006f, enumC4006f2, enumC4006f3, enumC4006f4, enumC4006f5));
        EnumC4008h enumC4008h2 = EnumC4008h.Checking;
        EnumC4006f enumC4006f6 = EnumC4006f.CheckCompleteAvailable;
        EnumC4006f enumC4006f7 = EnumC4006f.CheckCompleteUnavailable;
        EnumC4006f enumC4006f8 = EnumC4006f.CheckError;
        Pair pairM35247a2 = AbstractC8213r.m35247a(enumC4008h2, AbstractC7953V.m34369j(enumC4006f6, enumC4006f7, enumC4006f8));
        EnumC4008h enumC4008h3 = EnumC4008h.Downloading;
        EnumC4006f enumC4006f9 = EnumC4006f.DownloadComplete;
        EnumC4006f enumC4006f10 = EnumC4006f.DownloadError;
        EnumC4006f enumC4006f11 = EnumC4006f.DownloadProgress;
        Pair pairM35247a3 = AbstractC8213r.m35247a(enumC4008h3, AbstractC7953V.m34369j(enumC4006f9, enumC4006f10, enumC4006f11));
        EnumC4008h enumC4008h4 = EnumC4008h.Restarting;
        f16595h = AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, AbstractC8213r.m35247a(enumC4008h4, AbstractC7953V.m34364e()));
        f16596i = AbstractC7944L.m34336l(AbstractC8213r.m35247a(enumC4006f, enumC4008h), AbstractC8213r.m35247a(enumC4006f2, enumC4008h), AbstractC8213r.m35247a(enumC4006f3, enumC4008h2), AbstractC8213r.m35247a(enumC4006f6, enumC4008h), AbstractC8213r.m35247a(enumC4006f7, enumC4008h), AbstractC8213r.m35247a(enumC4006f8, enumC4008h), AbstractC8213r.m35247a(enumC4006f4, enumC4008h3), AbstractC8213r.m35247a(enumC4006f11, enumC4008h3), AbstractC8213r.m35247a(enumC4006f9, enumC4008h), AbstractC8213r.m35247a(enumC4006f10, enumC4008h), AbstractC8213r.m35247a(enumC4006f5, enumC4008h4));
    }

    public C4007g(C2766g logger, InterfaceC2374a eventManager, Set validUpdatesStateValues, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(validUpdatesStateValues, "validUpdatesStateValues");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f16597a = logger;
        this.f16598b = eventManager;
        this.f16599c = validUpdatesStateValues;
        this.f16600d = new C3002k(logger, new b(), scope);
        this.f16601e = EnumC4008h.Idle;
        this.f16602f = new C4002b(false, false, false, false, false, false, 0, null, null, null, null, null, 0.0d, null, null, null, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m18253e(AbstractC4005e abstractC4005e) {
        InterfaceC6046b interfaceC6046b;
        if (m18255i(abstractC4005e)) {
            double dM18234g = this.f16602f.m18234g();
            this.f16602f = f16594g.m18260b(this.f16602f, abstractC4005e);
            boolean z10 = abstractC4005e instanceof AbstractC4005e.k;
            if (!z10) {
                C2766g.m10726k(this.f16597a, "Updates state change: " + abstractC4005e.m18242a() + ", context = " + this.f16602f.m18235h(), null, 2, null);
            }
            WeakReference weakReferenceM25616a = C6045a.f22904a.m25616a();
            if (weakReferenceM25616a != null && (interfaceC6046b = (InterfaceC6046b) weakReferenceM25616a.get()) != null && (interfaceC6046b instanceof C6358b)) {
                C6358b c6358b = (C6358b) interfaceC6046b;
                Iterator it = c6358b.m27131P().keySet().iterator();
                while (it.hasNext()) {
                    AbstractC3267b.m12643a(c6358b.m27131P().get((String) it.next()));
                }
            }
            if (z10) {
                double d10 = 100;
                if (Math.floor(this.f16602f.m18234g() * d10) == Math.floor(dM18234g * d10)) {
                    return;
                }
            }
            m18258h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m18254g() {
        this.f16601e = EnumC4008h.Idle;
        C4002b c4002bM18236i = this.f16602f.m18236i();
        this.f16602f = c4002bM18236i;
        C2766g.m10726k(this.f16597a, "Updates state change: reset, context = " + c4002bM18236i.m18235h(), null, 2, null);
        m18258h();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m18255i(AbstractC4005e abstractC4005e) {
        Set setE = (Set) f16595h.get(this.f16601e);
        if (setE == null) {
            setE = AbstractC7953V.m34364e();
        }
        if (!setE.contains(abstractC4005e.m18242a())) {
            return false;
        }
        EnumC4008h enumC4008h = (EnumC4008h) f16596i.get(abstractC4005e.m18242a());
        if (enumC4008h == null) {
            enumC4008h = EnumC4008h.Idle;
        }
        if (!this.f16599c.contains(enumC4008h)) {
            return false;
        }
        this.f16601e = enumC4008h;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final C4002b m18256d() {
        return this.f16602f;
    }

    /* JADX INFO: renamed from: f */
    public final void m18257f(AbstractC3001j stateMachineProcedure) {
        Intrinsics.checkNotNullParameter(stateMachineProcedure, "stateMachineProcedure");
        this.f16600d.m11613f(stateMachineProcedure);
    }

    /* JADX INFO: renamed from: h */
    public final void m18258h() {
        this.f16598b.mo9306b(this.f16602f);
    }
}
