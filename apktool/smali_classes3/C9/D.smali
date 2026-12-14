.class public final LC9/D;
.super LC9/E0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC9/D$a;
    }
.end annotation


# static fields
.field public static final e:LC9/D$a;


# instance fields
.field private final c:LC9/E0;

.field private final d:LC9/E0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC9/D$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC9/D$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC9/D;->e:LC9/D$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(LC9/E0;LC9/E0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LC9/E0;-><init>()V

    .line 3
    iput-object p1, p0, LC9/D;->c:LC9/E0;

    .line 4
    iput-object p2, p0, LC9/D;->d:LC9/E0;

    return-void
.end method

.method public synthetic constructor <init>(LC9/E0;LC9/E0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LC9/D;-><init>(LC9/E0;LC9/E0;)V

    return-void
.end method

.method public static final i(LC9/E0;LC9/E0;)LC9/E0;
    .locals 1

    .line 1
    sget-object v0, LC9/D;->e:LC9/D$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, LC9/D$a;->a(LC9/E0;LC9/E0;)LC9/E0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC9/D;->c:LC9/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, LC9/E0;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, LC9/D;->d:LC9/E0;

    .line 10
    .line 11
    invoke-virtual {p0}, LC9/E0;->a()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC9/D;->c:LC9/E0;

    .line 2
    .line 3
    invoke-virtual {v0}, LC9/E0;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, LC9/D;->d:LC9/E0;

    .line 10
    .line 11
    invoke-virtual {p0}, LC9/E0;->b()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public d(LM8/h;)LM8/h;
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC9/D;->d:LC9/E0;

    .line 7
    .line 8
    iget-object p0, p0, LC9/D;->c:LC9/E0;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LC9/E0;->d(LM8/h;)LM8/h;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, LC9/E0;->d(LM8/h;)LM8/h;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public e(LC9/S;)LC9/B0;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC9/D;->c:LC9/E0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LC9/E0;->e(LC9/S;)LC9/B0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LC9/D;->d:LC9/E0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LC9/E0;->e(LC9/S;)LC9/B0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object v0
.end method

.method public f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public g(LC9/S;LC9/N0;)LC9/S;
    .locals 1

    .line 1
    const-string v0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "position"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LC9/D;->d:LC9/E0;

    .line 12
    .line 13
    iget-object p0, p0, LC9/D;->c:LC9/E0;

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, LC9/E0;->g(LC9/S;LC9/N0;)LC9/S;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0, p2}, LC9/E0;->g(LC9/S;LC9/N0;)LC9/S;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
