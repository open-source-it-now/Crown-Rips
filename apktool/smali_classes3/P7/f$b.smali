.class public final LP7/f$b;
.super Lq0/h;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP7/f;-><init>(Lq0/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:LP7/f;


# direct methods
.method constructor <init>(Lq0/q;LP7/f;)V
    .locals 0

    .line 1
    iput-object p2, p0, LP7/f$b;->d:LP7/f;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lq0/h;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected e()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "DELETE FROM `updates` WHERE `id` = ?"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic i(Lu0/k;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, LQ7/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LP7/f$b;->l(Lu0/k;LQ7/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected l(Lu0/k;LQ7/d;)V
    .locals 1

    .line 1
    const-string v0, "statement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "entity"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LP7/f$b;->d:LP7/f;

    .line 12
    .line 13
    invoke-static {p0}, LP7/f;->y(LP7/f;)LO7/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p2}, LQ7/d;->d()Ljava/util/UUID;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p0, p2}, LO7/b;->n(Ljava/util/UUID;)[B

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 p2, 0x1

    .line 26
    invoke-interface {p1, p2, p0}, Lu0/i;->w0(I[B)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
