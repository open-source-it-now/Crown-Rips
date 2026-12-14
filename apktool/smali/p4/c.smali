.class public final Lp4/c;
.super Lf4/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final i:Lp4/a;

.field private final j:Z

.field private final k:Lcom/facebook/react/bridge/ReadableMap;

.field private final l:Lcom/facebook/react/bridge/ReadableMap;


# direct methods
.method public constructor <init>(IILp4/a;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetRect"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "thresholdRect"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2}, Lf4/e;-><init>(II)V

    .line 17
    .line 18
    .line 19
    iput-object p3, p0, Lp4/c;->i:Lp4/a;

    .line 20
    .line 21
    iput-boolean p6, p0, Lp4/c;->j:Z

    .line 22
    .line 23
    invoke-static {p4}, Lp4/d;->a(Landroid/graphics/Rect;)Lcom/facebook/react/bridge/ReadableMap;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lp4/c;->k:Lcom/facebook/react/bridge/ReadableMap;

    .line 28
    .line 29
    invoke-static {p5}, Lp4/d;->a(Landroid/graphics/Rect;)Lcom/facebook/react/bridge/ReadableMap;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lp4/c;->l:Lcom/facebook/react/bridge/ReadableMap;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method protected e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lp4/c;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public i()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lp4/c;->i:Lp4/a;

    .line 6
    .line 7
    invoke-virtual {v1}, Lp4/a;->b()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const-string v2, "mode"

    .line 12
    .line 13
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    const-string v1, "targetRect"

    .line 17
    .line 18
    iget-object v2, p0, Lp4/c;->k:Lcom/facebook/react/bridge/ReadableMap;

    .line 19
    .line 20
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "thresholdRect"

    .line 24
    .line 25
    iget-object p0, p0, Lp4/c;->l:Lcom/facebook/react/bridge/ReadableMap;

    .line 26
    .line 27
    invoke-interface {v0, v1, p0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "modeChange"

    .line 2
    .line 3
    return-object p0
.end method
