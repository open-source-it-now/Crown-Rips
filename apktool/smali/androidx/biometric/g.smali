.class Landroidx/biometric/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/biometric/g$b;,
        Landroidx/biometric/g$c;
    }
.end annotation


# instance fields
.field private final a:Landroidx/biometric/g$c;

.field private b:Landroid/os/CancellationSignal;

.field private c:LI/d;


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/biometric/g$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Landroidx/biometric/g$a;-><init>(Landroidx/biometric/g;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/biometric/g;->a:Landroidx/biometric/g$c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method a()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/biometric/g;->b:Landroid/os/CancellationSignal;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "CancelSignalProvider"

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-static {v0}, Landroidx/biometric/g$b;->a(Landroid/os/CancellationSignal;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    const-string v3, "Got NPE while canceling biometric authentication."

    .line 14
    .line 15
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    .line 18
    :goto_0
    iput-object v1, p0, Landroidx/biometric/g;->b:Landroid/os/CancellationSignal;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/biometric/g;->c:LI/d;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    :try_start_1
    invoke-virtual {v0}, LI/d;->a()V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_1

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :catch_1
    move-exception v0

    .line 29
    const-string v3, "Got NPE while canceling fingerprint authentication."

    .line 30
    .line 31
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    :goto_1
    iput-object v1, p0, Landroidx/biometric/g;->c:LI/d;

    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method b()Landroid/os/CancellationSignal;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/g;->b:Landroid/os/CancellationSignal;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/biometric/g;->a:Landroidx/biometric/g$c;

    .line 6
    .line 7
    invoke-interface {v0}, Landroidx/biometric/g$c;->b()Landroid/os/CancellationSignal;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/biometric/g;->b:Landroid/os/CancellationSignal;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Landroidx/biometric/g;->b:Landroid/os/CancellationSignal;

    .line 14
    .line 15
    return-object p0
.end method

.method c()LI/d;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/g;->c:LI/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/biometric/g;->a:Landroidx/biometric/g$c;

    .line 6
    .line 7
    invoke-interface {v0}, Landroidx/biometric/g$c;->a()LI/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/biometric/g;->c:LI/d;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Landroidx/biometric/g;->c:LI/d;

    .line 14
    .line 15
    return-object p0
.end method
