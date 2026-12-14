.class public final LY8/G$b$a;
.super LY8/G$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY8/G$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:LL8/e;


# direct methods
.method public constructor <init>(LL8/e;)V
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, LY8/G$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LY8/G$b$a;->a:LL8/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()LL8/e;
    .locals 0

    .line 1
    iget-object p0, p0, LY8/G$b$a;->a:LL8/e;

    .line 2
    .line 3
    return-object p0
.end method
