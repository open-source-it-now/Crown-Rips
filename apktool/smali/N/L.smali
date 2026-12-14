.class public final LN/L;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN/L$b;,
        LN/L$c;,
        LN/L$a;
    }
.end annotation


# instance fields
.field private final a:LN/L$c;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LN/L$b;

    invoke-direct {v0, p1}, LN/L$b;-><init>(Landroid/view/View;)V

    iput-object v0, p0, LN/L;->a:LN/L$c;

    return-void

    .line 4
    :cond_0
    new-instance v0, LN/L$a;

    invoke-direct {v0, p1}, LN/L$a;-><init>(Landroid/view/View;)V

    iput-object v0, p0, LN/L;->a:LN/L$c;

    return-void
.end method

.method constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, LN/L$b;

    invoke-direct {v0, p1}, LN/L$b;-><init>(Landroid/view/WindowInsetsController;)V

    iput-object v0, p0, LN/L;->a:LN/L$c;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    iget-object p0, p0, LN/L;->a:LN/L$c;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/L$c;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    iget-object p0, p0, LN/L;->a:LN/L$c;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/L$c;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
