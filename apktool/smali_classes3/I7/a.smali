.class public LI7/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LI7/g;


# static fields
.field private static final c:LI7/a;

.field private static final d:LI7/a;


# instance fields
.field private final a:Z

.field private final b:LI7/k;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LI7/a;

    .line 2
    .line 3
    sget-object v1, LI7/k;->b:LI7/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v2, v1}, LI7/a;-><init>(ZLI7/k;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LI7/a;->c:LI7/a;

    .line 10
    .line 11
    new-instance v0, LI7/a;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v2, v1}, LI7/a;-><init>(ZLI7/k;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LI7/a;->d:LI7/a;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(ZLI7/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LI7/a;->a:Z

    .line 5
    .line 6
    const-string p1, "params must not be null"

    .line 7
    .line 8
    invoke-static {p2, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LI7/a;->b:LI7/k;

    .line 12
    .line 13
    return-void
.end method

.method public static e(Z)LI7/a;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, LI7/a;->c:LI7/a;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    sget-object p0, LI7/a;->d:LI7/a;

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public a()LI7/k;
    .locals 0

    .line 1
    iget-object p0, p0, LI7/a;->b:LI7/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic b(LI7/k;)LI7/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/a;->f(LI7/k;)LI7/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public c(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 1

    .line 1
    iget-boolean v0, p0, LI7/a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "?1"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "?0"

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LI7/a;->b:LI7/k;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LI7/k;->o(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public d()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-boolean p0, p0, LI7/a;->a:Z

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public f(LI7/k;)LI7/a;
    .locals 1

    .line 1
    const-string v0, "params must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/k;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v0, LI7/a;

    .line 14
    .line 15
    iget-boolean p0, p0, LI7/a;->a:Z

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LI7/a;-><init>(ZLI7/k;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LI7/a;->d()Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
