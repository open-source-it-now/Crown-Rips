.class public final LL8/X;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LL8/i;

.field private final b:Ljava/util/List;

.field private final c:LL8/X;


# direct methods
.method public constructor <init>(LL8/i;Ljava/util/List;LL8/X;)V
    .locals 1

    .line 1
    const-string v0, "classifierDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "arguments"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LL8/X;->a:LL8/i;

    .line 15
    .line 16
    iput-object p2, p0, LL8/X;->b:Ljava/util/List;

    .line 17
    .line 18
    iput-object p3, p0, LL8/X;->c:LL8/X;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/X;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LL8/i;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/X;->a:LL8/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()LL8/X;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/X;->c:LL8/X;

    .line 2
    .line 3
    return-object p0
.end method
