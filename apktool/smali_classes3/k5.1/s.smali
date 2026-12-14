.class abstract Lk5/s;
.super Ll5/l;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field final a:Ll5/p;

.field final b:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field final synthetic c:Lk5/u;


# direct methods
.method constructor <init>(Lk5/u;Ll5/p;Lcom/google/android/gms/tasks/TaskCompletionSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk5/s;->c:Lk5/u;

    .line 2
    .line 3
    invoke-direct {p0}, Ll5/l;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lk5/s;->a:Ll5/p;

    .line 7
    .line 8
    iput-object p3, p0, Lk5/s;->b:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public l(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lk5/s;->c:Lk5/u;

    .line 2
    .line 3
    iget-object p1, p1, Lk5/u;->a:Ll5/A;

    .line 4
    .line 5
    iget-object v0, p0, Lk5/s;->b:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ll5/A;->u(Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lk5/s;->a:Ll5/p;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    new-array p1, p1, [Ljava/lang/Object;

    .line 14
    .line 15
    const-string v0, "onRequestInfo"

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1}, Ll5/p;->c(Ljava/lang/String;[Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public zzb(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lk5/s;->c:Lk5/u;

    .line 2
    .line 3
    iget-object p1, p1, Lk5/u;->a:Ll5/A;

    .line 4
    .line 5
    iget-object v0, p0, Lk5/s;->b:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ll5/A;->u(Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lk5/s;->a:Ll5/p;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    new-array p1, p1, [Ljava/lang/Object;

    .line 14
    .line 15
    const-string v0, "onCompleteUpdate"

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1}, Ll5/p;->c(Ljava/lang/String;[Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    return-void
.end method
