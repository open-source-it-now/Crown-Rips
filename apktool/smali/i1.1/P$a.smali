.class public final Li1/P$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Li1/P$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;)Li1/P;
    .locals 0

    .line 1
    new-instance p0, Li1/P;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Li1/P;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/a;)Li1/P;
    .locals 0

    .line 1
    const-string p0, "activityName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Li1/P;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3}, Li1/P;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/a;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final c()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    sget-object p0, Li1/t;->c:Li1/t$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Li1/t$a;->i()Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d()Li1/p$b;
    .locals 0

    .line 1
    sget-object p0, Li1/t;->c:Li1/t$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Li1/t$a;->k()Li1/p$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Li1/t;->c:Li1/t$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Li1/t$a;->n()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final f(Ljava/util/Map;)V
    .locals 0

    .line 1
    const-string p0, "ud"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Li1/Y;->i(Ljava/util/Map;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
