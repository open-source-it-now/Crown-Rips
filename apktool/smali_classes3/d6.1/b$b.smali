.class public Ld6/b$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field private a:Landroid/content/Context;

.field private b:Ljava/lang/String;

.field private c:Ld6/b$d;

.field final synthetic d:Ld6/b;


# direct methods
.method private constructor <init>(Ld6/b;Landroid/content/Context;)V
    .locals 0

    .line 2
    iput-object p1, p0, Ld6/b$b;->d:Ld6/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Ld6/b$b;->a:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Ld6/b;Landroid/content/Context;Ld6/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld6/b$b;-><init>(Ld6/b;Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public a(Ld6/b$d;)Ld6/b$b;
    .locals 0

    .line 1
    iput-object p1, p0, Ld6/b$b;->c:Ld6/b$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ljava/lang/String;)Ld6/b$b;
    .locals 1

    .line 1
    iget-object v0, p0, Ld6/b$b;->d:Ld6/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ld6/b;->a(Ld6/b;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Ld6/b$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public c()Z
    .locals 4

    .line 1
    iget-object v0, p0, Ld6/b$b;->c:Ld6/b$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string p0, "Parent dir wasn\'t set when attempting to delete"

    .line 7
    .line 8
    new-array v0, v1, [Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {p0, v0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    iget-object v2, p0, Ld6/b$b;->b:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    const-string p0, "Missing a file name to delete"

    .line 19
    .line 20
    new-array v0, v1, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {p0, v0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    sget-object v2, Ld6/b$a;->a:[I

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    aget v0, v2, v0

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eq v0, v2, :cond_3

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    if-eq v0, v2, :cond_2

    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    iget-object v0, p0, Ld6/b$b;->a:Landroid/content/Context;

    .line 42
    .line 43
    iget-object p0, p0, Ld6/b$b;->b:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Landroid/content/Context;->deleteFile(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 51
    .line 52
    iget-object v3, p0, Ld6/b$b;->a:Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {v3}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    iget-object p0, p0, Ld6/b$b;->b:Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v0, v3, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_5

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    return v1

    .line 77
    :cond_5
    :goto_0
    return v2
.end method
