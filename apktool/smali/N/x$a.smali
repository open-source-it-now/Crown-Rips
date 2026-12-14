.class LN/x$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field final a:Landroidx/lifecycle/f;

.field private b:Landroidx/lifecycle/i;


# direct methods
.method constructor <init>(Landroidx/lifecycle/f;Landroidx/lifecycle/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN/x$a;->a:Landroidx/lifecycle/f;

    .line 5
    .line 6
    iput-object p2, p0, LN/x$a;->b:Landroidx/lifecycle/i;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroidx/lifecycle/f;->a(Landroidx/lifecycle/l;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method a()V
    .locals 2

    .line 1
    iget-object v0, p0, LN/x$a;->a:Landroidx/lifecycle/f;

    .line 2
    .line 3
    iget-object v1, p0, LN/x$a;->b:Landroidx/lifecycle/i;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/f;->d(Landroidx/lifecycle/l;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LN/x$a;->b:Landroidx/lifecycle/i;

    .line 10
    .line 11
    return-void
.end method
