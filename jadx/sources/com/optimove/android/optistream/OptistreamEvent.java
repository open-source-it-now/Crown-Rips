package com.optimove.android.optistream;

import java.util.Map;
import java.util.UUID;
import p018B5.InterfaceC0175c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class OptistreamEvent {

    @InterfaceC0175c("category")
    private String category;

    @InterfaceC0175c("context")
    private Map<String, Object> context;

    @InterfaceC0175c("metadata")
    private C5884m metadata;

    @InterfaceC0175c("event")
    private String name;

    @InterfaceC0175c("origin")
    private String origin;

    @InterfaceC0175c("tenant")
    private int tenantId;

    @InterfaceC0175c("timestamp")
    private String timestamp;

    @InterfaceC0175c("customer")
    private String userId;

    @InterfaceC0175c("visitor")
    private String visitorId;

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C5873b implements InterfaceC5877f, InterfaceC5876e, InterfaceC5881j, InterfaceC5883l, InterfaceC5882k, InterfaceC5879h, InterfaceC5878g, InterfaceC5875d, InterfaceC5880i, InterfaceC5874c {

        /* JADX INFO: renamed from: a */
        private C5884m f22526a;

        /* JADX INFO: renamed from: b */
        private Map f22527b;

        /* JADX INFO: renamed from: c */
        private String f22528c;

        /* JADX INFO: renamed from: d */
        private String f22529d;

        /* JADX INFO: renamed from: e */
        private String f22530e;

        /* JADX INFO: renamed from: f */
        private String f22531f;

        /* JADX INFO: renamed from: g */
        private String f22532g;

        /* JADX INFO: renamed from: h */
        private String f22533h;

        /* JADX INFO: renamed from: i */
        private int f22534i;

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5875d
        /* JADX INFO: renamed from: a */
        public InterfaceC5878g mo25139a(String str) {
            this.f22533h = str;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5880i
        /* JADX INFO: renamed from: b */
        public InterfaceC5875d mo25140b(int i10) {
            this.f22534i = i10;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5874c
        public OptistreamEvent build() {
            return new OptistreamEvent(this);
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5881j
        /* JADX INFO: renamed from: c */
        public InterfaceC5876e mo25141c(String str) {
            this.f22528c = str;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5877f
        /* JADX INFO: renamed from: d */
        public InterfaceC5874c mo25142d(C5884m c5884m) {
            this.f22526a = c5884m;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5883l
        /* JADX INFO: renamed from: e */
        public InterfaceC5881j mo25143e(String str) {
            this.f22529d = str;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5882k
        /* JADX INFO: renamed from: f */
        public InterfaceC5883l mo25144f(String str) {
            this.f22530e = str;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5878g
        /* JADX INFO: renamed from: g */
        public InterfaceC5879h mo25145g(String str) {
            this.f22532g = str;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5876e
        /* JADX INFO: renamed from: h */
        public InterfaceC5877f mo25146h(Map map) {
            this.f22527b = map;
            return this;
        }

        @Override // com.optimove.android.optistream.OptistreamEvent.InterfaceC5879h
        /* JADX INFO: renamed from: i */
        public InterfaceC5882k mo25147i(String str) {
            this.f22531f = str;
            return this;
        }

        private C5873b() {
        }
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5874c {
        OptistreamEvent build();
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5875d {
        /* JADX INFO: renamed from: a */
        InterfaceC5878g mo25139a(String str);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5876e {
        /* JADX INFO: renamed from: h */
        InterfaceC5877f mo25146h(Map map);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5877f {
        /* JADX INFO: renamed from: d */
        InterfaceC5874c mo25142d(C5884m c5884m);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5878g {
        /* JADX INFO: renamed from: g */
        InterfaceC5879h mo25145g(String str);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5879h {
        /* JADX INFO: renamed from: i */
        InterfaceC5882k mo25147i(String str);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5880i {
        /* JADX INFO: renamed from: b */
        InterfaceC5875d mo25140b(int i10);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5881j {
        /* JADX INFO: renamed from: c */
        InterfaceC5876e mo25141c(String str);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5882k {
        /* JADX INFO: renamed from: f */
        InterfaceC5883l mo25144f(String str);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5883l {
        /* JADX INFO: renamed from: e */
        InterfaceC5881j mo25143e(String str);
    }

    /* JADX INFO: renamed from: com.optimove.android.optistream.OptistreamEvent$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C5884m {

        /* JADX INFO: renamed from: a */
        @InterfaceC0175c("realtime")
        private boolean f22535a;

        /* JADX INFO: renamed from: b */
        @InterfaceC0175c("firstVisitorDate")
        private long f22536b;

        /* JADX INFO: renamed from: c */
        @InterfaceC0175c("eventId")
        private String f22537c = UUID.randomUUID().toString();

        /* JADX INFO: renamed from: d */
        @InterfaceC0175c("sdk_platform")
        private String f22538d;

        /* JADX INFO: renamed from: e */
        @InterfaceC0175c("sdk_version")
        private String f22539e;

        /* JADX INFO: renamed from: f */
        @InterfaceC0175c("requestId")
        private String f22540f;

        public C5884m(boolean z10, long j10, String str, String str2, String str3) {
            this.f22535a = z10;
            this.f22536b = j10;
            this.f22538d = str;
            this.f22539e = str2;
            this.f22540f = str3;
        }

        /* JADX INFO: renamed from: a */
        public boolean m25148a() {
            return this.f22535a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5880i m25127a() {
        return new C5873b();
    }

    /* JADX INFO: renamed from: b */
    public C5884m m25128b() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: c */
    public String m25129c() {
        return this.name;
    }

    private OptistreamEvent(C5873b c5873b) {
        this.tenantId = c5873b.f22534i;
        this.category = c5873b.f22533h;
        this.name = c5873b.f22532g;
        this.origin = c5873b.f22531f;
        this.userId = c5873b.f22530e;
        this.visitorId = c5873b.f22529d;
        this.timestamp = c5873b.f22528c;
        this.context = c5873b.f22527b;
        this.metadata = c5873b.f22526a;
    }
}
