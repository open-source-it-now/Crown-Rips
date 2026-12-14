.class final LF3/m$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final a:I

.field private b:Landroid/view/View;

.field private c:Lcom/facebook/react/uimanager/ViewManager;

.field private final d:Z

.field private e:Lcom/facebook/react/uimanager/N;

.field private f:Lcom/facebook/react/uimanager/W;

.field private g:Lcom/facebook/react/fabric/events/EventEmitterWrapper;

.field private h:Ljava/util/Queue;


# direct methods
.method public constructor <init>(ILandroid/view/View;Lcom/facebook/react/uimanager/ViewManager;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LF3/m$c;->a:I

    .line 3
    iput-object p2, p0, LF3/m$c;->b:Landroid/view/View;

    .line 4
    iput-object p3, p0, LF3/m$c;->c:Lcom/facebook/react/uimanager/ViewManager;

    .line 5
    iput-boolean p4, p0, LF3/m$c;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(ILandroid/view/View;Lcom/facebook/react/uimanager/ViewManager;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LF3/m$c;-><init>(ILandroid/view/View;Lcom/facebook/react/uimanager/ViewManager;Z)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/uimanager/N;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/m$c;->e:Lcom/facebook/react/uimanager/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lcom/facebook/react/fabric/events/EventEmitterWrapper;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/m$c;->g:Lcom/facebook/react/fabric/events/EventEmitterWrapper;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Ljava/util/Queue;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/m$c;->h:Ljava/util/Queue;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, LF3/m$c;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()Lcom/facebook/react/uimanager/W;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/m$c;->f:Lcom/facebook/react/uimanager/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/m$c;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Lcom/facebook/react/uimanager/ViewManager;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/m$c;->c:Lcom/facebook/react/uimanager/ViewManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LF3/m$c;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public final i(Lcom/facebook/react/uimanager/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/m$c;->e:Lcom/facebook/react/uimanager/N;

    .line 2
    .line 3
    return-void
.end method

.method public final j(Lcom/facebook/react/fabric/events/EventEmitterWrapper;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/m$c;->g:Lcom/facebook/react/fabric/events/EventEmitterWrapper;

    .line 2
    .line 3
    return-void
.end method

.method public final k(Ljava/util/Queue;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/m$c;->h:Ljava/util/Queue;

    .line 2
    .line 3
    return-void
.end method

.method public final l(Lcom/facebook/react/uimanager/W;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/m$c;->f:Lcom/facebook/react/uimanager/W;

    .line 2
    .line 3
    return-void
.end method

.method public final m(Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/m$c;->b:Landroid/view/View;

    .line 2
    .line 3
    return-void
.end method

.method public final n(Lcom/facebook/react/uimanager/ViewManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/m$c;->c:Lcom/facebook/react/uimanager/ViewManager;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, LF3/m$c;->c:Lcom/facebook/react/uimanager/ViewManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    iget v2, p0, LF3/m$c;->a:I

    .line 9
    .line 10
    iget-boolean v3, p0, LF3/m$c;->d:Z

    .line 11
    .line 12
    iget-object p0, p0, LF3/m$c;->e:Lcom/facebook/react/uimanager/N;

    .line 13
    .line 14
    new-instance v4, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v5, "ViewState ["

    .line 20
    .line 21
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v2, "] - isRoot: "

    .line 28
    .line 29
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, " - props: "

    .line 36
    .line 37
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, " - viewManager: "

    .line 44
    .line 45
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p0, " - isLayoutOnly: "

    .line 52
    .line 53
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method
