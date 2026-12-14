package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5764W {

    /* JADX INFO: renamed from: com.google.protobuf.W$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC5776e f22244a;

        a(AbstractC5776e abstractC5776e) {
            this.f22244a = abstractC5776e;
        }

        @Override // com.google.protobuf.AbstractC5764W.b
        /* JADX INFO: renamed from: a */
        public byte mo24632a(int i10) {
            return this.f22244a.mo24802b(i10);
        }

        @Override // com.google.protobuf.AbstractC5764W.b
        public int size() {
            return this.f22244a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.W$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface b {
        /* JADX INFO: renamed from: a */
        byte mo24632a(int i10);

        int size();
    }

    /* JADX INFO: renamed from: a */
    static String m24629a(AbstractC5776e abstractC5776e) {
        return m24630b(new a(abstractC5776e));
    }

    /* JADX INFO: renamed from: b */
    static String m24630b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            byte bMo24632a = bVar.mo24632a(i10);
            if (bMo24632a == 34) {
                sb2.append("\\\"");
            } else if (bMo24632a == 39) {
                sb2.append("\\'");
            } else if (bMo24632a != 92) {
                switch (bMo24632a) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo24632a < 32 || bMo24632a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo24632a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo24632a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo24632a & 7) + 48));
                        } else {
                            sb2.append((char) bMo24632a);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    static String m24631c(String str) {
        return m24629a(AbstractC5776e.m24800i(str));
    }
}
