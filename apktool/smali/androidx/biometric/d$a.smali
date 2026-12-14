.class Landroidx/biometric/d$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/biometric/d;->D(ILjava/lang/CharSequence;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Ljava/lang/CharSequence;

.field final synthetic c:Landroidx/biometric/d;


# direct methods
.method constructor <init>(Landroidx/biometric/d;ILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/d$a;->c:Landroidx/biometric/d;

    .line 2
    .line 3
    iput p2, p0, Landroidx/biometric/d$a;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/biometric/d$a;->b:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/biometric/d$a;->c:Landroidx/biometric/d;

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
    iget v1, p0, Landroidx/biometric/d$a;->a:I

    .line 10
    .line 11
    iget-object p0, p0, Landroidx/biometric/d$a;->b:Ljava/lang/CharSequence;

    .line 12
    .line 13
    invoke-virtual {v0, v1, p0}, Landroidx/biometric/BiometricPrompt$a;->a(ILjava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
