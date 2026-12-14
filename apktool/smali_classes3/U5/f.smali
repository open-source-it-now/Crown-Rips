.class public final LU5/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU5/f$e;,
        LU5/f$d;,
        LU5/f$c;,
        LU5/f$b;
    }
.end annotation


# static fields
.field public static final w:I


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:I

.field private g:Ljava/lang/Integer;

.field private h:I

.field private i:LU5/f$d;

.field private j:LU5/f$e;

.field private k:Lorg/json/JSONObject;

.field private l:Lorg/json/JSONObject;

.field private m:Ljava/util/Map;

.field private n:Ljava/net/URL;

.field private o:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

.field private p:Lf6/a;

.field private q:LU5/f$c;

.field private r:Z

.field private s:Lh6/a;

.field private t:LV5/g;

.field private u:Z

.field private v:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, LU5/h;->a:I

    .line 2
    .line 3
    sput v0, LU5/f;->w:I

    .line 4
    .line 5
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LU5/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LU5/f;-><init>()V

    return-void
.end method

.method private I()Z
    .locals 7

    .line 1
    iget-object v0, p0, LU5/f;->d:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LU5/f;->e:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move v0, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    iget-object v3, p0, LU5/f;->b:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    iget-object v3, p0, LU5/f;->c:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    move v3, v1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v2

    .line 25
    :goto_1
    iget-object v4, p0, LU5/f;->s:Lh6/a;

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    move v4, v1

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move v4, v2

    .line 32
    :goto_2
    iget-object v5, p0, LU5/f;->t:LV5/g;

    .line 33
    .line 34
    if-eqz v5, :cond_3

    .line 35
    .line 36
    move v5, v1

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move v5, v2

    .line 39
    :goto_3
    if-nez v0, :cond_4

    .line 40
    .line 41
    iget-object v0, p0, LU5/f;->q:LU5/f$c;

    .line 42
    .line 43
    sget-object v6, LU5/f$c$a;->a:LU5/f$c$a;

    .line 44
    .line 45
    invoke-virtual {v0, v6}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    return v2

    .line 52
    :cond_4
    if-nez v3, :cond_5

    .line 53
    .line 54
    iget-object v0, p0, LU5/f;->q:LU5/f$c;

    .line 55
    .line 56
    sget-object v3, LU5/f$c$a;->b:LU5/f$c$a;

    .line 57
    .line 58
    invoke-virtual {v0, v3}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    return v2

    .line 65
    :cond_5
    if-nez v4, :cond_6

    .line 66
    .line 67
    iget-object v0, p0, LU5/f;->q:LU5/f$c;

    .line 68
    .line 69
    sget-object v3, LU5/f$c$a;->c:LU5/f$c$a;

    .line 70
    .line 71
    invoke-virtual {v0, v3}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_6

    .line 76
    .line 77
    return v2

    .line 78
    :cond_6
    if-nez v5, :cond_7

    .line 79
    .line 80
    invoke-virtual {p0}, LU5/f;->J()Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_7

    .line 85
    .line 86
    return v2

    .line 87
    :cond_7
    return v1
.end method

