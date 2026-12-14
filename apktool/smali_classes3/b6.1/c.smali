.class public Lb6/c;
.super La6/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb6/c$b;,
        Lb6/c$k;,
        Lb6/c$l;,
        Lb6/c$c;,
        Lb6/c$h;,
        Lb6/c$j;,
        Lb6/c$i;,
        Lb6/c$f;,
        Lb6/c$g;,
        Lb6/c$e;,
        Lb6/c$d;
    }
.end annotation


# instance fields
.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Ljava/lang/String;

.field private g:Ljava/lang/String;

.field private h:Ljava/lang/String;

.field private i:Ljava/lang/String;

.field private j:Ljava/lang/String;

.field private k:Ljava/lang/String;


# direct methods
.method private constructor <init>(Lb6/c$b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, La6/a;-><init>()V

    .line 3
    invoke-static {p1}, Lb6/c$b;->j(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->c:Ljava/lang/String;

    .line 4
    invoke-static {p1}, Lb6/c$b;->k(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->d:Ljava/lang/String;

    .line 5
    invoke-static {p1}, Lb6/c$b;->l(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->f:Ljava/lang/String;

    .line 6
    invoke-static {p1}, Lb6/c$b;->m(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->g:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Lb6/c$b;->n(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->h:Ljava/lang/String;

    .line 8
    invoke-static {p1}, Lb6/c$b;->o(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->i:Ljava/lang/String;

    .line 9
    invoke-static {p1}, Lb6/c$b;->p(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->j:Ljava/lang/String;

    .line 10
    invoke-static {p1}, Lb6/c$b;->q(Lb6/c$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb6/c;->k:Ljava/lang/String;

    .line 11
    invoke-static {p1}, Lb6/c$b;->r(Lb6/c$b;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lb6/c;->e:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Lb6/c$b;Lb6/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lb6/c;-><init>(Lb6/c$b;)V

    return-void
.end method

.method public static e()Lb6/c$k;
    .locals 2

    .line 1
    new-instance v0, Lb6/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb6/c$b;-><init>(Lb6/c$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "optimove_sdk_metadata"

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Ljava/util/Map;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const-string v1, "sdk_platform"

    .line 8
    .line 9
    iget-object v2, p0, Lb6/c;->c:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    const-string v1, "sdk_version"

    .line 15
    .line 16
    iget-object v2, p0, Lb6/c;->d:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v1, "config_file_url"

    .line 22
    .line 23
    iget-object v2, p0, Lb6/c;->e:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const-string v1, "app_ns"

    .line 29
    .line 30
    iget-object v2, p0, Lb6/c;->f:Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    const-string v1, "location"

    .line 36
    .line 37
    iget-object v2, p0, Lb6/c;->g:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    const-string v1, "ip"

    .line 43
    .line 44
    iget-object v2, p0, Lb6/c;->j:Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    const-string v1, "language"

    .line 50
    .line 51
    iget-object v2, p0, Lb6/c;->k:Ljava/lang/String;

    .line 52
    .line 53
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    const-string v1, "location_latitude"

    .line 57
    .line 58
    iget-object v2, p0, Lb6/c;->i:Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    const-string v1, "location_longitude"

    .line 64
    .line 65
    iget-object p0, p0, Lb6/c;->h:Ljava/lang/String;

    .line 66
    .line 67
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    return-object v0
.end method
