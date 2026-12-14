.class public final LB7/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Landroidx/fragment/app/j;

.field private b:Ljava/util/concurrent/Executor;

.field private c:Landroidx/biometric/BiometricPrompt$d;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/j;Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "currentActivity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "title"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LB7/c;->a:Landroidx/fragment/app/j;

    .line 20
    .line 21
    invoke-static {p2}, Lz/b;->i(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v0, "getMainExecutor(...)"

    .line 26
    .line 27
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LB7/c;->b:Ljava/util/concurrent/Executor;

    .line 31
    .line 32
    new-instance p1, Landroidx/biometric/BiometricPrompt$d$a;

    .line 33
    .line 34
    invoke-direct {p1}, Landroidx/biometric/BiometricPrompt$d$a;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p3}, Landroidx/biometric/BiometricPrompt$d$a;->c(Ljava/lang/CharSequence;)Landroidx/biometric/BiometricPrompt$d$a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/high16 p3, 0x1040000

    .line 42
    .line 43
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, Landroidx/biometric/BiometricPrompt$d$a;->b(Ljava/lang/CharSequence;)Landroidx/biometric/BiometricPrompt$d$a;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroidx/biometric/BiometricPrompt$d$a;->a()Landroidx/biometric/BiometricPrompt$d;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string p2, "build(...)"

    .line 56
    .line 57
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, LB7/c;->c:Landroidx/biometric/BiometricPrompt$d;

    .line 61
    .line 62
    return-void
.end method

.method public static final synthetic a(LB7/c;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LB7/c;->c(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c(I)Ljava/lang/String;
    .locals 1

    .line 1
    const-string p0, "User canceled the authentication"

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "Unknown error (code: "

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p1, ")"

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_1
    const-string p0, "No device credential"

    .line 30
    .line 31
    :pswitch_2
    return-object p0

    .line 32
    :pswitch_3
    const-string p0, "Hardware not present"

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_4
    const-string p0, "No biometrics enrolled"

    .line 36
    .line 37
    :pswitch_5
    return-object p0

    .line 38
    :pswitch_6
    const-string p0, "Lockout permanent"

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_7
    const-string p0, "Vendor error"

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_8
    const-string p0, "Lockout"

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_9
    const-string p0, "No space"

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_a
    const-string p0, "Timeout"

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_b
    const-string p0, "Unable to process"

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_c
    const-string p0, "Hardware unavailable"

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method


# virtual methods
.method public final b(Ljavax/crypto/Cipher;Lo8/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lo8/f;

    .line 2
    .line 3
    invoke-static {p2}, Lp8/b;->c(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lo8/f;-><init>(Lo8/c;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroidx/biometric/BiometricPrompt;

    .line 11
    .line 12
    iget-object v2, p0, LB7/c;->a:Landroidx/fragment/app/j;

    .line 13
    .line 14
    iget-object v3, p0, LB7/c;->b:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    new-instance v4, LB7/c$a;

    .line 17
    .line 18
    invoke-direct {v4, p0, v0}, LB7/c$a;-><init>(LB7/c;Lo8/c;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v1, v2, v3, v4}, Landroidx/biometric/BiometricPrompt;-><init>(Landroidx/fragment/app/j;Ljava/util/concurrent/Executor;Landroidx/biometric/BiometricPrompt$a;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LB7/c;->c:Landroidx/biometric/BiometricPrompt$d;

    .line 25
    .line 26
    new-instance v2, Landroidx/biometric/BiometricPrompt$c;

    .line 27
    .line 28
    invoke-direct {v2, p1}, Landroidx/biometric/BiometricPrompt$c;-><init>(Ljavax/crypto/Cipher;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p0, v2}, Landroidx/biometric/BiometricPrompt;->a(Landroidx/biometric/BiometricPrompt$d;Landroidx/biometric/BiometricPrompt$c;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lo8/f;->a()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p0, p1, :cond_0

    .line 43
    .line 44
    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/h;->c(Lo8/c;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-object p0
.end method
