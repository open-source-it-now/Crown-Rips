.class Lcom/facebook/react/views/scroll/i$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/views/scroll/i;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:F

.field final synthetic b:Lcom/facebook/react/views/scroll/i;


# direct methods
.method constructor <init>(Lcom/facebook/react/views/scroll/i;F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/scroll/i$a;->b:Lcom/facebook/react/views/scroll/i;

    .line 2
    .line 3
    iput p2, p0, Lcom/facebook/react/views/scroll/i$a;->a:F

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/scroll/i$a;->b:Lcom/facebook/react/views/scroll/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/facebook/react/views/scroll/i;->m(Lcom/facebook/react/views/scroll/i;Ljava/lang/Runnable;)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/facebook/react/views/scroll/i$a;->a:F

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    float-to-int v0, v0

    .line 14
    iget-object v1, p0, Lcom/facebook/react/views/scroll/i$a;->b:Lcom/facebook/react/views/scroll/i;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/facebook/react/views/scroll/i;->i(Lcom/facebook/react/views/scroll/i;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    move v0, v2

    .line 24
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/views/scroll/i$a;->b:Lcom/facebook/react/views/scroll/i;

    .line 25
    .line 26
    invoke-static {v1, v0}, Lcom/facebook/react/views/scroll/i;->o(Lcom/facebook/react/views/scroll/i;I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/facebook/react/views/scroll/i$a;->b:Lcom/facebook/react/views/scroll/i;

    .line 30
    .line 31
    invoke-static {p0, v0, v2}, Lcom/facebook/react/views/scroll/i;->p(Lcom/facebook/react/views/scroll/i;II)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
