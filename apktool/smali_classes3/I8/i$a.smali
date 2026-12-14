.class LI8/i$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI8/i;-><init>(LB9/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LI8/i;


# direct methods
.method constructor <init>(LI8/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI8/i$a;->a:LI8/i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Collection;
    .locals 5

    .line 1
    iget-object v0, p0, LI8/i$a;->a:LI8/i;

    .line 2
    .line 3
    invoke-virtual {v0}, LI8/i;->s()LO8/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LI8/o;->A:Lk9/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LO8/F;->Z(Lk9/c;)LL8/V;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LI8/i$a;->a:LI8/i;

    .line 14
    .line 15
    invoke-virtual {v1}, LI8/i;->s()LO8/F;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LI8/o;->C:Lk9/c;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, LO8/F;->Z(Lk9/c;)LL8/V;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, LI8/i$a;->a:LI8/i;

    .line 26
    .line 27
    invoke-virtual {v2}, LI8/i;->s()LO8/F;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, LI8/o;->D:Lk9/c;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, LO8/F;->Z(Lk9/c;)LL8/V;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object p0, p0, LI8/i$a;->a:LI8/i;

    .line 38
    .line 39
    invoke-virtual {p0}, LI8/i;->s()LO8/F;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object v3, LI8/o;->B:Lk9/c;

    .line 44
    .line 45
    invoke-virtual {p0, v3}, LO8/F;->Z(Lk9/c;)LL8/V;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 v3, 0x4

    .line 50
    new-array v3, v3, [LL8/V;

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    aput-object v0, v3, v4

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    aput-object v1, v3, v0

    .line 57
    .line 58
    const/4 v0, 0x2

    .line 59
    aput-object v2, v3, v0

    .line 60
    .line 61
    const/4 v0, 0x3

    .line 62
    aput-object p0, v3, v0

    .line 63
    .line 64
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LI8/i$a;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
