package p632z4;

/* JADX INFO: renamed from: z4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C9485b extends AbstractC9489f {

    /* JADX INFO: renamed from: a */
    private final Integer f35484a;

    C9485b(Integer num) {
        this.f35484a = num;
    }

    @Override // p632z4.AbstractC9489f
    /* JADX INFO: renamed from: a */
    public Integer mo40341a() {
        return this.f35484a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC9489f)) {
            return false;
        }
        AbstractC9489f abstractC9489f = (AbstractC9489f) obj;
        Integer num = this.f35484a;
        if (num == null) {
            return abstractC9489f.mo40341a() == null;
        }
        return num.equals(abstractC9489f.mo40341a());
    }

    public int hashCode() {
        Integer num = this.f35484a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f35484a + "}";
    }
}
