.class abstract Lp5/k;
.super Lq5/g;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field final a:Lq5/i;

.field final b:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field final synthetic c:Lp5/m;


# direct methods
.method constructor <init>(Lp5/m;Lq5/i;Lcom/google/android/gms/tasks/TaskCompletionSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp5/k;->c:Lp5/m;

    .line 2
    .line 3
    invoke-direct {p0}, Lq5/g;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lp5/k;->a:Lq5/i;

    .line 7
    .line 8
    iput-object p3, p0, Lp5/k;->b:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public zzb(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lp5/k;->c:Lp5/m;

    .line 2
    .line 3
    iget-object p1, p1, Lp5/m;->a:Lq5/t;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lp5/k;->b:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lq5/t;->r(Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lp5/k;->a:Lq5/i;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    new-array p1, p1, [Ljava/lang/Object;

    .line 16
    .line 17
    const-string v0, "onGetLaunchReviewFlowInfo"

    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Lq5/i;->d(Ljava/lang/String;[Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    return-void
.end method
