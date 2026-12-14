.class public final Lp9/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lp9/b;


# instance fields
.field private final a:LC9/B0;

.field private b:LD9/n;


# direct methods
.method public constructor <init>(LC9/B0;)V
    .locals 1

    .line 1
    const-string v0, "projection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp9/c;->a:LC9/B0;

    .line 10
    .line 11
    invoke-virtual {p0}, Lp9/c;->b()LC9/B0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, LC9/B0;->b()LC9/N0;

    .line 16
    .line 17
    .line 18
    sget-object p0, LC9/N0;->e:LC9/N0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LD9/g;)LC9/v0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lp9/c;->e(LD9/g;)Lp9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b()LC9/B0;
    .locals 0

    .line 1
    iget-object p0, p0, Lp9/c;->a:LC9/B0;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/Void;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final d()LD9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lp9/c;->b:LD9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(LD9/g;)Lp9/c;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp9/c;

    .line 7
    .line 8
    invoke-virtual {p0}, Lp9/c;->b()LC9/B0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0, p1}, LC9/B0;->a(LD9/g;)LC9/B0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p1, "refine(...)"

    .line 17
    .line 18
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, p0}, Lp9/c;-><init>(LC9/B0;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final f(LD9/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/c;->b:LD9/n;

    .line 2
    .line 3
    return-void
.end method

.method public getParameters()Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public o()LI8/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp9/c;->b()LC9/B0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LC9/B0;->getType()LC9/S;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, LC9/S;->L0()LC9/v0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, LC9/v0;->o()LI8/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getBuiltIns(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public p()Ljava/util/Collection;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lp9/c;->b()LC9/B0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LC9/B0;->b()LC9/N0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LC9/N0;->i:LC9/N0;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lp9/c;->b()LC9/B0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, LC9/B0;->getType()LC9/S;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lp9/c;->o()LI8/i;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, LI8/i;->J()LC9/d0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public bridge synthetic q()LL8/h;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp9/c;->c()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LL8/h;

    .line 6
    .line 7
    return-object p0
.end method

.method public r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "CapturedTypeConstructor("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lp9/c;->b()LC9/B0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/16 p0, 0x29

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method
