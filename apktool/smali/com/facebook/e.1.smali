.class public final synthetic Lcom/facebook/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/Q$b;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic b:Ljava/util/Set;

.field public final synthetic c:Ljava/util/Set;

.field public final synthetic d:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/e;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/e;->b:Ljava/util/Set;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/e;->c:Ljava/util/Set;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/facebook/e;->d:Ljava/util/Set;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/W;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/e;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/e;->b:Ljava/util/Set;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/facebook/e;->c:Ljava/util/Set;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/facebook/e;->d:Ljava/util/Set;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0, p1}, Lcom/facebook/k;->f(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Lcom/facebook/W;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
