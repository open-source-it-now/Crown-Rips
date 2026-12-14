.class public final LP7/d$a;
.super Lq0/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP7/d;-><init>(Lq0/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:LP7/d;


# direct methods
.method constructor <init>(Lq0/q;LP7/d;)V
    .locals 0

    .line 1
    iput-object p2, p0, LP7/d$a;->d:LP7/d;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lq0/i;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected e()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR ABORT INTO `json_data` (`key`,`value`,`last_updated`,`scope_key`,`id`) VALUES (?,?,?,?,nullif(?, 0))"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic i(Lu0/k;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, LQ7/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LP7/d$a;->l(Lu0/k;LQ7/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected l(Lu0/k;LQ7/b;)V
    .locals 3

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
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p2}, LQ7/b;->b()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p1, v0, v1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-virtual {p2}, LQ7/b;->e()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p1, v0, v1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LP7/d$a;->d:LP7/d;

    .line 28
    .line 29
    invoke-static {p0}, LP7/d;->j(LP7/d;)LO7/b;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p2}, LQ7/b;->c()Ljava/util/Date;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, LO7/b;->b(Ljava/util/Date;)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/4 v0, 0x3

    .line 42
    if-nez p0, :cond_0

    .line 43
    .line 44
    invoke-interface {p1, v0}, Lu0/i;->c1(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    invoke-interface {p1, v0, v1, v2}, Lu0/i;->q0(IJ)V

    .line 53
    .line 54
    .line 55
    :goto_0
    const/4 p0, 0x4

    .line 56
    invoke-virtual {p2}, LQ7/b;->d()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {p1, p0, v0}, Lu0/i;->M(ILjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x5

    .line 64
    invoke-virtual {p2}, LQ7/b;->a()J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    invoke-interface {p1, p0, v0, v1}, Lu0/i;->q0(IJ)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
