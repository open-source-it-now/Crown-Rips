.class final LC9/p$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC9/v0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC9/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final a:LD9/g;

.field private final b:Lkotlin/Lazy;

.field final synthetic c:LC9/p;


# direct methods
.method public constructor <init>(LC9/p;LD9/g;)V
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LC9/p$a;->c:LC9/p;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LC9/p$a;->a:LD9/g;

    .line 12
    .line 13
    sget-object p2, Ll8/j;->b:Ll8/j;

    .line 14
    .line 15
    new-instance v0, LC9/o;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LC9/o;-><init>(LC9/p$a;LC9/p;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p2, v0}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LC9/p$a;->b:Lkotlin/Lazy;

    .line 25
    .line 26
    return-void
.end method

.method static synthetic c(LC9/p$a;LC9/p;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC9/p$a;->f(LC9/p$a;LC9/p;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->b:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final f(LC9/p$a;LC9/p;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->a:LD9/g;

    .line 2
    .line 3
    invoke-virtual {p1}, LC9/p;->w()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, LD9/h;->b(LD9/g;Ljava/lang/Iterable;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public a(LD9/g;)LC9/v0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LC9/p;->a(LD9/g;)LC9/v0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public e()Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, LC9/p$a;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC9/v;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getParameters()Ljava/util/List;
    .locals 1

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-interface {p0}, LC9/v0;->getParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getParameters(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LC9/v;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public o()LI8/i;
    .locals 1

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-interface {p0}, LC9/v0;->o()LI8/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getBuiltIns(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public bridge synthetic p()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/p$a;->e()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public q()LL8/h;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LC9/v;->q()LL8/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public r()Z
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-interface {p0}, LC9/v0;->r()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/p$a;->c:LC9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
