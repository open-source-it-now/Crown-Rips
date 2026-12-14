.class public Lj6/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj6/b$a;,
        Lj6/b$c;,
        Lj6/b$b;,
        Lj6/b$d;,
        Lj6/b$e;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Z

.field private final d:LU5/f$d;

.field private final e:Ljava/lang/Integer;

.field private final f:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;ZLU5/f$d;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lj6/b;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lj6/b;->b:Ljava/lang/String;

    .line 5
    iput-boolean p3, p0, Lj6/b;->c:Z

    .line 6
    iput-object p4, p0, Lj6/b;->d:LU5/f$d;

    .line 7
    iput-object p5, p0, Lj6/b;->e:Ljava/lang/Integer;

    .line 8
    iput-object p6, p0, Lj6/b;->f:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ZLU5/f$d;Ljava/lang/Integer;Ljava/lang/String;Lj6/c;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lj6/b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLU5/f$d;Ljava/lang/Integer;Ljava/lang/String;)V

    return-void
.end method

.method public static g()Lj6/b$e;
    .locals 2

    .line 1
    new-instance v0, Lj6/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lj6/b$a;-><init>(Lj6/c;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lj6/b;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/b;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()LU5/f$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/b;->d:LU5/f$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/b;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
