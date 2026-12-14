.class public LV5/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Ljava/util/Date;

.field private b:Ljava/lang/String;

.field private c:LV5/h;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:LV5/e;


# direct methods
.method public constructor <init>(Ljava/util/Date;Ljava/lang/String;LV5/h;LV5/e;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV5/d;->a:Ljava/util/Date;

    .line 5
    .line 6
    iput-object p2, p0, LV5/d;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LV5/d;->c:LV5/h;

    .line 9
    .line 10
    iput-object p4, p0, LV5/d;->f:LV5/e;

    .line 11
    .line 12
    iput-object p5, p0, LV5/d;->d:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LV5/d;->e:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Lorg/json/JSONObject;
    .locals 3

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd\'T\'HH:mm:ss.SSS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, LV5/d;->a:Ljava/util/Date;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "timestamp"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    const-string v0, "uuid"

    .line 25
    .line 26
    iget-object v2, p0, LV5/d;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LV5/d;->c:LV5/h;

    .line 32
    .line 33
    invoke-virtual {v0}, LV5/h;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v2, "eventType"

    .line 38
    .line 39
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, LV5/d;->f:LV5/e;

    .line 43
    .line 44
    invoke-virtual {v0}, LV5/e;->a()Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v2, "context"

    .line 49
    .line 50
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 51
    .line 52
    .line 53
    const-string v0, "customerId"

    .line 54
    .line 55
    iget-object v2, p0, LV5/d;->d:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 58
    .line 59
    .line 60
    const-string v0, "visitorId"

    .line 61
    .line 62
    iget-object p0, p0, LV5/d;->e:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v1, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 65
    .line 66
    .line 67
    return-object v1
.end method
