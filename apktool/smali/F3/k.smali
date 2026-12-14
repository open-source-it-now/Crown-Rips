.class public final synthetic LF3/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(IIILandroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LF3/k;->a:I

    .line 5
    .line 6
    iput p2, p0, LF3/k;->b:I

    .line 7
    .line 8
    iput p3, p0, LF3/k;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LF3/k;->d:Landroid/view/ViewGroup;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LF3/k;->a:I

    .line 2
    .line 3
    iget v1, p0, LF3/k;->b:I

    .line 4
    .line 5
    iget v2, p0, LF3/k;->c:I

    .line 6
    .line 7
    iget-object p0, p0, LF3/k;->d:Landroid/view/ViewGroup;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, LF3/m;->a(IIILandroid/view/ViewGroup;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
