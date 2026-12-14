.class final Lk5/r;
.super Ll5/q;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field final synthetic d:Lk5/u;


# direct methods
.method constructor <init>(Lk5/u;Lcom/google/android/gms/tasks/TaskCompletionSource;Ljava/lang/String;Lcom/google/android/gms/tasks/TaskCompletionSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk5/r;->d:Lk5/u;

    .line 2
    .line 3
    iput-object p3, p0, Lk5/r;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p4, p0, Lk5/r;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 6
    .line 7
    invoke-direct {p0, p2}, Ll5/q;-><init>(Lcom/google/android/gms/tasks/TaskCompletionSource;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method protected final a()V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Lk5/r;->d:Lk5/u;

    .line 2
    .line 3
    iget-object v0, v0, Lk5/u;->a:Ll5/A;

    .line 4
    .line 5
    invoke-virtual {v0}, Ll5/A;->e()Landroid/os/IInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lk5/r;->d:Lk5/u;

    .line 10
    .line 11
    invoke-static {v1}, Lk5/u;->f(Lk5/u;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lk5/r;->b:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lk5/u;->b(Lk5/u;Ljava/lang/String;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v3, Lk5/t;

    .line 22
    .line 23
    iget-object v4, p0, Lk5/r;->d:Lk5/u;

    .line 24
    .line 25
    iget-object v5, p0, Lk5/r;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 26
    .line 27
    iget-object v6, p0, Lk5/r;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-direct {v3, v4, v5, v6}, Lk5/t;-><init>(Lk5/u;Lcom/google/android/gms/tasks/TaskCompletionSource;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v2, v1, v3}, Ll5/k;->s(Ljava/lang/String;Landroid/os/Bundle;Ll5/m;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catch_0
    move-exception v0

    .line 37
    invoke-static {}, Lk5/u;->e()Ll5/p;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p0, Lk5/r;->b:Ljava/lang/String;

    .line 42
    .line 43
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const-string v3, "requestUpdateInfo(%s)"

    .line 48
    .line 49
    invoke-virtual {v1, v0, v3, v2}, Ll5/p;->b(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)I

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lk5/r;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 53
    .line 54
    new-instance v1, Ljava/lang/RuntimeException;

    .line 55
    .line 56
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lcom/google/android/gms/tasks/TaskCompletionSource;->trySetException(Ljava/lang/Exception;)Z

    .line 60
    .line 61
    .line 62
    return-void
.end method
