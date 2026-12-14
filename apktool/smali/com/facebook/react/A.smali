.class public final synthetic Lcom/facebook/react/A;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/uimanager/J;


# direct methods
.method public synthetic constructor <init>(ILcom/facebook/react/uimanager/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/facebook/react/A;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/react/A;->b:Lcom/facebook/react/uimanager/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/A;->a:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/facebook/react/A;->b:Lcom/facebook/react/uimanager/J;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/facebook/react/G;->e(ILcom/facebook/react/uimanager/J;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
