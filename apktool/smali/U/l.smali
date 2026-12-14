.class public final LU/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LS9/n;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LU/H;->b:LU/H;

    .line 5
    .line 6
    const-string v1, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LS9/w;->a(Ljava/lang/Object;)LS9/n;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LU/l;->a:LS9/n;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()LU/D;
    .locals 0

    .line 1
    iget-object p0, p0, LU/l;->a:LS9/n;

    .line 2
    .line 3
    invoke-interface {p0}, LS9/n;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU/D;

    .line 8
    .line 9
    return-object p0
.end method

.method public final b()LS9/b;
    .locals 0

    .line 1
    iget-object p0, p0, LU/l;->a:LS9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(LU/D;)LU/D;
    .locals 4

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LU/l;->a:LS9/n;

    .line 7
    .line 8
    :cond_0
    invoke-interface {p0}, LS9/n;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, LU/D;

    .line 14
    .line 15
    instance-of v2, v1, LU/x;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    sget-object v2, LU/H;->b:LU/H;

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    :goto_0
    if-eqz v2, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    instance-of v2, v1, LU/f;

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1}, LU/D;->a()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {v1}, LU/D;->a()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-le v2, v3, :cond_4

    .line 43
    .line 44
    :goto_1
    move-object v1, p1

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    instance-of v2, v1, LU/r;

    .line 47
    .line 48
    if-eqz v2, :cond_5

    .line 49
    .line 50
    :cond_4
    :goto_2
    invoke-interface {p0, v0, v1}, LS9/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    return-object v1

    .line 57
    :cond_5
    new-instance p0, Ll8/k;

    .line 58
    .line 59
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 60
    .line 61
    .line 62
    throw p0
.end method
