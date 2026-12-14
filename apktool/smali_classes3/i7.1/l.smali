.class public Li7/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/String;

.field private b:Le7/r;

.field private c:Le7/r;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Li7/l;->a:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Li7/k;
    .locals 3

    .line 1
    new-instance v0, Li7/k;

    .line 2
    .line 3
    iget-object v1, p0, Li7/l;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Li7/l;->b:Le7/r;

    .line 6
    .line 7
    iget-object p0, p0, Li7/l;->c:Le7/r;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0}, Li7/k;-><init>(Ljava/lang/String;Le7/r;Le7/r;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final b(Le7/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/l;->b:Le7/r;

    .line 2
    .line 3
    return-void
.end method

.method public final c(Le7/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/l;->c:Le7/r;

    .line 2
    .line 3
    return-void
.end method
