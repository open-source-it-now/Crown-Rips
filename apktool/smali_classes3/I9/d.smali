.class final LI9/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LL8/m0;

.field private final b:LC9/S;

.field private final c:LC9/S;


# direct methods
.method public constructor <init>(LL8/m0;LC9/S;LC9/S;)V
    .locals 1

    .line 1
    const-string v0, "typeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "inProjection"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "outProjection"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LI9/d;->a:LL8/m0;

    .line 20
    .line 21
    iput-object p2, p0, LI9/d;->b:LC9/S;

    .line 22
    .line 23
    iput-object p3, p0, LI9/d;->c:LC9/S;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->b:LC9/S;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->c:LC9/S;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()LL8/m0;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/d;->a:LL8/m0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Z
    .locals 2

    .line 1
    sget-object v0, LD9/e;->a:LD9/e;

    .line 2
    .line 3
    iget-object v1, p0, LI9/d;->b:LC9/S;

    .line 4
    .line 5
    iget-object p0, p0, LI9/d;->c:LC9/S;

    .line 6
    .line 7
    invoke-interface {v0, v1, p0}, LD9/e;->b(LC9/S;LC9/S;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
