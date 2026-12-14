.class public final Lj9/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:Lj9/c;

.field private static final b:Lh9/b$b;

.field private static final c:Lh9/b$b;

.field private static final d:Lh9/b$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lj9/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lj9/c;->a:Lj9/c;

    .line 7
    .line 8
    invoke-static {}, Lh9/b$d;->c()Lh9/b$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lj9/c;->b:Lh9/b$b;

    .line 13
    .line 14
    invoke-static {}, Lh9/b$d;->c()Lh9/b$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lj9/c;->c:Lh9/b$b;

    .line 19
    .line 20
    invoke-static {v0}, Lh9/b$d;->b(Lh9/b$d;)Lh9/b$b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lj9/c;->d:Lh9/b$b;

    .line 25
    .line 26
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lh9/b$b;
    .locals 0

    .line 1
    sget-object p0, Lj9/c;->b:Lh9/b$b;

    .line 2
    .line 3
    return-object p0
.end method
