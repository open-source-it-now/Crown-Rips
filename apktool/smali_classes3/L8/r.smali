.class public abstract LL8/r;
.super LL8/u;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LL8/x0;


# direct methods
.method public constructor <init>(LL8/x0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LL8/u;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LL8/r;->a:LL8/x0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b()LL8/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/r;->a:LL8/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LL8/r;->b()LL8/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LL8/x0;->b()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public f()LL8/u;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL8/r;->b()LL8/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LL8/x0;->d()LL8/x0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LL8/t;->j(LL8/x0;)LL8/u;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "toDescriptorVisibility(...)"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method
