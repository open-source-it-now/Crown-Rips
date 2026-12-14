.class final Lr4/h$a;
.super Lr4/h$c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr4/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr4/h$c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Ls4/g;)V
    .locals 0

    .line 1
    const-string p0, "linkContent"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ls4/g;->h()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Le3/U;->e0(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p0, Lcom/facebook/z;

    .line 18
    .line 19
    const-string p1, "Cannot share link content with quote using the share api"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public d(Ls4/i;)V
    .locals 0

    .line 1
    const-string p0, "mediaContent"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/facebook/z;

    .line 7
    .line 8
    const-string p1, "Cannot share ShareMediaContent using the share api"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public e(Ls4/j;)V
    .locals 1

    .line 1
    const-string v0, "photo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lr4/h;->a:Lr4/h;

    .line 7
    .line 8
    invoke-static {v0, p1, p0}, Lr4/h;->e(Lr4/h;Ls4/j;Lr4/h$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public i(Ls4/n;)V
    .locals 0

    .line 1
    const-string p0, "videoContent"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ls4/e;->d()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Le3/U;->e0(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1}, Ls4/e;->c()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Le3/U;->f0(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Ls4/e;->e()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Le3/U;->e0(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance p0, Lcom/facebook/z;

    .line 38
    .line 39
    const-string p1, "Cannot share video content with referrer URL using the share api"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_1
    new-instance p0, Lcom/facebook/z;

    .line 46
    .line 47
    const-string p1, "Cannot share video content with people IDs using the share api"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    new-instance p0, Lcom/facebook/z;

    .line 54
    .line 55
    const-string p1, "Cannot share video content with place IDs using the share api"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0
.end method
