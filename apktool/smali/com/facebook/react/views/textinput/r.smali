.class public final synthetic Lcom/facebook/react/views/textinput/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# instance fields
.field public final synthetic a:Lcom/facebook/react/views/textinput/j;

.field public final synthetic b:Lcom/facebook/react/uimanager/X;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/uimanager/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/react/views/textinput/r;->a:Lcom/facebook/react/views/textinput/j;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/react/views/textinput/r;->b:Lcom/facebook/react/uimanager/X;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/textinput/r;->a:Lcom/facebook/react/views/textinput/j;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/facebook/react/views/textinput/r;->b:Lcom/facebook/react/uimanager/X;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->b(Lcom/facebook/react/views/textinput/j;Lcom/facebook/react/uimanager/X;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
