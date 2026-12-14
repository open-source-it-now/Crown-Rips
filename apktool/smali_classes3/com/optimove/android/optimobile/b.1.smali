.class public final synthetic Lcom/optimove/android/optimobile/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# instance fields
.field public final synthetic a:Lcom/optimove/android/optimobile/BaseMessageView;


# direct methods
.method public synthetic constructor <init>(Lcom/optimove/android/optimobile/BaseMessageView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/b;->a:Lcom/optimove/android/optimobile/BaseMessageView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/b;->a:Lcom/optimove/android/optimobile/BaseMessageView;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/BaseMessageView;->a(Lcom/optimove/android/optimobile/BaseMessageView;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
