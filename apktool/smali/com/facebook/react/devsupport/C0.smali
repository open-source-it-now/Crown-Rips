.class public final Lcom/facebook/react/devsupport/C0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lt3/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/devsupport/C0$a;
    }
.end annotation


# static fields
.field public static final e:Lcom/facebook/react/devsupport/C0$a;


# instance fields
.field private final a:LB3/f;

.field private final b:Lcom/facebook/react/devsupport/d0;

.field private c:Landroid/app/Dialog;

.field private d:Lcom/facebook/react/devsupport/z0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/devsupport/C0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/devsupport/C0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/devsupport/C0;->e:Lcom/facebook/react/devsupport/C0$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LB3/f;)V
    .locals 1

    .line 1
    const-string v0, "devSupportManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 10
    .line 11
    new-instance p1, Lcom/facebook/react/devsupport/d0;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/facebook/react/devsupport/d0;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/facebook/react/devsupport/C0;->b:Lcom/facebook/react/devsupport/d0;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic f(Lcom/facebook/react/devsupport/C0;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/C0;->l(Lcom/facebook/react/devsupport/C0;Landroid/content/DialogInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/facebook/react/devsupport/C0;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/C0;->k(Lcom/facebook/react/devsupport/C0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h(Lcom/facebook/react/devsupport/C0;)LB3/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(Lcom/facebook/react/devsupport/C0;)Lcom/facebook/react/devsupport/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->b:Lcom/facebook/react/devsupport/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/facebook/react/devsupport/C0;)Lcom/facebook/react/devsupport/z0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final k(Lcom/facebook/react/devsupport/C0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/C0;->show()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final l(Lcom/facebook/react/devsupport/C0;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 2
    .line 3
    invoke-interface {p0}, LB3/f;->p()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->c:Landroid/app/Dialog;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne p0, v1, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    return v0
.end method

.method public b()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/devsupport/C0;->c:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    const-string v1, "ReactNative"

    .line 11
    .line 12
    const-string v2, "RedBoxDialogSurfaceDelegate: error while dismissing dialog: "

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, LJ1/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/C0;->d()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/facebook/react/devsupport/C0;->c:Landroid/app/Dialog;

    .line 22
    .line 23
    return-void
.end method

.method public c()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 3
    .line 4
    return-void
.end method

.method public e(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "appKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 7
    .line 8
    invoke-interface {p1}, LB3/f;->A()LB3/j;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 12
    .line 13
    invoke-interface {p1}, LB3/f;->a()Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Lcom/facebook/react/devsupport/z0;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {v0, p1, v1, v2}, Lcom/facebook/react/devsupport/z0;-><init>(Landroid/content/Context;LB3/f;LB3/j;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/facebook/react/devsupport/z0;->d()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 41
    .line 42
    invoke-interface {p0}, LB3/f;->l()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-nez p0, :cond_2

    .line 47
    .line 48
    const-string p0, "N/A"

    .line 49
    .line 50
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v0, "Unable to launch redbox because react activity is not available, here is the error that redbox would\'ve displayed: "

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const-string p1, "ReactNative"

    .line 68
    .line 69
    invoke-static {p1, p0}, LJ1/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public show()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 2
    .line 3
    invoke-interface {v0}, LB3/f;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 8
    .line 9
    invoke-interface {v1}, LB3/f;->a()Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_7

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :goto_0
    if-eq v0, v1, :cond_2

    .line 33
    .line 34
    const-string v0, "RedBox"

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/facebook/react/devsupport/C0;->e(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object v0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/facebook/react/devsupport/z0;->g()V

    .line 44
    .line 45
    .line 46
    :cond_3
    iget-object v0, p0, Lcom/facebook/react/devsupport/C0;->c:Landroid/app/Dialog;

    .line 47
    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    sget v0, Lcom/facebook/react/o;->c:I

    .line 51
    .line 52
    new-instance v2, Lcom/facebook/react/devsupport/C0$b;

    .line 53
    .line 54
    invoke-direct {v2, v1, p0, v0}, Lcom/facebook/react/devsupport/C0$b;-><init>(Landroid/app/Activity;Lcom/facebook/react/devsupport/C0;I)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    invoke-virtual {v2, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/facebook/react/devsupport/C0;->d:Lcom/facebook/react/devsupport/z0;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2, v0}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/facebook/react/devsupport/B0;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lcom/facebook/react/devsupport/B0;-><init>(Lcom/facebook/react/devsupport/C0;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v0}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    .line 74
    .line 75
    .line 76
    iput-object v2, p0, Lcom/facebook/react/devsupport/C0;->c:Landroid/app/Dialog;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string v0, "Required value was null."

    .line 82
    .line 83
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p0

    .line 87
    :cond_5
    :goto_1
    iget-object p0, p0, Lcom/facebook/react/devsupport/C0;->c:Landroid/app/Dialog;

    .line 88
    .line 89
    if-eqz p0, :cond_6

    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 92
    .line 93
    .line 94
    :cond_6
    return-void

    .line 95
    :cond_7
    :goto_2
    iget-object v1, p0, Lcom/facebook/react/devsupport/C0;->a:LB3/f;

    .line 96
    .line 97
    invoke-interface {v1}, LB3/f;->j()Lcom/facebook/react/bridge/ReactContext;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    if-eqz v1, :cond_8

    .line 102
    .line 103
    sget-object v0, Lcom/facebook/react/devsupport/C0;->e:Lcom/facebook/react/devsupport/C0$a;

    .line 104
    .line 105
    new-instance v2, Lcom/facebook/react/devsupport/A0;

    .line 106
    .line 107
    invoke-direct {v2, p0}, Lcom/facebook/react/devsupport/A0;-><init>(Lcom/facebook/react/devsupport/C0;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v0, v1, v2}, Lcom/facebook/react/devsupport/C0$a;->a(Lcom/facebook/react/devsupport/C0$a;Lcom/facebook/react/bridge/ReactContext;Ljava/lang/Runnable;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_8
    if-nez v0, :cond_9

    .line 115
    .line 116
    const-string v0, "N/A"

    .line 117
    .line 118
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v1, "Unable to launch redbox because react activity and react context is not available, here is the error that redbox would\'ve displayed: "

    .line 124
    .line 125
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    const-string v0, "ReactNative"

    .line 136
    .line 137
    invoke-static {v0, p0}, LJ1/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method
