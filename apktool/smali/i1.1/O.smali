.class public final Li1/O;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:I

.field private b:Li1/N;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Li1/N;->a:Li1/N;

    .line 5
    .line 6
    iput-object v0, p0, Li1/O;->b:Li1/N;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Li1/O;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final b()Li1/N;
    .locals 0

    .line 1
    iget-object p0, p0, Li1/O;->b:Li1/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(I)V
    .locals 0

    .line 1
    iput p1, p0, Li1/O;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public final d(Li1/N;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Li1/O;->b:Li1/N;

    .line 7
    .line 8
    return-void
.end method
