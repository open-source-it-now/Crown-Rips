.class Landroidx/biometric/d$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroidx/lifecycle/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/biometric/d;->m()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/biometric/d;


# direct methods
.method constructor <init>(Landroidx/biometric/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/d$c;->a:Landroidx/biometric/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/biometric/BiometricPrompt$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/biometric/d$c;->b(Landroidx/biometric/BiometricPrompt$b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Landroidx/biometric/BiometricPrompt$b;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/biometric/d$c;->a:Landroidx/biometric/d;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/biometric/d;->z(Landroidx/biometric/BiometricPrompt$b;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Landroidx/biometric/d$c;->a:Landroidx/biometric/d;

    .line 9
    .line 10
    iget-object p0, p0, Landroidx/biometric/d;->b:Landroidx/biometric/f;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, Landroidx/biometric/f;->M(Landroidx/biometric/BiometricPrompt$b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
