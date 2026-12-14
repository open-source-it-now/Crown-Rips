.class public final synthetic Lcom/facebook/react/D;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/facebook/react/G;

.field public final synthetic b:[Lcom/facebook/react/y;

.field public final synthetic c:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/G;[Lcom/facebook/react/y;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/react/D;->a:Lcom/facebook/react/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/react/D;->b:[Lcom/facebook/react/y;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/react/D;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/D;->a:Lcom/facebook/react/G;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/react/D;->b:[Lcom/facebook/react/y;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/facebook/react/D;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/facebook/react/G;->f(Lcom/facebook/react/G;[Lcom/facebook/react/y;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
