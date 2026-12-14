.class public final LC9/Y;
.super LC9/O0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final b:LB9/n;

.field private final c:Lkotlin/jvm/functions/Function0;

.field private final d:LB9/i;


# direct methods
.method public constructor <init>(LB9/n;Lkotlin/jvm/functions/Function0;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "computation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LC9/O0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LC9/Y;->b:LB9/n;

    .line 15
    .line 16
    iput-object p2, p0, LC9/Y;->c:Lkotlin/jvm/functions/Function0;

    .line 17
    .line 18
    invoke-interface {p1, p2}, LB9/n;->d(Lkotlin/jvm/functions/Function0;)LB9/i;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LC9/Y;->d:LB9/i;

    .line 23
    .line 24
    return-void
.end method

.method static synthetic R0(LD9/g;LC9/Y;)LC9/S;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LC9/Y;->T0(LD9/g;LC9/Y;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final T0(LD9/g;LC9/Y;)LC9/S;
    .locals 0

    .line 1
    iget-object p1, p1, LC9/Y;->c:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG9/i;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LD9/g;->h(LG9/i;)LC9/S;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public bridge synthetic N0(LD9/g;)LC9/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/Y;->S0(LD9/g;)LC9/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected P0()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/Y;->d:LB9/i;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LC9/S;

    .line 8
    .line 9
    return-object p0
.end method

.method public Q0()Z
    .locals 0

    .line 1
    iget-object p0, p0, LC9/Y;->d:LB9/i;

    .line 2
    .line 3
    invoke-interface {p0}, LB9/i;->h()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public S0(LD9/g;)LC9/Y;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/Y;

    .line 7
    .line 8
    iget-object v1, p0, LC9/Y;->b:LB9/n;

    .line 9
    .line 10
    new-instance v2, LC9/X;

    .line 11
    .line 12
    invoke-direct {v2, p1, p0}, LC9/X;-><init>(LD9/g;LC9/Y;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, LC9/Y;-><init>(LB9/n;Lkotlin/jvm/functions/Function0;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
