.class public LU5/f$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU5/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private final f:LU5/f$c;

.field private final g:Z

.field private h:I

.field private i:Ljava/lang/Integer;

.field private j:I

.field private k:LU5/f$d;

.field private l:LU5/f$e;

.field private m:Lorg/json/JSONObject;

.field private n:Lorg/json/JSONObject;

.field private o:Ljava/util/Map;

.field private p:Ljava/util/Map;

.field private q:Ljava/net/URL;

.field private r:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

.field private s:Lf6/a;

.field private t:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, LU5/f;->w:I

    .line 5
    .line 6
    iput v0, p0, LU5/f$b;->h:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LU5/f$b;->i:Ljava/lang/Integer;

    .line 10
    .line 11
    const/16 v1, 0x17

    .line 12
    .line 13
    iput v1, p0, LU5/f$b;->j:I

    .line 14
    .line 15
    iput-object v0, p0, LU5/f$b;->k:LU5/f$d;

    .line 16
    .line 17
    iput-object v0, p0, LU5/f$b;->l:LU5/f$e;

    .line 18
    .line 19
    iput-object p1, p0, LU5/f$b;->b:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, LU5/f$b;->c:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, LU5/f$b;->g:Z

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string p1, "Should provide at least optimove or optimobile credentials"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    :goto_0
    new-instance v0, LU5/f$c;

    .line 40
    .line 41
    invoke-direct {v0}, LU5/f$c;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, LU5/f$b;->f:LU5/f$c;

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, LU5/f$c;->d()LU5/f$c;

    .line 49
    .line 50
    .line 51
    :cond_2
    if-eqz p2, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, LU5/f$c;->c()LU5/f$c;

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method


# virtual methods
.method public a()LU5/f;
    .locals 3

    .line 1
    new-instance v0, LU5/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU5/f;-><init>(LU5/f$a;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LU5/f$b;->f:LU5/f$c;

    .line 8
    .line 9
    invoke-static {v0, v1}, LU5/f;->a(LU5/f;LU5/f$c;)V

    .line 10
    .line 11
    .line 12
    iget-boolean v1, p0, LU5/f$b;->g:Z

    .line 13
    .line 14
    invoke-static {v0, v1}, LU5/f;->i(LU5/f;Z)V

    .line 15
    .line 16
    .line 17
    iget-boolean v1, p0, LU5/f$b;->g:Z

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, LU5/f$b;->b:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v2, p0, LU5/f$b;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, LU5/f;->R(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v1, p0, LU5/f$b;->a:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v0, v1}, LU5/f;->j(LU5/f;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LU5/f$b;->o:Ljava/util/Map;

    .line 35
    .line 36
    invoke-static {v0, v1}, LU5/f;->k(LU5/f;Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v1, p0, LU5/f$b;->d:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0, v1}, LU5/f;->d0(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v1, p0, LU5/f$b;->e:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0, v1}, LU5/f;->U(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object v1, p0, LU5/f$b;->p:Ljava/util/Map;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    invoke-static {v0, v1}, LU5/f;->k(LU5/f;Ljava/util/Map;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    iget v1, p0, LU5/f$b;->h:I

    .line 61
    .line 62
    invoke-static {v0, v1}, LU5/f;->l(LU5/f;I)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LU5/f$b;->i:Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-static {v0, v1}, LU5/f;->m(LU5/f;Ljava/lang/Integer;)V

    .line 68
    .line 69
    .line 70
    iget v1, p0, LU5/f$b;->j:I

    .line 71
    .line 72
    invoke-static {v0, v1}, LU5/f;->n(LU5/f;I)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, LU5/f$b;->m:Lorg/json/JSONObject;

    .line 76
    .line 77
    invoke-static {v0, v1}, LU5/f;->o(LU5/f;Lorg/json/JSONObject;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, LU5/f$b;->n:Lorg/json/JSONObject;

    .line 81
    .line 82
    invoke-static {v0, v1}, LU5/f;->p(LU5/f;Lorg/json/JSONObject;)V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, LU5/f$b;->k:LU5/f$d;

    .line 86
    .line 87
    invoke-static {v0, v1}, LU5/f;->b(LU5/f;LU5/f$d;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, LU5/f$b;->l:LU5/f$e;

    .line 91
    .line 92
    invoke-static {v0, v1}, LU5/f;->c(LU5/f;LU5/f$e;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, LU5/f$b;->q:Ljava/net/URL;

    .line 96
    .line 97
    invoke-static {v0, v1}, LU5/f;->d(LU5/f;Ljava/net/URL;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, LU5/f$b;->r:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 101
    .line 102
    invoke-static {v0, v1}, LU5/f;->e(LU5/f;Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, LU5/f$b;->s:Lf6/a;

    .line 106
    .line 107
    invoke-static {v0, v1}, LU5/f;->f(LU5/f;Lf6/a;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, LU5/f$b;->t:Ljava/lang/Integer;

    .line 111
    .line 112
    if-eqz v1, :cond_4

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    const/4 v1, 0x0

    .line 117
    :goto_1
    invoke-static {v0, v1}, LU5/f;->g(LU5/f;Z)Z

    .line 118
    .line 119
    .line 120
    iget-object p0, p0, LU5/f$b;->t:Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-static {v0, p0}, LU5/f;->h(LU5/f;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    return-object v0
.end method

.method public b(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;)LU5/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f$b;->r:Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, LU5/f$b;->q:Ljava/net/URL;

    .line 5
    .line 6
    return-object p0
.end method

.method public c(Ljava/lang/String;)LU5/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p0, LU5/f$b;->f:LU5/f$c;

    .line 4
    .line 5
    invoke-virtual {p1}, LU5/f$c;->b()LU5/f$c;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public d(LU5/f$d;)LU5/f$b;
    .locals 1

    .line 1
    sget-object v0, LU5/f$e;->a:LU5/f$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LU5/f$b;->e(LU5/f$d;LU5/f$e;)LU5/f$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public e(LU5/f$d;LU5/f$e;)LU5/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f$b;->k:LU5/f$d;

    .line 2
    .line 3
    iput-object p2, p0, LU5/f$b;->l:LU5/f$e;

    .line 4
    .line 5
    return-object p0
.end method

.method public f(I)LU5/f$b;
    .locals 0

    .line 1
    iput p1, p0, LU5/f$b;->h:I

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Lorg/json/JSONObject;)LU5/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f$b;->m:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Lorg/json/JSONObject;)LU5/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LU5/f$b;->n:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method
