.class public Lcom/facebook/reactnative/androidsdk/c;
.super Lcom/facebook/login/widget/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final H:Lcom/facebook/r;

.field private final I:Lcom/facebook/react/uimanager/events/EventDispatcher;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/X;Lcom/facebook/r;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/login/widget/d;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/facebook/login/widget/d$d;->i:Lcom/facebook/login/widget/d$d;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/facebook/login/widget/d;->setToolTipMode(Lcom/facebook/login/widget/d$d;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/facebook/reactnative/androidsdk/c;->H:Lcom/facebook/r;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p1, p2}, Lcom/facebook/react/uimanager/b0;->c(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/facebook/reactnative/androidsdk/c;->I:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/facebook/reactnative/androidsdk/c;->K()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method static bridge synthetic I(Lcom/facebook/reactnative/androidsdk/c;)Lcom/facebook/react/uimanager/events/EventDispatcher;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/c;->I:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic J(Lcom/facebook/reactnative/androidsdk/c;Ljava/util/Set;)[Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/reactnative/androidsdk/c;->L(Ljava/util/Set;)[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private L(Ljava/util/Set;)[Ljava/lang/String;
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    new-array p0, p0, [Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    add-int/lit8 v2, v0, 0x1

    .line 25
    .line 26
    aput-object v1, p0, v0

    .line 27
    .line 28
    move v0, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-object p0
.end method


# virtual methods
.method public K()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/reactnative/androidsdk/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/facebook/reactnative/androidsdk/c$a;-><init>(Lcom/facebook/reactnative/androidsdk/c;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/reactnative/androidsdk/c;->H:Lcom/facebook/r;

    .line 7
    .line 8
    new-instance v1, Lcom/facebook/reactnative/androidsdk/c$b;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/facebook/reactnative/androidsdk/c$b;-><init>(Lcom/facebook/reactnative/androidsdk/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/facebook/login/widget/d;->C(Lcom/facebook/r;Lcom/facebook/v;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
