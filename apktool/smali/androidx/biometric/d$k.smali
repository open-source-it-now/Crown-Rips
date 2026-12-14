.class Landroidx/biometric/d$k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/biometric/d;->G(Landroidx/biometric/BiometricPrompt$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/biometric/BiometricPrompt$b;

.field final synthetic b:Landroidx/biometric/d;


# direct methods
.method constructor <init>(Landroidx/biometric/d;Landroidx/biometric/BiometricPrompt$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/d$k;->b:Landroidx/biometric/d;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/biometric/d$k;->a:Landroidx/biometric/BiometricPrompt$b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/d$k;->b:Landroidx/biometric/d;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/biometric/d;->b:Landroidx/biometric/f;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/biometric/f;->m()Landroidx/biometric/BiometricPrompt$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Landroidx/biometric/d$k;->a:Landroidx/biometric/BiometricPrompt$b;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroidx/biometric/BiometricPrompt$a;->c(Landroidx/biometric/BiometricPrompt$b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
