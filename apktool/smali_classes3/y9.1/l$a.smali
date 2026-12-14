.class final Ly9/l$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly9/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Lk9/b;

.field private final b:Ly9/i;


# direct methods
.method public constructor <init>(Lk9/b;Ly9/i;)V
    .locals 1

    .line 1
    const-string v0, "classId"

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
    iput-object p1, p0, Ly9/l$a;->a:Lk9/b;

    .line 10
    .line 11
    iput-object p2, p0, Ly9/l$a;->b:Ly9/i;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Ly9/i;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/l$a;->b:Ly9/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lk9/b;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/l$a;->a:Lk9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Ly9/l$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ly9/l$a;->a:Lk9/b;

    .line 6
    .line 7
    check-cast p1, Ly9/l$a;

    .line 8
    .line 9
    iget-object p1, p1, Ly9/l$a;->a:Lk9/b;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/l$a;->a:Lk9/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lk9/b;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
