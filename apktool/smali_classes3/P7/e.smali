.class public abstract LP7/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/util/UUID;Ljava/lang/String;)V
.end method

.method public abstract b(Ljava/util/List;)V
.end method

.method public final c(LQ7/d;)V
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LQ7/d;->c()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LQ7/d;->q(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, LP7/e;->d(Ljava/util/UUID;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public abstract d(Ljava/util/UUID;)V
.end method

.method public final e(LQ7/d;)V
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LQ7/d;->n()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LQ7/d;->w(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, LP7/e;->f(Ljava/util/UUID;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method protected abstract f(Ljava/util/UUID;)V
.end method

.method public abstract g(LQ7/d;)V
.end method

.method protected abstract h(Ljava/util/UUID;)V
.end method

.method public abstract i()Ljava/util/List;
.end method

.method public final j(Ljava/util/UUID;)LQ7/a;
    .locals 1

    .line 1
    const-string v0, "updateId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LP7/e;->k(Ljava/util/UUID;)LQ7/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, LQ7/a;->C(Z)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method protected abstract k(Ljava/util/UUID;)LQ7/a;
.end method

.method protected abstract l(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
.end method

.method public final m(Ljava/lang/String;)Ljava/util/List;
    .locals 3

    .line 1
    const-string v0, "scopeKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LR7/b;->a:LR7/b;

    .line 7
    .line 8
    sget-object v1, LR7/b;->c:LR7/b;

    .line 9
    .line 10
    sget-object v2, LR7/b;->d:LR7/b;

    .line 11
    .line 12
    filled-new-array {v0, v1, v2}, [LR7/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, p1, v0}, LP7/e;->l(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public abstract n()Ljava/util/List;
.end method

.method public final o(Ljava/util/UUID;)LQ7/d;
    .locals 1

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LP7/e;->p(Ljava/util/UUID;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, LQ7/d;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method protected abstract p(Ljava/util/UUID;)Ljava/util/List;
.end method

.method public final q(LQ7/d;)V
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/Date;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, LQ7/d;->s(Ljava/util/Date;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1, v0}, LP7/e;->r(Ljava/util/UUID;Ljava/util/Date;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method protected abstract r(Ljava/util/UUID;Ljava/util/Date;)V
.end method

.method public final s(LQ7/d;)V
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LP7/e;->t(LQ7/d;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public t(LQ7/d;Z)V
    .locals 3

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LR7/b;->a:LR7/b;

    .line 7
    .line 8
    invoke-virtual {p1}, LQ7/d;->m()LR7/b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, LR7/b;->d:LR7/b;

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    move-object v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-eqz p2, :cond_1

    .line 19
    .line 20
    sget-object v0, LR7/b;->c:LR7/b;

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p0, v0, p2}, LP7/e;->u(LR7/b;Ljava/util/UUID;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, LP7/e;->h(Ljava/util/UUID;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method protected abstract u(LR7/b;Ljava/util/UUID;)V
.end method

.method public final v(LQ7/d;Ljava/util/Date;)V
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "commitTime"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, LQ7/d;->p(Ljava/util/Date;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1, p2}, LP7/e;->w(Ljava/util/UUID;Ljava/util/Date;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public abstract w(Ljava/util/UUID;Ljava/util/Date;)V
.end method

.method public final x(LQ7/d;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newScopeKey"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, LQ7/d;->u(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1, p2}, LP7/e;->a(Ljava/util/UUID;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
