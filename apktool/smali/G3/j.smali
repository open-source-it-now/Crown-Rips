.class public final LG3/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/fabric/mounting/mountitems/MountItem;


# instance fields
.field private final a:I

.field private final b:Ljava/lang/String;

.field private final c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;)V
    .locals 1

    .line 1
    const-string v0, "componentName"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "params"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput p1, p0, LG3/j;->a:I

    .line 15
    .line 16
    iput-object p2, p0, LG3/j;->b:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p3, p0, LG3/j;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public execute(LF3/h;)V
    .locals 2

    .line 1
    const-string v0, "mountingManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LG3/j;->a:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LF3/h;->e(I)LF3/m;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget v0, p0, LG3/j;->a:I

    .line 15
    .line 16
    iget-object v1, p0, LG3/j;->b:Ljava/lang/String;

    .line 17
    .line 18
    iget-object p0, p0, LG3/j;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    .line 19
    .line 20
    invoke-virtual {p1, v0, v1, p0}, LF3/m;->r(ILjava/lang/String;Lcom/facebook/react/common/mapbuffer/a;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public getSurfaceId()I
    .locals 0

    .line 1
    iget p0, p0, LG3/j;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "PrefetchResourcesMountItem"

    .line 2
    .line 3
    return-object p0
.end method
