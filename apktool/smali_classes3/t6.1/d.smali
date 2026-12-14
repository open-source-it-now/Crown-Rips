.class public final synthetic Lt6/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/bridge/Callback;


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;

.field public final synthetic c:Lcom/facebook/react/bridge/WritableMap;


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt6/d;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Lt6/d;->b:Lcom/facebook/react/bridge/Promise;

    .line 7
    .line 8
    iput-object p3, p0, Lt6/d;->c:Lcom/facebook/react/bridge/WritableMap;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt6/d;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lt6/d;->b:Lcom/facebook/react/bridge/Promise;

    .line 4
    .line 5
    iget-object p0, p0, Lt6/d;->c:Lcom/facebook/react/bridge/WritableMap;

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1}, Lt6/e;->b(Ljava/util/ArrayList;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/WritableMap;[Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
