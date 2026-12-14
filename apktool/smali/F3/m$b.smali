.class final LF3/m$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lcom/facebook/react/bridge/WritableMap;

.field private final c:I

.field private final d:Z

.field private final e:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;IZJ)V
    .locals 1

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LF3/m$b;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, LF3/m$b;->b:Lcom/facebook/react/bridge/WritableMap;

    .line 12
    .line 13
    iput p3, p0, LF3/m$b;->c:I

    .line 14
    .line 15
    iput-boolean p4, p0, LF3/m$b;->d:Z

    .line 16
    .line 17
    iput-wide p5, p0, LF3/m$b;->e:J

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/fabric/events/EventEmitterWrapper;)V
    .locals 10

    .line 1
    const-string v0, "eventEmitter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LF3/m$b;->d:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LF3/m$b;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p0, LF3/m$b;->b:Lcom/facebook/react/bridge/WritableMap;

    .line 13
    .line 14
    iget-wide v2, p0, LF3/m$b;->e:J

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/facebook/react/fabric/events/EventEmitterWrapper;->dispatchUnique(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;J)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v5, p0, LF3/m$b;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v6, p0, LF3/m$b;->b:Lcom/facebook/react/bridge/WritableMap;

    .line 23
    .line 24
    iget v7, p0, LF3/m$b;->c:I

    .line 25
    .line 26
    iget-wide v8, p0, LF3/m$b;->e:J

    .line 27
    .line 28
    move-object v4, p1

    .line 29
    invoke-virtual/range {v4 .. v9}, Lcom/facebook/react/fabric/events/EventEmitterWrapper;->dispatch(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;IJ)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
