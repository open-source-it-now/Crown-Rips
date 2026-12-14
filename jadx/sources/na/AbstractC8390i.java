package na;

import la.EnumC8226d;
import la.InterfaceC8225c;
import la.InterfaceC8232j;

/* JADX INFO: renamed from: na.i */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC8390i {

    /* JADX INFO: renamed from: na.i$a */
    private static class a implements InterfaceC8225c {

        /* JADX INFO: renamed from: a */
        private final int f31783a;

        /* JADX INFO: renamed from: b */
        private final String f31784b;

        /* JADX INFO: renamed from: c */
        private final EnumC8226d f31785c;

        public a(int i10, String str, EnumC8226d enumC8226d) {
            this.f31783a = i10;
            this.f31784b = str;
            this.f31785c = enumC8226d;
        }

        @Override // la.InterfaceC8225c
        /* JADX INFO: renamed from: a */
        public String mo35273a() {
            return this.f31784b;
        }
    }

    /* JADX INFO: renamed from: na.i$b */
    private static class b implements InterfaceC8225c {

        /* JADX INFO: renamed from: a */
        private final int f31786a;

        /* JADX INFO: renamed from: b */
        private final int f31787b;

        /* JADX INFO: renamed from: c */
        private final String f31788c;

        /* JADX INFO: renamed from: d */
        private final EnumC8226d f31789d;

        public b(int i10, int i11, String str, EnumC8226d enumC8226d) {
            this.f31786a = i10;
            this.f31787b = i11;
            this.f31788c = str;
            this.f31789d = enumC8226d;
        }

        @Override // la.InterfaceC8225c
        /* JADX INFO: renamed from: a */
        public String mo35273a() {
            return this.f31788c;
        }
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC8225c m36255a(InterfaceC8232j interfaceC8232j, int i10, EnumC8226d enumC8226d) {
        return new b(interfaceC8232j.mo4276e() * 4, i10, interfaceC8232j.mo4275d(), enumC8226d);
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC8225c m36256b(InterfaceC8232j interfaceC8232j, EnumC8226d enumC8226d) {
        return new a(interfaceC8232j.mo4276e() * 4, interfaceC8232j.mo4275d(), enumC8226d);
    }
}
