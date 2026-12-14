.class public final synthetic Lcom/facebook/react/views/textinput/q;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:Lcom/facebook/react/uimanager/X;

.field public final synthetic b:Lcom/facebook/react/views/textinput/j;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/textinput/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/react/views/textinput/q;->a:Lcom/facebook/react/uimanager/X;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/react/views/textinput/q;->b:Lcom/facebook/react/views/textinput/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/textinput/q;->a:Lcom/facebook/react/uimanager/X;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/facebook/react/views/textinput/q;->b:Lcom/facebook/react/views/textinput/j;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->a(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/textinput/j;Landroid/view/View;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
