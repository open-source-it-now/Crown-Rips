.class public final synthetic LF3/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Lkotlin/jvm/internal/C;

.field public final synthetic d:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(IILkotlin/jvm/internal/C;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LF3/i;->a:I

    .line 5
    .line 6
    iput p2, p0, LF3/i;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LF3/i;->c:Lkotlin/jvm/internal/C;

    .line 9
    .line 10
    iput-object p4, p0, LF3/i;->d:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LF3/i;->a:I

    .line 2
    .line 3
    iget v1, p0, LF3/i;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LF3/i;->c:Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    iget-object p0, p0, LF3/i;->d:Landroid/view/View;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, LF3/m;->d(IILkotlin/jvm/internal/C;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
