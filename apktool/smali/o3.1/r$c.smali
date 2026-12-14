.class public final Lo3/r$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/U$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo3/r;->q(Lo3/v$e;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/os/Bundle;

.field final synthetic b:Lo3/r;

.field final synthetic c:Lo3/v$e;


# direct methods
.method constructor <init>(Landroid/os/Bundle;Lo3/r;Lo3/v$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo3/r$c;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    iput-object p2, p0, Lo3/r$c;->b:Lo3/r;

    .line 4
    .line 5
    iput-object p3, p0, Lo3/r$c;->c:Lo3/v$e;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;)V
    .locals 8

    .line 1
    :try_start_0
    iget-object v0, p0, Lo3/r$c;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "com.facebook.platform.extra.USER_ID"

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string v2, "id"

    .line 8
    .line 9
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    move-object p1, v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lo3/r$c;->b:Lo3/r;

    .line 22
    .line 23
    iget-object v0, p0, Lo3/r$c;->c:Lo3/v$e;

    .line 24
    .line 25
    iget-object v1, p0, Lo3/r$c;->a:Landroid/os/Bundle;

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Lo3/r;->s(Lo3/v$e;Landroid/os/Bundle;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :goto_1
    iget-object v0, p0, Lo3/r$c;->b:Lo3/r;

    .line 32
    .line 33
    invoke-virtual {v0}, Lo3/F;->d()Lo3/v;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Lo3/v$f;->o:Lo3/v$f$c;

    .line 38
    .line 39
    iget-object p0, p0, Lo3/r$c;->b:Lo3/r;

    .line 40
    .line 41
    invoke-virtual {p0}, Lo3/F;->d()Lo3/v;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Lo3/v;->p()Lo3/v$e;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const/16 v6, 0x8

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    const-string v3, "Caught exception"

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    invoke-static/range {v1 .. v7}, Lo3/v$f$c;->d(Lo3/v$f$c;Lo3/v$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lo3/v$f;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v0, p0}, Lo3/v;->g(Lo3/v$f;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public b(Lcom/facebook/z;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo3/r$c;->b:Lo3/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo3/F;->d()Lo3/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lo3/v$f;->o:Lo3/v$f$c;

    .line 8
    .line 9
    iget-object p0, p0, Lo3/r$c;->b:Lo3/r;

    .line 10
    .line 11
    invoke-virtual {p0}, Lo3/F;->d()Lo3/v;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lo3/v;->p()Lo3/v$e;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :goto_0
    move-object v4, p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    const/16 v6, 0x8

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    const-string v3, "Caught exception"

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-static/range {v1 .. v7}, Lo3/v$f$c;->d(Lo3/v$f$c;Lo3/v$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lo3/v$f;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Lo3/v;->g(Lo3/v$f;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
