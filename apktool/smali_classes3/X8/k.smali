.class public final LX8/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LX8/d;

.field private final b:LX8/p;

.field private final c:Lkotlin/Lazy;

.field private final d:LZ8/e;


# direct methods
.method public constructor <init>(LX8/d;LX8/p;Lkotlin/Lazy;)V
    .locals 1

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "delegateForDefaultTypeQualifiers"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LX8/k;->a:LX8/d;

    .line 20
    .line 21
    iput-object p2, p0, LX8/k;->b:LX8/p;

    .line 22
    .line 23
    iput-object p3, p0, LX8/k;->c:Lkotlin/Lazy;

    .line 24
    .line 25
    new-instance p1, LZ8/e;

    .line 26
    .line 27
    invoke-direct {p1, p0, p2}, LZ8/e;-><init>(LX8/k;LX8/p;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LX8/k;->d:LZ8/e;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a()LX8/d;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->a:LX8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LU8/E;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU8/E;

    .line 8
    .line 9
    return-object p0
.end method

.method public final c()Lkotlin/Lazy;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()LL8/H;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->a:LX8/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX8/d;->m()LL8/H;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final e()LB9/n;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->a:LX8/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX8/d;->u()LB9/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final f()LX8/p;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->b:LX8/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()LZ8/e;
    .locals 0

    .line 1
    iget-object p0, p0, LX8/k;->d:LZ8/e;

    .line 2
    .line 3
    return-object p0
.end method