.method private O(Ljava/lang/String;)Lorg/json/JSONArray;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-static {p1, p0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    new-instance p1, Lorg/json/JSONArray;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/String;

    .line 9
    .line 10
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method private P(Ljava/util/Map;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method private Q(Ljava/net/URL;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->n:Ljava/net/URL;

    .line 2
    .line 3
    return-void
.end method

.method private S(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->o:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 2
    .line 3
    return-void
.end method

.method private T(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LU5/f;->r:Z

    .line 2
    .line 3
    return-void
.end method

.method private V(LU5/f$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->q:LU5/f$c;

    .line 2
    .line 3
    return-void
.end method

.method private W(LU5/f$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->i:LU5/f$d;

    .line 2
    .line 3
    return-void
.end method

.method private X(LU5/f$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->j:LU5/f$e;

    .line 2
    .line 3
    return-void
.end method

.method private Y(Lf6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->p:Lf6/a;

    .line 2
    .line 3
    return-void
.end method

.method private Z(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method static synthetic a(LU5/f;LU5/f$c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->V(LU5/f$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private a0(I)V
    .locals 0

    .line 1
    iput p1, p0, LU5/f;->f:I

    .line 2
    .line 3
    return-void
.end method

.method static synthetic b(LU5/f;LU5/f$d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->W(LU5/f$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private b0(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LU5/f;->q:LU5/f$c;

    .line 5
    .line 6
    sget-object v1, LU5/f$c$a;->b:LU5/f$c$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :try_start_0
    invoke-direct {p0, p1}, LU5/f;->O(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LU5/f;->a:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, LU5/f;->b:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, LU5/f;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/optimove/android/optimobile/UrlBuilder;->defaultMapping(Ljava/lang/String;)Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LU5/f;->m:Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    return-void

    .line 46
    :catch_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    const-string p1, "Optimobile credentials are not correct"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 55
    .line 56
    const-string p1, "Cannot set credentials for optimobile as it is not in the desired feature set"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method

.method static synthetic c(LU5/f;LU5/f$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->X(LU5/f$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private c0(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LU5/f;->q:LU5/f$c;

    .line 5
    .line 6
    sget-object v1, LU5/f$c$a;->a:LU5/f$c$a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :try_start_0
    invoke-direct {p0, p1}, LU5/f;->O(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LU5/f;->d:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LU5/f;->e:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    const-string p1, "Optimove credentials are not correct"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p1, "Cannot set credentials for optimove as it is not in the desired feature set"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method static synthetic d(LU5/f;Ljava/net/URL;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->Q(Ljava/net/URL;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic e(LU5/f;Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->S(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private e0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method static synthetic f(LU5/f;Lf6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->Y(Lf6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private f0(Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->k:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-void
.end method

.method static synthetic g(LU5/f;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LU5/f;->u:Z

    .line 2
    .line 3
    return p1
.end method

.method private g0(Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->l:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-void
.end method

.method static synthetic h(LU5/f;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f;->v:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p1
.end method

.method private h0(I)V
    .locals 0

    .line 1
    iput p1, p0, LU5/f;->h:I

    .line 2
    .line 3
    return-void
.end method

.method static synthetic i(LU5/f;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->T(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic j(LU5/f;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->e0(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic k(LU5/f;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->P(Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic l(LU5/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->a0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic m(LU5/f;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->Z(Ljava/lang/Integer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic n(LU5/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->h0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic o(LU5/f;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->f0(Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic p(LU5/f;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/f;->g0(Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A()I
    .locals 0

    .line 1
    iget p0, p0, LU5/f;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public B()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public C()I
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->v:Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public D()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public E()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->k:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public F()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->l:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public G()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public H()I
    .locals 0

    .line 1
    iget p0, p0, LU5/f;->h:I

    .line 2
    .line 3
    return p0
.end method

.method public J()Z
    .locals 1

    .line 1
    iget-object p0, p0, LU5/f;->q:LU5/f$c;

    .line 2
    .line 3
    sget-object v0, LU5/f$c$a;->d:LU5/f$c$a;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public K()Z
    .locals 1

    .line 1
    iget-object p0, p0, LU5/f;->q:LU5/f$c;

    .line 2
    .line 3
    sget-object v0, LU5/f$c$a;->b:LU5/f$c$a;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public L()Z
    .locals 1

    .line 1
    iget-object p0, p0, LU5/f;->q:LU5/f$c;

    .line 2
    .line 3
    sget-object v0, LU5/f$c$a;->a:LU5/f$c$a;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public M()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU5/f;->u:Z

    .line 2
    .line 3
    return p0
.end method

.method public N()Z
    .locals 1

    .line 1
    iget-object p0, p0, LU5/f;->q:LU5/f$c;

    .line 2
    .line 3
    sget-object v0, LU5/f$c$a;->c:LU5/f$c$a;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method R(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string p1, "Should provide at least optimove or optimobile credentials"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0

    .line 14
    :cond_1
    :goto_0
    invoke-direct {p0}, LU5/f;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-direct {p0, p1}, LU5/f;->c0(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, p2}, LU5/f;->b0(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "OptimoveConfig: credentials are already set"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
.end method

.method U(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LU5/f;->J()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    invoke-direct {p0, p1}, LU5/f;->O(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getInt(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v2, LV5/g;

    .line 27
    .line 28
    invoke-direct {v2, v0, v1, p1}, LV5/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, LU5/f;->t:LV5/g;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    const-string p1, "Embedded Messaging Config is not correct"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string p1, "Cannot set configuration for embedded messaging as it is not in the desired feature set"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method d0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LU5/f;->N()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    invoke-direct {p0, p1}, LU5/f;->O(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getInt(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x3

    .line 22
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v2, Lh6/a;

    .line 27
    .line 28
    invoke-direct {v2, v0, v1, p1}, Lh6/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, LU5/f;->s:Lh6/a;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    const-string p1, "Preference center credentials are not correct"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string p1, "Cannot set credentials for preference center as it is not in the desired feature set"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public i0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU5/f;->r:Z

    .line 2
    .line 3
    return p0
.end method

.method public j0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU5/f;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LU5/f;->q:LU5/f$c;

    .line 6
    .line 7
    sget-object v0, LU5/f$c$a;->b:LU5/f$c$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, LU5/f$c;->a(LU5/f$c$a;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public q()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public r()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public s()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public t()Lf6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->p:Lf6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public u()Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->n:Ljava/net/URL;

    .line 2
    .line 3
    return-object p0
.end method

.method public v()Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->o:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 2
    .line 3
    return-object p0
.end method

.method public w()LV5/g;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->t:LV5/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public x()LU5/f$d;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->i:LU5/f$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public y()LU5/f$e;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->j:LU5/f$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public z()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method
