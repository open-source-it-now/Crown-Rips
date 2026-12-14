.class public abstract Le7/g;
.super Le7/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private g:Le7/k;


# direct methods
.method public constructor <init>(Ljava/lang/String;[Lq7/b;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "desiredArgsTypes"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Le7/a;-><init>(Ljava/lang/String;[Lq7/b;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Le7/m;->b:Le7/m;

    .line 15
    .line 16
    iput-object p1, p0, Le7/g;->g:Le7/k;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method protected final m()Le7/k;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/g;->g:Le7/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n(Le7/m;)Le7/g;
    .locals 1

    .line 1
    const-string v0, "queue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Le7/g;->g:Le7/k;

    .line 7
    .line 8
    return-object p0
.end method
