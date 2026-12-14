.class abstract LJ5/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field static final b:LJ5/g;


# instance fields
.field private final a:LJ5/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LJ5/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2, v2}, LJ5/e;-><init>(LJ5/g;II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LJ5/g;->b:LJ5/g;

    .line 9
    .line 10
    return-void
.end method

.method constructor <init>(LJ5/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ5/g;->a:LJ5/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method final a(II)LJ5/g;
    .locals 1

    .line 1
    new-instance v0, LJ5/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LJ5/e;-><init>(LJ5/g;II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method final b(II)LJ5/g;
    .locals 1

    .line 1
    new-instance v0, LJ5/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LJ5/b;-><init>(LJ5/g;II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method abstract c(LK5/a;[B)V
.end method

.method final d()LJ5/g;
    .locals 0

    .line 1
    iget-object p0, p0, LJ5/g;->a:LJ5/g;

    .line 2
    .line 3
    return-object p0
.end method
