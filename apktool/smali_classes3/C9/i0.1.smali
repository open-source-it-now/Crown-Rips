.class public final LC9/i0;
.super LC9/C0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LC9/S;


# direct methods
.method public constructor <init>(LI8/i;)V
    .locals 1

    .line 1
    const-string v0, "kotlinBuiltIns"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LC9/C0;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LI8/i;->J()LC9/d0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "getNullableAnyType(...)"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LC9/i0;->a:LC9/S;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public a(LD9/g;)LC9/B0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public b()LC9/N0;
    .locals 0

    .line 1
    sget-object p0, LC9/N0;->i:LC9/N0;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getType()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/i0;->a:LC9/S;

    .line 2
    .line 3
    return-object p0
.end method
