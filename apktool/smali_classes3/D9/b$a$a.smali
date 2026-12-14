.class public final LD9/b$a$a;
.super LC9/u0$c$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD9/b$a;->k0(LD9/b;LG9/j;)LC9/u0$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LD9/b;

.field final synthetic b:LC9/G0;


# direct methods
.method constructor <init>(LD9/b;LC9/G0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD9/b$a$a;->a:LD9/b;

    .line 2
    .line 3
    iput-object p2, p0, LD9/b$a$a;->b:LC9/G0;

    .line 4
    .line 5
    invoke-direct {p0}, LC9/u0$c$a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LC9/u0;LG9/i;)LG9/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LD9/b$a$a;->b(LC9/u0;LG9/i;)LG9/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b(LC9/u0;LG9/i;)LG9/k;
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "type"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LD9/b$a$a;->a:LD9/b;

    .line 12
    .line 13
    iget-object p0, p0, LD9/b$a$a;->b:LC9/G0;

    .line 14
    .line 15
    invoke-interface {p1, p2}, LG9/r;->H(LG9/i;)LG9/j;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType"

    .line 20
    .line 21
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p2, LC9/S;

    .line 25
    .line 26
    sget-object v0, LC9/N0;->e:LC9/N0;

    .line 27
    .line 28
    invoke-virtual {p0, p2, v0}, LC9/G0;->n(LC9/S;LC9/N0;)LC9/S;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string p2, "safeSubstitute(...)"

    .line 33
    .line 34
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, p0}, LD9/b;->f(LG9/i;)LG9/k;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method
