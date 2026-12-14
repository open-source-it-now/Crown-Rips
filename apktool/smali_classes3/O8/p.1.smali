.class public final LO8/p;
.super LO8/H;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(LL8/H;Lk9/c;)V
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LO8/H;-><init>(LL8/H;Lk9/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public E0()Lv9/k$b;
    .locals 0

    .line 1
    sget-object p0, Lv9/k$b;->b:Lv9/k$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic p()Lv9/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/p;->E0()Lv9/k$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
