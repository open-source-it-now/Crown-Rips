.class public abstract Lf4/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf4/e$a;,
        Lf4/e$b;
    }
.end annotation


# static fields
.field private static final g:Lf4/e$a;

.field private static h:I


# instance fields
.field private a:Z

.field private b:I

.field private c:I

.field private d:J

.field private final e:I

.field private f:Lf4/e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lf4/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lf4/e$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lf4/e;->g:Lf4/e$a;

    .line 8
    .line 9
    return-void
.end method

.method protected constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Lf4/e;->h:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Lf4/e;->h:I

    iput v0, p0, Lf4/e;->e:I

    return-void
.end method

.method protected constructor <init>(I)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget v0, Lf4/e;->h:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Lf4/e;->h:I

    iput v0, p0, Lf4/e;->e:I

    .line 5
    invoke-virtual {p0, p1}, Lf4/e;->n(I)V

    return-void
.end method

.method protected constructor <init>(II)V
    .locals 2

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    sget v0, Lf4/e;->h:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Lf4/e;->h:I

    iput v0, p0, Lf4/e;->e:I

    .line 8
    invoke-virtual {p0, p1, p2}, Lf4/e;->o(II)V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public b(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 2

    .line 1
    const-string v0, "rctEventEmitter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lf4/e;->c:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lf4/e;->t()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0}, Lf4/e;->i()Lcom/facebook/react/bridge/WritableMap;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p1, v0, v1, p0}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public c(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V
    .locals 9

    .line 1
    const-string v0, "rctEventEmitter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v2, p0, Lf4/e;->b:I

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    if-eq v2, v0, :cond_0

    .line 10
    .line 11
    iget v3, p0, Lf4/e;->c:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lf4/e;->t()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {p0}, Lf4/e;->a()Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    invoke-virtual {p0}, Lf4/e;->f()S

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    invoke-virtual {p0}, Lf4/e;->i()Lcom/facebook/react/bridge/WritableMap;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-virtual {p0}, Lf4/e;->h()I

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    move-object v1, p1

    .line 34
    invoke-interface/range {v1 .. v8}, Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;->receiveEvent(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    move-object v1, p1

    .line 39
    invoke-virtual {p0, v1}, Lf4/e;->b(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lf4/e;->a:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lf4/e;->u()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public f()S
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public g()Lf4/e$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lf4/e;->f:Lf4/e$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lf4/e$c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lf4/e$c;-><init>(Lf4/e;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lf4/e;->f:Lf4/e$b;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lf4/e;->f:Lf4/e$b;

    .line 13
    .line 14
    return-object p0
.end method

.method protected h()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method protected i()Lcom/facebook/react/bridge/WritableMap;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract j()Ljava/lang/String;
.end method

.method public final k()I
    .locals 0

    .line 1
    iget p0, p0, Lf4/e;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final l()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lf4/e;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final m()I
    .locals 0

    .line 1
    iget p0, p0, Lf4/e;->c:I

    .line 2
    .line 3
    return p0
.end method

.method protected final n(I)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Lf4/e;->o(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method protected final o(II)V
    .locals 2

    .line 1
    invoke-static {}, Lt3/i;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p1, p2, v0, v1}, Lf4/e;->p(IIJ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected final p(IIJ)V
    .locals 0

    .line 1
    iput p1, p0, Lf4/e;->b:I

    .line 2
    .line 3
    iput p2, p0, Lf4/e;->c:I

    .line 4
    .line 5
    iput-wide p3, p0, Lf4/e;->d:J

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lf4/e;->a:Z

    .line 9
    .line 10
    return-void
.end method

.method public final q()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf4/e;->e()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final r()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf4/e;->h()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final s()Lcom/facebook/react/bridge/WritableMap;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf4/e;->i()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final t()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf4/e;->j()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public u()V
    .locals 0

    .line 1
    return-void
.end method
