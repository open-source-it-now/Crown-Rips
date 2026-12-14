.class LV5/o$e;
.super LV5/o$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV5/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "e"
.end annotation


# instance fields
.field private final c:LV5/o$c;

.field private final d:LV5/d;

.field final synthetic e:LV5/o;


# direct methods
.method constructor <init>(LV5/o;LV5/g;LV5/d;LV5/o$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV5/o$e;->e:LV5/o;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LV5/o$b;-><init>(LV5/o;LV5/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p4, p0, LV5/o$e;->c:LV5/o$c;

    .line 7
    .line 8
    iput-object p3, p0, LV5/o$e;->d:LV5/d;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic e(LV5/o$e;LV5/o$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, LV5/o$e;->c:LV5/o$c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LV5/o$c;->a(LV5/o$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private f(LV5/o$g;)V
    .locals 2

    .line 1
    sget-object v0, LV5/o;->d:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LV5/p;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LV5/p;-><init>(LV5/o$e;LV5/o$g;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    new-instance v0, LV5/o$d;

    .line 2
    .line 3
    iget-object v1, p0, LV5/o$e;->e:LV5/o;

    .line 4
    .line 5
    sget-object v2, LV5/o$g;->d:LV5/o$g;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, LV5/o$d;-><init>(LV5/o;LV5/o$g;LV5/f;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    new-instance v1, Lorg/json/JSONArray;

    .line 12
    .line 13
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, LV5/o$e;->d:LV5/d;

    .line 17
    .line 18
    invoke-virtual {v2}, LV5/d;->a()Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 23
    .line 24
    .line 25
    const-string v2, "events/report"

    .line 26
    .line 27
    invoke-super {p0, v2}, LV5/o$b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-super {p0, v2, v1, v3}, LV5/o$b;->d(Ljava/lang/String;Lorg/json/JSONArray;Z)LV5/o$d;

    .line 33
    .line 34
    .line 35
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception v1

    .line 38
    invoke-static {}, LV5/o;->g()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 50
    .line 51
    .line 52
    :goto_0
    invoke-virtual {v0}, LV5/o$d;->b()LV5/o$g;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-direct {p0, v0}, LV5/o$e;->f(LV5/o$g;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
