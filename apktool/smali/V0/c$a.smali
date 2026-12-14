.class LV0/c$a;
.super Lg1/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV0/c;->f(Lg1/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lg1/c;

.field final synthetic e:LV0/c;


# direct methods
.method constructor <init>(LV0/c;Lg1/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV0/c$a;->e:LV0/c;

    .line 2
    .line 3
    iput-object p2, p0, LV0/c$a;->d:Lg1/c;

    .line 4
    .line 5
    invoke-direct {p0}, Lg1/c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lg1/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV0/c$a;->d(Lg1/b;)Ljava/lang/Float;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d(Lg1/b;)Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, LV0/c$a;->d:Lg1/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg1/c;->a(Lg1/b;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Float;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const p1, 0x40233333    # 2.55f

    .line 18
    .line 19
    .line 20
    mul-float/2addr p0, p1

    .line 21
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
