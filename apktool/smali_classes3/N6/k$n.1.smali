.class public final LN6/k$n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LN6/k$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/k;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private a:J

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:LN6/k;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;LN6/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/k$n;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LN6/k$n;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LN6/k$n;->d:LN6/k;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const-wide/16 p1, -0x1

    .line 11
    .line 12
    iput-wide p1, p0, LN6/k$n;->a:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(JJZ)V
    .locals 7

    .line 1
    new-instance p5, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p5}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LN6/k$n;->b:Ljava/lang/String;

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide v4, v2

    .line 23
    :goto_0
    add-long/2addr p1, v4

    .line 24
    iget-object v1, p0, LN6/k$n;->b:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    :cond_1
    add-long/2addr p3, v2

    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v1

    .line 37
    iget-wide v3, p0, LN6/k$n;->a:J

    .line 38
    .line 39
    const-wide/16 v5, 0x64

    .line 40
    .line 41
    add-long/2addr v3, v5

    .line 42
    cmp-long v3, v1, v3

    .line 43
    .line 44
    if-gtz v3, :cond_3

    .line 45
    .line 46
    cmp-long v3, p1, p3

    .line 47
    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    return-void

    .line 52
    :cond_3
    :goto_1
    iput-wide v1, p0, LN6/k$n;->a:J

    .line 53
    .line 54
    const-string v1, "totalBytesWritten"

    .line 55
    .line 56
    long-to-double p1, p1

    .line 57
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 58
    .line 59
    .line 60
    const-string p1, "totalBytesExpectedToWrite"

    .line 61
    .line 62
    long-to-double p2, p3

    .line 63
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 64
    .line 65
    .line 66
    const-string p1, "uuid"

    .line 67
    .line 68
    iget-object p2, p0, LN6/k$n;->c:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p5, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string p1, "data"

    .line 74
    .line 75
    invoke-virtual {p5, p1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, LN6/k$n;->d:LN6/k;

    .line 79
    .line 80
    const-string p1, "expo-file-system.downloadProgress"

    .line 81
    .line 82
    invoke-virtual {p0, p1, p5}, Lh7/c;->i(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method
