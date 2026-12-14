.class LE/a$a;
.super Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/a;->h(LE/a$c;)Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LE/a$c;


# direct methods
.method constructor <init>(LE/a$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/a$a;->a:LE/a$c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAuthenticationError(ILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    iget-object p0, p0, LE/a$a;->a:LE/a$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LE/a$c;->a(ILjava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAuthenticationFailed()V
    .locals 0

    .line 1
    iget-object p0, p0, LE/a$a;->a:LE/a$c;

    .line 2
    .line 3
    invoke-virtual {p0}, LE/a$c;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAuthenticationHelp(ILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    iget-object p0, p0, LE/a$a;->a:LE/a$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LE/a$c;->c(ILjava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 1

    .line 1
    iget-object p0, p0, LE/a$a;->a:LE/a$c;

    .line 2
    .line 3
    new-instance v0, LE/a$d;

    .line 4
    .line 5
    invoke-static {p1}, LE/a$b;->b(Ljava/lang/Object;)Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, LE/a;->g(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;)LE/a$e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p1}, LE/a$d;-><init>(LE/a$e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LE/a$c;->d(LE/a$d;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
