.class public final LU2/w$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU2/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:LU2/z;

.field private b:LU2/A;

.field private c:LU2/z;

.field private d:LL1/d;

.field private e:LU2/z;

.field private f:LU2/A;

.field private g:LU2/z;

.field private h:LU2/A;

.field private i:Ljava/lang/String;

.field private j:I

.field private k:I

.field private l:Z

.field public m:Z


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LU2/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LU2/w$a;-><init>()V

    return-void
.end method

.method static bridge synthetic a(LU2/w$a;)I
    .locals 0

    .line 1
    iget p0, p0, LU2/w$a;->k:I

    .line 2
    .line 3
    return p0
.end method

.method static bridge synthetic b(LU2/w$a;)I
    .locals 0

    .line 1
    iget p0, p0, LU2/w$a;->j:I

    .line 2
    .line 3
    return p0
.end method

.method static bridge synthetic c(LU2/w$a;)LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->a:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic d(LU2/w$a;)LU2/A;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->b:LU2/A;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic e(LU2/w$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic f(LU2/w$a;)LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->c:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic g(LU2/w$a;)LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->e:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic h(LU2/w$a;)LU2/A;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->f:LU2/A;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic i(LU2/w$a;)LL1/d;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->d:LL1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic j(LU2/w$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU2/w$a;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method static bridge synthetic k(LU2/w$a;)LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->g:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic l(LU2/w$a;)LU2/A;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w$a;->h:LU2/A;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public m()LU2/w;
    .locals 2

    .line 1
    new-instance v0, LU2/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LU2/w;-><init>(LU2/w$a;LU2/x;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
