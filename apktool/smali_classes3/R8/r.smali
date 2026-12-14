.class public final LR8/r;
.super LR8/h;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lb9/h;


# instance fields
.field private final c:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Lk9/f;Ljava/lang/Class;)V
    .locals 1

    .line 1
    const-string v0, "klass"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LR8/h;-><init>(Lk9/f;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, LR8/r;->c:Ljava/lang/Class;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public c()Lb9/x;
    .locals 1

    .line 1
    sget-object v0, LR8/E;->a:LR8/E$a;

    .line 2
    .line 3
    iget-object p0, p0, LR8/r;->c:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, LR8/E$a;->a(Ljava/lang/reflect/Type;)LR8/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
