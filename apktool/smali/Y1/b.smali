.class public LY1/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY1/b$a;
    }
.end annotation


# instance fields
.field private final a:LI1/f;

.field private final b:LY1/h;

.field private final c:LI1/n;


# direct methods
.method private constructor <init>(LY1/b$a;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, LY1/b$a;->a(LY1/b$a;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-static {p1}, LY1/b$a;->a(LY1/b$a;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LI1/f;->a(Ljava/util/List;)LI1/f;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    iput-object v0, p0, LY1/b;->a:LI1/f;

    .line 6
    invoke-static {p1}, LY1/b$a;->b(LY1/b$a;)LI1/n;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    invoke-static {p1}, LY1/b$a;->b(LY1/b$a;)LI1/n;

    move-result-object v0

    goto :goto_1

    .line 8
    :cond_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LI1/o;->a(Ljava/lang/Object;)LI1/n;

    move-result-object v0

    :goto_1
    iput-object v0, p0, LY1/b;->c:LI1/n;

    .line 9
    invoke-static {p1}, LY1/b$a;->d(LY1/b$a;)LY1/h;

    move-result-object v0

    iput-object v0, p0, LY1/b;->b:LY1/h;

    .line 10
    invoke-static {p1}, LY1/b$a;->c(LY1/b$a;)Lv2/g;

    return-void
.end method

.method synthetic constructor <init>(LY1/b$a;LY1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LY1/b;-><init>(LY1/b$a;)V

    return-void
.end method

.method public static e()LY1/b$a;
    .locals 1

    .line 1
    new-instance v0, LY1/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LY1/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()LI1/f;
    .locals 0

    .line 1
    iget-object p0, p0, LY1/b;->a:LI1/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()LI1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LY1/b;->c:LI1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Lv2/g;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public d()LY1/h;
    .locals 0

    .line 1
    iget-object p0, p0, LY1/b;->b:LY1/h;

    .line 2
    .line 3
    return-object p0
.end method
