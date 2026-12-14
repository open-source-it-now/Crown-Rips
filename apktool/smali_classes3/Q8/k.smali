.class public final LQ8/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ8/k$a;
    }
.end annotation


# static fields
.field public static final c:LQ8/k$a;


# instance fields
.field private final a:Ly9/n;

.field private final b:LQ8/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ8/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LQ8/k$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LQ8/k;->c:LQ8/k$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Ly9/n;LQ8/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LQ8/k;->a:Ly9/n;

    .line 4
    iput-object p2, p0, LQ8/k;->b:LQ8/a;

    return-void
.end method

.method public synthetic constructor <init>(Ly9/n;LQ8/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LQ8/k;-><init>(Ly9/n;LQ8/a;)V

    return-void
.end method


# virtual methods
.method public final a()Ly9/n;
    .locals 0

    .line 1
    iget-object p0, p0, LQ8/k;->a:Ly9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LL8/H;
    .locals 0

    .line 1
    iget-object p0, p0, LQ8/k;->a:Ly9/n;

    .line 2
    .line 3
    invoke-virtual {p0}, Ly9/n;->q()LL8/H;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c()LQ8/a;
    .locals 0

    .line 1
    iget-object p0, p0, LQ8/k;->b:LQ8/a;

    .line 2
    .line 3
    return-object p0
.end method
