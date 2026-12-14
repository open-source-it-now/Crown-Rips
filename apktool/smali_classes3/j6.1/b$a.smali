.class final Lj6/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lj6/b$e;
.implements Lj6/b$d;
.implements Lj6/b$b;
.implements Lj6/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Z

.field private d:Ljava/lang/Integer;

.field private e:LU5/f$d;

.field private f:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lj6/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lj6/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lj6/b$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lj6/b$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ljava/lang/Integer;)Lj6/b$c;
    .locals 0

    .line 1
    iput-object p1, p0, Lj6/b$a;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public build()Lj6/b;
    .locals 8

    .line 1
    new-instance v0, Lj6/b;

    .line 2
    .line 3
    iget-object v1, p0, Lj6/b$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lj6/b$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, Lj6/b$a;->c:Z

    .line 8
    .line 9
    iget-object v4, p0, Lj6/b$a;->e:LU5/f$d;

    .line 10
    .line 11
    iget-object v5, p0, Lj6/b$a;->d:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, p0, Lj6/b$a;->f:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, Lj6/b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLU5/f$d;Ljava/lang/Integer;Ljava/lang/String;Lj6/c;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public c(Ljava/lang/String;)Lj6/b$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lj6/b$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(LU5/f$d;)Lj6/b$c;
    .locals 0

    .line 1
    iput-object p1, p0, Lj6/b$a;->e:LU5/f$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Z)Lj6/b$c;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lj6/b$a;->c:Z

    .line 2
    .line 3
    return-object p0
.end method
