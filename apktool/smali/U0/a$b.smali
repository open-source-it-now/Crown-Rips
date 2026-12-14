.class final LU0/a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private final b:LU0/u;


# direct methods
.method private constructor <init>(LU0/u;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LU0/a$b;->a:Ljava/util/List;

    .line 4
    iput-object p1, p0, LU0/a$b;->b:LU0/u;

    return-void
.end method

.method synthetic constructor <init>(LU0/u;LU0/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU0/a$b;-><init>(LU0/u;)V

    return-void
.end method

.method static synthetic a(LU0/a$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LU0/a$b;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(LU0/a$b;)LU0/u;
    .locals 0

    .line 1
    iget-object p0, p0, LU0/a$b;->b:LU0/u;

    .line 2
    .line 3
    return-object p0
.end method
