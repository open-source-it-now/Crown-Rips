.class public final synthetic Lcom/google/common/util/concurrent/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/common/util/concurrent/h;

.field public final synthetic b:Lcom/google/common/util/concurrent/ListenableFuture;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/h;Lcom/google/common/util/concurrent/ListenableFuture;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/common/util/concurrent/f;->a:Lcom/google/common/util/concurrent/h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/common/util/concurrent/f;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/common/util/concurrent/f;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/common/util/concurrent/f;->a:Lcom/google/common/util/concurrent/h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/common/util/concurrent/f;->b:Lcom/google/common/util/concurrent/ListenableFuture;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/common/util/concurrent/f;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/google/common/util/concurrent/h;->v(Lcom/google/common/util/concurrent/h;Lcom/google/common/util/concurrent/ListenableFuture;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
