.class public Landroidx/core/app/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/j$a;,
        Landroidx/core/app/j$b;,
        Landroidx/core/app/j$c;
    }
.end annotation


# instance fields
.field final a:Ljava/lang/String;

.field b:Ljava/lang/CharSequence;

.field c:I

.field d:Ljava/lang/String;

.field e:Ljava/lang/String;

.field f:Z

.field g:Landroid/net/Uri;

.field h:Landroid/media/AudioAttributes;

.field i:Z

.field j:I

.field k:Z

.field l:[J

.field m:Ljava/lang/String;

.field n:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/core/app/j;->f:Z

    .line 6
    .line 7
    sget-object v0, Landroid/provider/Settings$System;->DEFAULT_NOTIFICATION_URI:Landroid/net/Uri;

    .line 8
    .line 9
    iput-object v0, p0, Landroidx/core/app/j;->g:Landroid/net/Uri;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/core/app/j;->j:I

    .line 13
    .line 14
    invoke-static {p1}, LM/f;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    iput-object p1, p0, Landroidx/core/app/j;->a:Ljava/lang/String;

    .line 21
    .line 22
    iput p2, p0, Landroidx/core/app/j;->c:I

    .line 23
    .line 24
    sget-object p1, Landroid/app/Notification;->AUDIO_ATTRIBUTES_DEFAULT:Landroid/media/AudioAttributes;

    .line 25
    .line 26
    iput-object p1, p0, Landroidx/core/app/j;->h:Landroid/media/AudioAttributes;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method a()Landroid/app/NotificationChannel;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/core/app/j;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/core/app/j;->b:Ljava/lang/CharSequence;

    .line 6
    .line 7
    iget v3, p0, Landroidx/core/app/j;->c:I

    .line 8
    .line 9
    invoke-static {v1, v2, v3}, Landroidx/core/app/j$a;->a(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/core/app/j;->d:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->d(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Landroidx/core/app/j;->e:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->e(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-boolean v2, p0, Landroidx/core/app/j;->f:Z

    .line 24
    .line 25
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->g(Landroid/app/NotificationChannel;Z)V

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Landroidx/core/app/j;->g:Landroid/net/Uri;

    .line 29
    .line 30
    iget-object v3, p0, Landroidx/core/app/j;->h:Landroid/media/AudioAttributes;

    .line 31
    .line 32
    invoke-static {v1, v2, v3}, Landroidx/core/app/j$a;->h(Landroid/app/NotificationChannel;Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 33
    .line 34
    .line 35
    iget-boolean v2, p0, Landroidx/core/app/j;->i:Z

    .line 36
    .line 37
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->b(Landroid/app/NotificationChannel;Z)V

    .line 38
    .line 39
    .line 40
    iget v2, p0, Landroidx/core/app/j;->j:I

    .line 41
    .line 42
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->f(Landroid/app/NotificationChannel;I)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Landroidx/core/app/j;->l:[J

    .line 46
    .line 47
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->i(Landroid/app/NotificationChannel;[J)V

    .line 48
    .line 49
    .line 50
    iget-boolean v2, p0, Landroidx/core/app/j;->k:Z

    .line 51
    .line 52
    invoke-static {v1, v2}, Landroidx/core/app/j$a;->c(Landroid/app/NotificationChannel;Z)V

    .line 53
    .line 54
    .line 55
    const/16 v2, 0x1e

    .line 56
    .line 57
    if-lt v0, v2, :cond_0

    .line 58
    .line 59
    iget-object v0, p0, Landroidx/core/app/j;->m:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    iget-object p0, p0, Landroidx/core/app/j;->n:Ljava/lang/String;

    .line 64
    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    invoke-static {v1, v0, p0}, Landroidx/core/app/j$b;->a(Landroid/app/NotificationChannel;Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-object v1
.end method
