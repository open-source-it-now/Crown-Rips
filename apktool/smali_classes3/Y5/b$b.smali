.class public final LY5/b$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LY5/b$d;
.implements LY5/b$e;
.implements LY5/b$h;
.implements LY5/b$g;
.implements LY5/b$f;
.implements LY5/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Landroid/content/Context;

.field private b:LX5/c;

.field private c:LX5/f;

.field private d:Ld6/a;

.field private e:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LY5/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LY5/b$b;-><init>()V

    return-void
.end method

.method static synthetic f(LY5/b$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY5/b$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(LY5/b$b;)Ld6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LY5/b$b;->d:Ld6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic h(LY5/b$b;)LX5/f;
    .locals 0

    .line 1
    iget-object p0, p0, LY5/b$b;->c:LX5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic i(LY5/b$b;)LX5/c;
    .locals 0

    .line 1
    iget-object p0, p0, LY5/b$b;->b:LX5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic j(LY5/b$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LY5/b$b;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Ljava/lang/String;)LY5/b$g;
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ld6/a;)LY5/b$h;
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b$b;->d:Ld6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public build()LY5/b;
    .locals 2

    .line 1
    new-instance v0, LY5/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LY5/b;-><init>(LY5/b$b;LY5/b$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public c(LX5/f;)LY5/b$e;
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b$b;->c:LX5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(LX5/c;)LY5/b$d;
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b$b;->b:LX5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Landroid/content/Context;)LY5/b$c;
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b$b;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method
